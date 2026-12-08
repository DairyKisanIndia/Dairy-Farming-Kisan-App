import { onCall, HttpsError } from 'firebase-functions/v2/https';
import { initializeApp } from 'firebase-admin/app';
import { getAuth } from 'firebase-admin/auth';
initializeApp();

// Deploy only after replacing this placeholder with the owner's Firebase Auth UID.
const OWNER_UID = 'REPLACE_WITH_OWNER_FIREBASE_UID';
export const grantOwnerAdmin = onCall(async (request) => {
  if (!request.auth || request.auth.uid !== OWNER_UID) {
    throw new HttpsError('permission-denied', 'Only the configured owner can grant admin access.');
  }
  const targetUid = String(request.data?.uid ?? '');
  if (!targetUid) throw new HttpsError('invalid-argument', 'A target uid is required.');
  await getAuth().setCustomUserClaims(targetUid, { admin: true });
  return { ok: true };
});

package in.dairykisan.app

import android.os.Bundle
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DairyKisanApp() }
    }
}

private val green = androidx.compose.ui.graphics.Color(0xFF246B45)
private val cream = androidx.compose.ui.graphics.Color(0xFFF6F8F2)

@Composable
fun DairyKisanApp() {
    val nav = rememberNavController()
    MaterialTheme(colorScheme = lightColorScheme(primary = green, secondary = androidx.compose.ui.graphics.Color(0xFFE6A23C), background = cream)) {
        Scaffold(
            containerColor = cream,
            bottomBar = { BottomBar(nav) }
        ) { padding ->
            NavHost(navController = nav, startDestination = "home", modifier = Modifier.padding(padding)) {
                composable("home") { HomeScreen(nav) }
                composable("milk") { MilkScreen() }
                composable("animals") { AnimalsScreen() }
                composable("market") { MarketScreen(nav) }
                composable("chat") { ChatScreen() }
                composable("info") { InfoScreen() }
                composable("profile") { ProfileScreen() }
            }
        }
    }
}

@Composable
private fun BottomBar(nav: NavHostController) {
    val entries = listOf("home" to "होम", "milk" to "दूध", "animals" to "पशु", "market" to "बाज़ार", "info" to "जानकारी")
    NavigationBar(containerColor = androidx.compose.ui.graphics.Color.White) {
        val current = nav.currentBackStackEntryAsState().value?.destination?.route
        entries.forEach { (route, label) ->
            NavigationBarItem(selected = current == route, onClick = { nav.navigate(route) { launchSingleTop = true } }, icon = {
                Icon(when(route) { "home" -> Icons.Default.Home; "milk" -> Icons.Default.LocalDrink; "animals" -> Icons.Default.Pets; "market" -> Icons.Default.Storefront; else -> Icons.Default.Info }, contentDescription = label)
            }, label = { Text(label) })
        }
    }
}

@Composable
private fun Page(title: String, subtitle: String? = null, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = green)
        if (subtitle != null) Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
        content()
    }
}

@Composable
private fun HomeScreen(nav: NavHostController) {
    Page("नमस्ते किसान भाई! 🌾", "आपके डेयरी और खेती के काम का साथी") {
        Card(colors = CardDefaults.cardColors(containerColor = green), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Dairy Farming & Kisan App", color = androidx.compose.ui.graphics.Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("दूध का हिसाब • पशु रिकॉर्ड • मंडी भाव • सरकारी योजनाएँ", color = androidx.compose.ui.graphics.Color.White)
            }
        }
        Text("मुख्य सुविधाएँ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        val tiles = listOf("दूध का हिसाब" to "milk", "मेरे पशु" to "animals", "पशु खरीदें / बेचें" to "market", "मंडी भाव व योजनाएँ" to "info")
        tiles.chunked(2).forEach { pair ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                pair.forEach { (label, route) ->
                    Card(onClick = { nav.navigate(route) }, modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.Agriculture, contentDescription = null, tint = green)
                            Text(label, fontWeight = FontWeight.SemiBold)
                            Text("खोलें →", color = green, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }
        }
        OutlinedButton(onClick = { nav.navigate("profile") }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Person, null); Spacer(Modifier.width(8.dp)); Text("लॉगिन / प्रोफ़ाइल") }
        Text("नोट: यह शुरुआती ऐप संस्करण है। लाइव डेटा और ऑनलाइन सेवाएँ जोड़ने के लिए सर्वर सेटअप आवश्यक है।", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun MilkScreen() {
    var animal by remember { mutableStateOf("") }
    var litres by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf(" दूध का भाव ₹/लीटर") }
    var records by remember { mutableStateOf(listOf<String>()) }
    Page("दूध का हिसाब", "सुबह / शाम का दूध दर्ज करें") {
        OutlinedTextField(animal, { animal = it }, label = { Text("पशु का नाम / ID") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(litres, { litres = it }, label = { Text("दूध (लीटर)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(rate, { rate = it }, label = { Text("दूध का भाव ₹/लीटर") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = { if (animal.isNotBlank() && litres.toDoubleOrNull() != null) { records = listOf("$animal — $litres लीटर — $rate") + records; animal = ""; litres = "" } }, modifier = Modifier.fillMaxWidth()) { Text("रिकॉर्ड जोड़ें") }
        Text("आज के रिकॉर्ड", fontWeight = FontWeight.Bold)
        if (records.isEmpty()) Text("अभी कोई रिकॉर्ड नहीं है।") else records.forEach { Text("• $it") }
    }
}

@Composable
private fun AnimalsScreen() {
    var name by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("गाय") }
    var age by remember { mutableStateOf("") }
    var yield by remember { mutableStateOf("") }
    var animals by remember { mutableStateOf(listOf<String>()) }
    Page("मेरे पशु", "अपने पशुओं का रिकॉर्ड रखें") {
        OutlinedTextField(name, { name = it }, label = { Text("पशु का नाम / पहचान") }, modifier = Modifier.fillMaxWidth())
        Row(verticalAlignment = Alignment.CenterVertically) { Text("प्रकार:"); Spacer(Modifier.width(12.dp)); FilterChip(selected = type == "गाय", onClick = { type = "गाय" }, label = { Text("गाय") }); Spacer(Modifier.width(8.dp)); FilterChip(selected = type == "भैंस", onClick = { type = "भैंस" }, label = { Text("भैंस") }) }
        OutlinedTextField(age, { age = it }, label = { Text("उम्र (वर्ष)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(yield, { yield = it }, label = { Text("दूध (लीटर/दिन)") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = { if (name.isNotBlank()) { animals = listOf("$name • $type • उम्र $age वर्ष • $yield लीटर/दिन") + animals; name = ""; age = ""; yield = "" } }, modifier = Modifier.fillMaxWidth()) { Text("पशु जोड़ें") }
        Text("पशु सूची", fontWeight = FontWeight.Bold)
        if (animals.isEmpty()) Text("अभी कोई पशु दर्ज नहीं है।") else animals.forEach { Text("• $it") }
    }
}

@Composable
private fun MarketScreen(nav: NavHostController) {
    var title by remember { mutableStateOf("") }
    var breed by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var yield by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var listings by remember { mutableStateOf(listOf<String>()) }
    val context = LocalContext.current
    Page("पशु बाज़ार", "गाय और भैंस खरीदने-बेचने के लिए") {
        Text("अपना विज्ञापन जोड़ें", fontWeight = FontWeight.Bold)
        OutlinedTextField(title, { title = it }, label = { Text("गाय / भैंस") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(breed, { breed = it }, label = { Text("नस्ल") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(age, { age = it }, label = { Text("उम्र (वर्ष)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(yield, { yield = it }, label = { Text("दूध (लीटर/दिन)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(price, { price = it }, label = { Text("कीमत ₹") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(location, { location = it }, label = { Text("गाँव / जिला / राज्य") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(phone, { phone = it }, label = { Text("मोबाइल नंबर (10 अंक)") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = { if (title.isNotBlank() && location.isNotBlank() && phone.length == 10) { listings = listOf("$title | $breed | उम्र $age वर्ष | दूध $yield लीटर/दिन | ₹$price | $location | $phone") + listings; title = ""; breed = ""; age = ""; yield = ""; price = ""; location = ""; phone = "" } }, modifier = Modifier.fillMaxWidth()) { Text("विज्ञापन जमा करें (डेमो)") }
        OutlinedButton(onClick = { nav.navigate("chat") }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Chat, null); Spacer(Modifier.width(8.dp)); Text("इन-ऐप चैट का डेमो खोलें") }
        Text("हाल के विज्ञापन", fontWeight = FontWeight.Bold)
        if (listings.isEmpty()) Text("अभी आपके इस सत्र में कोई विज्ञापन नहीं है।")
        listings.forEach { item ->
            Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(item, fontWeight = FontWeight.Medium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { nav.navigate("chat") }) { Icon(Icons.Default.Chat, null); Text("Chat") }
                        OutlinedButton(onClick = { val number = item.substringAfterLast("|").trim(); context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))) }) { Icon(Icons.Default.Call, null); Text("Call") }
                        OutlinedButton(onClick = { val number = item.substringAfterLast("|").trim(); context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/91$number"))) }) { Icon(Icons.Default.Message, null); Text("WhatsApp") }
                    }
                }
            }
        }
        Text("सुरक्षा सूचना: यह स्थानीय डेमो है। विज्ञापन केवल इसी ऐप सत्र में रहते हैं। असली सार्वजनिक लिस्टिंग से पहले सर्वर सत्यापन, रिपोर्ट/ब्लॉक, मॉडरेशन और गोपनीयता नियंत्रण जोड़ना ज़रूरी है।", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun ChatScreen() {
    var message by remember { mutableStateOf("") }
    var messages by remember { mutableStateOf(listOf("नमस्ते! क्या यह पशु अभी उपलब्ध है?")) }
    Page("खरीदार-विक्रेता चैट", "इन-ऐप चैट का स्थानीय डेमो") {
        Card(Modifier.fillMaxWidth().weight(1f), colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)) {
            LazyColumn(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(messages) { msg -> Surface(color = cream, shape = RoundedCornerShape(14.dp)) { Text(msg, Modifier.padding(12.dp)) } }
            }
        }
        OutlinedTextField(message, { message = it }, label = { Text("अपना संदेश लिखें") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = { if (message.isNotBlank()) { messages = messages + message; message = "" } }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Send, null); Spacer(Modifier.width(8.dp)); Text("भेजें") }
        Text("यह चैट अभी फोन पर ही चलती है; दूसरे उपयोगकर्ता तक संदेश नहीं पहुँचता। लाइव चैट के लिए Firebase/सर्वर कनेक्शन आवश्यक है।", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun InfoScreen() {
    Page("किसान जानकारी", "मंडी भाव और सरकारी योजनाएँ") {
        InfoCard("मंडी भाव", "यहाँ चुनी हुई फसल और मंडी के ताज़ा भाव दिखाए जाएँगे। अभी लाइव सरकारी डेटा कनेक्ट नहीं है।")
        InfoCard("सरकारी योजनाएँ", "PM-KISAN, पशुपालन और डेयरी से जुड़ी योजनाओं की पात्रता, दस्तावेज़ और आधिकारिक आवेदन लिंक जोड़े जाएँगे।")
        InfoCard("मौसम व खेती सलाह", "आगे चलकर स्थान के अनुसार मौसम और फसल सलाह जोड़ी जा सकती है।")
    }
}

@Composable
private fun InfoCard(title: String, body: String) { Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)) { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) { Text(title, fontWeight = FontWeight.Bold, color = green); Text(body) } } }

@Composable
private fun ProfileScreen() {
    Page("लॉगिन / प्रोफ़ाइल", "किसान खाता और भाषा") {
        InfoCard("लॉगिन", "मोबाइल OTP और Google Login को Firebase Authentication से जोड़ा जाएगा। इस starter project में असली लॉगिन अभी सक्रिय नहीं है।")
        InfoCard("भाषा", "पहला संस्करण हिंदी में है। अगले चरण में English, Punjabi, Marathi, Gujarati, Bengali और अन्य भारतीय भाषाएँ जोड़ी जा सकती हैं।")
        InfoCard("Admin", "Admin access केवल ऐप मालिक के सत्यापित खाते को server-side role/custom claim से मिलेगा। केवल स्क्रीन छिपाना पर्याप्त सुरक्षा नहीं है।")
        Text("ऐप संस्करण 1.0.0 • प्रारंभिक प्रोटोटाइप", style = MaterialTheme.typography.bodySmall)
    }
}

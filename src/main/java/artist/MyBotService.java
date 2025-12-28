package artist;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.methods.send.SendVideo;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

// ================== Service sinfi ==================
class MyBotService {

    // ========== Start bosilganda ==========
    public SendMessage startBosilsa(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Assalomu alaykum! 👋\n" + "Artist Super Mavsum rasmiy botiga xush kelibsiz!\n\n" + "Siz bu yerda mavsumning eng qiziqarli qismlarini birinchi bo‘lib ko‘rasiz. Boshlash uchun pastdagi bo‘limlardan birini tanlang 👇");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setResizeKeyboard(true);
        List<KeyboardRow> rowList = new ArrayList<>();

        // 1-qator
        KeyboardRow row1 = new KeyboardRow();
        row1.add(new KeyboardButton("🎯 Artistning maqsadi"));
        rowList.add(row1);

        // 2-qator
        KeyboardRow row2 = new KeyboardRow();
        row2.add(new KeyboardButton("🌟 Super mavsum ishtirokchilari"));
        rowList.add(row2);

        // 3-qator

        KeyboardButton button = new KeyboardButton();
        button.setText("📝 Ishtirokchilar haqida");
        row2.add(button);

        // 4-qator
        KeyboardRow row4 = new KeyboardRow();
        row4.add(new KeyboardButton("🎵 Ishtirokchilarning mualliflik qo'shiqlari"));
        rowList.add(row4);

        // 5-qator
        KeyboardRow row5 = new KeyboardRow();
        row5.add(new KeyboardButton("📸 Ishtirokchilarning Instagramlari"));
        rowList.add(row5);

        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

//

//    ======== 🎯 Artistning maqsadi ==================

    public SendPhoto artistNIngMaqsadi(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/51"));
        sendPhoto.setCaption("\uD83C\uDFAF Artist Super Mavsumning maqsadi\n" + "\n" + "1\uFE0F⃣ Ijodiy imkoniyat yaratish \uD83C\uDFA8\n" + "Ishtirokchilar yangi musiqalar, qo‘shiqlar, sahna chiqishlari yoki boshqa san’at asarlarini yaratishi va sinab ko‘rishi uchun maydon.\n" + "\n" + "2\uFE0F⃣ Tanishuv va tajriba almashish \uD83E\uDD1D\n" + "Ishtirokchilar bir-birining ijodiy ishlari bilan tanishadi, bir-biridan o‘rganadi.\n" + "\n" + "3\uFE0F⃣ Tomoshabin bilan aloqa \uD83D\uDC40\n" + "Tomoshabinlar eng yaxshi ijodlarni birinchi bo‘lib ko‘radi va baholaydi.\n" + "\n" + "4\uFE0F⃣ Professional rivojlanish \uD83D\uDE80\n" + "Ishtirokchilar o‘zlarining san’at sohasidagi imkoniyatlarini kengaytiradi, tanlovlar va platformalar orqali mashhurlik qozonadi.");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("↩️ Ortga");
        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(replyKeyboardMarkup);
        return sendPhoto;
    }

//    =========== 🌟 Super mavsum ishtirokchilari =========================

    public SendMessage superMavsumIshtirokchilari(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDF1F Super Mavsum ishtirokchilari mavsum davomida \n o‘z ijodini namoyish qiladi va qiziqarli chiqishlar \n bilan tomoshabinlarni hayratda qoldiradi.\n");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB8 Elyor Meliboyev");
        button.setCallbackData("MeliboyevId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Yahyobek G'aniyev");
        button.setCallbackData("YahyobekId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB8 Shoxruxbek Ergashev");
        button.setCallbackData("ErgashevId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Musa Marat");
        button.setCallbackData("MusaId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Bexruz Yunusov");
        button.setCallbackData("BexruzId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Mohichehra Salimova");
        button.setCallbackData("mohichehraId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB7 Abror Do'stov");
        button.setCallbackData("abrorId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Akmalxoja Xolxodjayev");
        button.setCallbackData("akmalId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB5 Navruza Mahamadjonova");
        button.setCallbackData("navruzaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Ulug'bek Shomurodov");
        button.setCallbackData("ulugbekId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Malika Hakimova");
        button.setCallbackData("malikaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Adolat Ismoilova");
        button.setCallbackData("adolatId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB8 Javohir Rahmatov");
        button.setCallbackData("javohirId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Ruxsora Otajonova");
        button.setCallbackData("ruxsoraId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB8 Shohruxxon Abdug'ofurov");
        button.setCallbackData("shohruhhonId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Boriy Yunusov");
        button.setCallbackData("BoriyId");
        row.add(button);
        rowList.add(row);


        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage superMavsumIshtirokchilariORtga(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Ortga qaytish uchun < ↩️ Ortga > tugmani bosing");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("↩️ Ortga");
        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }


//    Elyor meliboyev

    public SendPhoto ElyorMeliboyev(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/54"));
        sendPhoto.setCaption("\uD83C\uDFA4 Elyor Meliboyev (asl ismi Elyorbek Melibayev) — oʻzbek sozandasi va xonandasi.\n" +
                "\uD83D\uDDD3 2001-yil 30-aprel kuni Fargʻona shahrida tugʻilgan.\n" +
                "\n" +
                "✨ Faoliyati haqida asosiy ma'lumotlar:\n" +
                "\n" +
                "\uD83C\uDFB6 San'atga kirib kelishi:\n" +
                "U mashhur \"Artist\" musiqiy teleloyihasining g‘olibi sifatida tanilgan.\n" +
                "\n" +
                "\uD83C\uDFB8 Ijod uslubi:\n" +
                "Asosan folklor qo‘shiqlar va gitara jo‘rligida ijro etishi bilan mashhur.\n" +
                "\n" +
                "\uD83D\uDC65 Guruh:\n" +
                "Uning \"Elda Band\" nomli guruhi mavjud.\n" +
                "\uD83D\uDC49 “Elda” — uning bolalikdagi laqabi bo‘lgan.\n" +
                "\n" +
                "\uD83D\uDD25 Mashhur qo‘shiqlari:\n" +
                "Uning 20 dan ortiq mualliflik qo‘shiqlari bor.\n" +
                "Ulardan eng mashhurlari:\n" +
                "• \uD83C\uDFB5 Yalala bobo\n" +
                "• \uD83C\uDFB5 Davosan\n" +
                "• \uD83C\uDFB5 G‘iybatchilar\n" +
                "• \uD83C\uDFB5 Yomg‘ir\n" +
                "\n" +
                "\uD83D\uDCF2 Ijtimoiy tarmoqlar:\n" +
                "Xonanda o‘z ijodi va shaxsiy hayoti haqidagi yangiliklarni, asosan, Instagram \uD83D\uDCF8 va YouTube ▶\uFE0F sahifalarida bo‘lishib boradi.");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

//    Yahyobek G'aniyev

    public SendPhoto YahyobekGaniyev(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/55"));
        sendPhoto.setCaption("\uD83C\uDFA4 Yahyobek Ganiyev — O'zbekistonlik yosh va iqtidorli xonanda. U ommaga \"Artist\" musiqiy loyihasi orqali tanilgan.\n" +
                "\n" +
                "✨ Faoliyati haqida asosiy ma'lumotlar:\n" +
                "\n" +
                "\uD83D\uDCC8 Mashhurlikka erishishi:\n" +
                "Yahyobek Ganiyev ZOR TV telekanalining \"Artist\" shousining 4-mavsumida ishtirok etib, ko‘plab muxlislarga ega bo‘ldi.\n" +
                "U loyihada Ohunjon Madaliyev va boshqa taniqli san’atkorlarning qo‘shiqlarini mahorat bilan ijro etgan. \uD83C\uDFB6\n" +
                "\n" +
                "\uD83C\uDF99 Ijro uslubi:\n" +
                "Xonanda, asosan, jonli ijrosi va o‘ziga xos ovozi bilan ajralib turadi.\n" +
                "Uning repertuarida estrada va milliy qo‘shiqlar mavjud.\n" +
                "\n" +
                "\uD83D\uDD25 Mashhur qo‘shiqlari va ijrolari:\n" +
                "• \uD83C\uDFB5 Ehtiyojim bor\n" +
                "• \uD83C\uDFB5 Armonim\n" +
                "• \uD83C\uDFB5 Opa meni yo‘qlab keling (cover)\n" +
                "• \uD83C\uDFB5 Sendan bo‘lak (cover)\n" +
                "• \uD83C\uDFB5 Yoshligimga qaytgim keladi (cover)\n" +
                "\n" +
                "\uD83D\uDCF2 Ijtimoiy tarmoqlar:\n" +
                "Xonanda ijodiy yangiliklari, intervyulari va konsert dasturlari haqida ma’lumotlarni Instagram \uD83D\uDCF8 sahifasida va YouTube ▶\uFE0F kanalida bo‘lishib boradi.");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }


    //    shohrux Ergashev

    public SendPhoto ShohruxErgashev(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/56"));
        sendPhoto.setCaption("   \"\uD83C\uDFA4 Shohruxbek Ergashev — oʻzbekistonlik taniqli xonanda.\\n\\n\" +\n" +
                "    \"✨ Musiqiy uslubi:\\n\" +\n" +
                "    \"Oʻzbek estradasi yoʻnalishida ijod qiladi. Qoʻshiqlari keng tarqalgan va mashhur.\\n\\n\" +\n" +
                "    \"\uD83D\uDD25 Mashhur taronalari:\\n\" +\n" +
                "    \"• Charchadim Ona (Live)\\n\" +\n" +
                "    \"• Do'stlarim\\n\" +\n" +
                "    \"• Alam ekan\\n\\n\" +\n" +
                "    \"\uD83D\uDCF2 Media faoliyati:\\n\" +\n" +
                "    \"YouTube ▶\uFE0F va Instagram \uD83D\uDCF8 sahifalarida faol. Musiqalarini Apple Music \uD83C\uDF4E va Spotify \uD83C\uDFA7 orqali tinglash mumkin.\\n\\n\" +\n" +
                "    \"\uD83C\uDFC6 \\\"Artist\\\" shousi g‘olibi.\"");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }


//    Musa Marat

    public SendPhoto MusaMarat(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/57"));
        sendPhoto.setCaption("\uD83C\uDFA4 Musa Marat — Qoraqalpoqistonlik (Oʻzbekiston) yosh va iqtidorli xonanda.\n" +
                "U \"Artist\" (ZOʻR TV) shousidagi muvaffaqiyatli ishtiroki va zamonaviy oʻzbek estradasi yoʻnalishidagi qoʻshiqlari bilan mashhur.\n" +
                "\n" +
                "✨ Uning ijodiga doir asosiy ma'lumotlar:\n" +
                "\n" +
                "\uD83D\uDCC5 Tug‘ilgan sanasi:\n" +
                "Musa Maratovich Moldabayev, 2002-yil 2-iyul, Qoraqalpogʻiston Respublikasi, Xoʻjayli shahri.\n" +
                "\n" +
                "\uD83C\uDFC6 \"Artist\" shousi:\n" +
                "U \"Artist\" super mavsumining eng yorqin ishtirokchilaridan biri bo‘lgan.\n" +
                "\n" +
                "\uD83C\uDFB6 Musiqiy uslubi:\n" +
                "U oʻzbek va qoraqalpoq tillarida, asosan estrada janrida ijod qiladi.\n" +
                "\n" +
                "\uD83D\uDD25 Mashhur taronalari:\n" +
                "• \uD83C\uDFB5 Sensiz\n" +
                "• \uD83C\uDFB5 Sagʻindim\n" +
                "• \uD83C\uDFB5 Unaidy\n" +
                "• \uD83C\uDFB5 An'lamas\n" +
                "• \uD83C\uDFB5 Laylim\n" +
                "Shuningdek, bir qancha albomlari va singllari mavjud.\n" +
                "\n" +
                "\uD83D\uDCF2 Ijtimoiy tarmoqlar:\n" +
                "Musa Marat muxlislari bilan Instagram \uD83D\uDCF8 va YouTube ▶\uFE0F kanallari orqali faol muloqot qiladi.\n" +
                "\n" +
                "\uD83C\uDFA7 Raqamli platformalar:\n" +
                "Uning musiqalarini Apple Music \uD83C\uDF4E\uD83C\uDFA7, Spotify \uD83C\uDFA7 va boshqa raqamli platformalarda topishingiz mumkin.");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }


    //   Behruz Yunusov

    public SendPhoto BehruzYunusov(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/58"));
        sendPhoto.setCaption("  \"\uD83C\uDFA4 Bexruz Yunusov — Oʻzbekistonlik yosh va istiqbolli xonanda.\\n\\n\" +\n" +
                "    \"\uD83C\uDFC6 \\\"Artist\\\" shousidagi ishtiroki:\\n\" +\n" +
                "    \"ZOʻR TV telekanalining super mavsum ishtirokchisi bo‘lib, vokal mahorati bilan koʻpchilikning olqishiga sazovor bo‘lgan.\\n\\n\" +\n" +
                "    \"\uD83C\uDFB8 Musiqiy uslubi:\\n\" +\n" +
                "    \"Zamonaviy estrada janrida ijod qiladi, qo‘shiqlari yoshlar orasida mashhur.\\n\\n\" +\n" +
                "    \"\uD83D\uDD25 Mashhur taronalari:\\n\" +\n" +
                "    \"• Xayolimda\\n\" +\n" +
                "    \"• Tun\\n\" +\n" +
                "    \"• Atirgulim\\n\" +\n" +
                "    \"• Devona\\n\\n\" +\n" +
                "    \"\uD83D\uDCF2 Media faoliyati:\\n\" +\n" +
                "    \"Instagram \uD83D\uDCF8 va YouTube ▶\uFE0F kanallarida faol. Musiqalarini Apple Music \uD83C\uDF4E va Yandex Music \uD83C\uDFA7 orqali tinglash mumkin.\\n\\n\" +\n" +
                "    \"\uD83D\uDCAA Kelajak:\\n\" +\n" +
                "    \"Faol ijod bilan o‘z o‘rnini mustahkamlashga intilmoqda.\"");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

    //  Mohichehra Salimova

    public SendPhoto MohichehraSalimova(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/59"));
        sendPhoto.setCaption("\"\uD83C\uDFA4 Mohichehra Salimova — Oʻzbekistonlik iqtidorli xonanda.\\n\\n\" +\n" +
                "    \"\uD83C\uDFC6 \\\"Artist\\\" shousi:\\n\" +\n" +
                "    \"ZOʻR TV super mavsum ishtirokchisi sifatida mashhur bo‘lgan. Turk, ozarbayjon va oʻzbek xalq taronalari hamda mashhur qo‘shiqlarni ijro etgan.\\n\\n\" +\n" +
                "    \"\uD83C\uDFB8 Musiqiy uslubi:\\n\" +\n" +
                "    \"Oʻzbek estrada va anʼanaviy maqom yo‘nalishida ijod qiladi. Chuqur his-hayajon va o‘ziga xos uslub seziladi.\\n\\n\" +\n" +
                "    \"\uD83D\uDD25 Mashhur ijrolari:\\n\" +\n" +
                "    \"• Sari Gelin\\n\" +\n" +
                "    \"• Meni Unut\\n\" +\n" +
                "    \"• Alvidolar Aytildimi\\n\" +\n" +
                "    \"• Neden (Ibrohim Tatlises)\\n\\n\" +\n" +
                "    \"\uD83D\uDCF2 Ijtimoiy tarmoqlar:\\n\" +\n" +
                "    \"Instagram \uD83D\uDCF8 va YouTube ▶\uFE0F faol. Musiqalarni Apple Music \uD83C\uDF4E orqali tinglash mumkin.\\n\\n\" +\n" +
                "    \"\uD83D\uDCAA Kelajak:\\n\" +\n" +
                "    \"Ovozini va ijodini rivojlantirib, o‘z o‘rnini mustahkamlashga intilmoqda.\"");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }


    //  Abror Dostov

    public SendPhoto AbrorDustov(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/60"));
        sendPhoto.setCaption("\uD83C\uDFA4 Abror Doʻstov — Oʻzbekistonlik yosh estrada xonandasi.\n" +
                "U ZOʻR TV telekanalining \"Artist\" shousi orqali tanilgan.\n" +
                "Uning ijodi zamonaviy oʻzbek pop musiqasi janrida rivojlanmoqda.\n" +
                "\n" +
                "✨ Uning faoliyatiga oid asosiy ma'lumotlar:\n" +
                "\n" +
                "\uD83C\uDFC6 \"Artist\" shousi:\n" +
                "Abror \"Artist\" super mavsumi ishtirokchisi bo‘lib, loyiha davomida bir qancha jonli ijrolari bilan mashhurlikka erishgan:\n" +
                "• \uD83C\uDFB5 Oq Boʻyra\n" +
                "• \uD83C\uDFB5 Oʻzbekiston Vatanim Mani\n" +
                "• \uD83C\uDFB5 Ayrildim\n" +
                "\n" +
                "\uD83C\uDFB6 Musiqiy uslubi:\n" +
                "Uning repertuarida estrada yo‘nalishidagi qo‘shiqlar mavjud bo‘lib, ular orasida quyidagi xitlar mashhur:\n" +
                "• \uD83C\uDFB5 Yigitga Yoʻqchilik Kelganda\n" +
                "• \uD83C\uDFB5 Janonlar\n" +
                "• \uD83C\uDFB5 Chekka Qishloq\n" +
                "\n" +
                "\uD83D\uDCC0 Media faoliyati:\n" +
                "U o‘z ijodiy ishlarini NevoMusic kabi musiqa leyblari orqali chiqaradi.\n" +
                "Uning musiqalarini Apple Music \uD83C\uDF4E\uD83C\uDFA7 va Shazam \uD83C\uDFB5 platformalarida tinglash mumkin.\n" +
                "\n" +
                "\uD83D\uDCF2 Ijtimoiy tarmoqlar:\n" +
                "Abror muxlislari bilan Instagram \uD83D\uDCF8 orqali faol muloqot qiladi.");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

//    AkmalXuja Xolxojayev

    public SendPhoto AkmalXujaXolxojayev(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/61"));
        sendPhoto.setCaption("\"\uD83C\uDFA4 Akmalxoʻja Xolxoʻjayev — Oʻzbekistonlik yosh xonanda.\\n\\n\" +\n" +
                "    \"\uD83C\uDFC6 \\\"Artist\\\" shousi:\\n\" +\n" +
                "    \"4-mavsum va Super mavsum ishtirokchisi. Dilshod Mammadov, Dildora Niyozova, Yulduz Usmonova qo‘shiqlarini ijro etgan.\\n\\n\" +\n" +
                "    \"\uD83C\uDFB6 Musiqiy uslubi:\\n\" +\n" +
                "    \"Estrada va turk xalq taronalarini cover qiladi. Tinglovchilar tomonidan yuqori baholanadi.\\n\\n\" +\n" +
                "    \"\uD83D\uDD25 Mashhur taronalari:\\n\" +\n" +
                "    \"• Buyurgani Bor\\n\" +\n" +
                "    \"• Otam-Onam\\n\" +\n" +
                "    \"• Ey Dil\\n\" +\n" +
                "    \"• Bas\\n\\n\" +\n" +
                "    \"\uD83D\uDCF2 Media faoliyati:\\n\" +\n" +
                "    \"Facebook \uD83D\uDCD8 va YouTube ▶\uFE0F faol. Musiqalarini Spotify \uD83C\uDFA7 orqali tinglash mumkin.\\n\\n\" +\n" +
                "    \"\uD83D\uDCF8 Instagram orqali faoliyatini kuzatish mumkin.\"");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }


    //    Navruza Mahamadjonova

    public SendPhoto NavruzaMahamadjonova(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/62"));
        sendPhoto.setCaption("\"\uD83C\uDFA4 Navroʻza Mahamadjonova — Oʻzbekistonlik iqtidorli yosh xonanda.\\n\\n\" +\n" +
                "    \"\uD83C\uDFC6 \\\"Artist\\\" shousi:\\n\" +\n" +
                "    \"4-mavsum va Super mavsum ishtirokchisi. Turli janrdagi qo‘shiqlarni ijro etgan (Yulduz Turdiyeva, A'lo Rahimova, Ulugʻbek Otajonov).\\n\\n\" +\n" +
                "    \"\uD83C\uDFB6 Musiqiy uslubi:\\n\" +\n" +
                "    \"Zamonaviy estrada va xalq taronalari coverlari.\\n\\n\" +\n" +
                "    \"\uD83D\uDD25 Mashhur taronalari:\\n\" +\n" +
                "    \"• Sensiz (cover)\\n\" +\n" +
                "    \"• Bizni Sevgimiz Boshqacha\\n\" +\n" +
                "    \"• Otash Zamon\\n\" +\n" +
                "    \"• Meniki Boʻlmading (duet)\\n\\n\" +\n" +
                "    \"\uD83D\uDCF2 Ijtimoiy tarmoqlar:\\n\" +\n" +
                "    \"Instagram \uD83D\uDCF8 va YouTube ▶\uFE0F faol.\\n\\n\" +\n" +
                "    \"\uD83D\uDCAA Kelajakdagi faoliyati:\\n\" +\n" +
                "    \"Oʻz o‘rnini topishga intilayotgan kuchli va jozibali ovozga ega san’atkor.\"");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

//    Ulug'bek Shomurodov

    public SendPhoto UlugbekShomurodov(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/63"));
        sendPhoto.setCaption("\"\uD83C\uDFA4 Ulugʻbek Shomurodov — Oʻzbekistonlik yosh va iste’dodli xonanda.\\n\\n\" +\n" +
                "    \"\uD83C\uDFC6 \\\"Artist\\\" shousi:\\n\" +\n" +
                "    \"3-mavsum va Super mavsum ishtirokchisi. Shuhrat Qayumov, Eldor Xo'jayev qo‘shiqlarini ijro etgan.\\n\\n\" +\n" +
                "    \"\uD83C\uDFB6 Musiqiy uslubi:\\n\" +\n" +
                "    \"Estrada janri va mashhur coverlar. Tinglovchilar orasida o‘ziga xos.\\n\\n\" +\n" +
                "    \"\uD83D\uDD25 Mashhur taronalari:\\n\" +\n" +
                "    \"• Sevarkansanda\\n\" +\n" +
                "    \"• Sen Oʻzga Yor\\n\" +\n" +
                "    \"• Ayriliq\\n\" +\n" +
                "    \"• Qiynading Yor\\n\" +\n" +
                "    \"• Endi\\n\\n\" +\n" +
                "    \"\uD83D\uDCF2 Media faoliyati:\\n\" +\n" +
                "    \"Apple Music \uD83C\uDF4E\uD83C\uDFA7, Yandex Music \uD83C\uDFA7, Shazam \uD83C\uDFB5 va YouTube ▶\uFE0F.\\n\\n\" +\n" +
                "    \"\uD83D\uDCF8 Ijtimoiy tarmoqlar:\\n\" +\n" +
                "    \"Instagram orqali faoliyatini kuzatish mumkin.\"");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

//    Malika Hakimova

    public SendPhoto MalikaHakimova(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/64"));
        sendPhoto.setCaption("\uD83C\uDFA4 Malika Hakimova — Oʻzbekistonlik yosh va mahoratli xonanda.\\n\\n\" +\n" +
                "    \"\uD83C\uDFC6 \\\"Artist\\\" shousi:\\n\" +\n" +
                "    \"Bir nechta mavsum va Super mavsum ishtirokchisi. Dilorom Omonullayeva, Ziyoda, Jahongir Otajonov qo‘shiqlarini ijro etgan.\\n\" +\n" +
                "    \"Shuningdek, xalqaro xitlar: Hava Nagila, I Will Survive.\\n\\n\" +\n" +
                "    \"\uD83C\uDFB6 Musiqiy uslubi:\\n\" +\n" +
                "    \"Oʻzbek estrada, xalq taronalari va jahon xitlari coverlari.\\n\\n\" +\n" +
                "    \"\uD83D\uDD25 Mashhur qo‘shiqlari:\\n\" +\n" +
                "    \"• Sen Eding\\n\" +\n" +
                "    \"• Sevishgan (duet)\\n\\n\" +\n" +
                "    \"\uD83D\uDCF2 Media faoliyati:\\n\" +\n" +
                "    \"Instagram \uD83D\uDCF8 va YouTube ▶\uFE0F orqali kuzatish mumkin.");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

//    Adolat Ismoilova

    public SendPhoto AdolatIsmoilova(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/65"));
        sendPhoto.setCaption("\uD83C\uDFA4 Adolat Ismoilova – O‘zbekistonning yorqin ovozi!  \n" +
                "✨ Katta Ashula & Maqom ijrochisi  \n" +
                "\uD83C\uDFC6 \"Ovoz\" yarim finalisti, \"Artist Super Mavsum\" ishtirokchisi  \n" +
                "\uD83C\uDFB5 Mashhur qo‘shig‘i: \"Go'zal yor\"  \n" +
                "\uD83D\uDCF1 YouTube & Instagramda faol  \n" +
                "\n" +
                "\uD83D\uDC9B \"Golden Voice of Uzbekistan\"\n");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

    //    Javohir Rahmatov

    public SendPhoto JavohirRahmatov(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/66"));
        sendPhoto.setCaption("\uD83C\uDFA4 Javohir Rahmatov – O‘zbekistonning yangi ovozi!  \n" +
                "✨ Pop qo‘shiqlar va coverlar ijrochisi  \n" +
                "\uD83C\uDFC6 \"Artist Super Mavsum\" 4-Mavsum ishtirokchisi  \n" +
                "\uD83C\uDFB5 Mashhur qo‘shiqlari: \"Onam\", \"Dadajon\", \"Jonim\"  \n" +
                "\uD83D\uDCF1 YouTube, Spotify, Apple Music & Instagramda faol  \n" +
                "\uD83D\uDC9B Yosh iste’dod, tinglang va kuzatib boring!\n");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

    //    Ruxsora Otajonova

    public SendPhoto RuxsoraOtajonova(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/67"));
        sendPhoto.setCaption("\uD83C\uDFA4 Ruxsora Otajonova (Otajonova Ruxsora Maqsudbek qizi) – O‘zbekistonning yosh va iqtidorli xonandasi!  \n" +
                "✨ Musiqiy uslubi: Zamonaviy pop qo‘shiqlar va an’anaviy Xorazmcha ijrolar.  \n" +
                "\uD83C\uDFB5 Mashhur qo‘shiqlari: \"Babnik bola\", \"Uying kuygur\", \"Lazgi\", \"San garak\"  \n" +
                "\uD83C\uDFC6 \"Artist\" loyihalari: \"Artist 4-Mavsum\" va \"Artist Super Mavsum\" ning eng ko‘zga ko‘ringan ishtirokchilaridan biri, kuchli ovozi va jozibali ijrosi bilan tomoshabinlar olqishiga sazovor bo‘lgan.  \n" +
                "\uD83C\uDFB6 Ortiq Otajonov qo‘shiqlarini ijro etgani bilan keng muhokamalarga sabab bo‘lgan.  \n" +
                "\uD83D\uDCC5 Tug‘ilgan sanasi: 23-oktyabr, 2000  \n" +
                "\uD83D\uDCF1 Onlayn mavjudligi:  \n" +
                "   • Instagram: ijodiy jarayon va shaxsiy hayoti lavhalari  \n" +
                "   • YouTube: rasmiy kliplar va \"Artist\" chiqishlari  \n" +
                "   • Musiqa platformalari: RizaNova va boshqa o‘zbek musiqiy portallari  \n" +
                "\uD83D\uDC9B Kuchli ovoz, jozibali ijro va yosh iste’dod – tinglang va kuzatib boring!\n");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

    //    SHoxruxxon Abdugofurov

    public SendPhoto SHoxruxxonAbdugofurov(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/68"));
        sendPhoto.setCaption("\uD83C\uDFA4 Shohruhxon Abdugofurov – O‘zbekistonning mashhur yosh xonandasi!  \n" +
                "✨ Musiqiy uslubi: Zamonaviy pop qo‘shiqlar, klassik va an’anaviy coverlar bilan ijod qiladi.  \n" +
                "\uD83C\uDFC6 \"Artist Super Mavsum\" loyihasi ishtirokchisi, kuchli ovozi va tomoshabinlarni jalb qiluvchi ijrosi bilan mashhur bo‘lgan.  \n" +
                "\uD83C\uDFB5 Mashhur qo‘shiqlari: \"Otam\", \"Tasalli ber\", \"Yomg'ir\", \"Alvidolar aytildimi\", shuningdek \"Yor-Yor\" kabi klassik qo‘shiqlarni cover qilgan.  \n" +
                "\uD83D\uDCF1 Onlayn mavjudligi:  \n" +
                "   • Instagram: rasmiy yangiliklar va ijodiy jarayonlar  \n" +
                "   • YouTube: rasmiy kliplar va jonli chiqishlar  \n" +
                "   • Streaming platformalar: Apple Music, Spotify va boshqa musiqiy saytlarda tinglash mumkin  \n" +
                "\uD83D\uDC9B Yosh iste’dod, kuchli ovoz va jozibali ijro – tinglang va kuzatib boring!\n");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

    //    Boriy Yunusov

    public SendPhoto BoriyYunusov(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/uzbek_frontend7/69"));
        sendPhoto.setCaption("\uD83C\uDFA4 Boriy Yunusov – O‘zbekistonning yosh va iqtidorli xonandasi!  \n" +
                "✨ Musiqiy uslubi: Zamonaviy pop va mashhur qo‘shiqlarning cover versiyalari.  \n" +
                "\uD83C\uDFC6 \"Artist Super Mavsum\" loyihasi ishtirokchisi, sahnadagi energiyasi va o‘ziga xos ijrosi bilan mashhur bo‘lgan.  \n" +
                "\uD83C\uDFB5 Mashhur ijrolari: \"18 лет\", Tohir Sodiqovning \"Kel yashaylik biz birga\" va boshqa coverlar.  \n" +
                "\uD83D\uDCF1 Onlayn mavjudligi:  \n" +
                "   • Instagram: yangiliklar va ijodiy jarayonlar (50 mingdan ortiq kuzatuvchilar)  \n" +
                "   • YouTube: \"Artist\" chiqishlari va boshqa videolar  \n" +
                "   • Musiqa platformalari: \"18 лет\" va boshqa qo‘shiqlarni tinglash mumkin  \n" +
                "\uD83D\uDC9B Yosh iste’dod, sahnadagi energiya va kuchli ovoz – tinglang va kuzatib boring!\n");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("↩️ Ortga");
        button.setCallbackData("superMavsumIshtirokchilargaQaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }


//    📝 Ishtirokchilar haqida

    public SendMessage ishtirokchilarHaqida(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83D\uDC9B Har bir ishtirokchining YouTube yoki Telegram kanaliga o'tish uchun tugmani bosing!");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();


        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB8 Elyor Meliboyev");
        button.setUrl("https://www.youtube.com/@elyormeliboyev");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Yahyobek G'aniyev");
        button.setUrl("https://www.youtube.com/@yahyobekganiyevartist");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB8 Shoxruxbek Ergashev");
        button.setUrl("https://www.youtube.com/@shoxruxbekergashevmusic");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Musa Marat");
        button.setUrl("https://www.youtube.com/@MusaMarat");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Bexruz Yunusov");
        button.setUrl("https://www.youtube.com/@bexruz1yunusov");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Mohichehra Salimova");
        button.setUrl("https://www.youtube.com/@Mohichehra_Salimova");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB7 Abror Do'stov");
        button.setUrl("youtube.com/@abror_dostov_offical?si=t6st--dyykBBfPWN");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Akmalxoja Xolxodjayev");
        button.setUrl("https://m.youtube.com/@Akmalxoja77");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB5 Navruza Mahamadjonova");
        button.setUrl("instagram.com/navruza_singer");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Ulug'bek Shomurodov");
        button.setUrl("https://www.youtube.com/@ulugbekshomurodovofficial");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Malika Hakimova");
        button.setUrl("https://www.youtube.com/@xakimovamalikaaa");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Adolat Ismoilova");
        button.setUrl("https://www.youtube.com/@adolatismoilova8481");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB8 Javohir Rahmatov");
        button.setUrl("https://www.youtube.com/@JavohirRahmatov-ns7ro");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA4 Ruxsora Otajonova");
        button.setUrl("https://t.me/ruxsoraotajonova");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB8 Shohruxxon Abdug'ofurov");
        button.setUrl("https://www.youtube.com/@ShohruxxonOfficial");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFB9 Boriy Yunusov");
        button.setUrl("https://t.me/BoryaYunusovOfficial");
        row.add(button);
        rowList.add(row);


        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;

    }

//    🎵 Ishtirokchilarning mualliflik qo'shiqlari

    public SendMessage mualliflikQoshiq(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(
                "🎵 *Mualliflik qo‘shiqlar bo‘limi*\n\n" +
                        "Ishtirokchini tanlang:\n" +
                        "🎬 Klipi bilan tomosha qilish\n" +
                        "🎧 Faqat audio tarzda eshitish\n"
        );

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setResizeKeyboard(true);

        List<KeyboardRow> rows = new ArrayList<>();
        KeyboardRow row;

        row = new KeyboardRow();
        row.add("🎸 Elyor Meliboyev");
        row.add("🎻 Yahyobek G'aniyev");
        rows.add(row);

        row = new KeyboardRow();
        row.add("🎸 Shoxruxbek Ergashev");
        row.add("🎤 Musa Marat");
        rows.add(row);

        row = new KeyboardRow();
        row.add("🎻 Bexruz Yunusov");
        row.add("🎤 Mohichehra Salimova");
        rows.add(row);

        row = new KeyboardRow();
        row.add("🎷 Abror Do'stov");
        row.add("🎻 Akmalxoja Xolxodjayev");
        rows.add(row);

        row = new KeyboardRow();
        row.add("🎵 Navruza Mahamadjonova");
        row.add("🎤 Ulug'bek Shomurodov");
        rows.add(row);

        row = new KeyboardRow();
        row.add("🎻 Malika Hakimova");
        row.add("🎤 Adolat Ismoilova");
        rows.add(row);

        row = new KeyboardRow();
        row.add("🎸 Javohir Rahmatov");
        row.add("🎤 Ruxsora Otajonova");
        rows.add(row);

        row = new KeyboardRow();
        row.add("🎸 Shohruxxon Abdug'ofurov");
        row.add("🎻 Boriy Yunusov");
        rows.add(row);

        row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("↩️ Ortga");
        row.add(button);
        rows.add(row);

        replyKeyboardMarkup.setKeyboard(rows);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

//    🎬 Klipi bilan tomosha qilish

    public SendMessage klipiVsAudio(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomoshoId");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audioId");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio1(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho1Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio1Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio2(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho2Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio2Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio3(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho3Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio3Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio4(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho4Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio4Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio5(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho5Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio5Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio6(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho6Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio6Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio7(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho7Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio7Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio8(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho8Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio8Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio9(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho9Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio9Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio10(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho10Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio10Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio11(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho11Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio11Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio12(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho12Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio12Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio13(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho13Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio13Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio14(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho14Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio14Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage klipiVsAudio15(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC Klipi bilan tomosha qilish\n" +
                "\uD83C\uDFA7 Faqat audio tarzda eshitish");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFAC Klipi bilan tomosha qilish");
        button.setCallbackData("klipiBntomosho15Id");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDFA7 Faqat audio tarzda eshitish");
        button.setCallbackData("audio15Id");
        row.add(button);

//        row = new ArrayList<>();
//        button = new InlineKeyboardButton();
//        button.setText("↩\uFE0F Ortga");
//        button.setCallbackData("ortga1Id");
//        row.add(button);
//        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }


//    🎬 Klipi bilan tomosha qilish --> bosilganda

//    Elyor
    public SendMessage KlipiBosilgandaElyor(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC O'zingizga yoqqan qo'shiq klipini tomosha qilish uchun bosing:");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("Davosan");
        button.setUrl("https://www.youtube.com/watch?v=QIJV45QTIDg&list=RDEM4TG8ARmae0FoKBFwdn9K9g&start_radio=1");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Yalala bobo");
        button.setUrl("https://www.youtube.com/watch?v=hLl0dVj5iMg");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("D'stimni to'yi bugun");
        button.setUrl("https://www.youtube.com/watch?v=KILs5fX5gqk");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Onajonim");
        button.setUrl("https://www.youtube.com/watch?v=mQA0mPTgMVU");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Xabaring bormi");
        button.setUrl("https://www.youtube.com/watch?v=F4TAlX_c1zU");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Yomg'ir");
        button.setUrl("https://www.youtube.com/watch?v=eY3F0jzHwJQ");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Sevaman");
        button.setUrl("https://www.youtube.com/watch?v=CYNkw4xhMeA");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Hayron");
        button.setUrl("https://www.youtube.com/watch?v=Rc1_wOUrmLg");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Bilmaydi");
        button.setUrl("https://www.youtube.com/watch?v=nP9BWjwB_6U");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Tush");
        button.setUrl("https://www.youtube.com/watch?v=josRwcUexkM");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Saralab oldik");
        button.setUrl("https://www.youtube.com/watch?v=SfI19tETAt4");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Popuri");
        button.setUrl("https://www.youtube.com/watch?v=yAipngmd6NI");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("↩\uFE0F Ortga");
        button.setCallbackData("ortgaQaytshId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

//    Yahyo
    public SendMessage KlipiBosilgandaYahyo(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83C\uDFAC O'zingizga yoqqan qo'shiq klipini tomosha qilish uchun bosing:");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("Armonim");
        button.setUrl("https://www.youtube.com/watch?v=RiVBrYuI5tE");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Ehtiyojim bor");
        button.setUrl("https://www.youtube.com/watch?v=krhcecKvI2w");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Salincak");
        button.setUrl("https://www.youtube.com/watch?v=mTYYg9-MfXY");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Shohimardon soylari");
        button.setUrl("https://www.youtube.com/watch?v=jJYECoBMtHc");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Ko'rmasam bo'lmas");
        button.setUrl("https://www.youtube.com/watch?v=KffuB_u9ZbQ");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Singlim");
        button.setUrl("https://www.youtube.com/watch?v=AjSr8e4JIpo");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Vay aman");
        button.setUrl("https://www.youtube.com/watch?v=pECqPUMVtwk");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Yoshligimga qaytgim keladi");
        button.setUrl("https://www.youtube.com/watch?v=SvSq8_OIjJg");
        row.add(button);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("↩\uFE0F Ortga");
        button.setCallbackData("ortgaQaytsh1Id");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }   

}

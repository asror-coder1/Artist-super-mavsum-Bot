package artist;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.ArrayList;
import java.util.List;

public class MyBot extends TelegramLongPollingBot {

    MyBotService myBotService = new MyBotService();

    @Override
    public void onUpdateReceived(Update update) {

        // ========== Message bilan ishlash ==========
        if (update.hasMessage() && update.getMessage().hasText()) {
            Long chatId = update.getMessage().getChatId();
            String text = update.getMessage().getText();

            if (text.equals("/start")) {
                try {
                    execute(myBotService.startBosilsa(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("🎯 Artistning maqsadi")) {
                try {
                    execute(myBotService.artistNIngMaqsadi(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("↩️ Ortga")) {
                try {
                    execute(myBotService.startBosilsa(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDF1F Super mavsum ishtirokchilari")) {
                try {
                    execute(myBotService.superMavsumIshtirokchilari(chatId));
                    execute(myBotService.superMavsumIshtirokchilariORtga(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

//            📝 Ishtirokchilar haqida

            if (text.equals("\uD83D\uDCDD Ishtirokchilar haqida")) {
                try {
                    execute(myBotService.ishtirokchilarHaqida(chatId));
                    execute(myBotService.superMavsumIshtirokchilariORtga(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }


//            🎵 Ishtirokchilarning mualliflik qo'shiqlari

            if (text.equals("\uD83C\uDFB5 Ishtirokchilarning mualliflik qo'shiqlari")) {
                try {
                    execute(myBotService.mualliflikQoshiq(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

//            🎬 Klipi bilan tomosha qilish
//🎧 Faqat audio tarzda eshitish

            if (text.equals("🎸 Elyor Meliboyev")) {
                try {
                    execute(myBotService.klipiVsAudio(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFBB Yahyobek G'aniyev")) {
                try {
                    execute(myBotService.klipiVsAudio1(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFB8 Shoxruxbek Ergashev")) {
                try {
                    execute(myBotService.klipiVsAudio2(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFA4 Musa Marat")) {
                try {
                    execute(myBotService.klipiVsAudio3(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFBB Bexruz Yunusov")) {
                try {
                    execute(myBotService.klipiVsAudio4(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFA4 Mohichehra Salimova")) {
                try {
                    execute(myBotService.klipiVsAudio5(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFB7 Abror Do'stov")) {
                try {
                    execute(myBotService.klipiVsAudio6(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFBB Akmalxoja Xolxodjayev")) {
                try {
                    execute(myBotService.klipiVsAudio7(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFB5 Navruza Mahamadjonova")) {
                try {
                    execute(myBotService.klipiVsAudio8(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFA4 Ulug'bek Shomurodov")) {
                try {
                    execute(myBotService.klipiVsAudio9(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFBB Malika Hakimova")) {
                try {
                    execute(myBotService.klipiVsAudio10(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFA4 Adolat Ismoilova")) {
                try {
                    execute(myBotService.klipiVsAudio11(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFB8 Javohir Rahmatov")) {
                try {
                    execute(myBotService.klipiVsAudio12(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFA4 Ruxsora Otajonova")) {
                try {
                    execute(myBotService.klipiVsAudio13(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFB8 Shohruxxon Abdug'ofurov")) {
                try {
                    execute(myBotService.klipiVsAudio14(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83C\uDFBB Boriy Yunusov")) {
                try {
                    execute(myBotService.klipiVsAudio15(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            // ========== CallbackQuery bilan ishlash (inline tugma) ==========

        }
        if (update.hasCallbackQuery()) {
            String callbackData = update.getCallbackQuery().getData();
            Long chatId = update.getCallbackQuery().getMessage().getChatId();

            if (callbackData.equals("ortgaId")) {
                try {
                    execute(myBotService.startBosilsa(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }

//              =================  Inline =====================

            } else if (update.hasCallbackQuery()) {
                CallbackQuery callbackQuery = update.getCallbackQuery();
                String data = callbackQuery.getData();
                Long chatId1 = callbackQuery.getMessage().getChatId();
                Integer messageId = callbackQuery.getMessage().getMessageId();

//                Ishtirokchilar orqaga qaytishida delete bolib ketish

                if (data.equals("superMavsumIshtirokchilargaQaytishId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.superMavsumIshtirokchilari(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

//                Elyor meliboyev rasmi va Haqida :

                if (data.equals("MeliboyevId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.ElyorMeliboyev(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }


//                Yahyobek G'aniyev rasmi va Haqida :

                if (data.equals("YahyobekId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.YahyobekGaniyev(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }


                // ShohruxBek Ergashev rasmi va Haqida :

                if (data.equals("ErgashevId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.ShohruxErgashev(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                // Musa Marat rasmi va Haqida :

                if (data.equals("MusaId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.MusaMarat(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }


                // Behruz Yunusov rasmi va Haqida :

                if (data.equals("BexruzId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.BehruzYunusov(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                // Mohichehra Salimova rasmi va Haqida :

                if (data.equals("mohichehraId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.MohichehraSalimova(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                // Abror Do'stov rasmi va Haqida :

                if (data.equals("abrorId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.AbrorDustov(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                // AkmalXuja Xolxojayev rasmi va Haqida :

                if (data.equals("akmalId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.AkmalXujaXolxojayev(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                //    Navruza Mahamadjonova

                if (data.equals("navruzaId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.NavruzaMahamadjonova(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                //    Navruza Mahamadjonova

                if (data.equals("ulugbekId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.UlugbekShomurodov(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

//                Malika Hakimova

                if (data.equals("malikaId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.MalikaHakimova(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                //                Malika Hakimova

                if (data.equals("adolatId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.AdolatIsmoilova(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                //                Javohir Rahmatov

                if (data.equals("javohirId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.JavohirRahmatov(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                //                Ruxsora Otajonova

                if (data.equals("ruxsoraId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.RuxsoraOtajonova(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                //                SHoxruxxon Abdugofurov

                if (data.equals("shohruhhonId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.SHoxruxxonAbdugofurov(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }


                //                 Boriy Yunusov

                if (data.equals("BoriyId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.BoriyYunusov(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }



//                Klip vs audioga qaytish


                //                Elyor
                if (data.equals("ortgaQaytshId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.klipiVsAudio(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                if (data.equals("klipiBntomoshoId")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.KlipiBosilgandaElyor(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

//                Yahyo
                if (data.equals("ortgaQaytsh1Id")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.klipiVsAudio1(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }

                if (data.equals("klipiBntomosho1Id")) {

                    // 1) Avvalgi inline tugmalarni o'chirish
                    EditMessageReplyMarkup edit = new EditMessageReplyMarkup();
                    edit.setChatId(chatId1);
                    edit.setMessageId(messageId);

                    DeleteMessage deleteMessage = new DeleteMessage();
                    deleteMessage.setChatId(chatId1);
                    deleteMessage.setMessageId(messageId);
                    try {
                        execute(edit);
                        execute(deleteMessage);
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }

                    try {
                        execute(myBotService.KlipiBosilgandaYahyo(chatId1));
                    } catch (TelegramApiException e) {
                        e.printStackTrace();
                    }
                }



            }
        }

    }

    @Override
    public String getBotUsername() {
        return "artistSuperMavsumBot";
    }

    @Override
    public String getBotToken() {
        return "8478367445:AAGGLo97HykZAn0H7IcoT0BJPj5QWaYilvg";
    }
}
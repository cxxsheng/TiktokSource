package com.ss.android.ugc.aweme.im.business.chat.feature.petai;

import X.C01N7;
import X.C1717130ug0;
import X.C1719990ukc;
import X.C1723450uqC;
import X.C1724620us5;
import X.C1848800y6N;
import X.C20553215Nv;
import X.InterfaceC1703370uJo;
import X.InterfaceC1726040uuN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PetAIMsgAtUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Map msgExt) {
        Intrinsics.checkNotNullParameter(msgExt, "msgExt");
        msgExt.put("a:robot_query_scene", ProfileManager.VERSION);
    }

    public static String LIZ(Message message, String str) {
        if (str != null && str.length() != 0) {
            return str;
        }
        if (message != null && message.getMsgType() == 8) {
            return "feed_card_msg";
        }
        return "im_notice";
    }

    public static boolean LJI(Message message, boolean z) {
        if (z || message == null || !C1719990ukc.LIZIZ.LIZIZ().LIZ(message) || !ConversationExtKt.LJLJLJ(C1723450uqC.LIZ().LJII(message.getConversationId()))) {
            return false;
        }
        InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI = C20553215Nv.LIZIZ.LJIJJLI();
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (!interfaceC1726040uuNLJIJJLI.LIZJ(conversationId, true)) {
            return false;
        }
        return true;
    }

    public static void LJ(String str, String str2, String str3) {
        try {
            C20553215Nv.LIZIZ.LJIJJLI().LJIIL(str, new ALambdaS22S2000000_12(str2, str3, 13));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.PetAIMsgAtUtil", "mobAtPetAI", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobAtPetAI fail, e is ");
            sb.append(e);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
    }

    public static void LJFF(Conversation conversation, Message msg, SessionInfo sessionInfo) {
        TextContent textContent;
        ArrayList arrayList;
        String str;
        List<ChatBot> chatBots;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C1719990ukc.LIZIZ.LIZIZ().LJI(msg)) {
            Object contentObj = msg.getContentObj();
            if ((contentObj instanceof TextContent) && (textContent = (TextContent) contentObj) != null) {
                if (conversation != null && (chatBots = conversation.getChatBots()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : chatBots) {
                        ChatBot chatBot = (ChatBot) obj;
                        if (chatBot.isPetAIBot() && chatBot.isEnable()) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((ChatBot) it.next()).getUid()));
                    }
                } else {
                    arrayList = null;
                }
                ArrayList<RichTextInfo> richTextInfos = textContent.getRichTextInfos();
                if (richTextInfos != null) {
                    Iterator<RichTextInfo> it2 = richTextInfos.iterator();
                    while (it2.hasNext()) {
                        RichTextInfo next = it2.next();
                        if (next.getInfoType() == 1 && arrayList != null) {
                            HashMap<String, String> info = next.getInfo();
                            if (info != null) {
                                str = info.get("uid");
                            } else {
                                str = null;
                            }
                            if (CollectionsKt___CollectionsKt.contains(arrayList, str)) {
                                String str2 = C1848800y6N.LIZ;
                                C1848800y6N.LJLJI(conversation, sessionInfo, "send_at_message_response");
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LIZJ(final Conversation conversation, C1724620us5 mobParam, Map msgExt, final SessionInfo sessionInfo, final boolean z) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(msgExt, "msgExt");
        LIZIZ(msgExt);
        InterfaceC1703370uJo interfaceC1703370uJoLIZIZ = C1719990ukc.LIZIZ.LIZIZ();
        if (conversation != null) {
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        } else {
            lValueOf = null;
        }
        interfaceC1703370uJoLIZIZ.LJ(lValueOf, msgExt);
        mobParam.LJIIJJI.put("if_at_ai_pet", ProfileManager.VERSION);
        if (conversation == null) {
            return;
        }
        ImTask.callInBackground("mob_send_at_petai", new Callable() { // from class: X.0uVM
            public final /* synthetic */ String c = "feed_card_msg";
            public final /* synthetic */ boolean d = true;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (z) {
                    PetAIMsgAtUtil.LJ(conversation.getConversationId(), this.c, null);
                }
                if (this.d) {
                    String str = C1848800y6N.LIZ;
                    C1848800y6N.LJLJI(conversation, sessionInfo, "send_at_message");
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(Conversation conversation, List list, Map msgExt, C1724620us5 mobParam, SessionInfo sessionInfo) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(msgExt, "msgExt");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!C01N7.LIZ || list == null || conversation == null || !conversation.isSingleChat()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map<String, String> mapLIZ = ((C1717130ug0) it.next()).LIZ();
            if (mapLIZ != null && (str2 = mapLIZ.get("a:robot_query_scene")) != null) {
                arrayList.add(str2);
            }
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
        if (objFirstOrNull != null) {
            ((HashMap) msgExt).put("a:robot_query_scene", objFirstOrNull);
            if (Intrinsics.areEqual(objFirstOrNull, ProfileManager.VERSION)) {
                C1719990ukc.LIZIZ.LIZIZ().LJ(Long.valueOf(conversation.getConversationShortId()), msgExt);
                mobParam.LJIIJJI.put("if_at_ai_pet", ProfileManager.VERSION);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            Map<String, String> mapLIZ2 = ((C1717130ug0) obj).LIZ();
            if (mapLIZ2 != null) {
                str = mapLIZ2.get("a:robot_query_scene");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            it2.next();
            String str3 = C1848800y6N.LIZ;
            C1848800y6N.LJLJI(conversation, sessionInfo, "send_at_message");
        }
    }
}

package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C014R;
import X.C014S;
import X.C0FXM;
import X.C0FXT;
import X.C16ET;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1744320vNr;
import X.C1836790xn0;
import X.C2247661CrR;
import X.C2247691CrU;
import X.C559630LqQ;
import X.C568800MCl;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S3300000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AIDoubleManageUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(Conversation conversation) {
        if (conversation != null && ConversationExtKt.LLJILLL(conversation)) {
            return true;
        }
        String strValueOf = String.valueOf(C568800MCl.LIZLLL());
        if (conversation == null || !ConversationExtKt.LLILZ(conversation) || !Intrinsics.areEqual(strValueOf, ConversationExtKt.LJJJJZ(conversation))) {
            return false;
        }
        return true;
    }

    public static boolean LJ(String botId, String conversationId) {
        Intrinsics.checkNotNullParameter(botId, "botId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (ConversationExtKt.LJIIJ(C1723450uqC.LIZ().LJII(conversationId), botId)) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recommendList can't show! conversationid = ");
            sb.append(conversationId);
            sb.append(" already have bot:");
            sb.append(botId);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (C014S.LIZ(botId)) {
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_AI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("recommendList can't show!  bot:");
            sb2.append(botId);
            sb2.append(" is in normal blacklist");
            IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return false;
        }
        if (C014R.LIZ(botId)) {
            IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_AI;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("recommendList can't show!  bot:");
            sb3.append(botId);
            sb3.append(" is isInSpring25BlackList");
            IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            return false;
        }
        return true;
    }

    public static void LJI(Context context, C0FXT params) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(params, "params");
        AIDoubleHalfDialog.Companion.getClass();
        AIDoubleHalfDialog aIDoubleHalfDialogLIZ = C2247661CrR.LIZ(params);
        if (AIDoubleHalfDialog.validActionTypeList.contains(params.LIZJ)) {
            try {
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    aIDoubleHalfDialogLIZ.show(supportFragmentManager, "AIRecommendDialog");
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.aid1", "opaidou1detdi", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return;
            }
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "params is error", null);
    }

    public static void LJFF(String source, String conversationId, HashMap ext) {
        List<ChatBot> chatBots;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(ext, "ext");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null && (chatBots = conversationLJII.getChatBots()) != null) {
            chatBots.size();
        }
        C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im_mention_group_bots", "ai_double_task_input");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZJ.putExtra("need_add_invite", ProfileManager.VERSION);
        c16etLIZ.LIZJ.putExtra("conversation_id", conversationId);
        c16etLIZ.LIZJ.putExtra("source", source);
        if (ext.get(MiPushMessage.KEY_CONTENT) != null) {
            c16etLIZ.LJ("solid_ai_tip", (String) ext.get(MiPushMessage.KEY_CONTENT));
        }
        c16etLIZ.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0FXM LIZ(java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            X.0Dbj r5 = X.C346680Dbj.LIZIZ
            r5.getClass()
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r0 = X.C346670Dbi.LIZ(r11, r12)
            r4 = 0
            if (r0 != 0) goto L30
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.MANGO_AI
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "can't, cacheFileName="
            r1.append(r0)
            java.lang.String r0 = X.C346680Dbj.LIZ(r11, r12)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r2, r0, r4)
        L2f:
            return r4
        L30:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleBotInfo> r0 = r5.LIZ
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 == 0) goto L5e
            java.lang.String r3 = X.C346680Dbj.LIZ(r11, r12)
            if (r3 == 0) goto L2f
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleBotInfo> r1 = r5.LIZ
            java.lang.Class<com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleBotInfo> r0 = com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleBotInfo.class
            java.util.List r0 = X.C2177331A3c.LIZJ(r0, r3)
            r1.addAll(r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.MANGO_AI
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "use cache data, cacheFileName="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r2, r0, r4)
        L5e:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleBotInfo> r0 = r5.LIZ
            if (r0 == 0) goto L2f
            X.0FXM r2 = new X.0FXM
            r2.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r0.iterator()
        L70:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lbd
            java.lang.Object r3 = r4.next()
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleBotInfo r3 = (com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleBotInfo) r3
            java.lang.Long r0 = r3.getBotId()
            if (r0 == 0) goto Lba
            long r6 = r0.longValue()
        L86:
            java.lang.String r0 = r3.getDisplayName()
            java.lang.String r9 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r3.getCreatorSecUid()
            java.lang.String r8 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r3.getBotSignature()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r12 = r3.getAvatarSmall()
            com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel r5 = new com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel
            r11 = 1
            r5.<init>(r6, r8, r9, r10, r11, r12)
            java.lang.Long r0 = r3.getBotId()
            java.lang.String r0 = X.C1749990vX0.LJ(r0)
            boolean r0 = LJ(r0, r13)
            if (r0 == 0) goto L70
            r1.add(r5)
            goto L70
        Lba:
            r6 = 0
            goto L86
        Lbd:
            r2.LIZLLL = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageUtils.LIZ(java.lang.String, java.lang.String, java.lang.String):X.0FXM");
    }

    public static HashMap LIZIZ(Long l, String conversationId, String scene, Boolean bool) {
        String str;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap map = new HashMap();
        if (bool != null) {
            if (bool.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("perm", str);
        }
        if (l == null || l.longValue() != 0) {
            map.put("bot_id", String.valueOf(l));
        }
        map.put("conversation_id", conversationId);
        map.put(Scene.SCENE_SERVICE, scene);
        return map;
    }

    public static void LJII(Context context, String source, String conversationId, HashMap ext) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(ext, "ext");
        IMRecommendAiDoubleListDialog.Companion.getClass();
        IMRecommendAiDoubleListDialog iMRecommendAiDoubleListDialogLIZ = C2247691CrU.LIZ(conversationId, source, ext);
        try {
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                iMRecommendAiDoubleListDialogLIZ.show(supportFragmentManager, "AIRecommendDialog");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.aid1", "oprec2aid2lidi", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    public static void LJIIIIZZ(String mentionId, String content, String conversationId, String source) {
        Intrinsics.checkNotNullParameter(mentionId, "mentionId");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(source, "source");
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(mentionId);
        C16ET c16etLIZ = C1726060uuP.LIZ("//im/chat_jump_input", "ai_double_task_input");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZJ.putExtra("uids", listListOf.toString());
        c16etLIZ.LIZJ.putExtra(MiPushMessage.KEY_CONTENT, content);
        c16etLIZ.LIZJ.putExtra("conversation_id", conversationId);
        c16etLIZ.LIZJ.putExtra("source", source);
        c16etLIZ.LIZIZ();
    }

    public static void LIZJ(long j, String conversationId, String enterFrom, String enterMethod, String str, Function1 callback) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1744320vNr c1744320vNr = new C1744320vNr();
        if (str2 == null) {
            str2 = "";
        }
        HashMap mapLIZIZ = LIZIZ(null, String.valueOf(j), "recommend_bots", null);
        try {
            c1744320vNr.LIZIZ = System.currentTimeMillis();
            C1836790xn0.LIZ.getRecommendAIDoubleBots(j, enterFrom, enterMethod, str2, 20).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS3S3300000_48(c1744320vNr, (C1744320vNr) mapLIZIZ, (HashMap<String, String>) callback, (Function1<? super C0FXM, Unit>) enterFrom, enterMethod, conversationId, (String) 0), 28), new AConsumerS135S0100000_48((Function1) new ALambdaS3S3300000_48(enterFrom, enterMethod, conversationId, (String) callback, (Function1<? super C0FXM, Unit>) c1744320vNr, (C1744320vNr) mapLIZIZ, (HashMap<String, String>) 1), 28));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.aid1", "grec2aidou1li", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}

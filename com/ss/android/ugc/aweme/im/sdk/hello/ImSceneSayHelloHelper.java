package com.ss.android.ugc.aweme.im.sdk.hello;

import X.C1723450uqC;
import X.C1730050v0q;
import X.C1737680vD9;
import X.C1754050vdY;
import X.C1754140vdh;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C20433714qi;
import X.C226700nO;
import X.C331301Ae;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.abtest.ABIMBizAccountOtherFilterLight;
import com.ss.android.ugc.aweme.im.abtest.ImChatTabGreetPriorityExp;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMGroupMemberCountLimitSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMLightOptSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSceneSayHelloExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class ImSceneSayHelloHelper {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ;
    public static final Map<String, Boolean> LIZJ;

    public static Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_cell_say_hello_key_repo_name");
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    static {
        new LinkedHashSet();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(649));
        LIZJ = new ConcurrentHashMap();
    }

    @JvmStatic
    public static final String LIZIZ(String str) {
        return LIZ(C1723450uqC.LIZ().LJII(str)).getName();
    }

    public static boolean LJIIIIZZ(Conversation conversation) {
        SceneSayHelloInfo.LIZLLL.getClass();
        SceneSayHelloInfo sceneSayHelloInfoLIZ = C1737680vD9.LIZ(conversation);
        boolean z = false;
        if (sceneSayHelloInfoLIZ == null || sceneSayHelloInfoLIZ.LIZ()) {
            return false;
        }
        Map<String, String> localExt = conversation.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        String str = localExt.get("insert_notice_key");
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) String.valueOf(sceneSayHelloInfoLIZ.LIZJ), false, 2, (Object) null)) {
            z = true;
        }
        return !z;
    }

    @JvmStatic
    public static final void LJIIJJI(List<Message> list) {
        Message message;
        if (ImSceneSayHelloExperiment.LIZ() && list != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            Conversation conversationLIZIZ = C1754620veT.LIZ(conversationId).LIZIZ();
            if (conversationLIZIZ != null && conversationLIZIZ.getUnreadCount() > 0 && conversationLIZIZ.getReadIndex() <= message.getIndex()) {
                LJIILJJIL(conversationLIZIZ, 3);
            }
        }
    }

    public static void LJIIL(Conversation conversation) {
        LJIILJJIL(conversation, 1);
        String strLJI = LIZ(conversation).LJI();
        if (StringExtKt.isNotNullOrEmpty(strLJI)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentBtnType=");
            sb.append(strLJI);
            sb.append(", need exist hello acb");
            IMLog.i("Cell_Hello_Helper", StringBuilderCache.release(sb));
            LJIILJJIL(conversation, 3);
        }
    }

    public static void LJIILIIL(Conversation conversation) {
        Map<String, String> localExt = conversation.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        SceneSayHelloInfo.LIZLLL.getClass();
        SceneSayHelloInfo sceneSayHelloInfoLIZ = C1737680vD9.LIZ(conversation);
        if (sceneSayHelloInfoLIZ != null) {
            localExt.put("insert_notice_key", String.valueOf(sceneSayHelloInfoLIZ.LIZJ));
            ConversationExtKt.LLLI(conversation, localExt);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf LIZ(com.bytedance.im.core.model.Conversation r5) {
        /*
            if (r5 == 0) goto L48
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImSceneSayHelloExperiment.LIZ()
            if (r0 == 0) goto L48
            X.0vD9 r0 = com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo.LIZLLL
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo r2 = X.C1737680vD9.LIZ(r5)
            if (r2 == 0) goto L48
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "rec_hello_conv_"
            r1.append(r0)
            int r0 = r2.LIZIZ
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L25:
            com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService r3 = com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LIZIZ
            java.lang.String r2 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIJ(r5)
            if (r5 == 0) goto L46
            java.lang.String r1 = r5.getConversationId()
        L31:
            r3.getClass()
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 1
            com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf r0 = r3.LIZ(r4, r2, r1, r0)
            if (r0 != 0) goto L45
            com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf r0 = new com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf
            r0.<init>()
        L45:
            return r0
        L46:
            r1 = 0
            goto L31
        L48:
            java.lang.String r4 = ""
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper.LIZ(com.bytedance.im.core.model.Conversation):com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf");
    }

    public static void LJ(String str) {
        if (!ImChatTabGreetPriorityExp.LIZJ() || str == null || str.length() == 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        if (Intrinsics.areEqual(concurrentHashMap.get(str), Boolean.TRUE)) {
            concurrentHashMap.put(str, Boolean.FALSE);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1754050vdYLJ.getClass();
            if (!TextUtils.isEmpty(str)) {
                Keva keva = c1754050vdYLJ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_scene_say_hello_light_exit_time");
                sb.append(str);
                keva.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleExit: ");
            sb2.append(str);
            IMLog.i(StringBuilderCache.release(sb2));
            return;
        }
        IMLog iMLog = IMLog.LIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if (LJIIIIZZ(r5) != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(com.bytedance.im.core.model.Conversation r5) {
        /*
            boolean r0 = LJFF(r5)
            r1 = 0
            r3 = 1
            if (r0 != 0) goto Lc
            LJIIJ(r5, r3)
            return r1
        Lc:
            boolean r0 = LJII(r5, r3)
            if (r0 == 0) goto L16
            LJIIJ(r5, r1)
            return r1
        L16:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L61
            if (r5 == 0) goto L61
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImSceneSayHelloExperiment.LIZ()
            if (r0 == 0) goto L61
            java.util.Map<java.lang.String, java.lang.Boolean> r4 = com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper.LIZ
            java.lang.String r1 = r5.getConversationId()
            r0 = r4
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L61
            boolean r0 = r5.isGroupChat()
            if (r0 == 0) goto L64
            java.util.Map r1 = r5.getLocalKV()
            if (r1 == 0) goto L62
            java.lang.String r0 = "a:s_new_create_group_say_hello_scene"
            java.lang.Object r1 = r1.get(r0)
        L53:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L61
            boolean r0 = LJIIIIZZ(r5)
            if (r0 != 0) goto L64
        L61:
            return r3
        L62:
            r1 = 0
            goto L53
        L64:
            java.lang.String r0 = r5.getConversationId()
            r4.put(r0, r2)
            Y.ACallableS421S0100000_34 r1 = new Y.ACallableS421S0100000_34
            r0 = 56
            r1.<init>(r5, r0)
            java.lang.String r0 = "ImSceneSayHelloHelper_noticeShowHintBtn"
            com.ss.android.ugc.aweme.im.thread.ImTask.callInBackground(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper.LJI(com.bytedance.im.core.model.Conversation):boolean");
    }

    public static boolean LJIIIZ(Message message) {
        BaseContent baseContent;
        if (!ImSceneSayHelloExperiment.LIZ() || message == null || message.getMsgType() != 1) {
            return false;
        }
        if (message.getContentObj() != null) {
            Object contentObj = message.getContentObj();
            if (!(contentObj instanceof SystemContent) || (baseContent = (BaseContent) contentObj) == null || baseContent.getType() != 127) {
                return false;
            }
        }
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        if (!(baseContentLJLIL instanceof SystemContent) || baseContentLJLIL == null || baseContentLJLIL.getType() != 127) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(Conversation conversation) {
        boolean z;
        IMUser iMUserLJIJJLI;
        boolean z2;
        String str;
        if (conversation == null) {
            return false;
        }
        if (conversation.isGroupChat() && (C226700nO.LIZ & 1) != 0) {
            return false;
        }
        if ((conversation.isSingleChat() && (C331301Ae.LIZ & 2) != 0) || !ImSceneSayHelloExperiment.LIZ() || conversation.getUnreadCount() > 0 || C1754140vdh.LIZJ(null)) {
            return false;
        }
        if (SettingsManager.getInstance().getBooleanValue("im_scenario_conv_filter", true) && (!conversation.isDisplayed() || conversation.isDeleted() || conversation.isMute())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Conversation is ");
            if (conversation.isDeleted()) {
                str = "Deleted";
            } else if (conversation.isMute()) {
                str = "Mute";
            } else {
                str = "NotDisplay";
            }
            sb.append(str);
            StringBuilderCache.release(sb);
            return false;
        }
        if (conversation.isSingleChat()) {
            if (!ConversationExtKt.LLJJIJI(conversation) && !C1754140vdh.LIZJ(ConversationExtKt.LJIJ(conversation)) && (iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "Cell_Hello_Helper_isCanShow")) != null && iMUserLJIJJLI.getFollowStatus() == 2) {
                SceneSayHelloInfo.LIZLLL.getClass();
                SceneSayHelloInfo sceneSayHelloInfoLIZ = C1737680vD9.LIZ(conversation);
                if (sceneSayHelloInfoLIZ == null || !sceneSayHelloInfoLIZ.LIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isCanShow ");
                    if (sceneSayHelloInfoLIZ != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb2.append(z2);
                    StringBuilderCache.release(sb2);
                    if (sceneSayHelloInfoLIZ != null) {
                        if (ABIMBizAccountOtherFilterLight.LIZLLL() && PlatformAbility.LIZIZ.getAccount().getCurUser().isBusinessAccount()) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        } else if (conversation.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
            boolean zLLILLL = ConversationExtKt.LLILLL(conversation);
            boolean zLLILZ = ConversationExtKt.LLILZ(conversation);
            if (!zLLILLL && !zLLILZ && conversation.getMemberCount() <= ((Number) ABIMGroupMemberCountLimitSetting.LIZ.getValue()).intValue()) {
                SceneSayHelloInfo.LIZLLL.getClass();
                SceneSayHelloInfo sceneSayHelloInfoLIZ2 = C1737680vD9.LIZ(conversation);
                if (sceneSayHelloInfoLIZ2 != null && sceneSayHelloInfoLIZ2.LIZ()) {
                    return false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isCanShow ");
                if (sceneSayHelloInfoLIZ2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb3.append(z);
                StringBuilderCache.release(sb3);
                if (sceneSayHelloInfoLIZ2 != null) {
                    if (ABIMBizAccountOtherFilterLight.LIZLLL() && PlatformAbility.LIZIZ.getAccount().getCurUser().isBusinessAccount()) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJIIJ(final Conversation conversation, boolean z) {
        if (((Boolean) LIZIZ.getValue()).booleanValue() || conversation == null) {
            return;
        }
        if (conversation.isSingleChat() || conversation.isGroupChat()) {
            if (z && ((conversation.isGroupChat() || (conversation.isSingleChat() && (C331301Ae.LIZ & 2) != 0)) && LJIIIZ(conversation.getLastMessage()))) {
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0Kjx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Message lastMessage = conversation.getLastMessage();
                        if (lastMessage != null) {
                            CommonExtKt.LJFF(lastMessage, false, 6);
                        }
                    }
                });
                return;
            }
            SceneSayHelloInfo.LIZLLL.getClass();
            SceneSayHelloInfo sceneSayHelloInfoLIZ = C1737680vD9.LIZ(conversation);
            if (sceneSayHelloInfoLIZ != null && sceneSayHelloInfoLIZ.LIZ() && LJIIIZ(conversation.getLastMessage())) {
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0Kjy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Message lastMessage = conversation.getLastMessage();
                        if (lastMessage != null) {
                            CommonExtKt.LJFF(lastMessage, false, 6);
                        }
                    }
                });
            }
        }
    }

    public static boolean LJII(Conversation conversation, int i) {
        if (conversation == null || !ImSceneSayHelloExperiment.LIZ()) {
            return true;
        }
        SceneSayHelloInfo.LIZLLL.getClass();
        SceneSayHelloInfo sceneSayHelloInfoLIZ = C1737680vD9.LIZ(conversation);
        if (sceneSayHelloInfoLIZ == null || sceneSayHelloInfoLIZ.LIZ()) {
            return true;
        }
        try {
            String str = conversation.getLocalExt().get("conv_biz_key");
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) String.valueOf(sceneSayHelloInfoLIZ.LIZJ), false, 2, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                if (listSplit$default != null && !listSplit$default.isEmpty() && listSplit$default.size() == 2) {
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(1));
                    if (intOrNull == null) {
                        return false;
                    }
                    if (intOrNull.intValue() != i) {
                        if (intOrNull.intValue() == 3) {
                        }
                    }
                }
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.hel1.ims8", "isneeexi", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i(e.toString());
        }
        return false;
    }

    public static void LJIILJJIL(Conversation conversation, int i) {
        boolean z;
        boolean z2;
        if (conversation == null) {
            return;
        }
        if (conversation.isGroupChat()) {
            z = true;
        } else {
            z = false;
        }
        if (z && i == 3) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            String conversationId = conversation.getConversationId();
            c1754050vdYLJ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_group_say_hello_has_exit");
            sb.append(conversationId);
            c1754050vdYLJ.LIZ.storeBoolean(StringBuilderCache.release(sb), true);
        }
        SceneSayHelloInfo.LIZLLL.getClass();
        SceneSayHelloInfo sceneSayHelloInfoLIZ = C1737680vD9.LIZ(conversation);
        if (sceneSayHelloInfoLIZ == null) {
            return;
        }
        try {
            Map<String, String> localExt = conversation.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            String str = localExt.get("conv_biz_key");
            if (str == null || str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) String.valueOf(sceneSayHelloInfoLIZ.LIZJ), false, 2, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                if (listSplit$default.size() != 2) {
                    return;
                }
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(1));
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            if (intOrNull == null || intOrNull.intValue() != 3) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(sceneSayHelloInfoLIZ.LIZJ);
                                sb2.append(':');
                                sb2.append(i);
                                localExt.put("conv_biz_key", StringBuilderCache.release(sb2));
                                ConversationExtKt.LLLI(conversation, localExt);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (intOrNull != null) {
                        if (intOrNull.intValue() == 0 || intOrNull.intValue() == 1) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(sceneSayHelloInfoLIZ.LIZJ);
                            sb3.append(':');
                            sb3.append(intOrNull.intValue() + 2);
                            localExt.put("conv_biz_key", StringBuilderCache.release(sb3));
                            ConversationExtKt.LLLI(conversation, localExt);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (intOrNull != null) {
                    if (intOrNull.intValue() == 0 || intOrNull.intValue() == 2) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(sceneSayHelloInfoLIZ.LIZJ);
                        sb4.append(':');
                        sb4.append(intOrNull.intValue() + 1);
                        localExt.put("conv_biz_key", StringBuilderCache.release(sb4));
                        ConversationExtKt.LLLI(conversation, localExt);
                        return;
                    }
                    return;
                }
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(sceneSayHelloInfoLIZ.LIZJ);
            sb5.append(':');
            sb5.append(i);
            localExt.put("conv_biz_key", StringBuilderCache.release(sb5));
            ConversationExtKt.LLLI(conversation, localExt);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.hel1.ims8", "seneeexi", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i(e.toString());
        }
    }

    public static void LIZLLL(SessionInfo sessionInfo, List list, boolean z, boolean z2) {
        long jLongValue;
        Long longOrNull;
        BaseContent baseContentLJLIL;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (((Boolean) ABIMLightOptSetting.LIZ.getValue()).booleanValue() && z2) {
            LJIILJJIL(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()), 2);
        }
        if (ImSceneSayHelloExperiment.LIZ() && list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Message message = (Message) obj;
                if (message.getMsgType() == 1 && (baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true)) != null && baseContentLJLIL.getType() == 127) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            if (!sessionInfo.isSingleChat() && !sessionInfo.isGroupChat()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            String str = ((Message) arrayList.get(0)).getLocalExt().get("insert_notice_overtime_key");
            long jLongValue2 = 0;
            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
            if (lLIZIZ != null) {
                jLongValue2 = lLIZIZ.longValue();
            }
            long j = jCurrentTimeMillis + jLongValue2;
            if (!z && j <= jLongValue) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!Intrinsics.areEqual(r7.getUuid(), ((Message) next).getUuid())) {
                        arrayList3.add(next);
                    }
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.addAll(arrayList);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Message message2 = (Message) it2.next();
                if (message2.getMsgType() == 1) {
                    CommonExtKt.LJFF(message2, false, 6);
                }
            }
        }
    }
}

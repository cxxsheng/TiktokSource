package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C1705330uMy;
import X.C1707590uQc;
import X.C1708980uSr;
import X.C1709400uTX;
import X.C1711350uWg;
import X.C1731290v2q;
import X.C503580JiD;
import X.C576640Mcl;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702306eo;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatStreamOpenChatLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class FormatSendMsgLoggerLogic extends RipsServiceLogic implements InterfaceC1714660uc1 {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final CopyOnWriteArrayList<Long> h;
    public final List<Integer> i;

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onDelMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoadOlderMessage(List list) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoading() {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onRecallMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onSendMessage(Message message) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onUpdateMessage(List list) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void queryMessage(List list, String str) {
    }

    public final FormatLoggerServiceLogic LJIILLIIL() {
        return (FormatLoggerServiceLogic) this.c.getValue(this, j[0]);
    }

    public final FormatPlayServiceLogic LJIJ() {
        return (FormatPlayServiceLogic) this.d.getValue(this, j[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((ListLogicApi) this.g.getValue(this, j[4])).registerMessageListener(this, true);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ((ListLogicApi) this.g.getValue(this, j[4])).unregisterMessageListener(this);
        this.h.clear();
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatSendMsgLoggerLogic.class, "loggerService", "getLoggerService()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatSendMsgLoggerLogic.class, "playServiceLogic", "getPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatSendMsgLoggerLogic.class, "switchChatModeLogic", "getSwitchChatModeLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatSwitchChatModeLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatSendMsgLoggerLogic.class, "formatStreamOpenChatLogic", "getFormatStreamOpenChatLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatStreamOpenChatLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatSendMsgLoggerLogic.class, "chatListLogic", "getChatListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final String LJIIZILJ(long j2) {
        return String.valueOf(this.h.indexOf(Long.valueOf(j2)) + 1);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1707590uQc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.i.contains(Integer.valueOf(event.LIZ.getMsgType()))) {
            this.h.add(Long.valueOf(event.LIZ.getMsgId()));
            LJIJI(event.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSendMsgLoggerLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, FormatSwitchChatModeLogic.class, null);
        this.f = getInjectionAware().LJIIIZ(this, FormatStreamOpenChatLogic.class, null);
        this.g = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.h = new CopyOnWriteArrayList<>();
        getInjectionAware().get(SessionInfo.class, null);
        this.i = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1001, 1, 0});
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSendMsgEvent(C503580JiD event) {
        MessageStatus messageStatus;
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = event.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive send msg status is ");
        if (message != null) {
            messageStatus = message.getMessageStatus();
        } else {
            messageStatus = null;
        }
        sb.append(messageStatus);
        IMLog.LIZIZ("FormatSendMsgLogger", StringBuilderCache.release(sb));
        if (message != null && message.getMsgId() > 0 && !this.i.contains(Integer.valueOf(message.getMsgType()))) {
            this.h.add(Long.valueOf(message.getMsgId()));
            LJIJI(message);
            LJIILLIIL().r = message;
            LJIILLIIL().s = message.getCreatedAt();
        }
    }

    public final void LJIJI(Message message) {
        String str;
        int length;
        String str2;
        Object value;
        String value2;
        String value3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLl12;
        Long longOrNull;
        C1711350uWg c1711350uWg;
        InterfaceC1702306eo<String> interfaceC1702306eoHl1;
        C1711350uWg c1711350uWg2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        String str3;
        String str4;
        TextContent textContent;
        String text;
        if (!message.isSelf() && !LJIILLIIL().g) {
            LJIILLIIL().h++;
        }
        if (message.isSelf()) {
            LJIILLIIL().h++;
        }
        if (!LJIILLIIL().g) {
            LJIILLIIL().g = true;
        }
        LJIILLIIL().q = CollectionsKt__CollectionsKt.getLastIndex(this.h) + 1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_id", C1709400uTX.LJIIIZ(message));
        linkedHashMap.put("message_id", String.valueOf(message.getMsgId()));
        linkedHashMap.put("message_index", LJIIZILJ(message.getMsgId()));
        if (message.isSelf()) {
            str = "user";
        } else {
            str = "format_digital_human";
        }
        linkedHashMap.put("message_from", str);
        linkedHashMap.put("message_method", C1709400uTX.LJII(message));
        linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, C1709400uTX.LJIIIIZZ(message));
        Object contentObj = message.getContentObj();
        String value4 = null;
        if ((contentObj instanceof TextContent) && (textContent = (TextContent) contentObj) != null && (text = textContent.getText()) != null) {
            length = text.length();
        } else {
            length = 0;
        }
        linkedHashMap.put("message_length", String.valueOf(length));
        if (((FormatSwitchChatModeLogic) this.e.getValue(this, j[2])).c.getValue() == FormatChatMode.VOICE) {
            str2 = "open";
        } else {
            str2 = "close";
        }
        linkedHashMap.put("voice_audition_status", str2);
        linkedHashMap.put("attachment_type", C1709400uTX.LIZIZ(message, null));
        linkedHashMap.put("attachment_id", C1709400uTX.LIZ(message));
        linkedHashMap.put("im_msgtype", String.valueOf(message.getMsgType()));
        linkedHashMap.put("im_awetype", String.valueOf(C1731290v2q.LIZJ(message)));
        String str5 = "";
        if (message.isSelf()) {
            if (Intrinsics.areEqual(C1709400uTX.LJII(message), "guide_question")) {
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL = LJIILLIIL();
                String strLJIIIZ = C1709400uTX.LJIIIZ(message);
                formatLoggerServiceLogicLJIILLIIL.getClass();
                Intrinsics.checkNotNullParameter(strLJIIIZ, "<set-?>");
                formatLoggerServiceLogicLJIILLIIL.k = strLJIIIZ;
                linkedHashMap.put("sug_id", LJIILLIIL().i);
                Map<String, String> localExt = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("format_sug_id", LJIILLIIL().i);
                linkedHashMap.put("last_click_sug_id", LJIILLIIL().l);
                linkedHashMap.put("last_click_req_id", LJIILLIIL().f10594m);
            } else {
                if (LJIILLIIL().i.length() > 0) {
                    FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL2 = LJIILLIIL();
                    String str6 = LJIILLIIL().i;
                    formatLoggerServiceLogicLJIILLIIL2.getClass();
                    Intrinsics.checkNotNullParameter(str6, "<set-?>");
                    formatLoggerServiceLogicLJIILLIIL2.l = str6;
                }
                if (LJIILLIIL().j.length() > 0) {
                    FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL3 = LJIILLIIL();
                    String str7 = LJIILLIIL().j;
                    formatLoggerServiceLogicLJIILLIIL3.getClass();
                    Intrinsics.checkNotNullParameter(str7, "<set-?>");
                    formatLoggerServiceLogicLJIILLIIL3.f10594m = str7;
                }
                linkedHashMap.put("last_click_sug_id", LJIILLIIL().l);
                linkedHashMap.put("last_click_req_id", LJIILLIIL().f10594m);
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL4 = LJIILLIIL();
                formatLoggerServiceLogicLJIILLIIL4.getClass();
                formatLoggerServiceLogicLJIILLIIL4.i = "";
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL5 = LJIILLIIL();
                formatLoggerServiceLogicLJIILLIIL5.getClass();
                formatLoggerServiceLogicLJIILLIIL5.j = "";
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL6 = LJIILLIIL();
                formatLoggerServiceLogicLJIILLIIL6.getClass();
                formatLoggerServiceLogicLJIILLIIL6.k = "";
            }
        }
        if (!message.isSelf()) {
            if (Intrinsics.areEqual(C1709400uTX.LJIIIZ(message), LJIILLIIL().k)) {
                linkedHashMap.put("sug_id", LJIILLIIL().i);
                Map<String, String> localExt2 = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                localExt2.put("format_sug_id", LJIILLIIL().i);
                if (Intrinsics.areEqual(C1709400uTX.LJIIIZ(message), LJIILLIIL().n)) {
                    str3 = LJIILLIIL().o;
                } else {
                    str3 = LJIILLIIL().l;
                }
                linkedHashMap.put("last_click_sug_id", str3);
                if (Intrinsics.areEqual(C1709400uTX.LJIIIZ(message), LJIILLIIL().n)) {
                    str4 = LJIILLIIL().p;
                } else {
                    str4 = LJIILLIIL().f10594m;
                }
                linkedHashMap.put("last_click_req_id", str4);
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL7 = LJIILLIIL();
                String strLJIIIZ2 = C1709400uTX.LJIIIZ(message);
                formatLoggerServiceLogicLJIILLIIL7.getClass();
                Intrinsics.checkNotNullParameter(strLJIIIZ2, "<set-?>");
                formatLoggerServiceLogicLJIILLIIL7.n = strLJIIIZ2;
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL8 = LJIILLIIL();
                String str8 = (String) linkedHashMap.get("last_click_sug_id");
                if (str8 == null) {
                    str8 = "";
                }
                formatLoggerServiceLogicLJIILLIIL8.getClass();
                formatLoggerServiceLogicLJIILLIIL8.o = str8;
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL9 = LJIILLIIL();
                String str9 = (String) linkedHashMap.get("last_click_req_id");
                if (str9 == null) {
                    str9 = "";
                }
                formatLoggerServiceLogicLJIILLIIL9.getClass();
                formatLoggerServiceLogicLJIILLIIL9.p = str9;
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL10 = LJIILLIIL();
                String str10 = LJIILLIIL().i;
                formatLoggerServiceLogicLJIILLIIL10.getClass();
                Intrinsics.checkNotNullParameter(str10, "<set-?>");
                formatLoggerServiceLogicLJIILLIIL10.l = str10;
                FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL11 = LJIILLIIL();
                String str11 = LJIILLIIL().j;
                formatLoggerServiceLogicLJIILLIIL11.getClass();
                Intrinsics.checkNotNullParameter(str11, "<set-?>");
                formatLoggerServiceLogicLJIILLIIL11.f10594m = str11;
            } else {
                linkedHashMap.put("last_click_sug_id", LJIILLIIL().l);
                linkedHashMap.put("last_click_req_id", LJIILLIIL().f10594m);
            }
            FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL12 = LJIILLIIL();
            formatLoggerServiceLogicLJIILLIIL12.getClass();
            formatLoggerServiceLogicLJIILLIIL12.i = "";
            FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL13 = LJIILLIIL();
            formatLoggerServiceLogicLJIILLIIL13.getClass();
            formatLoggerServiceLogicLJIILLIIL13.j = "";
            FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL14 = LJIILLIIL();
            formatLoggerServiceLogicLJIILLIIL14.getClass();
            formatLoggerServiceLogicLJIILLIIL14.k = "";
        }
        FormatPlayServiceLogic formatPlayServiceLogicLJIJ = LJIJ();
        if (formatPlayServiceLogicLJIJ == null || (c1711350uWg2 = formatPlayServiceLogicLJIJ.e) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1711350uWg2.u.LIZ(c1711350uWg2, C1711350uWg.F[19])) == null || (value = interfaceC1162304Zu.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("item_from", value);
        FormatPlayServiceLogic formatPlayServiceLogicLJIJ2 = LJIJ();
        if (formatPlayServiceLogicLJIJ2 == null || (c1711350uWg = formatPlayServiceLogicLJIJ2.e) == null || (interfaceC1702306eoHl1 = c1711350uWg.hl1()) == null || (value2 = interfaceC1702306eoHl1.getValue()) == null) {
            value2 = "";
        }
        linkedHashMap.put("group_id", value2);
        String str12 = message.getLocalExt().get("guide_message_id");
        if (str12 != null && str12.length() > 0) {
            String str13 = message.getLocalExt().get("guide_message_id");
            if (str13 == null) {
                str13 = "";
            }
            linkedHashMap.put("guide_message_id", str13);
            String str14 = message.getLocalExt().get("guide_question_content");
            if (str14 == null) {
                str14 = "";
            }
            linkedHashMap.put("guide_question_content", str14);
            String str15 = message.getLocalExt().get("guide_question_rank");
            if (str15 == null) {
                str15 = "";
            }
            linkedHashMap.put("guide_question_rank", str15);
            String str16 = message.getLocalExt().get("sug_show_req_id");
            if (str16 == null) {
                str16 = "";
            }
            linkedHashMap.put("sug_show_req_id", str16);
            String str17 = message.getLocalExt().get("no_click_sug_ids");
            if (str17 == null) {
                str17 = "";
            }
            linkedHashMap.put("no_click_sug_ids", str17);
        }
        String str18 = message.getLocalExt().get("is_sug_with_icon");
        String str19 = "0";
        if (str18 == null) {
            str18 = "0";
        }
        linkedHashMap.put("is_sug_with_icon", str18);
        if (StringExtKt.isNotNullOrEmpty(message.getLocalExt().get("topic_id"))) {
            String str20 = message.getLocalExt().get("topic_id");
            if (str20 == null) {
                str20 = "";
            }
            linkedHashMap.put("topic_id", str20);
            String str21 = message.getLocalExt().get("topic_content");
            if (str21 == null) {
                str21 = "";
            }
            linkedHashMap.put("topic_content", str21);
            String str22 = message.getLocalExt().get("topic_index");
            if (str22 == null) {
                str22 = "";
            }
            linkedHashMap.put("topic_index", str22);
        }
        String str23 = message.getLocalExt().get("msg_arrive_time");
        if (str23 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str23)) != null) {
            long jLongValue = longOrNull.longValue();
            if (jLongValue > 0) {
                linkedHashMap.put("message_print_duration", String.valueOf(System.currentTimeMillis() - jLongValue));
            }
        }
        if (CommonExtKt.LJJJJI(message)) {
            linkedHashMap.put("Interrupt_type", "digital_human");
        }
        String strLIZLLL = MessageExtKt.LIZLLL(message);
        if (strLIZLLL != null) {
            linkedHashMap.put("emoji_type", strLIZLLL);
        }
        Pair<String, String> pairLJ = C1709400uTX.LJ(message);
        if (pairLJ != null) {
            linkedHashMap.put("commodity_id", pairLJ.getFirst());
            linkedHashMap.put("commodity_author_id", pairLJ.getSecond());
        }
        Pair<String, String> pairLJI = C1709400uTX.LJI(message);
        if (pairLJI != null) {
            linkedHashMap.put("mp_id", pairLJI.getFirst());
            linkedHashMap.put("mp_name", pairLJI.getSecond());
        }
        String strLJIIJ = C1709400uTX.LJIIJ(message);
        if (strLJIIJ != null) {
            linkedHashMap.put("service_card_type", strLJIIJ);
        }
        String str24 = message.getLocalExt().get("persona_button_content");
        if (str24 != null) {
            linkedHashMap.put("persona_button_content", str24);
        }
        String str25 = message.getLocalExt().get("persona_button_row");
        if (str25 != null) {
            linkedHashMap.put("persona_button_row", str25);
        }
        String str26 = message.getLocalExt().get("persona_button_column");
        if (str26 != null) {
            linkedHashMap.put("persona_button_column", str26);
        }
        String aiExt = C576640Mcl.LIZ(message).getAiExt();
        if (aiExt != null) {
            try {
                String strOptString = new JSONObject(aiExt).optString("link_text");
                if (strOptString != null) {
                    str5 = strOptString;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ut.for63", "getLinkText", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        if (StringExtKt.isNotNullOrEmpty(str5)) {
            linkedHashMap.put("link_text", str5);
        }
        try {
            C1711350uWg c1711350uWg3 = LJIJ().e;
            if (c1711350uWg3 != null && (interfaceC1162204ZtLl12 = c1711350uWg3.ll1()) != null) {
                value3 = interfaceC1162204ZtLl12.getValue();
            } else {
                value3 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(value3)) {
                C1711350uWg c1711350uWg4 = LJIJ().e;
                if (c1711350uWg4 != null && (interfaceC1162204ZtLl1 = c1711350uWg4.ll1()) != null) {
                    value4 = interfaceC1162204ZtLl1.getValue();
                }
                JSONObject jSONObject = new JSONObject(value4);
                linkedHashMap.put("format_card_req_id", JSONObjectProtectorUtils.getString(jSONObject, "format_card_req_id"));
                linkedHashMap.put("format_card_message_id", JSONObjectProtectorUtils.getString(jSONObject, "format_card_message_id"));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.for.ch.sin.log1.for18", "hme", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
        if (mapLJFF != null) {
            for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            if (Intrinsics.areEqual(mapLJFF.get("model_name"), "deep_seek")) {
                str19 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_deepthink", str19);
        }
        Map<String, String> mapLIZJ = C1709400uTX.LIZJ(message);
        if (mapLIZJ != null) {
            for (Map.Entry<String, String> entry2 : mapLIZJ.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        LJIILLIIL().LJIJ("format_send_message", linkedHashMap);
    }

    @Override // X.InterfaceC1714660uc1
    public final void newMessageArrive(List<Message> list, int i) {
        Integer numLJII;
        IMLog.i("FormatSendMsgLogger", "receive new msg");
        if (list != null && (!list.isEmpty())) {
            Message message = list.get(0);
            ReadOnlyProperty readOnlyProperty = this.f;
            KProperty<?>[] kPropertyArr = j;
            if (!((FormatStreamOpenChatLogic) readOnlyProperty.getValue(this, kPropertyArr[3])).l && !list.isEmpty() && list.size() <= 1) {
                try {
                    if (Intrinsics.areEqual(new JSONObject(list.get(0).getContent()).optString("aweType"), "100157")) {
                        IMLog.i("FormatSendMsgLogger", "newMessageArrive sayhi");
                        ((FormatStreamOpenChatLogic) this.f.getValue(this, kPropertyArr[3])).LJIJ();
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ch.sin.log1.for18", "trstr1opcha3", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            if (!this.i.contains(Integer.valueOf(message.getMsgType()))) {
                this.h.add(Long.valueOf(message.getMsgId()));
                message.addLocalExt("msg_arrive_time", String.valueOf(System.currentTimeMillis()));
                LJIILLIIL().r = message;
                if (C1705330uMy.LIZJ(message) && ((numLJII = C1708980uSr.LJII(message)) == null || numLJII.intValue() != 2)) {
                    return;
                }
                LJIJI(message);
            }
        }
    }
}

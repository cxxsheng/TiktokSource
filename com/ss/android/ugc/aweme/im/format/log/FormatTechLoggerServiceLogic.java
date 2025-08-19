package com.ss.android.ugc.aweme.im.format.log;

import X.C1707610uQe;
import X.C1707620uQf;
import X.C1707750uQs;
import X.C1707820uQz;
import X.C1709040uSx;
import X.C1709400uTX;
import X.C1711350uWg;
import X.C279740Ar3;
import X.C503580JiD;
import X.InterfaceC1162704Zy;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class FormatTechLoggerServiceLogic extends RipsServiceLogic implements InterfaceC1714660uc1 {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public String f;
    public boolean g;
    public Message h;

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
        return (FormatLoggerServiceLogic) this.c.getValue(this, i[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((ListLogicApi) this.e.getValue(this, i[2])).registerMessageListener(this, false);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ((ListLogicApi) this.e.getValue(this, i[2])).unregisterMessageListener(this);
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatTechLoggerServiceLogic.class, "loggerService", "getLoggerService()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatTechLoggerServiceLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatTechLoggerServiceLogic.class, "chatListLogic", "getChatListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatTechLoggerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.f = "";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSendMsgEvent(C503580JiD event) {
        MessageStatus messageStatus;
        Intrinsics.checkNotNullParameter(event, "event");
        this.h = event.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive send msg status is ");
        Message message = event.LIZ;
        if (message != null) {
            messageStatus = message.getMessageStatus();
        } else {
            messageStatus = null;
        }
        sb.append(messageStatus);
        IMLog.LIZIZ("FormatTechLoggerServiceLogic", StringBuilderCache.release(sb));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveSSEAudioEvent(C1707610uQe event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = event.LIZ;
        if (message == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", String.valueOf(event.LIZIZ));
        linkedHashMap.put("is_text", "0");
        linkedHashMap.put("index", String.valueOf(event.LIZJ));
        linkedHashMap.put("req_id", C1709400uTX.LJIIIZ(message));
        linkedHashMap.put("msg_id", String.valueOf(message.getMsgId()));
        LJIILLIIL().LJIJ(FormatMonitorData.ResponseCaptionInterval.getEventName(), linkedHashMap);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveSSETextEvent(C1707620uQf event) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = event.LIZ;
        if (message == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = message.getLocalExt().get("local_last_chunk_recev_time");
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            long jLongValue = longOrNull.longValue();
            if (jLongValue > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis - jLongValue));
                linkedHashMap.put("is_text", ProfileManager.VERSION);
                linkedHashMap.put("index", String.valueOf(event.LIZJ));
                linkedHashMap.put("req_id", C1709400uTX.LJIIIZ(message));
                linkedHashMap.put("msg_id", String.valueOf(message.getMsgId()));
                LJIILLIIL().LJIJ(FormatMonitorData.ResponseCaptionInterval.getEventName(), linkedHashMap);
            }
        }
        message.addLocalExt("local_last_chunk_recev_time", String.valueOf(jCurrentTimeMillis));
    }

    @Override // X.InterfaceC1714660uc1
    public final void newMessageArrive(List<Message> list, int i2) throws JSONException {
        FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL;
        C1707750uQs c1707750uQs;
        String strLIZIZ;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        InterfaceC1162704Zy<C1707750uQs> interfaceC1162704ZyNl1;
        if (list != null && (!list.isEmpty())) {
            Message message = list.get(0);
            if (message.getMsgType() != 1001 && message.getMsgType() != 1) {
                message.addLocalExt("local_last_chunk_recev_time", String.valueOf(System.currentTimeMillis()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive new msg ");
                sb.append(message);
                IMLog.LIZIZ("FormatTechLoggerServiceLogic", StringBuilderCache.release(sb));
                if (!this.g && this.f.length() != 0 && Intrinsics.areEqual(C1709400uTX.LJIIIZ(message), this.f) && (formatLoggerServiceLogicLJIILLIIL = LJIILLIIL()) != null) {
                    long j = formatLoggerServiceLogicLJIILLIIL.e;
                    if (j > 0) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - j));
                        linkedHashMap.put("req_id", this.f);
                        ReadOnlyProperty readOnlyProperty = this.d;
                        KProperty<?>[] kPropertyArr = i;
                        C1711350uWg c1711350uWg = ((FormatPlayServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1])).e;
                        if (c1711350uWg == null || (interfaceC1162704ZyNl1 = c1711350uWg.nl1()) == null || (c1707750uQs = interfaceC1162704ZyNl1.getValue()) == null) {
                            c1707750uQs = new C1707750uQs(0);
                        }
                        linkedHashMap.put("has_query", C279740Ar3.LIZIZ(StringExtKt.isNotNullOrEmpty(c1707750uQs.LIZ)));
                        linkedHashMap.put("has_response", C279740Ar3.LIZIZ(StringExtKt.isNotNullOrEmpty(c1707750uQs.LIZIZ)));
                        C1711350uWg c1711350uWg2 = ((FormatPlayServiceLogic) this.d.getValue(this, kPropertyArr[1])).e;
                        if (c1711350uWg2 != null && (interfaceC1162704ZyKl1 = c1711350uWg2.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null) {
                            strLIZIZ = C279740Ar3.LIZIZ(value.isSendWelcome());
                        } else {
                            strLIZIZ = "";
                        }
                        linkedHashMap.put("is_send_welcome", strLIZIZ);
                        linkedHashMap.put("msg_id", String.valueOf(message.getMsgId()));
                        HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
                        if (mapLJFF != null) {
                            for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL2 = LJIILLIIL();
                        FormatMonitorData formatMonitorData = FormatMonitorData.GreetDuration;
                        formatLoggerServiceLogicLJIILLIIL2.LJIJ(formatMonitorData.getEventName(), linkedHashMap);
                        ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
                        C1707820uQz.LIZLLL(formatMonitorData, FormatExtensionKtKt.toJSONObject(linkedHashMap));
                        this.g = true;
                    }
                }
                Message message2 = this.h;
                if (message2 != null && Intrinsics.areEqual(C1709400uTX.LJIIIZ(message2), C1709400uTX.LJIIIZ(message))) {
                    long createdAt = message2.getCreatedAt();
                    if (createdAt > 0) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("duration", String.valueOf(System.currentTimeMillis() - createdAt));
                        linkedHashMap2.put("msg_id", String.valueOf(message.getMsgId()));
                        linkedHashMap2.put("req_id", C1709400uTX.LJIIIZ(message));
                        linkedHashMap2.put(PushMessageHelper.MESSAGE_TYPE, C1709400uTX.LJIIIIZZ(message));
                        HashMap<String, String> mapLJFF2 = C1709400uTX.LJFF(message);
                        if (mapLJFF2 != null) {
                            for (Map.Entry<String, String> entry2 : mapLJFF2.entrySet()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        if (C1709040uSx.LIZLLL(message) && C1709400uTX.LJIIJJI(message)) {
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.put("duration", String.valueOf(System.currentTimeMillis() - createdAt));
                            linkedHashMap3.put("msg_id", String.valueOf(message.getMsgId()));
                            linkedHashMap3.put("req_id", C1709400uTX.LJIIIZ(message));
                            linkedHashMap3.put(PushMessageHelper.MESSAGE_TYPE, C1709400uTX.LJIIIIZZ(message));
                            HashMap<String, String> mapLJFF3 = C1709400uTX.LJFF(message);
                            if (mapLJFF3 != null) {
                                for (Map.Entry<String, String> entry3 : mapLJFF3.entrySet()) {
                                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                                }
                            }
                            FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL3 = LJIILLIIL();
                            FormatMonitorData formatMonitorData2 = FormatMonitorData.DeepSeekFirstToken;
                            formatLoggerServiceLogicLJIILLIIL3.LJIJ(formatMonitorData2.getEventName(), linkedHashMap3);
                            ILiveOuterService iLiveOuterService2 = C1707820uQz.LIZ;
                            C1707820uQz.LIZLLL(formatMonitorData2, FormatExtensionKtKt.toJSONObject(linkedHashMap3));
                        }
                        FormatLoggerServiceLogic formatLoggerServiceLogicLJIILLIIL4 = LJIILLIIL();
                        FormatMonitorData formatMonitorData3 = FormatMonitorData.ResponseCaptionDuration;
                        formatLoggerServiceLogicLJIILLIIL4.LJIJ(formatMonitorData3.getEventName(), linkedHashMap2);
                        ILiveOuterService iLiveOuterService3 = C1707820uQz.LIZ;
                        C1707820uQz.LIZLLL(formatMonitorData3, FormatExtensionKtKt.toJSONObject(linkedHashMap2));
                        this.h = null;
                    }
                }
            }
        }
    }
}

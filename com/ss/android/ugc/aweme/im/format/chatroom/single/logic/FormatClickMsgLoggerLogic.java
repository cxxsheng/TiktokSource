package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C1707580uQb;
import X.C1709400uTX;
import X.C1731290v2q;
import X.InterfaceC1728110uxi;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FormatClickMsgLoggerLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final HashMap<Long, Boolean> e;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        this.e.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatClickMsgLoggerLogic.class, "loggerService", "getLoggerService()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatClickMsgLoggerLogic.class, "sendMsgLoggerServiceLogic", "getSendMsgLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatSendMsgLoggerLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatClickMsgLoggerLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatSendMsgLoggerLogic.class, null);
        this.e = new HashMap<>();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1707580uQb event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.LIZIZ("FormatClickMsgLoggerServiceLogic", "click msg");
        Message message = event.LIZ;
        if (message == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_id", C1709400uTX.LJIIIZ(message));
        linkedHashMap.put("message_id", String.valueOf(message.getMsgId()));
        linkedHashMap.put("message_index", ((FormatSendMsgLoggerLogic) this.d.getValue(this, f[1])).LJIIZILJ(message.getMsgId()));
        if (message.isSelf()) {
            str = "user";
        } else {
            str = "format_digital_human";
        }
        linkedHashMap.put("message_from", str);
        linkedHashMap.put("message_method", C1709400uTX.LJII(message));
        linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, C1709400uTX.LJIIIIZZ(message));
        linkedHashMap.put("attachment_type", C1709400uTX.LIZIZ(message, event.LIZJ));
        linkedHashMap.put("attachment_id", C1709400uTX.LIZ(message));
        linkedHashMap.put("click_method", event.LIZIZ);
        linkedHashMap.put("im_msgtype", String.valueOf(message.getMsgType()));
        linkedHashMap.put("im_awetype", String.valueOf(C1731290v2q.LIZJ(message)));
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
        this.e.put(Long.valueOf(message.getMsgId()), Boolean.TRUE);
        HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
        if (mapLJFF != null) {
            for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> mapLIZJ = C1709400uTX.LIZJ(message);
        if (mapLIZJ != null) {
            for (Map.Entry<String, String> entry2 : mapLIZJ.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        ((FormatLoggerServiceLogic) this.c.getValue(this, f[0])).LJIJ("format_click_message", linkedHashMap);
    }
}

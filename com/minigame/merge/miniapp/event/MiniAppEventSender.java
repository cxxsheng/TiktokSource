package com.minigame.merge.miniapp.event;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppEventSender implements BdpAppEvent.EventSender {
    public static final MiniAppEventSender LIZ = new MiniAppEventSender();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(326));

    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.EventSender
    public final void sendEvent(String eventName, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        MainInnerIpcProvider mainInnerIpcProvider = (MainInnerIpcProvider) LIZIZ.getValue();
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        mainInnerIpcProvider.logEventV3Async(eventName, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}

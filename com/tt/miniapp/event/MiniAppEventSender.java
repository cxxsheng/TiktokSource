package com.tt.miniapp.event;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppEventSender implements BdpAppEvent.EventSender {
    public static final MiniAppEventSender INSTANCE = new MiniAppEventSender();
    public static final Lazy ipcProvider$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(535));

    private final MainInnerIpcProvider getIpcProvider() {
        return (MainInnerIpcProvider) ipcProvider$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.EventSender
    public void sendEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (((Boolean) BlockALog.LJ.getValue()).booleanValue()) {
            MainInnerIpcProvider ipcProvider = getIpcProvider();
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            ipcProvider.logEventV3Sync(eventName, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return;
        }
        MainInnerIpcProvider ipcProvider2 = getIpcProvider();
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        ipcProvider2.logEventV3Async(eventName, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}

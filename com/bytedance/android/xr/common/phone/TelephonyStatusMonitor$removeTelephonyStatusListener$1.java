package com.bytedance.android.xr.common.phone;

import X.C1822560xQ3;
import X.InterfaceC1821030xNa;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class TelephonyStatusMonitor$removeTelephonyStatusListener$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ InterfaceC1821030xNa $listener;
    public final /* synthetic */ TelephonyStatusMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TelephonyStatusMonitor$removeTelephonyStatusListener$1(TelephonyStatusMonitor telephonyStatusMonitor, InterfaceC1821030xNa interfaceC1821030xNa) {
        super(0);
        this.this$0 = telephonyStatusMonitor;
        this.$listener = interfaceC1821030xNa;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        this.this$0.LIZ.remove(this.$listener);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove. ");
        sb.append(this.this$0.LIZ.size());
        sb.append(", monitorByReceiver=");
        sb.append(this.this$0.LJ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "TelephonyStatusMonitor", StringBuilderCache.release(sb), 1);
        if (this.this$0.LIZ.size() <= 0) {
            TelephonyStatusMonitor telephonyStatusMonitor = this.this$0;
            if (telephonyStatusMonitor.LJ) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(telephonyStatusMonitor.LIZIZ, telephonyStatusMonitor.LJFF);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.x.com.pho11.TelephonyStatusMonitor$removeTelephonyStatusListener$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                try {
                    TelephonyManager telephonyManager = telephonyStatusMonitor.LIZJ;
                    if (telephonyManager != null) {
                        TelephonyManagerEntry.Companion.listenUnsafe(telephonyManager, telephonyStatusMonitor.LJI, 0, TokenCert.Companion.with("bpea-privacy_listen_for_query_call_stats"));
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.x.com.pho11.TelephonyStatusMonitor$removeTelephonyStatusListener$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return Unit.INSTANCE;
    }
}

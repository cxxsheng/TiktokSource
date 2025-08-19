package com.bytedance.android.xr.business.rtcmanager;

import X.C1813030xAg;
import X.InterfaceC1813050xAi;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.rtcmanager.XrNoNetworkTimeoutMonitor;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrNoNetworkTimeoutMonitor {
    public InterfaceC1813050xAi LIZIZ;
    public boolean LIZ = true;
    public final C1813030xAg LIZJ = new INetworkStateChangeCallback() { // from class: X.0xAg
        @Override // com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback
        public final void LIZ(INetworkStateChangeCallback.NetworkType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Network Change: currentNetworkType? {");
            sb.append(type);
            sb.append('}');
            boolean z = true;
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNoNetworkTimeoutMonitor", StringBuilderCache.release(sb), 1);
            if (type != INetworkStateChangeCallback.NetworkType.MOBILE && type != INetworkStateChangeCallback.NetworkType.WIFI) {
                z = false;
            }
            XrNoNetworkTimeoutMonitor xrNoNetworkTimeoutMonitor = this.a;
            if (z == xrNoNetworkTimeoutMonitor.LIZ) {
                return;
            }
            xrNoNetworkTimeoutMonitor.LIZ = z;
            XQContext xQContext = XQContext.INSTANCE;
            QmiHandler.removeCallbacks2(xQContext.getMainHandler(), (Runnable) this.a.LIZLLL.getValue());
            if (!this.a.LIZ) {
                xQContext.getMainHandler().postDelayed((Runnable) this.a.LIZLLL.getValue(), 15000L);
            }
        }
    };
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS867S0100000_36(this, 74));
}

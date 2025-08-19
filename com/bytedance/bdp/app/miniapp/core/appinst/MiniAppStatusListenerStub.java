package com.bytedance.bdp.app.miniapp.core.appinst;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS176S1200000_53;
import kotlin.jvm.internal.ALambdaS195S0101000_53;
import kotlin.jvm.internal.ALambdaS226S1100000_53;
import kotlin.jvm.internal.ALambdaS41S1201000_53;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public final class MiniAppStatusListenerStub extends AbsBdpAppStatusListener {
    public final String LIZ;
    public final Lazy LIZIZ;

    public final MiniAppStatusListenerIpc LIZ() {
        return (MiniAppStatusListenerIpc) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppExit(int i) {
        BdpPool.executeQuickly(new ALambdaS195S0101000_53(this, i, 0));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final boolean onAppFallback(String str) {
        BdpPool.executeQuickly(new ALambdaS226S1100000_53(this, str, 0));
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchProgress(int i) {
        BdpPool.executeQuickly(new ALambdaS195S0101000_53(this, i, 1));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onMetaReady(JSONObject jSONObject) {
        BdpPool.executeQuickly(new ALambdaS578S0200000_53(this, jSONObject, 33));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onScreenStateChange(int i) {
        BdpPool.executeQuickly(new ALambdaS195S0101000_53(this, i, 2));
    }

    public MiniAppStatusListenerStub(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = appId;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(18));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    @Deprecated(message = "建议使用 IBdpAppInstance 处理自定义通信")
    public void onCustomEvent(String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(event, "event");
        BdpPool.executeQuickly(new ALambdaS176S1200000_53(this, event, bundle, 0));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchFinish(int i, String msg, Bundle bundle) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpPool.executeQuickly(new ALambdaS41S1201000_53(this, i, msg, bundle, 0));
    }
}

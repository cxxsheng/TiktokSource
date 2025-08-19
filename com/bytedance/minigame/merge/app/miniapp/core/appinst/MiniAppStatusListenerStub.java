package com.bytedance.minigame.merge.app.miniapp.core.appinst;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS176S1200000_53;
import kotlin.jvm.internal.ALambdaS195S0101000_53;
import kotlin.jvm.internal.ALambdaS226S1100000_53;
import kotlin.jvm.internal.ALambdaS41S1201000_53;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public class MiniAppStatusListenerStub extends AbsBdpAppStatusListener {
    public static final Companion Companion = new Companion();
    public final String appId;
    public final Lazy ipcInterface$delegate;

    public static final class Companion {
    }

    public final String getAppId() {
        return this.appId;
    }

    public final MiniAppStatusListenerIpc getIpcInterface() {
        return (MiniAppStatusListenerIpc) this.ipcInterface$delegate.getValue();
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public void onAppExit(int i) {
        BdpPool.execute(new ALambdaS195S0101000_53(this, i, 5));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public boolean onAppFallback(String str) {
        BdpPool.execute(new ALambdaS226S1100000_53(this, str, 1));
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public void onLaunchProgress(int i) {
        BdpPool.execute(new ALambdaS195S0101000_53(this, i, 6));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public void onMetaReady(JSONObject jSONObject) {
        BdpPool.execute(new ALambdaS578S0200000_53(this, jSONObject, 36));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public void onScreenStateChange(int i) {
        BdpPool.execute(new ALambdaS195S0101000_53(this, i, 7));
    }

    public MiniAppStatusListenerStub(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        this.ipcInterface$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(265));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    @Deprecated(message = "建议使用 IBdpAppInstance 处理自定义通信")
    public void onCustomEvent(String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(event, "event");
        BdpPool.execute(new ALambdaS176S1200000_53(this, event, bundle, 1));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public void onLaunchFinish(int i, String msg, Bundle bundle) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpPool.execute(new ALambdaS41S1201000_53(this, i, msg, bundle, 1));
    }
}

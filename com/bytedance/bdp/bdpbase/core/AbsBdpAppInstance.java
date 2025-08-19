package com.bytedance.bdp.bdpbase.core;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes4.dex */
public abstract class AbsBdpAppInstance implements IBdpAppInstance {
    public String schema;
    public BdpStartUpParam startUpParam;

    @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public void addEventListener(String str, BdpAppInstanceEventListener bdpAppInstanceEventListener) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public Bundle executeCommand(String str, Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public void executeCommandAsync(String str, Bundle bundle, BdpResultListener<Bundle> bdpResultListener) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public void finish() {
    }

    @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public void removeEventListener(String str, BdpAppInstanceEventListener bdpAppInstanceEventListener) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public String getSchema() {
        return this.schema;
    }

    public BdpStartUpParam getStartUpParam() {
        return this.startUpParam;
    }

    @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public BdpAppContainer getAppContainer() {
        return this.startUpParam.getAppContainer();
    }

    public AbsBdpAppInstance(String str, BdpStartUpParam bdpStartUpParam) {
        this.schema = str;
        this.startUpParam = bdpStartUpParam;
    }

    @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public void sendCustomEvent(String str, Bundle bundle) {
        try {
            executeCommand(str, bundle);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp.co.abs86", "sencuse", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}

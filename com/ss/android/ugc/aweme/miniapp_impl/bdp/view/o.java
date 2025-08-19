package com.ss.android.ugc.aweme.miniapp_impl.bdp.view;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class o implements BdpAppStatusListener {
    public final /* synthetic */ ShortcutProxyActivity LIZ;

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppConfigDataReady(JSONObject jSONObject) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppCreate(IBdpAppInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppExit(int i) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final boolean onAppFallback(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public void onCustomEvent(String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchProgress(int i) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onMetaReady(JSONObject jSONObject) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final BdpStartUpParam onPluginInstalled(BdpStartUpParam bdpStartUpParam) {
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onScreenStateChange(int i) {
    }

    public o(ShortcutProxyActivity shortcutProxyActivity) {
        this.LIZ = shortcutProxyActivity;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchFinish(int i, String msg, Bundle bundle) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (i == 0) {
            this.LIZ.finish();
        } else {
            this.LIZ.W3();
        }
    }
}

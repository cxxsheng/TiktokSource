package com.ss.cast.plugin.dy.plugin;

import X.InterfaceC789150Uqk;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class DefaultInstallListener implements InterfaceC789150Uqk {
    public final IPluginInstallCallback callback;
    public final IByteCastPlugin plugin;
    public String pluginPackageName = "com.ss.android.ugc.aweme.bytecast";

    public DefaultInstallListener(IByteCastPlugin iByteCastPlugin, IPluginInstallCallback iPluginInstallCallback) {
        this.plugin = iByteCastPlugin;
        this.callback = iPluginInstallCallback;
    }

    @Override // X.InterfaceC789150Uqk
    public void onSuccess(String str, boolean z) {
        IPluginInstallCallback iPluginInstallCallback;
        if (TextUtils.equals(this.pluginPackageName, str) && (iPluginInstallCallback = this.callback) != null) {
            iPluginInstallCallback.onSuccess(str, z);
        }
    }

    @Override // X.InterfaceC789150Uqk
    public void onFailed(String str, boolean z) {
        IPluginInstallCallback iPluginInstallCallback;
        if (TextUtils.equals(this.pluginPackageName, str) && (iPluginInstallCallback = this.callback) != null) {
            iPluginInstallCallback.onFailed(str, z, 64);
        }
    }

    @Override // X.InterfaceC789150Uqk
    public void onSuccessInMainThread(String str, boolean z) {
        if (TextUtils.equals(this.pluginPackageName, str)) {
            if (this.plugin != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("plugin version=");
                sb.append(this.plugin.getCurProcessPluginVer(str));
                StringBuilderCache.release(sb);
            }
            IPluginInstallCallback iPluginInstallCallback = this.callback;
            if (iPluginInstallCallback != null) {
                iPluginInstallCallback.onSuccess(str, z);
            }
        }
    }

    @Override // X.InterfaceC789150Uqk
    public void onFailed(String str, boolean z, int i) {
        IPluginInstallCallback iPluginInstallCallback;
        if (TextUtils.equals(this.pluginPackageName, str) && (iPluginInstallCallback = this.callback) != null) {
            iPluginInstallCallback.onFailed(str, z, i);
        }
    }

    @Override // X.InterfaceC789150Uqk
    public void onFailedInMainThread(String str, boolean z, int i) {
        IPluginInstallCallback iPluginInstallCallback;
        if (TextUtils.equals(this.pluginPackageName, str) && (iPluginInstallCallback = this.callback) != null) {
            iPluginInstallCallback.onFailed(str, z, i);
        }
    }
}

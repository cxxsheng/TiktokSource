package com.bytedance.pangle.plugin;

import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.f.a.e;
import com.bytedance.pangle.log.ZeusLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;

/* loaded from: classes3.dex */
public final class a implements Runnable {
    public CallbackRunnable _d_p;
    public final File a;
    public final String b;

    @Override // java.lang.Runnable
    public final void run() {
        a();
    }

    public final boolean a() {
        e eVarA = com.bytedance.pangle.f.a.d.a(this.a);
        if (eVarA == null) {
            ZeusPluginStateListener.postStateChange(this.b, 7, " read local file package info failed !!! pluginPkg = " + this.b + " mApkFile.exists = " + this.a.exists());
            StringBuilder sb = new StringBuilder("PluginInstallRunnable read local file package info failed !!! pluginPkg = ");
            sb.append(this.b);
            ZeusLogger.w("Zeus/install_pangle", sb.toString());
            return false;
        }
        Plugin plugin = PluginManager.getInstance().getPlugin(eVarA.a);
        if (plugin == null) {
            ZeusPluginStateListener.postStateChange(this.b, 7, " plugin == null !!! pluginPkg = " + this.b);
            ZeusLogger.w("Zeus/install_pangle", "PluginInstallRunnable cannot query valid plugin !!! packageName = " + eVarA.a);
            return false;
        }
        boolean zInstall = plugin.install(this.a, eVarA);
        if (zInstall) {
            ZeusPluginStateListener.postStateChange(eVarA.a, 6, new Object[0]);
            return zInstall;
        }
        ZeusPluginStateListener.postStateChange(eVarA.a, 7, "Internal error.");
        return zInstall;
    }

    public a(String str, File file) {
        this.a = file;
        this.b = str;
    }
}

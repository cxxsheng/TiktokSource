package com.ss.cast.plugin.dy.factory;

import X.C2219421Bmz;
import X.C2219431Bn0;
import X.InterfaceC1301440jrX;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.cast.plugin.dy.factory.DyLiteSourceFactory;
import com.ss.cast.plugin.dy.plugin.DefaultByteCastPlugin;
import com.ss.cast.plugin.dy.plugin.DefaultInstallCallback;
import com.ss.cast.plugin.dy.plugin.IByteCastPlugin;
import com.ss.cast.plugin.dy.plugin.IPluginInstallCallback;

/* loaded from: classes43.dex */
public class DyLiteSourceFactory extends SourceFactory {
    public volatile IPluginInstallCallback callback;
    public volatile IByteCastPlugin castPlugin;
    public volatile C2219421Bmz installConfig;

    public static /* synthetic */ void lambda$getInstallConfig$0(int i) {
    }

    @Override // com.ss.cast.plugin.dy.factory.SourceFactory
    public IPluginInstallCallback getInstallCallback() {
        if (this.callback == null) {
            synchronized (this) {
                if (this.callback == null) {
                    this.callback = new DefaultInstallCallback();
                }
            }
        }
        return this.callback;
    }

    @Override // com.ss.cast.plugin.dy.factory.SourceFactory
    public IByteCastPlugin getPlugin() {
        if (this.castPlugin == null) {
            synchronized (this) {
                if (this.castPlugin == null) {
                    this.castPlugin = new DefaultByteCastPlugin();
                }
            }
        }
        return this.castPlugin;
    }

    @Override // com.ss.cast.plugin.dy.factory.SourceFactory
    public synchronized void setInstallCallback(IPluginInstallCallback iPluginInstallCallback) {
        this.callback = iPluginInstallCallback;
    }

    @Override // com.ss.cast.plugin.dy.factory.SourceFactory
    public C2219421Bmz getInstallConfig(boolean z) {
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZ = AppContextManager.INSTANCE.getApplicationContext();
        c2219431Bn0.LIZJ = z;
        c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.bytecast";
        c2219431Bn0.LJIIIIZZ = getInstallListener(getInstallCallback());
        c2219431Bn0.LJIIIZ = new InterfaceC1301440jrX() { // from class: X.1Bmy
            @Override // X.InterfaceC1301440jrX
            public final void onDownloadProgressUpdate(int i) {
                DyLiteSourceFactory.lambda$getInstallConfig$0(i);
            }
        };
        return c2219431Bn0.LIZ();
    }
}

package com.ss.cast.plugin.dy.factory;

import X.C2219421Bmz;
import X.C2219431Bn0;
import X.InterfaceC789150Uqk;
import android.content.Context;
import android.text.TextUtils;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.cast.plugin.dy.factory.SourceFactory;
import com.ss.cast.plugin.dy.plugin.DefaultInstallListener;
import com.ss.cast.plugin.dy.plugin.IByteCastPlugin;
import com.ss.cast.plugin.dy.plugin.IPluginInstallCallback;
import com.ss.cast.plugin.dy.source.ISourceController;
import com.ss.cast.source.MirrorController;
import com.ss.cast.source.api.ByteCastSource;

/* loaded from: classes43.dex */
public abstract class SourceFactory {
    public static /* synthetic */ ISourceController LIZ(ISourceController iSourceController, ISourceController iSourceController2) {
        lambda$bind$0(iSourceController, iSourceController2);
        return iSourceController;
    }

    public static /* synthetic */ ISourceController lambda$bind$0(ISourceController iSourceController, ISourceController iSourceController2) {
        return iSourceController;
    }

    public abstract IPluginInstallCallback getInstallCallback();

    public abstract C2219421Bmz getInstallConfig(boolean z);

    public abstract IByteCastPlugin getPlugin();

    public abstract void setInstallCallback(IPluginInstallCallback iPluginInstallCallback);

    public InterfaceC789150Uqk getInstallListener(IPluginInstallCallback iPluginInstallCallback) {
        return new DefaultInstallListener(getPlugin(), iPluginInstallCallback);
    }

    private C2219421Bmz addInstallMonitor(C2219421Bmz c2219421Bmz) {
        if (c2219421Bmz == null) {
            return null;
        }
        final InterfaceC789150Uqk interfaceC789150Uqk = c2219421Bmz.LJII;
        final String str = c2219421Bmz.LIZIZ;
        InterfaceC789150Uqk interfaceC789150Uqk2 = new InterfaceC789150Uqk(str, interfaceC789150Uqk) { // from class: X.0Uqn
            public final InterfaceC789150Uqk LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str2, boolean z) {
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str2, boolean z, int i) {
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str2, boolean z) {
            }

            {
                this.LIZIZ = str;
                this.LIZ = interfaceC789150Uqk;
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccessInMainThread(String str2, boolean z) {
                InterfaceC789150Uqk interfaceC789150Uqk3;
                if (TextUtils.equals(this.LIZIZ, str2) && (interfaceC789150Uqk3 = this.LIZ) != null) {
                    interfaceC789150Uqk3.onSuccessInMainThread(str2, z);
                }
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailedInMainThread(String str2, boolean z, int i) {
                InterfaceC789150Uqk interfaceC789150Uqk3;
                if (TextUtils.equals(this.LIZIZ, str2) && (interfaceC789150Uqk3 = this.LIZ) != null) {
                    interfaceC789150Uqk3.onFailedInMainThread(str2, z, i);
                }
            }
        };
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZ = c2219421Bmz.LIZ;
        c2219431Bn0.LJIIIZ = c2219421Bmz.LJIIIIZZ;
        c2219431Bn0.LIZJ = c2219421Bmz.LIZJ;
        c2219431Bn0.LIZIZ = c2219421Bmz.LIZIZ;
        c2219431Bn0.LJIIIIZZ = interfaceC789150Uqk2;
        c2219431Bn0.LIZLLL = c2219421Bmz.LIZLLL;
        c2219431Bn0.LJFF = c2219421Bmz.LJFF;
        return c2219431Bn0.LIZ();
    }

    public ISourceController newControllerInst(ISourceController iSourceController, boolean z) {
        return newControllerInst(iSourceController, getInstallConfig(z));
    }

    private void bind(final ISourceController iSourceController, final ISourceController iSourceController2) {
        if (iSourceController2 == null) {
            return;
        }
        ServiceManager.get().bind(ISourceController.class, new ServiceProvider() { // from class: X.1BeE
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                ISourceController iSourceController3 = iSourceController2;
                SourceFactory.LIZ(iSourceController3, iSourceController);
                return iSourceController3;
            }
        });
    }

    private synchronized ISourceController newControllerInst(ISourceController iSourceController, C2219421Bmz c2219421Bmz) {
        ISourceController iSourceController2 = null;
        if (c2219421Bmz == null) {
            return null;
        }
        IByteCastPlugin plugin = getPlugin();
        if (plugin == null) {
            return null;
        }
        boolean zCheckInitialized = plugin.checkInitialized(false);
        boolean zNeedUpgradePlugin = plugin.needUpgradePlugin(c2219421Bmz.LIZIZ);
        boolean zCheckPluginInstalled = plugin.checkPluginInstalled(c2219421Bmz.LIZIZ);
        boolean zIsPluginLoaded = plugin.isPluginLoaded(c2219421Bmz.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start install plugin, initialized=");
        sb.append(zCheckInitialized);
        sb.append(", needUpgradeVer=");
        sb.append(zNeedUpgradePlugin);
        sb.append(", pluginInstalled=");
        sb.append(zCheckPluginInstalled);
        sb.append(", pluginLoaded=");
        sb.append(zIsPluginLoaded);
        sb.append(", config=");
        sb.append(c2219421Bmz);
        StringBuilderCache.release(sb);
        if (zCheckInitialized) {
            if (zCheckPluginInstalled) {
                if (!zIsPluginLoaded) {
                    plugin.preload(c2219421Bmz.LIZIZ);
                }
                iSourceController2 = new ISourceController() { // from class: X.1BdO
                    public final ByteCastSource LIZ = new ByteCastSource();

                    @Override // com.ss.cast.plugin.dy.source.ISourceController, com.ss.cast.plugin.dy.source.ISource
                    public final void deInit() {
                        this.LIZ.deInit();
                    }

                    @Override // com.ss.cast.plugin.dy.source.ISourceController, com.ss.cast.plugin.dy.source.ISource
                    public final MirrorController getMirrorController() {
                        return this.LIZ.LIZ.LJJJJL;
                    }

                    @Override // com.ss.cast.plugin.dy.source.ISourceController
                    public final void startBrowse() {
                        this.LIZ.startBrowse();
                    }

                    @Override // com.ss.cast.plugin.dy.source.ISourceController
                    public final void stopBrowse() {
                        this.LIZ.stopBrowse();
                    }

                    @Override // com.ss.cast.plugin.dy.source.ISourceController
                    public final void setBrowseResultListener(IBrowseListener iBrowseListener) {
                        this.LIZ.setBrowseResultListener(iBrowseListener);
                    }

                    @Override // com.ss.cast.plugin.dy.source.ISourceController
                    public final void installAndLoaded(boolean z, IPluginInstallCallback iPluginInstallCallback) {
                        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null && iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.bytecast")) {
                            iPluginInstallCallback.onSuccess("com.ss.android.ugc.aweme.bytecast", z);
                        } else {
                            iPluginInstallCallback.onFailed("com.ss.android.ugc.aweme.bytecast", z, 66);
                        }
                    }

                    @Override // com.ss.cast.plugin.dy.source.ISourceController, com.ss.cast.plugin.dy.source.ISource
                    public final void init(Context context, Config config, IInitListener iInitListener) {
                        this.LIZ.init(context, config, iInitListener);
                    }
                };
            } else {
                plugin.installPlugin(addInstallMonitor(c2219421Bmz));
            }
        }
        return iSourceController2;
    }
}

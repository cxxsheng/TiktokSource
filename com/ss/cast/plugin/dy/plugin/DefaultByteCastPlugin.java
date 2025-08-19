package com.ss.cast.plugin.dy.plugin;

import X.C2219421Bmz;
import X.InterfaceC789150Uqk;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.plugin.OldPluginService;

/* loaded from: classes43.dex */
public class DefaultByteCastPlugin implements IByteCastPlugin {
    public final IPluginService pluginService = OldPluginService.createIPluginServicebyMonsterPlugin(false);

    @Override // com.ss.cast.plugin.dy.plugin.IByteCastPlugin
    public boolean checkInitialized(boolean z) {
        IPluginService iPluginService = this.pluginService;
        if (iPluginService == null) {
            return false;
        }
        return iPluginService.checkInitialized(z);
    }

    @Override // com.ss.cast.plugin.dy.plugin.IByteCastPlugin
    public boolean checkPluginInstalled(String str) {
        IPluginService iPluginService = this.pluginService;
        if (iPluginService == null) {
            return false;
        }
        return iPluginService.checkPluginInstalled(str);
    }

    @Override // com.ss.cast.plugin.dy.plugin.IByteCastPlugin
    public boolean isPluginLoaded(String str) {
        IPluginService iPluginService = this.pluginService;
        if (iPluginService == null) {
            return false;
        }
        return iPluginService.checkPluginLoaded(str);
    }

    @Override // com.ss.cast.plugin.dy.plugin.IByteCastPlugin
    public boolean needUpgradePlugin(String str) {
        IPluginService iPluginService = this.pluginService;
        if (iPluginService == null) {
            return false;
        }
        return iPluginService.needUpgradePlugin(str);
    }

    @Override // com.ss.cast.plugin.dy.plugin.IByteCastPlugin
    public void preload(String str) {
        IPluginService iPluginService = this.pluginService;
        if (iPluginService == null) {
            return;
        }
        iPluginService.preload(str);
    }

    @Override // com.ss.cast.plugin.dy.plugin.IByteCastPlugin
    public String getCurProcessPluginVer(String str) {
        if (this.pluginService == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.pluginService.getInstalledVersionInCurrentProcess(str));
        sb.append("");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.cast.plugin.dy.plugin.IByteCastPlugin
    public void installPlugin(C2219421Bmz c2219421Bmz) {
        if (c2219421Bmz == null) {
            return;
        }
        IPluginService iPluginService = this.pluginService;
        if (iPluginService == null) {
            InterfaceC789150Uqk interfaceC789150Uqk = c2219421Bmz.LJII;
            if (interfaceC789150Uqk != null) {
                interfaceC789150Uqk.onFailed(c2219421Bmz.LIZIZ, c2219421Bmz.LIZJ, 65);
                return;
            }
            return;
        }
        iPluginService.install(c2219421Bmz);
    }
}

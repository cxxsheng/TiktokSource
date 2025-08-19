package com.ss.android.ugc.aweme.video.simplayer.tt;

import X.C0INJ;
import X.C13KH;
import X.C13VJ;
import X.C13ZL;
import X.C20059413Tx;
import X.C20077213aJ;
import X.C20083013bF;
import X.C20089413cH;
import Y.ARunnableS376S0100000_40;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.IPreloadPlayerLibHook;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.aweme.video.simplayer.PlayerCreateConfig;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.ttm.player.TTPlayer;
import com.ss.ttm.player.TTVersion;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineLogListener;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes36.dex */
public class TTSimPlayerServiceImpl implements ISimPlayerService {
    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final PlayerConfig.Type getPlayerType() {
        return PlayerConfig.Type.TT;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final void release() {
        TTVideoEngine.releaseTextureRender();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final void releaseTextureRender() {
        TTVideoEngine.releaseTextureRender();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final String getPlayerVersion() {
        return String.valueOf(TTVersion.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final IPowerThermalTransmitter getPowerThermalTransmitter() {
        return C13KH.LJIILIIL();
    }

    public TTSimPlayerServiceImpl() {
        C20059413Tx.LIZLLL.execute(new ARunnableS376S0100000_40(this, 28));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final ISimPlayer build() {
        return new C20083013bF().build();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final ISimPlayer createPlayer() {
        return build();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final ISimPlayer createSimPlayer() {
        return new C13ZL(C20077213aJ.LIZ(PlayerConfig.Type.TT), false, PlayerCreateConfig.Companion.generateDefaultConfig());
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final boolean isStrategyCenterInitialized() {
        if (TTVideoEngine.dataLoaderIsRunning() && TTVideoEngine.getGearStrategyConfig() != null && TTVideoEngine.isStrategyCenterRunning()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final void preloadPlayerLib() {
        IPreloadPlayerLibHook iPreloadPlayerLibHook = (IPreloadPlayerLibHook) InjectedConfigManager.getConfig(IPreloadPlayerLibHook.class);
        if (iPreloadPlayerLibHook == null) {
            iPreloadPlayerLibHook = IPreloadPlayerLibHook.DEF;
        }
        iPreloadPlayerLibHook.beforeLibLoad();
        C0INJ.LIZJ();
        TTPlayer.LJII = TTPlayer.LJII;
        iPreloadPlayerLibHook.afterLibLoad();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final void setIOExecutor(ExecutorService executorService) {
        TTVideoEngine.setPlayerThreadPoolExecutor(executorService);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final void setUsePlugin(boolean z) {
        TTVideoEngine.setForceUsePluginPlayer(z);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final IPlayInfoCallback createPlayInfoCallback(boolean z) {
        return new C13VJ(z);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final void setAppInfo(Map map) {
        TTVideoEngine.setAppInfo(C20059413Tx.LIZ, map);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final ISimPlayer createSimPlayerFromBuilderV2(C20089413cH c20089413cH) {
        C20083013bF c20083013bF = new C20083013bF();
        c20083013bF.LIZ = c20089413cH;
        c20083013bF.setSuperResolutionEnabled(true);
        return c20083013bF.build();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final void setLogLevel(int i) {
        int i2;
        if (i == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TTVideoEngineLog.turnOn(1, i2);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final void setOutputLogListener(final ISimPlayerService.OutputLogListener outputLogListener) {
        if ((!PlayerSettingCenter.isEnablePlayerAlogStringAppendOpt() || C20059413Tx.LIZ().isEnabled()) && outputLogListener != null) {
            TTVideoEngineLog.setListener(new TTVideoEngineLogListener() { // from class: X.13cl
                @Override // com.ss.ttvideoengine.utils.TTVideoEngineLogListener
                public final void consoleLog(String str) {
                    outputLogListener.onLog(str);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final ISimPlayer createPlayer(boolean z, boolean z2) {
        return createSimPlayerFromBuilder(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService
    public final ISimPlayer createSimPlayerFromBuilder(boolean z, boolean z2) {
        C20083013bF c20083013bF = new C20083013bF();
        c20083013bF.setSingleThreadMode(z);
        c20083013bF.setSuperResolutionEnabled(z2);
        return c20083013bF.build();
    }
}

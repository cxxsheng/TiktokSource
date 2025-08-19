package com.bytedance.minigame.preload;

import X.C472300IXh;
import android.app.Application;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLPreLauncher;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityWebGlPackageRefresher implements IUcPackageRefresher {
    public static final UnityWebGlPackageRefresher INSTANCE = new UnityWebGlPackageRefresher();

    @Override // com.bytedance.minigame.preload.IUcPackageRefresher
    public boolean need(MiniAppFileDao fileDao, C472300IXh gameEngineInfo) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        GameEngine gameEngine = gameEngineInfo.LIZIZ;
        if (gameEngine != GameEngine.UnityWebGL && gameEngine != GameEngine.GodotWebGL) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.minigame.preload.IUcPackageRefresher
    public Chain<Unit> refresh(MiniAppFileDao fileDao, C472300IXh gameEngineInfo, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webGL game ");
        sb.append(fileDao.metaInfo.appId);
        sb.append(" preload engine: ");
        sb.append(gameEngineInfo.LIZIZ);
        sb.append(" version: ");
        sb.append(gameEngineInfo.LIZJ);
        BdpLogger.i("UnityWebGlPackageRefresher", StringBuilderCache.release(sb));
        UnityGameWebGLPreLauncher.Companion companion = UnityGameWebGLPreLauncher.Companion;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        return companion.preload(hostApplication, fileDao, function0, function02);
    }
}

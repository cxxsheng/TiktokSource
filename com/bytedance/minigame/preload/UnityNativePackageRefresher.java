package com.bytedance.minigame.preload;

import X.C472300IXh;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityNativePackageRefresher implements IUcPackageRefresher {
    public static final UnityNativePackageRefresher INSTANCE = new UnityNativePackageRefresher();

    @Override // com.bytedance.minigame.preload.IUcPackageRefresher
    public boolean need(MiniAppFileDao fileDao, C472300IXh gameEngineInfo) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        GameEngine gameEngine = gameEngineInfo.LIZIZ;
        if (gameEngine != GameEngine.Unity && gameEngine != GameEngine.UnityInstantGame && gameEngine != GameEngine.Unreal4) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.minigame.preload.IUcPackageRefresher
    public Chain<Unit> refresh(MiniAppFileDao fileDao, C472300IXh gameEngineInfo, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("native game ");
        sb.append(fileDao.metaInfo.appId);
        sb.append(" preload engine: ");
        sb.append(gameEngineInfo.LIZIZ);
        sb.append(" version: ");
        sb.append(gameEngineInfo.LIZJ);
        BdpLogger.i("UnityNativePackageRefresher", StringBuilderCache.release(sb));
        AbsentValue absentValue = new AbsentValue();
        return Chain.Companion.create().map(new ALambdaS587S0200000_11(fileDao, gameEngineInfo, 143)).map(new ALambdaS587S0200000_11(fileDao, gameEngineInfo, 144)).map(new ALambdaS172S0400000_11(fileDao, (MiniAppFileDao) absentValue, (AbsentValue<Unit>) function02, function0, (Function0<Unit>) 24)).waitIfAbsent(absentValue);
    }
}

package com.minigame.merge.miniapp.jsbridge;

import X.C473130IaC;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameRuntimeCache {
    public static final NormalGameRuntimeCache LIZ = NormalGameRuntimeCache.LIZ;
    public static final UnityGameRuntimeCache LIZIZ = UnityGameRuntimeCache.LIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(333));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(332));

    public static int LIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    @JvmStatic
    public static final int LIZJ() {
        return LIZ.LIZLLL() + LIZIZ.LJ();
    }

    @JvmStatic
    public static final void LIZLLL(boolean z) {
        if (z) {
            LIZIZ.LJIIIZ();
            return;
        }
        LIZ.getClass();
        LinkedHashMap<String, TMGRuntime> linkedHashMap = NormalGameRuntimeCache.LJIIIIZZ;
        synchronized (linkedHashMap) {
            Set<String> setKeySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "mJsRuntimeMap.keys");
            BdpPool.execute(new ALambdaS842S0100000_11(linkedHashMap.remove(CollectionsKt___CollectionsKt.first(setKeySet)), 416));
        }
    }

    @JvmStatic
    public static final void LIZIZ(int i, BaseBundleModel baseBundleModel) {
        if (i != 1) {
            if (i != 2) {
                LIZ.LJFF(baseBundleModel, false);
                LIZIZ.LJI(baseBundleModel, false);
                return;
            } else {
                LIZIZ.LJI(baseBundleModel, true);
                return;
            }
        }
        LIZ.LJFF(baseBundleModel, true);
    }

    @JvmStatic
    public static final TMGRuntime LJ(MiniAppFileDao miniAppFileDao, Context context, BaseBundleModel baseBundle, GameEngineType engineType, boolean z, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        if (z2) {
            LIZ.getClass();
            NormalGameRuntimeCache.LJ.set(true);
            return LIZIZ.LJIIJJI(miniAppFileDao, context, baseBundle, engineType, z);
        }
        LIZIZ.getClass();
        UnityGameRuntimeCache.LIZLLL.set(true);
        NormalGameRuntimeCache normalGameRuntimeCache = LIZ;
        normalGameRuntimeCache.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("engineType: ");
        sb.append(engineType.getType());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fileDao:");
        sb2.append(miniAppFileDao);
        sb2.append(" isSc: false");
        BdpLogger.i("NormalGameRuntimeCache", "mgl--- takeJsRuntime bundleVersion:", C473130IaC.LIZ(baseBundle), StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
        NormalGameRuntimeCache.LJ.set(true);
        TMGRuntime tMGRuntimeLJII = normalGameRuntimeCache.LJII(baseBundle);
        if (z) {
            if (tMGRuntimeLJII != null) {
                tMGRuntimeLJII.release();
            }
            return NormalGameRuntimeCache.LIZJ(context, baseBundle, engineType, true);
        }
        if (miniAppFileDao == null) {
            str = "fileDao is null";
        } else {
            str = null;
        }
        int iLIZLLL = normalGameRuntimeCache.LIZLLL();
        if (miniAppFileDao != null) {
            String str2 = miniAppFileDao.cachePkgId;
            LinkedHashMap<String, TMGRuntime> linkedHashMap = NormalGameRuntimeCache.LJIIIIZZ;
            synchronized (linkedHashMap) {
                TMGRuntime tMGRuntimeRemove = linkedHashMap.remove(str2);
                if (tMGRuntimeRemove == null) {
                    str = "no matched predefine runtime";
                } else {
                    Event errorEvent = tMGRuntimeRemove.getErrorEvent();
                    if (errorEvent != null) {
                        tMGRuntimeRemove.logError("NormalGameRuntimeCache", "#takeJsRuntime (return: map cache has error)", errorEvent);
                        str = "predefine runtime has error";
                        tMGRuntimeRemove.release();
                    } else if (!NormalGameRuntimeCache.LIZ.LIZ(tMGRuntimeRemove, baseBundle)) {
                        tMGRuntimeRemove.logError("NormalGameRuntimeCache", "#takeJsRuntime (return: baseBundle version not match)");
                        str = "predefine runtime baseBundle not match";
                        tMGRuntimeRemove.release();
                    } else {
                        if (tMGRuntimeRemove.LIZ == engineType) {
                            BdpPool.execute(new ALambdaS842S0100000_11(tMGRuntimeLJII, 417));
                            tMGRuntimeRemove.bindMiniFileDao(miniAppFileDao);
                            tMGRuntimeRemove.LJJIFFI = iLIZLLL;
                            BdpLogger.i("NormalGameRuntimeCache", "mgl--- takeJsRuntime (return predefineJsRuntime) success");
                            return tMGRuntimeRemove;
                        }
                        str = "runtime engineType not match";
                    }
                }
            }
        }
        if (tMGRuntimeLJII != null) {
            if (tMGRuntimeLJII.LIZ == engineType) {
                Event errorEvent2 = tMGRuntimeLJII.getErrorEvent();
                if (errorEvent2 != null) {
                    tMGRuntimeLJII.logError("NormalGameRuntimeCache", "#takeJsRuntime (return: cache has error)", errorEvent2);
                } else {
                    BdpLogger.i("NormalGameRuntimeCache", "mgl--- takeJsRuntime (return IdleJsRuntime) success");
                    tMGRuntimeLJII.LJJI = str;
                    tMGRuntimeLJII.LJJIFFI = iLIZLLL;
                    return tMGRuntimeLJII;
                }
            }
            tMGRuntimeLJII.release();
        }
        TMGRuntime tMGRuntimeLIZJ = NormalGameRuntimeCache.LIZJ(context, baseBundle, engineType, false);
        tMGRuntimeLIZJ.LJJI = str;
        tMGRuntimeLIZJ.LJJIFFI = iLIZLLL;
        return tMGRuntimeLIZJ;
    }
}

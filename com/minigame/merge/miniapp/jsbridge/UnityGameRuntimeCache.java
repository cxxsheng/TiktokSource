package com.minigame.merge.miniapp.jsbridge;

import X.C472410IXs;
import X.C473130IaC;
import android.app.Application;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS101S0210000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityGameRuntimeCache {
    public static TMGRuntime LIZIZ;
    public static final UnityGameRuntimeCache LIZ = new UnityGameRuntimeCache();
    public static final Object LIZJ = new Object();
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static boolean LJ = true;
    public static final Object LJFF = new Object();
    public static final Object LJI = new Object();
    public static final LinkedHashMap<String, TMGRuntime> LJII = new LinkedHashMap<>(0, 0.75f, true);
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(344));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(340));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(341));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(343));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(339));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(342));

    public final void LIZIZ() {
        BdpPool.execute((UnityGameRuntimeCache$clearJsRuntimeCache$1) new Function0<Unit>() { // from class: com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache$clearJsRuntimeCache$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                BdpLogger.i("UnityGameRuntimeCache", "clear JsRuntimeCache start");
                TMGRuntime tMGRuntimeLJIIJ = UnityGameRuntimeCache.LIZ.LJIIJ(null);
                if (tMGRuntimeLJIIJ != null) {
                    tMGRuntimeLJIIJ.release();
                }
                LinkedHashMap<String, TMGRuntime> linkedHashMap = UnityGameRuntimeCache.LJII;
                synchronized (linkedHashMap) {
                    Iterator<TMGRuntime> it = linkedHashMap.values().iterator();
                    while (it.hasNext()) {
                        it.next().release();
                    }
                    UnityGameRuntimeCache.LJII.clear();
                }
                BdpLogger.i("UnityGameRuntimeCache", "clear JsRuntimeCache end");
                return Unit.INSTANCE;
            }
        });
    }

    public final int LJ() {
        int size;
        LinkedHashMap<String, TMGRuntime> linkedHashMap = LJII;
        synchronized (linkedHashMap) {
            size = linkedHashMap.size();
        }
        return size;
    }

    public final void LJIIIZ() {
        LinkedHashMap<String, TMGRuntime> linkedHashMap = LJII;
        synchronized (linkedHashMap) {
            Set<String> setKeySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "mJsRuntimeMap.keys");
            BdpPool.execute(new ALambdaS842S0100000_11(linkedHashMap.remove(CollectionsKt___CollectionsKt.first(setKeySet)), 418));
        }
    }

    public static String LJFF(MiniAppMetaInfo miniAppMetaInfo) {
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        Intrinsics.checkNotNull(miniAppMetaInfo);
        int engineCode = iBdpScGameService.getEngineCode(miniAppMetaInfo);
        if (engineCode != 1001 && engineCode != 1002) {
            if (engineCode != 2001) {
                if (engineCode != 3001) {
                    if (engineCode != 4001) {
                        if (engineCode != 5001) {
                            return LiveAudienceAvatarConfig.DEFAULT;
                        }
                        return "GodotWebGL";
                    }
                    return "UnrealEngine";
                }
                return "UnityWebGL";
            }
            return "UnityInstantGame";
        }
        return "Unity";
    }

    public final TMGRuntime LJIIJ(BaseBundleModel baseBundleModel) {
        BdpLogger.i("UnityGameRuntimeCache", "#takeIdleJsRuntime");
        synchronized (LIZJ) {
            TMGRuntime tMGRuntime = LIZIZ;
            if (tMGRuntime != null && baseBundleModel != null && !LIZ.LIZ(tMGRuntime, baseBundleModel)) {
                tMGRuntime.release();
                LIZIZ = null;
                return null;
            }
            LIZIZ = null;
            return tMGRuntime;
        }
    }

    public final TMGRuntime LIZJ(BaseBundleModel baseBundleModel) {
        BaseBundleModel baseBundleModelLIZJ = baseBundleModel;
        BdpLogger.i("UnityGameRuntimeCache", "#createIdleJsc");
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (baseBundleModelLIZJ == null) {
            MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            miniAppBaseBundleManager.getClass();
            baseBundleModelLIZJ = MiniAppBaseBundleManager.LIZJ(context, false);
        }
        GameEngineType unityWebGLEngineType = ((BdpUnityGameSdkService) BdpManager.getInst().getService(BdpUnityGameSdkService.class)).getUnityWebGLEngineType();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return LIZLLL(context, baseBundleModelLIZJ, unityWebGLEngineType, false, true, "UnityWebGL");
    }

    public final void LJII(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadUnityPackage (start) schema=");
        sb.append(schemaInfo);
        BdpLogger.i("UnityGameRuntimeCache", StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.lock(LJI);
        chainCreate.join(new ALambdaS948S0100000_11(schemaInfo, 434)).map(new ALambdaS948S0100000_11(schemaInfo, 435)).start();
    }

    public final void LJIIIIZZ(BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        if (LIZLLL.get()) {
            return;
        }
        if (LIZIZ != null) {
            LJI(baseBundle, false);
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap<String, TMGRuntime> linkedHashMap = LJII;
        synchronized (linkedHashMap) {
            Iterator<Map.Entry<String, TMGRuntime>> it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                TMGRuntime value = it.next().getValue();
                Intrinsics.checkNotNullExpressionValue(value, "entry.next().value");
                TMGRuntime tMGRuntime = value;
                if (!LIZ.LIZ(tMGRuntime, baseBundle)) {
                    it.remove();
                    MiniAppFileDao miniAppFileDao = tMGRuntime.LJIL;
                    if (miniAppFileDao != null) {
                        arrayList.add(miniAppFileDao);
                    }
                    tMGRuntime.release();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fileDao:");
                    sb.append(arrayList);
                    BdpLogger.i("UnityGameRuntimeCache", "mgl--- refreshJscByBaseBundle release pdfJsc bundleVersion:", C473130IaC.LIZ(baseBundle), StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final boolean LIZ(TMGRuntime tMGRuntime, BaseBundleModel baseBundleModel) {
        return Intrinsics.areEqual(C473130IaC.LIZ(tMGRuntime.baseBundle), C473130IaC.LIZ(baseBundleModel));
    }

    public final void LJI(BaseBundleModel baseBundleModel, boolean z) {
        long j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadIdleJsc force:");
        sb.append(z);
        int iPreloadUnityNewProcessDelayTime = 0;
        BdpLogger.i("UnityGameRuntimeCache", StringBuilderCache.release(sb));
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        if (iBdpScGameService != null && iBdpScGameService.isPreloadUnityJsWrapper()) {
            Chain<Object> chainCreate = Chain.Companion.create();
            if (z) {
                j = 0;
            } else {
                IBdpScGameService iBdpScGameService2 = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
                if (iBdpScGameService2 != null) {
                    iPreloadUnityNewProcessDelayTime = iBdpScGameService2.preloadUnityNewProcessDelayTime();
                }
                j = iPreloadUnityNewProcessDelayTime;
            }
            chainCreate.postOnCPU(j);
            chainCreate.map(new ALambdaS948S0100000_11(baseBundleModel, 433)).start();
        }
    }

    public final TMGRuntime LJIIJJI(MiniAppFileDao miniAppFileDao, Context context, BaseBundleModel baseBundle, GameEngineType engineType, boolean z) {
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("engineType: ");
        sb.append(engineType.getType());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fileDao:");
        sb2.append(miniAppFileDao);
        sb2.append(" isSc: true");
        BdpLogger.i("UnityGameRuntimeCache", "mgl--- takeJsRuntime bundleVersion:", C473130IaC.LIZ(baseBundle), StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
        String strLJFF = "UnityWebGL";
        LIZLLL.set(true);
        TMGRuntime tMGRuntimeLJIIJ = LJIIJ(baseBundle);
        if (z) {
            if (tMGRuntimeLJIIJ != null) {
                tMGRuntimeLJIIJ.release();
            }
            return LIZLLL(context, baseBundle, engineType, true, false, "UnityWebGL");
        }
        if (miniAppFileDao == null) {
            strRelease = "fileDao is null";
        } else {
            strRelease = null;
        }
        int iLJ = LJ();
        if (miniAppFileDao != null) {
            String str = miniAppFileDao.cachePkgId;
            LinkedHashMap<String, TMGRuntime> linkedHashMap = LJII;
            synchronized (linkedHashMap) {
                UnityGameRuntimeCache unityGameRuntimeCache = LIZ;
                strLJFF = LJFF(miniAppFileDao.metaInfo);
                TMGRuntime tMGRuntimeRemove = linkedHashMap.remove(str);
                if (tMGRuntimeRemove == null) {
                    strRelease = "no matched predefine runtime";
                } else {
                    Event errorEvent = tMGRuntimeRemove.getErrorEvent();
                    if (errorEvent != null) {
                        tMGRuntimeRemove.logError("UnityGameRuntimeCache", "#takeJsRuntime (return: map cache has error)", errorEvent);
                        strRelease = "predefine runtime has error";
                        tMGRuntimeRemove.release();
                    } else if (!unityGameRuntimeCache.LIZ(tMGRuntimeRemove, baseBundle)) {
                        tMGRuntimeRemove.logError("UnityGameRuntimeCache", "#takeJsRuntime (return: baseBundle version not match)");
                        strRelease = "predefine runtime baseBundle not match";
                        tMGRuntimeRemove.release();
                    } else if (tMGRuntimeRemove.LIZ == engineType) {
                        if (!Intrinsics.areEqual(tMGRuntimeRemove.LJ, strLJFF)) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("runtime gameEngineType not match, current: ");
                            sb3.append(tMGRuntimeRemove.LJ);
                            sb3.append(", expect: ");
                            sb3.append(strLJFF);
                            strRelease = StringBuilderCache.release(sb3);
                            tMGRuntimeRemove.release();
                        } else {
                            BdpPool.execute(new ALambdaS842S0100000_11(tMGRuntimeLJIIJ, 419));
                            tMGRuntimeRemove.bindMiniFileDao(miniAppFileDao);
                            tMGRuntimeRemove.LJJIFFI = iLJ;
                            BdpLogger.i("UnityGameRuntimeCache", "mgl--- takeJsRuntime (return predefineJsRuntime) success");
                            return tMGRuntimeRemove;
                        }
                    } else {
                        strRelease = "runtime engineType not match";
                    }
                }
            }
        }
        if (tMGRuntimeLJIIJ != null) {
            if (tMGRuntimeLJIIJ.LIZ == engineType && Intrinsics.areEqual(tMGRuntimeLJIIJ.LJ, strLJFF)) {
                Event errorEvent2 = tMGRuntimeLJIIJ.getErrorEvent();
                if (errorEvent2 != null) {
                    tMGRuntimeLJIIJ.logError("UnityGameRuntimeCache", "#takeJsRuntime (return: cache has error)", errorEvent2);
                } else {
                    BdpLogger.i("UnityGameRuntimeCache", "mgl--- takeJsRuntime (return IdleJsRuntime) success");
                    tMGRuntimeLJIIJ.LJJI = strRelease;
                    tMGRuntimeLJIIJ.LJJIFFI = iLJ;
                    return tMGRuntimeLJIIJ;
                }
            }
            tMGRuntimeLJIIJ.release();
        }
        TMGRuntime tMGRuntimeLIZLLL = LIZLLL(context, baseBundle, engineType, false, false, strLJFF);
        tMGRuntimeLIZLLL.LJJI = strRelease;
        tMGRuntimeLIZLLL.LJJIFFI = iLJ;
        return tMGRuntimeLIZLLL;
    }

    @JvmStatic
    public static final TMGRuntime LIZLLL(Context context, BaseBundleModel baseBundleModel, GameEngineType gameEngineType, boolean z, boolean z2, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createRuntime bundleVersion:");
        sb.append(C473130IaC.LIZ(baseBundleModel));
        BdpLogger.i("UnityGameRuntimeCache", StringBuilderCache.release(sb));
        Lazy<Boolean> lazy = TMGRuntime.LJJIJ;
        TMGRuntime tMGRuntimeLIZ = C472410IXs.LIZ(context, baseBundleModel, gameEngineType, z, true, false, str);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.join(new ALambdaS948S0100000_11(tMGRuntimeLIZ, 427)).map(new ALambdaS948S0100000_11(tMGRuntimeLIZ, 428)).map(new ALambdaS101S0210000_11(z2, context, tMGRuntimeLIZ, 6)).certain(new ALambdaS998S0100000_11(tMGRuntimeLIZ, 38)).start();
        return tMGRuntimeLIZ;
    }
}

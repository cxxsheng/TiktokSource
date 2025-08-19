package com.ss.android.ugc.aweme.property;

import X.C2315251FdA;
import X.C2315261FdB;
import X.C2316561FfH;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.CleanModelByDBAB;
import com.ss.android.ugc.aweme.setting.CKResourceDownloaderFastMode;
import com.ss.android.ugc.aweme.setting.CKResourceEnableRemoteAsset;
import com.ss.android.ugc.aweme.setting.CKResourceEnableUnzipOpt;
import com.ss.android.ugc.aweme.setting.CKResourceHookRequirements;
import com.ss.android.ugc.aweme.setting.EPEnableFetchDeleteInvalidEffect;
import com.ss.android.ugc.aweme.setting.EPLruConcurrentFix;
import com.ss.android.ugc.aweme.setting.EpEffectIconDownloadURLNotJoinSwitch;
import com.ss.ugc.android.ckresource.CkABConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

@ABKey("effect_file_cache_opti_config")
/* loaded from: classes47.dex */
public final class EffectFileCacheOptiConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(559));
    public static final boolean LIZIZ = LIZIZ(1);
    public static final boolean LIZJ = LIZIZ(4);
    public static final boolean LIZLLL = LIZIZ(2);

    @JvmStatic
    public static final void LIZ() {
        EpABConfig epABConfig = EpABConfig.INSTANCE;
        boolean zLIZ = ToolRecordUnifyDeleteEffectFile.LIZ(4);
        epABConfig.getClass();
        EpABConfig.LJIIIIZZ = zLIZ;
        epABConfig.setCheckMemory(LIZIZ);
        epABConfig.setCheckLite(LIZLLL);
        epABConfig.setCheckLiteRelease(LIZJ);
        epABConfig.setReadyBlockEpReadDavCache(true);
        epABConfig.setReadyLiteSkipLru(true);
        epABConfig.setDiskLruOptimize(true);
        C2315251FdA.LJJ = true;
        C2315251FdA.LJIL = false;
        C2315251FdA.LJJI = true;
        C2315251FdA.LJJIFFI = true;
        EpABConfig.LJIIIZ = true;
        C2315251FdA.LJJII = EPLruConcurrentFix.isEnabled();
        EpABConfig.LJIIJ = EpEffectIconDownloadURLNotJoinSwitch.INSTANCE.isOpen();
        boolean updateDBData = CleanModelByDBAB.LIZ().getUpdateDBData();
        CkABConfig.INSTANCE.getClass();
        CkABConfig.LIZJ = updateDBData;
        EpABConfig.LJIIJJI = EPEnableFetchDeleteInvalidEffect.isEnabled();
        EpABConfig.LJIIL = CKResourceEnableRemoteAsset.isEnabled();
        CKResourceHookRequirements cKResourceHookRequirements = CKResourceHookRequirements.INSTANCE;
        EpABConfig.LJIILJJIL = cKResourceHookRequirements.getConfig().getEnable();
        List<String> value = ArraysKt___ArraysKt.toList(cKResourceHookRequirements.getConfig().getModelNames());
        Intrinsics.checkNotNullParameter(value, "value");
        C2315261FdB.LIZJ = value;
        C2316561FfH.LJIIJ = EffectPreloadConfig.LIZ().getEnable();
        EpABConfig.LJII = ((Boolean) EnableEffectReadyCheckSkipLru.LIZ.getValue()).booleanValue();
        CKResourceDownloaderFastMode cKResourceDownloaderFastMode = CKResourceDownloaderFastMode.INSTANCE;
        EpABConfig.LJIILL = cKResourceDownloaderFastMode.getConfig().getEnable();
        EpABConfig.LJIILLIIL = cKResourceDownloaderFastMode.getConfig().getThreadPoolSize();
        EpABConfig.LJIILIIL = CKResourceEnableUnzipOpt.isEnabled();
    }

    public static boolean LIZIZ(int i) {
        if ((i & ((Number) LIZ.getValue()).intValue()) != 0) {
            return true;
        }
        return false;
    }
}

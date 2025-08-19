package com.ss.android.ugc.aweme.net;

import X.C1887070z66;
import X.C1887670z74;
import X.C1890240zBD;
import X.C1890510zBe;
import X.C1890580zBl;
import X.C1890930zCK;
import X.C1891500zDF;
import X.C1891550zDK;
import X.C1891560zDL;
import X.C1891680zDX;
import X.C1891790zDi;
import X.C1891800zDj;
import X.C1891810zDk;
import X.C1891840zDn;
import X.C1892070zEA;
import X.C1892130zEG;
import X.C1892520zEt;
import X.C1893840zH1;
import X.C1IV6;
import X.C218800m7;
import X.C2231721CGh;
import X.C2355521H2l;
import X.InterfaceC1894290zHk;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.config.ILightenConfigOutService;
import com.bytedance.lighten.core.executor.ExecutorSupplierConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.ss.android.ugc.aweme.experiment.FrescoInitOpt;
import com.ss.android.ugc.aweme.image.ABDiskCacheEvictRatio;
import com.ss.android.ugc.aweme.image.LightenConfigSetting;
import com.ss.android.ugc.aweme.image.LightenInitConfig;
import com.ss.android.ugc.aweme.image.experiment.ABBigImgMemoryCache;
import com.ss.android.ugc.aweme.image.experiment.ABDefaultBitmapConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoBitmapConfigFix;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoCacheKeyOptConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoDefaultResizeOption;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoDisableSharpForNonScreenRequest;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoFadeDurationConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoFixHardwareBitmapCopyOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoGlobalSharpConfigOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoImageRequestOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoLazyInit;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoLazyInitBigImageOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoMaxEntrySizeOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestDedupOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestPriorityOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoReuseMemoryCacheOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoSecurityTag;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoUseInternalNetworkRequest;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoWriteDiskCallbackOpt;
import com.ss.android.ugc.aweme.image.experiment.ABHeifBitmapOpt;
import com.ss.android.ugc.aweme.image.experiment.ABHeifUrlReplace;
import com.ss.android.ugc.aweme.image.experiment.ABIgnoreCacheOnlyFirst;
import com.ss.android.ugc.aweme.image.experiment.ABLocalVideoThumbnailOpt;
import com.ss.android.ugc.aweme.image.experiment.ABMaxMemoryCacheSize;
import com.ss.android.ugc.aweme.image.experiment.ABNewHeifBitmapOpt;
import com.ss.android.ugc.aweme.image.experiment.ABSrBitmapCacheOpt;
import com.ss.android.ugc.aweme.image.experiment.BitmapOptPrefetchCacheExp;
import com.ss.android.ugc.aweme.image.experiment.BitmapSplitPrefetchCacheExp;
import com.ss.android.ugc.aweme.image.experiment.FrescoCacheKeyOptConfig;
import com.ss.android.ugc.aweme.image.experiment.FrescoFadeDurationConfig;
import com.ss.android.ugc.aweme.image.experiment.PictureIVVicAB;
import com.ss.android.ugc.aweme.image.experiment.PictureIVVicThreadsAB;
import com.ss.android.ugc.aweme.image.experiment.PictureSrScaleLowerAB;
import com.ss.android.ugc.aweme.image.experiment.PrefetchBitmapMaxCacheEntriesExp;
import com.ss.android.ugc.aweme.image.experiment.PrefetchBitmapMaxCacheSizeExp;
import com.ss.android.ugc.aweme.image.experiment.PrefetchBitmapMaxEvictionQueueSizeExp;
import com.ss.android.ugc.aweme.image.experiment.SrBitmapPostCacheExp;
import com.ss.android.ugc.aweme.image.experiment.SrBitmapPreCacheExp;
import com.ss.android.ugc.aweme.image.experiment.bugfix.ABLightenCustomCacheDownloadBugfix;
import com.ss.android.ugc.aweme.image.experiment.bugfix.ABLightenDownloadAnrFix;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LightenConfigService implements ILightenConfigOutService {
    public static volatile LightenConfigService LIZ;

    public static LightenConfigService LIZIZ() {
        if (LIZ == null) {
            synchronized (LightenConfigService.class) {
                if (LIZ == null) {
                    LIZ = new LightenConfigService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJIIJ() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJIIZ() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJIJIIJI() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJJJZ() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJJJZI() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJLI() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJLIIIJ() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJLIIIJJIZ() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJLIIIJL() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJZZIII() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJL() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJLIIIL() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LIZLLL() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJJLIIL() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final void LJJLIL() {
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final C1892130zEG LJIILLIIL() {
        return new C1892130zEG();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJI() {
        return BitmapSplitPrefetchCacheExp.LIZ();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final ExecutorSupplierConfig LJJLIIIJLJLI() {
        return C1IV6.LIZ();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJLJLI() {
        return ABFrescoLazyInit.LIZ();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJ() {
        return ABManager.getInstance().getIntValue(true, "image_oom_opt", 31744, 2);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJI() {
        return ((Number) PictureIVVicThreadsAB.LIZ.getValue()).intValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJIIIZ() {
        return ((C1891840zDn) ABFrescoImageRequestOpt.LIZIZ.getValue()).LIZ();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJIIJ() {
        return ((Boolean) PictureSrScaleLowerAB.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJIIJJI() {
        int i = C218800m7.LIZ;
        int i2 = C218800m7.LIZ;
        if (i2 > 0) {
            return i2;
        }
        return 0;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJIILIIL() {
        return ((Boolean) ABFrescoBitmapConfigFix.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJIILL() {
        return ABManager.getInstance().getBooleanValue(true, "fresco_cache_key_only_path", 31744, true);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJIL() {
        return ((Boolean) PictureIVVicAB.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJIFFI() {
        if (ABDefaultBitmapConfig.LIZ() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJII() {
        return ((Boolean) ABFrescoDisableSharpForNonScreenRequest.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJIIJZLJL() {
        return ((Boolean) ABFrescoFixHardwareBitmapCopyOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJIJIL() {
        return ABManager.getInstance().getBooleanValue(true, "load_bitmap_without_copy", 31744, false);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJIJL() {
        return ((Boolean) ABFrescoWriteDiskCallbackOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJIL() {
        return ((Boolean) ABFrescoSecurityTag.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJIZ() {
        return ((Boolean) ABHeifBitmapOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJJ() {
        return ((Boolean) ABFrescoRequestDedupOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJJIL() {
        return ((Boolean) ABLocalVideoThumbnailOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJJJ() {
        return ABManager.getInstance().getBooleanValue(true, "lighten_memory_leak_fix", 31744, true);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJJJJIZL() {
        if (ABFrescoMaxEntrySizeOpt.LIZ() > 0) {
            return ABFrescoMaxEntrySizeOpt.LIZ();
        }
        return 0;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJJJJL() {
        return ((Boolean) BitmapOptPrefetchCacheExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final float LJJJJL() {
        return ((C1891810zDk) ABDiskCacheEvictRatio.LIZIZ.getValue()).LIZIZ();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJJJLI() {
        return ABManager.getInstance().getBooleanValue(true, "fresco_cache_key_without_host", 31744, true);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJJJLL() {
        return ((LightenInitConfig) LightenConfigSetting.LIZIZ.getValue()).getEnableLimitBitmapMonitor();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJJLL() {
        return ((Boolean) ABNewHeifBitmapOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJJZ() {
        return ABManager.getInstance().getBooleanValue(true, "fresco_heic_use_system_api_first", 31744, false);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJJL() {
        if (PrefetchBitmapMaxCacheEntriesExp.LIZ() > 0) {
            return PrefetchBitmapMaxCacheEntriesExp.LIZ();
        }
        return 0;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJLIIIIJ() {
        return ABManager.getInstance().getBooleanValue(true, "lighten_bugfix", 31744, true);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final File LJJLIIIJILLIZJL() {
        if (FrescoInitOpt.LIZ()) {
            return C2231721CGh.LJII();
        }
        return C2231721CGh.LJI();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJLIIIJJI() {
        return ABManager.getInstance().getBooleanValue(true, "fresco_fade_duration_bugfix", 31744, true);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJLIIIJLLLLLLLZ() {
        return ((Boolean) ABLightenDownloadAnrFix.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJLIIJ() {
        return ABManager.getInstance().getBooleanValue(true, "split_image_memory_cache", 31744, false);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJJLJ() {
        return ((Number) ABLightenCustomCacheDownloadBugfix.LIZ.getValue()).intValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final List<C1890240zBD> LJJLL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1890930zCK.LIZLLL);
        return arrayList;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJLI() {
        return ((Boolean) ABFrescoReuseMemoryCacheOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJLIIL() {
        return ((Boolean) ABFrescoDefaultResizeOption.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean isAnimatedHeifIndividualCacheEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "animated_heif_individual_cache", 31744, false);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final Bitmap.Config LIZ() {
        int iLIZ = ABDefaultBitmapConfig.LIZ();
        if (iLIZ == 0) {
            return Bitmap.Config.RGB_565;
        }
        if (iLIZ == 1) {
            return Bitmap.Config.ARGB_8888;
        }
        return null;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final long LIZJ() {
        return ((C1891790zDi) ABBigImgMemoryCache.LIZIZ.getValue()).LIZIZ() * 1024;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final C1891500zDF LJII() {
        C1891500zDF c1891500zDF = C1891550zDK.LIZ;
        Intrinsics.checkNotNullExpressionValue(c1891500zDF, "getInstance(...)");
        if (!((Boolean) ABFrescoUseInternalNetworkRequest.LIZ.getValue()).booleanValue()) {
            return c1891500zDF;
        }
        return null;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final long LJIIL() {
        if (FrescoInitOpt.LIZ()) {
            C2231721CGh.LJII();
        } else {
            C2231721CGh.LJI();
        }
        C1892070zEA c1892070zEA = C1892070zEA.a;
        return C1893840zH1.LJIIIIZZ(C1892070zEA.LIZIZ());
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final Map<String, C1890510zBe> LJIIZILJ() {
        File fileLJI;
        if (FrescoInitOpt.LIZ()) {
            fileLJI = C2231721CGh.LJII();
        } else {
            fileLJI = C2231721CGh.LJI();
        }
        return C1893840zH1.LIZIZ(fileLJI);
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJIJ() {
        LightenInitConfig lightenInitConfig = (LightenInitConfig) LightenConfigSetting.LIZIZ.getValue();
        if (lightenInitConfig.getEnableLimitBitmapMonitor()) {
            return lightenInitConfig.getLimitRamSize();
        }
        return 0;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJIJJ() {
        Boolean wasImmediate = ((FrescoFadeDurationConfig) ABFrescoFadeDurationConfig.LIZIZ.getValue()).getWasImmediate();
        if (wasImmediate != null) {
            return wasImmediate.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final ImagePiplinePriority LJJ() {
        return ImagePiplinePriority.convertToPriority(((C1891560zDL) ABFrescoRequestPriorityOpt.LIZIZ.getValue()).LIZ());
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final InterfaceC1894290zHk LJJIII() {
        if (ABManager.getInstance().getBooleanValue(true, "lighten_bugfix", 31744, true)) {
            return new C1892520zEt();
        }
        return new C2355521H2l();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final long LJJIIZI() {
        C1891800zDj c1891800zDj = (C1891800zDj) ABMaxMemoryCacheSize.LIZIZ.getValue();
        if (c1891800zDj.LIZJ() > 0.0f) {
            return C1893840zH1.LJIIJ(c1891800zDj.LIZJ());
        }
        return 0L;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final C1887070z66 LJJIJ() {
        C1887670z74 c1887670z74 = (C1887670z74) ABFrescoGlobalSharpConfigOpt.LIZIZ.getValue();
        if (c1887670z74 != null && Intrinsics.areEqual(c1887670z74.LIZIZ(), Boolean.TRUE)) {
            return c1887670z74.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJJIJIIJIL() {
        LightenInitConfig lightenInitConfig = (LightenInitConfig) LightenConfigSetting.LIZIZ.getValue();
        if (lightenInitConfig.getEnableLimitBitmapMonitor()) {
            return lightenInitConfig.getLimitBitmapContrast();
        }
        return 0;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJJIJLIJ() {
        LightenInitConfig lightenInitConfig = (LightenInitConfig) LightenConfigSetting.LIZIZ.getValue();
        if (lightenInitConfig.getEnableLimitBitmapMonitor()) {
            return lightenInitConfig.getLimitFileSize();
        }
        return 0;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJJJI() {
        if (BitmapSplitPrefetchCacheExp.LIZ() && PrefetchBitmapMaxCacheSizeExp.LIZ() > 0.0f) {
            return (int) C1893840zH1.LJII(PrefetchBitmapMaxCacheSizeExp.LIZ(), getContext());
        }
        return 0;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJJJI() {
        if (((Boolean) ABSrBitmapCacheOpt.LIZ.getValue()).booleanValue()) {
            return ((Boolean) SrBitmapPreCacheExp.LIZ.getValue()).booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final long LJJJLZIJ() {
        C1891790zDi c1891790zDi = (C1891790zDi) ABBigImgMemoryCache.LIZIZ.getValue();
        return C1893840zH1.LJII(c1891790zDi.LIZ(), getContext());
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJJZ() {
        if (((Boolean) ABSrBitmapCacheOpt.LIZ.getValue()).booleanValue()) {
            return ((Boolean) SrBitmapPostCacheExp.LIZ.getValue()).booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final int LJJZZI() {
        if (BitmapSplitPrefetchCacheExp.LIZ() && PrefetchBitmapMaxEvictionQueueSizeExp.LIZ() > 0.0f) {
            return (int) C1893840zH1.LJII(PrefetchBitmapMaxEvictionQueueSizeExp.LIZ(), getContext());
        }
        return 0;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final boolean LJFF() {
        if (((Boolean) ABFrescoLazyInitBigImageOpt.LIZ.getValue()).booleanValue()) {
            ImagePipelineFactory.getInstance().setBigImgSizeLimit(LIZJ());
        }
        return ((C1891790zDi) ABBigImgMemoryCache.LIZIZ.getValue()).LIZJ();
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final String[] LJIIIIZZ() {
        try {
            String[] strArr = (String[]) SettingsManager.getInstance().getValue("aweme_fresco_cache_key_without_host_safehost_fields", String[].class);
            String[] strArrLIZIZ = ABIgnoreCacheOnlyFirst.LIZ().LIZIZ();
            if (strArr != null && strArrLIZIZ != null) {
                return (String[]) ArraysKt___ArraysJvmKt.plus((Object[]) strArr, (Object[]) strArrLIZIZ);
            }
            return strArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.LightenConfigService", "getCacheNoHostAllowlist", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final long LJIJJLI() {
        C1891800zDj c1891800zDj = (C1891800zDj) ABMaxMemoryCacheSize.LIZIZ.getValue();
        if (c1891800zDj.LIZ() > 0.0f) {
            return C1893840zH1.LJII(c1891800zDj.LIZ(), getContext());
        }
        return 0L;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final long LJJJJJ() {
        C1891800zDj c1891800zDj = (C1891800zDj) ABMaxMemoryCacheSize.LIZIZ.getValue();
        if (c1891800zDj.LIZIZ() > 0.0f) {
            return C1893840zH1.LJII(c1891800zDj.LIZIZ(), getContext());
        }
        return 0L;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final C1891680zDX LJIILJJIL() {
        boolean zBooleanValue;
        if (Intrinsics.areEqual(ABHeifUrlReplace.LIZ().getEnable(), Boolean.TRUE)) {
            C1891680zDX c1891680zDX = new C1891680zDX();
            Boolean enable = ABHeifUrlReplace.LIZ().getEnable();
            if (enable != null) {
                zBooleanValue = enable.booleanValue();
            } else {
                zBooleanValue = false;
            }
            c1891680zDX.LIZ = zBooleanValue;
            c1891680zDX.LIZIZ = ABHeifUrlReplace.LIZ().getExtension();
            c1891680zDX.LIZJ = ABHeifUrlReplace.LIZ().getImageTemplates();
            c1891680zDX.LIZLLL = ABHeifUrlReplace.LIZ().getReplacedExtensions();
            return c1891680zDX;
        }
        return null;
    }

    @Override // com.bytedance.lighten.core.config.ILightenConfigOutService
    public final C1890580zBl LJIJI() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        FrescoCacheKeyOptConfig frescoCacheKeyOptConfig = (FrescoCacheKeyOptConfig) ABFrescoCacheKeyOptConfig.LIZIZ.getValue();
        if (Intrinsics.areEqual(frescoCacheKeyOptConfig.getEnable(), Boolean.TRUE)) {
            C1890580zBl c1890580zBl = new C1890580zBl();
            Boolean ignoreResizeOption = frescoCacheKeyOptConfig.getIgnoreResizeOption();
            if (ignoreResizeOption != null) {
                ignoreResizeOption.booleanValue();
            }
            Boolean ignoreRotationOptions = frescoCacheKeyOptConfig.getIgnoreRotationOptions();
            boolean zBooleanValue3 = false;
            if (ignoreRotationOptions != null) {
                zBooleanValue = ignoreRotationOptions.booleanValue();
            } else {
                zBooleanValue = false;
            }
            c1890580zBl.LIZ = zBooleanValue;
            Boolean ignoreCallerContext = frescoCacheKeyOptConfig.getIgnoreCallerContext();
            if (ignoreCallerContext != null) {
                ignoreCallerContext.booleanValue();
            }
            Boolean ignoreHttpScheme = frescoCacheKeyOptConfig.getIgnoreHttpScheme();
            if (ignoreHttpScheme != null) {
                zBooleanValue2 = ignoreHttpScheme.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            c1890580zBl.LIZIZ = zBooleanValue2;
            Boolean ignoreSuffix = frescoCacheKeyOptConfig.getIgnoreSuffix();
            if (ignoreSuffix != null) {
                ignoreSuffix.booleanValue();
            }
            Boolean optBitmapCacheKey = frescoCacheKeyOptConfig.getOptBitmapCacheKey();
            if (optBitmapCacheKey != null) {
                zBooleanValue3 = optBitmapCacheKey.booleanValue();
            }
            c1890580zBl.LIZJ = zBooleanValue3;
            return c1890580zBl;
        }
        return null;
    }
}

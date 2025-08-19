package com.bytedance.lighten.loader;

import X.AbstractC1888610z8a;
import X.C0X3E;
import X.C1278410jGO;
import X.C1886940z5t;
import X.C1887000z5z;
import X.C1888730z8m;
import X.C1889400z9r;
import X.C1889440z9v;
import X.C1889540zA5;
import X.C1890000zAp;
import X.C1890080zAx;
import X.C1890410zBU;
import X.C1890470zBa;
import X.C1890490zBc;
import X.C1890500zBd;
import X.C1890510zBe;
import X.C1890520zBf;
import X.C1890530zBg;
import X.C1890560zBj;
import X.C1890600zBn;
import X.C1890610zBo;
import X.C1890810zC8;
import X.C1890820zC9;
import X.C1891200zCl;
import X.C1891250zCq;
import X.C1894280zHj;
import X.C1IV8;
import X.C1IV9;
import X.InterfaceC1889020z9F;
import X.InterfaceC1889190z9W;
import X.InterfaceC1890590zBm;
import X.InterfaceC1891220zCn;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fresco.heif.HeifDecoder;
import com.bytedance.lighten.core.config.DefaultLightenConfig;
import com.bytedance.lighten.core.config.ILightenConfigOutService;
import com.bytedance.lighten.core.config.ILightenConfigOutServiceKt;
import com.bytedance.lighten.core.executor.ExecutorSupplierConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.common.internal.Supplier;
import com.facebook.common.memory.NoOpMemoryTrimmableRegistry;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ExecutorSupplier;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.decoder.ImageDecoderConfig;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.memory.PoolConfig;
import com.facebook.net.FrescoTTNetFetcher;
import com.fackbook.imagepipeline.IImagePipelineOutService;
import com.optimize.statistics.FrescoMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public class ImagePipelineOutService implements IImagePipelineOutService {
    public static volatile ImagePipelineOutService LIZ;

    public static ImagePipelineOutService LJJJJIZL() {
        if (LIZ == null) {
            synchronized (ImagePipelineOutService.class) {
                if (LIZ == null) {
                    LIZ = new ImagePipelineOutService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final void LJIIIIZZ() {
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final void LJJIIZ() {
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final void LJJIJ() {
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final void LJJJIL() {
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJIIJJI() {
        return Boolean.FALSE;
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJIIL() {
        return Boolean.TRUE;
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJIILL() {
        return Boolean.FALSE;
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJJ() {
        return Boolean.TRUE;
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJJJ() {
        return Boolean.TRUE;
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1890080zAx LJ() {
        return new C1890080zAx();
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Integer LJII() {
        return 0;
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1890410zBU LJJII() {
        return new C1890410zBU();
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Integer LJJIIJ() {
        return 30000;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0zBg] */
    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1890530zBg LJJIJLIJ() {
        return new Supplier<Boolean>() { // from class: X.0zBg
            @Override // com.facebook.common.internal.Supplier
            public final Boolean get() {
                return Boolean.TRUE;
            }
        };
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1890810zC8 LIZIZ() {
        return new C1890810zC8(new C1890820zC9());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJIL() {
        if (DefaultLightenConfig.LJLJI == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(DefaultLightenConfig.LIZ());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJJIJL() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        return Boolean.valueOf(DefaultLightenConfig.LIZ());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJJJI() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        return Boolean.valueOf(DefaultLightenConfig.LIZ());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Context getContext() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        return DefaultLightenConfig.LIZJ();
    }

    public static IImagePipelineOutService LJJJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IImagePipelineOutService.class, false);
        if (serviceFromMap != null) {
            return (IImagePipelineOutService) serviceFromMap;
        }
        return LJJJJIZL();
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Long LIZJ() {
        if (DefaultLightenConfig.LJLJI == null) {
            return 0L;
        }
        Lazy lazy = DefaultLightenConfig.LJJJJL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return Long.valueOf(((Number) lazy.getValue()).longValue());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJFF() {
        if (DefaultLightenConfig.LJLJI == null) {
            return Boolean.TRUE;
        }
        Lazy lazy = DefaultLightenConfig.LJJIJL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return Boolean.valueOf(((Boolean) lazy.getValue()).booleanValue());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJIIIZ() {
        if (DefaultLightenConfig.LJLJI == null) {
            return Boolean.FALSE;
        }
        Lazy lazy = DefaultLightenConfig.LJJJJJL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return Boolean.valueOf(((Boolean) lazy.getValue()).booleanValue());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJIILJJIL() {
        if (DefaultLightenConfig.LJLJI == null) {
            return Boolean.FALSE;
        }
        Lazy lazy = DefaultLightenConfig.LJJJIL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() <= 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJJIII() {
        if (DefaultLightenConfig.LJLJI == null) {
            return Boolean.FALSE;
        }
        Lazy lazy = DefaultLightenConfig.LJJJJIZL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return Boolean.valueOf(((Boolean) lazy.getValue()).booleanValue());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJJIJIIJIL() {
        if (DefaultLightenConfig.LJLJI == null) {
            return Boolean.FALSE;
        }
        Lazy lazy = DefaultLightenConfig.LJJJJZI;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return Boolean.valueOf(((Boolean) lazy.getValue()).booleanValue());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final ImagePipelineFactory LJJIJIL() {
        ILightenConfigOutService iLightenConfigOutServiceLIZ = ILightenConfigOutServiceKt.LIZ();
        if (ILightenConfigOutServiceKt.LIZ() == null || !iLightenConfigOutServiceLIZ.LJJLJLI()) {
            return null;
        }
        return new ImagePipelineFactory(ImagePipelineConfig.getInstance());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Boolean LJJIZ() {
        if (DefaultLightenConfig.LJLJI == null) {
            return Boolean.FALSE;
        }
        Lazy lazy = DefaultLightenConfig.LJJJLIIL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return Boolean.valueOf(((Boolean) lazy.getValue()).booleanValue());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1890490zBc LJJJJ() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        Lazy lazy = DefaultLightenConfig.LJIIIZ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return new C1890490zBc((int) ((Number) lazy.getValue()).longValue());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Bitmap.Config LIZ() {
        if (DefaultLightenConfig.LJLJI == null) {
            return Bitmap.Config.ARGB_8888;
        }
        Lazy lazy = DefaultLightenConfig.LJJJLZIJ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            return Bitmap.Config.ARGB_8888;
        }
        Bitmap.Config config = (Bitmap.Config) DefaultLightenConfig.LIZJ.getValue();
        if (config == null) {
            return Bitmap.Config.ARGB_8888;
        }
        return config;
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1890500zBd LJI() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        ActivityManager activityManager = (ActivityManager) DefaultLightenConfig.LIZJ().getSystemService("activity");
        Lazy lazy = DefaultLightenConfig.LJJLIIIJILLIZJL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return new C1890500zBd(activityManager, ((Number) lazy.getValue()).intValue(), ((Number) DefaultLightenConfig.LJJLIIIJJI.getValue()).intValue(), ((Number) DefaultLightenConfig.LJJLIIIJJIZ.getValue()).intValue());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final InterfaceC1889020z9F LJIJ() {
        if (DefaultLightenConfig.LJLJI == null) {
            return NoOpMemoryTrimmableRegistry.getInstance();
        }
        Lazy lazy = DefaultLightenConfig.LJJIJ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            return C1278410jGO.LIZ;
        }
        return NoOpMemoryTrimmableRegistry.getInstance();
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1890470zBa LJJI() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        ActivityManager activityManager = (ActivityManager) DefaultLightenConfig.LIZJ().getSystemService("activity");
        Lazy lazy = DefaultLightenConfig.LJJJJLI;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return new C1890470zBa(activityManager, (int) ((Number) lazy.getValue()).longValue(), DefaultLightenConfig.LIZLLL(), DefaultLightenConfig.LJ(), 4);
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final InterfaceC1889190z9W LJJIFFI() {
        if (DefaultLightenConfig.LJLJI == null) {
            return C1890000zAp.getInstance();
        }
        Lazy lazy = DefaultLightenConfig.LJIJJ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            return C1890520zBf.LIZ();
        }
        return C1890000zAp.getInstance();
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1890470zBa LJJIIJZLJL() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        ActivityManager activityManager = (ActivityManager) DefaultLightenConfig.LIZJ().getSystemService("activity");
        Lazy lazy = DefaultLightenConfig.LJII;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        return new C1890470zBa(activityManager, (int) ((Number) lazy.getValue()).longValue(), DefaultLightenConfig.LIZLLL(), DefaultLightenConfig.LJ(), 2);
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final DefaultCacheKeyFactory LJJIIZI() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        Lazy lazy = DefaultLightenConfig.LJIILL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            DefaultCacheKeyFactory.getInstance().setUseUriWithoutHost(true, (String[]) DefaultLightenConfig.LJIJI.getValue());
        }
        if (((Boolean) DefaultLightenConfig.LJIILLIIL.getValue()).booleanValue()) {
            DefaultCacheKeyFactory.getInstance().setCacheKeyOnlyPath(true);
        }
        return DefaultCacheKeyFactory.getInstance();
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1890470zBa LIZLLL() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        ActivityManager activityManager = (ActivityManager) DefaultLightenConfig.LIZJ().getSystemService("activity");
        Lazy lazy = DefaultLightenConfig.LJIIIIZZ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        if (((Number) lazy.getValue()).longValue() > 0) {
            return new C1890470zBa(activityManager, (int) ((Number) lazy.getValue()).longValue(), DefaultLightenConfig.LIZLLL(), DefaultLightenConfig.LJ(), 3);
        }
        return new C1890470zBa(activityManager, (int) ((Number) DefaultLightenConfig.LJII.getValue()).longValue(), DefaultLightenConfig.LIZLLL(), DefaultLightenConfig.LJ(), 3);
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final ExecutorSupplier LJIILIIL() {
        if (DefaultLightenConfig.LJLJI == null) {
            return new C1889440z9v(LJIILLIIL().getFlexByteArrayPoolMaxNumThreads());
        }
        Lazy lazy = DefaultLightenConfig.LJJZ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        ExecutorSupplierConfig executorSupplierConfig = (ExecutorSupplierConfig) lazy.getValue();
        if (executorSupplierConfig == null) {
            return new C1889440z9v(LJIILLIIL().getFlexByteArrayPoolMaxNumThreads());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configExecutorSupplier : ");
        sb.append(executorSupplierConfig.toString());
        StringBuilderCache.release(sb);
        if (!executorSupplierConfig.LIZ) {
            return new C1889440z9v(LJIILLIIL().getFlexByteArrayPoolMaxNumThreads());
        }
        if (executorSupplierConfig.LIZIZ) {
            return new C1IV8(executorSupplierConfig);
        }
        return new C1IV9(executorSupplierConfig);
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final C1889540zA5 LJIILLIIL() {
        if (DefaultLightenConfig.LJLJI == null) {
            return new C1889540zA5(PoolConfig.newBuilder().build());
        }
        Lazy lazy = DefaultLightenConfig.LJJIJ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            PoolConfig.Builder builderNewBuilder = PoolConfig.newBuilder();
            builderNewBuilder.setMemoryTrimmableRegistry(C1278410jGO.LIZ);
            return new C1889540zA5(builderNewBuilder.build());
        }
        return new C1889540zA5(PoolConfig.newBuilder().build());
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final AbstractC1888610z8a LJIJI() {
        if (DefaultLightenConfig.LJLJI == null) {
            return new C1891250zCq(LJJIIJ().intValue());
        }
        Lazy lazy = DefaultLightenConfig.LJ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        if (lazy.getValue() != null) {
            return new C1891200zCl((InterfaceC1891220zCn) lazy.getValue());
        }
        try {
            return new FrescoTTNetFetcher();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lig21.loa.ImagePipelineOutService", "getNetworkFetcher", "java/lang/Throwable", ProfileManager.VERSION);
            return new C1891250zCq(LJJIIJ().intValue());
        }
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final ImagePipelineExperiments LJIJJLI() {
        boolean z;
        ImagePipelineExperiments.Builder builderNewBuilder = ImagePipelineExperiments.newBuilder(null);
        DefaultLightenConfig.LJLJI.getClass();
        Lazy lazy = DefaultLightenConfig.LJJIL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        builderNewBuilder.setOomOptEnabled(z);
        Lazy lazy2 = DefaultLightenConfig.LJJIJLIJ;
        if (((Number) lazy2.getValue()).intValue() > 0) {
            builderNewBuilder.setMaxBitmapSize(((Number) lazy2.getValue()).intValue());
        }
        builderNewBuilder.setPieDecoderEnabled(((Boolean) DefaultLightenConfig.LJJLL.getValue()).booleanValue());
        return builderNewBuilder.build();
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final ImageDecoderConfig LJJIL() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        HeifDecoder.HeifFormatChecker heifFormatChecker = new HeifDecoder.HeifFormatChecker();
        Lazy lazy = DefaultLightenConfig.LJIIZILJ;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        HeifDecoder.HeifFormatDecoder heifFormatDecoder = new HeifDecoder.HeifFormatDecoder(((Boolean) lazy.getValue()).booleanValue());
        ImageDecoderConfig.Builder builder = new ImageDecoderConfig.Builder();
        builder.addDecodingCapability(C1889400z9r.LIZ, new C1889400z9r(), new C1888730z8m());
        builder.addDecodingCapability(HeifDecoder.HEIF_FORMAT, heifFormatChecker, heifFormatDecoder);
        builder.addDecodingCapability(HeifDecoder.VVIC_FORMAT, heifFormatChecker, heifFormatDecoder);
        return builder.build();
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final DiskCacheConfig LJIIJ() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        DiskCacheConfig.Builder builderNewBuilder = DiskCacheConfig.newBuilder(DefaultLightenConfig.LIZJ());
        Lazy lazy = DefaultLightenConfig.LJFF;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        builderNewBuilder.setBaseDirectoryPath((File) lazy.getValue());
        builderNewBuilder.setEvictRatio(((Number) DefaultLightenConfig.LJJJJJ.getValue()).floatValue());
        builderNewBuilder.setBaseDirectoryName("fresco_small_cache");
        builderNewBuilder.setNeedMD5(((Boolean) DefaultLightenConfig.LJJIJIIJIL.getValue()).booleanValue());
        builderNewBuilder.setNeedEncrypt(((Boolean) DefaultLightenConfig.LJJIJIL.getValue()).booleanValue());
        Lazy lazy2 = DefaultLightenConfig.LJIIL;
        if (((Number) lazy2.getValue()).longValue() > 0) {
            builderNewBuilder.setMaxCacheSize(((Number) lazy2.getValue()).longValue());
        }
        builderNewBuilder.setDiskTrimmableRegistry(C1890600zBn.LIZ());
        if (DefaultLightenConfig.LIZIZ() != null) {
            builderNewBuilder.setCacheEventListener(new C1894280zHj(DefaultLightenConfig.LIZIZ()));
        }
        return builderNewBuilder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final HashMap<String, DiskCacheConfig> LJIIZILJ() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        HashMap<String, DiskCacheConfig> map = new HashMap<>();
        Lazy lazy = DefaultLightenConfig.LJI;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        Map map2 = (Map) lazy.getValue();
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                DiskCacheConfig.Builder builderNewBuilder = DiskCacheConfig.newBuilder(DefaultLightenConfig.LIZJ());
                builderNewBuilder.setBaseDirectoryPath(((C1890510zBe) entry.getValue()).LIZIZ);
                builderNewBuilder.setBaseDirectoryName((String) entry.getKey());
                builderNewBuilder.setEvictRatio(((C1890510zBe) entry.getValue()).LJFF);
                builderNewBuilder.setNeedEncrypt(((C1890510zBe) entry.getValue()).LJ);
                builderNewBuilder.setNeedMD5(((C1890510zBe) entry.getValue()).LIZLLL);
                C1890510zBe c1890510zBe = (C1890510zBe) entry.getValue();
                long jLongValue = Long.valueOf(c1890510zBe.LIZ).longValue();
                if (jLongValue > 0) {
                    builderNewBuilder.setMaxCacheSize(jLongValue);
                }
                builderNewBuilder.setDiskTrimmableRegistry(C1890600zBn.LIZ());
                if (DefaultLightenConfig.LIZIZ() != null) {
                    builderNewBuilder.setCacheEventListener(new C1894280zHj(DefaultLightenConfig.LIZIZ()));
                }
                if (!TextUtils.isEmpty(c1890510zBe.LIZJ)) {
                    builderNewBuilder.setConfigBaseDirectoryName(c1890510zBe.LIZJ);
                }
                map.put(entry.getKey(), builderNewBuilder.build());
            }
        }
        return map;
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final Set<RequestListener> LJIJJ() {
        if (DefaultLightenConfig.LJLJI == null) {
            return new HashSet();
        }
        Lazy lazy = DefaultLightenConfig.LJIL;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            HashSet hashSet = new HashSet();
            C1887000z5z c1887000z5z = new C1887000z5z();
            C1890610zBo.LIZ = c1887000z5z;
            hashSet.add(c1887000z5z);
            FrescoMonitor.LJIIIIZZ = DefaultLightenConfig.LIZJ();
            FrescoMonitor.LIZ(new C1890560zBj((InterfaceC1890590zBm) DefaultLightenConfig.LJJIIJZLJL.getValue()));
            FrescoMonitor.LJFF = false;
            FrescoMonitor.LJI = true;
            FrescoMonitor.LJII = ((Boolean) DefaultLightenConfig.LJJIII.getValue()).booleanValue();
            if (((Boolean) DefaultLightenConfig.LJJ.getValue()).booleanValue()) {
                C1886940z5t.LIZLLL = true;
                long jIntValue = ((Number) DefaultLightenConfig.LJJI.getValue()).intValue() * Config.DEFAULT_MAX_FILE_LENGTH;
                long jIntValue2 = ((Number) DefaultLightenConfig.LJJII.getValue()).intValue() * Config.DEFAULT_MAX_FILE_LENGTH;
                int iIntValue = ((Number) DefaultLightenConfig.LJJIFFI.getValue()).intValue();
                if (jIntValue <= 0) {
                    if (iIntValue > 0 || jIntValue2 > 0) {
                        jIntValue = 20971520;
                    }
                }
                if (jIntValue2 <= 0) {
                    DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                    jIntValue2 = displayMetrics.heightPixels * displayMetrics.widthPixels * 4;
                }
                if (iIntValue <= 0) {
                    iIntValue = 2;
                }
                C1886940z5t.LIZ = iIntValue;
                C1886940z5t.LIZIZ = jIntValue;
                C1886940z5t.LIZJ = jIntValue2;
                boolean z = C0X3E.f2415t;
                return hashSet;
            }
            return hashSet;
        }
        return new HashSet();
    }

    @Override // com.fackbook.imagepipeline.IImagePipelineOutService
    public final DiskCacheConfig LJJIJIIJI() {
        if (DefaultLightenConfig.LJLJI == null) {
            return null;
        }
        DiskCacheConfig.Builder builderNewBuilder = DiskCacheConfig.newBuilder(DefaultLightenConfig.LIZJ());
        Lazy lazy = DefaultLightenConfig.LJFF;
        KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
        builderNewBuilder.setBaseDirectoryPath((File) lazy.getValue());
        builderNewBuilder.setBaseDirectoryName("fresco_cache");
        builderNewBuilder.setEvictRatio(((Number) DefaultLightenConfig.LJJJJJ.getValue()).floatValue());
        builderNewBuilder.setNeedMD5(((Boolean) DefaultLightenConfig.LJJIJIIJIL.getValue()).booleanValue());
        builderNewBuilder.setNeedEncrypt(((Boolean) DefaultLightenConfig.LJJIJIL.getValue()).booleanValue());
        Lazy lazy2 = DefaultLightenConfig.LJIIJJI;
        if (((Number) lazy2.getValue()).longValue() > 0) {
            builderNewBuilder.setMaxCacheSize(((Number) lazy2.getValue()).longValue());
        }
        builderNewBuilder.setDiskTrimmableRegistry(C1890600zBn.LIZ());
        if (DefaultLightenConfig.LIZIZ() != null) {
            builderNewBuilder.setCacheEventListener(new C1894280zHj(DefaultLightenConfig.LIZIZ()));
        }
        return builderNewBuilder.build();
    }
}

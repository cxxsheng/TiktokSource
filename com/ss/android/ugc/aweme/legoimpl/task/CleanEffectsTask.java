package com.ss.android.ugc.aweme.legoimpl.task;

import X.C1765280vvf;
import X.C1766670vxu;
import X.C20011713Bo;
import X.C2315281FdD;
import X.C2315471FdW;
import X.C2316521FfD;
import X.C409760FvH;
import X.InterfaceC2315181Fd3;
import Y.AObjectS514S0100000_35;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.BootFinishOptLowDeviceAB;
import com.ss.android.ugc.aweme.experiment.CleanEffectRemoteAssetCleanAB;
import com.ss.android.ugc.aweme.experiment.CleanEffectRemoteAssetConfigM;
import com.ss.android.ugc.aweme.experiment.CleanModelByDBAB;
import com.ss.android.ugc.aweme.experiment.CleanToolsStorageConfigM;
import com.ss.android.ugc.aweme.experiment.CleanToolsStorageProtectEffectModelAB;
import com.ss.android.ugc.aweme.experiment.EffectAMGCacheConfig;
import com.ss.android.ugc.aweme.experiment.EffectAMGDiskCacheConfigModel;
import com.ss.android.ugc.aweme.experiment.EffectDiskCacheConfig;
import com.ss.android.ugc.aweme.experiment.EffectDiskCacheConfigModel;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoimpl.task.CleanEffectsTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.ugc.android.ckresource.cache.CKCacheDBManager;
import com.ss.ugc.android.ckresource.cache.CKCacheManager;
import com.ss.ugc.android.ckresource.cache.ModelCleanStrategy;
import com.ss.ugc.android.davinciresource.jni.CKCacheInfo;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import com.ss.ugc.android.davinciresource.jni.CacheSource;
import com.ss.ugc.android.davinciresource.jni.CacheType;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class CleanEffectsTask extends AVLegoTask {
    public static volatile boolean a;
    public static final AtomicBoolean b = new AtomicBoolean();
    public static final Keva c = Keva.getRepo("ToolsCleanTaskRepo");

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!b.compareAndSet(false, true) || ((Boolean) BootFinishOptLowDeviceAB.LIZLLL.getValue()).booleanValue()) {
            return;
        }
        try {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null) {
                orNull.configService().cacheConfig().draftEffectList();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg2.ta.cle2", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.1Fd3] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    public static void LIZ(Context context) {
        ?? EmptyList;
        CKCacheManager cKCacheManagerLIZ;
        EffectManager effectManager = EffectPlatformExtension.LIZLLL().getEffectManager();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("effectchannel", "info_sticker_version", "effect_version", "category_version", "effectgalleryhot", "updatetime", "preloaded_effects");
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = C1766670vxu.LIZ;
        ?? r0 = (Object[]) aBManager.getValueSafely(true, "tools_clean_ep_white_list", 31744, strArr);
        if (r0 != 0) {
            strArr = r0;
        }
        CollectionsKt__MutableCollectionsKt.addAll(listMutableListOf, strArr);
        Set<String> set = C409760FvH.LIZ;
        if (set != null) {
            EmptyList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String strLJI = C2315281FdD.LJI((String) it.next());
                if (strLJI != null) {
                    EmptyList.add(strLJI);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        listMutableListOf.addAll(EmptyList);
        String cacheDir = EffectService.getInstance().getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        ?? LIZ = C2315471FdW.LIZ(cacheDir);
        if (LIZ != 0) {
            ArrayList<String> arrayListLJJLIIIJLJLI = C2316521FfD.LJJLIIIJLJLI();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLJLI, "getDraftEffectList(...)");
            LIZ.LJ(arrayListLJJLIIIJLJLI);
            LIZ.LIZ(listMutableListOf);
            String modelCacheDir = EffectService.getInstance().getModelCacheDir();
            Intrinsics.checkNotNullExpressionValue(modelCacheDir, "getModelCacheDir(...)");
            InterfaceC2315181Fd3 interfaceC2315181Fd3LIZ = C2315471FdW.LIZ(modelCacheDir);
            if (interfaceC2315181Fd3LIZ != null) {
                if (((Boolean) CleanToolsStorageProtectEffectModelAB.LIZ.getValue()).booleanValue()) {
                    interfaceC2315181Fd3LIZ.LIZ(CollectionsKt__CollectionsJVMKt.listOf(""));
                }
                if (effectManager != null) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    EffectAMGDiskCacheConfigModel effectAMGDiskCacheConfigModel = (EffectAMGDiskCacheConfigModel) EffectAMGCacheConfig.LIZIZ.getValue();
                    if (effectAMGDiskCacheConfigModel.getEnable() && AppMonitor.INSTANCE.isAppBackground()) {
                        TEEffectUtils.clearDiskCache(new C1765280vvf(effectAMGDiskCacheConfigModel.getTimeoutInDay() * 24 * 3600, effectAMGDiskCacheConfigModel.getMaxSizeKB()));
                    }
                    new AObjectS514S0100000_35(effectAMGDiskCacheConfigModel, 0);
                    if (CleanModelByDBAB.LIZ().getEnable()) {
                        CKCacheManager cKCacheManagerLIZ2 = CKCacheManager.LJII.LIZ(context);
                        cKCacheManagerLIZ2.LIZLLL("ep", true);
                        effectManager.removeUnusedEffect(CleanToolsStorageConfigM.LIZIZ);
                        ArrayList arrayList = new ArrayList();
                        ModelCleanStrategy modelCleanStrategy = ModelCleanStrategy.STRICT_MODE;
                        modelCleanStrategy.setParams(Arrays.asList(CleanModelByDBAB.LIZ().getStrictModeModelArray()), CleanModelByDBAB.LIZ().getStrictModeDay() * 86400000);
                        arrayList.add(modelCleanStrategy);
                        ModelCleanStrategy modelCleanStrategy2 = ModelCleanStrategy.LENIENT_MODE;
                        modelCleanStrategy2.setParams(Arrays.asList(CleanModelByDBAB.LIZ().getLenientModeModelArray()), CleanModelByDBAB.LIZ().getLenientModeDay() * 86400000);
                        arrayList.add(modelCleanStrategy2);
                        ModelCleanStrategy modelCleanStrategy3 = ModelCleanStrategy.DEFAULT_MODE;
                        modelCleanStrategy3.setParams(new ArrayList(), CleanModelByDBAB.LIZ().getDefaultModeDay() * 86400000);
                        arrayList.add(modelCleanStrategy3);
                        effectManager.deleteUnusedModel(CacheSource.EP, arrayList);
                        cKCacheManagerLIZ2.LIZLLL("ep", false);
                    } else {
                        effectManager.removeUnused(CleanToolsStorageConfigM.LIZIZ);
                    }
                    effectManager.removeNotInLRU();
                    if (((EffectDiskCacheConfigModel) EffectDiskCacheConfig.LIZIZ.getValue()).isRemoveNotInLruEffectModel()) {
                        DownloadableModelSupport.getInstance().removeNotInLRU();
                    }
                    if (((Boolean) CleanEffectRemoteAssetCleanAB.LIZ.getValue()).booleanValue() && (cKCacheManagerLIZ = CKCacheManager.LJII.LIZ(C20011713Bo.LIZ)) != null) {
                        CacheType cacheType = CacheType.CommonResource;
                        long j = CleanEffectRemoteAssetConfigM.LIZIZ;
                        CacheSource cacheSource = CacheSource.EP;
                        try {
                            Iterator it2 = ((ArrayList) CKCacheDBManager.LJJII(cKCacheManagerLIZ.LIZIZ(), cacheType, j)).iterator();
                            while (it2.hasNext()) {
                                CKCacheInfo cKCacheInfo = (CKCacheInfo) it2.next();
                                if (cacheSource != null && cacheSource != cKCacheInfo.getSource()) {
                                    CKLogger cKLoggerObtain = CKLogger.obtain();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("[CKDB][数据源不匹配][当前来源: ");
                                    sb.append(cKCacheInfo.getSource());
                                    sb.append("][目标来源: ");
                                    sb.append(cacheSource);
                                    sb.append(']');
                                    sb.append("[Path: ");
                                    sb.append(cKCacheInfo.getUri());
                                    sb.append(']');
                                    cKLoggerObtain.d(StringBuilderCache.release(sb));
                                } else {
                                    CKLogger cKLoggerObtain2 = CKLogger.obtain();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[CKDB][过期数据]");
                                    sb2.append("[更新时间: ");
                                    sb2.append(cKCacheManagerLIZ.LIZ.format(cKCacheInfo.getLastAccessTime()));
                                    sb2.append("][当前时间: ");
                                    sb2.append(cKCacheManagerLIZ.LIZ.format(Long.valueOf(System.currentTimeMillis())));
                                    sb2.append(']');
                                    sb2.append("[Path: ");
                                    sb2.append(cKCacheInfo.getUri());
                                    sb2.append(']');
                                    cKLoggerObtain2.w(StringBuilderCache.release(sb2));
                                    FilesKt__UtilsKt.deleteRecursively(new File(cKCacheInfo.getUri()));
                                    CKCacheDBManager cKCacheDBManagerLIZIZ = cKCacheManagerLIZ.LIZIZ();
                                    String primaryKey = cKCacheInfo.getPrimaryKey();
                                    Intrinsics.checkExpressionValueIsNotNull(primaryKey, "cacheInfo.primaryKey");
                                    CacheType type = cKCacheInfo.getType();
                                    Intrinsics.checkExpressionValueIsNotNull(type, "cacheInfo.type");
                                    cKCacheDBManagerLIZIZ.LJFF(type, primaryKey);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.ca.CKCacheManager", "deleteUnusedCache", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                    CreativeMonitorExperiment.LJII("tools_clean_storage", new Function1() { // from class: X.12Et
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            long j2 = jCurrentTimeMillis2;
                            long j3 = jCurrentTimeMillis;
                            EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                            boolean z = CleanEffectsTask.a;
                            eventMapBuilder.appendParam("type", "effect_client");
                            eventMapBuilder.appendParam("duration", j2 - j3);
                            eventMapBuilder.appendParam("is_app_foreground", Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground()));
                            return null;
                        }
                    });
                }
            }
        }
    }
}

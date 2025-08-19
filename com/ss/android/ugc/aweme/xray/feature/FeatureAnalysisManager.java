package com.ss.android.ugc.aweme.xray.feature;

import X.C1875520ynT;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C3168014p;
import X.C3170014r;
import X.InterfaceC1874840ymN;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.RecommendImpl;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAAfterEffectExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC1500ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC3300ExtExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC3300ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAClip12830MExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAClip128ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAFaceExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAVidaAESExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.SingleFrameFeatureManager;
import com.bytedance.creationkit.domainservice.extractor.VEExtractorConfig;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAClip128;
import com.bytedance.creationkit.domainservice.model.ILAClip12830M;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.jni.NPConfigFetcher;
import com.bytedance.creationkit.jni.NPInjectParams;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.EnableClip12830Feature;
import com.ss.android.ugc.aweme.property.EnableMultiPhotoC300Feature;
import com.ss.android.ugc.aweme.property.EnableMultiPhotoClip128Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarMultiC300Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarMultiClip128Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicC300Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicClip128Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoC300Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoClip128Feature;
import com.ss.android.ugc.aweme.property.LocalFeatureAnalysisVeC3Experiment;
import com.ss.android.ugc.aweme.property.LocalFeatureAnalysisVeExperiment;
import com.ss.android.ugc.aweme.property.TarotExtractFrameNewRatioConfig;
import com.ss.android.ugc.aweme.property.TarotFeatureBeanCacheSize;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmVeFeature;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FeatureAnalysisManager {
    public static volatile boolean LIZLLL;
    public static final FeatureAnalysisManager LIZ = new FeatureAnalysisManager();
    public static final LRUCache<String, MaterialFeatureBean> LIZIZ = new LRUCache<>(((Number) TarotFeatureBeanCacheSize.LIZ.getValue()).intValue());
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(737));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(738));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(736));

    public static boolean LJIILJJIL() {
        if (ABManager.getInstance().getBooleanValue(true, "local_feature_analysis_c300", 31744, false) || EnableSlideBarSinglePicC300Feature.LIZ() || EnableSlideBarSingleVideoC300Feature.LIZ() || EnableSlideBarMultiC300Feature.LIZ() || EnableMultiPhotoC300Feature.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LJIILL() {
        if (C3168014p.LIZ()) {
            if (EnableSlideBarSingleVideoClip128Feature.LIZ() || EnableSlideBarSinglePicClip128Feature.LIZ() || EnableSlideBarMultiClip128Feature.LIZ() || EnableMultiPhotoClip128Feature.LIZ() || EnableClip12830Feature.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIILLIIL() {
        if (C3170014r.LIZ() && !EnableClip12830Feature.LIZ()) {
            if (EnableSlideBarSingleVideoClip128Feature.LIZ() || EnableSlideBarSinglePicClip128Feature.LIZ() || EnableSlideBarMultiClip128Feature.LIZ() || EnableMultiPhotoClip128Feature.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final synchronized void LJII() {
        if (!LIZLLL) {
            synchronized (this) {
                if (!LIZLLL) {
                    ToolsLogUtil.i(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "[FeatureAnalysisManager#init]");
                    C2317371Fga.LIZLLL(true);
                    C2268221DjV.LIZ().LJJJLZIJ();
                    AppGenericTemplateService.LIZ.LJJIJIL();
                    ILASDKInitializer.LIZ.LIZIZ();
                    NPInjectParams injectParams = (NPInjectParams) CreativeNPInjectParams.LJIILIIL.getValue();
                    Intrinsics.checkNotNullParameter(injectParams, "injectParams");
                    NPConfigFetcher.setupConfigFetcher(injectParams);
                    ((RecommendImpl) LIZJ.getValue()).LIZJ(AppContextManager.INSTANCE.getApplicationContext(), true);
                    LIZLLL = true;
                }
            }
        }
    }

    public static MaterialFeatureBean LJI(String sourceUri) {
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        return LIZIZ.LIZIZ(sourceUri);
    }

    public static FeatureExtractorConfig LJ(String scene) {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!((Boolean) LocalFeatureAnalysisVeExperiment.LIZ.getValue()).booleanValue() && !MixMaterialEditOneClickFilmVeFeature.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        VEExtractorConfig vEExtractorConfig = new VEExtractorConfig(z, C1875520ynT.LIZ().LIZLLL(), TuplesKt.to(Integer.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZJ()), Integer.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZ())), ((Boolean) LocalFeatureAnalysisVeC3Experiment.LIZ.getValue()).booleanValue(), false, false);
        ILAC3300ExtractorConfig iLAC3300ExtractorConfig = new ILAC3300ExtractorConfig(LJIILJJIL(), true);
        ILAClip128ExtractorConfig iLAClip128ExtractorConfig = new ILAClip128ExtractorConfig(LJIILLIIL(), true);
        ILAClip12830MExtractorConfig iLAClip12830MExtractorConfig = new ILAClip12830MExtractorConfig(LJIILL(), true);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Scene.SCENE_SERVICE, scene);
        return new FeatureExtractorConfig(vEExtractorConfig, iLAClip128ExtractorConfig, iLAC3300ExtractorConfig, iLAClip12830MExtractorConfig, linkedHashMap, false, new ILAFaceExtractorConfig(false, true), new ILAVidaAESExtractorConfig(false, true), new ILAAfterEffectExtractorConfig(false, true), new ILAC3300ExtExtractorConfig(false, true), new ILAC1500ExtractorConfig(false, true));
    }

    public static void LIZ(String sourceUri, MaterialFeatureBean featureBean) {
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        Intrinsics.checkNotNullParameter(featureBean, "featureBean");
        LIZIZ.LIZJ(sourceUri, featureBean);
    }

    public static void LJIIJ(String resourceId, String assetType) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        CreativeMonitorExperiment.LJII("tools_tarot_extract_feature_task", new ALambdaS33S2000000_37(resourceId, assetType, 11));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.xray.model.FeatureAnalysisConfig r9, kotlin.coroutines.Continuation<? super java.lang.String> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$analysis$1
            if (r0 == 0) goto L46
            r7 = r10
            com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$analysis$1 r7 = (com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$analysis$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L46
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L29
            if (r0 != r5) goto L4c
            java.lang.Object r4 = r7.L$0
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            T r0 = r4.element
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            long r2 = r9.getTimeout()
            com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$analysis$2 r1 = new com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$analysis$2
            r0 = 0
            r1.<init>(r9, r4, r0)
            r7.L$0 = r4
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.TimeoutKt.withTimeout(r2, r1, r7)
            if (r0 != r6) goto L26
            return r6
        L46:
            com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$analysis$1 r7 = new com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$analysis$1
            r7.<init>(r8, r10)
            goto L12
        L4c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager.LIZIZ(com.ss.android.ugc.aweme.xray.model.FeatureAnalysisConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final byte[] LIZJ(Bitmap bitmap, String scene) {
        FeatureAnalysisManager featureAnalysisManager = LIZ;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(scene, "scene");
        long jMaxMemory = Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory());
        int byteCount = bitmap.getByteCount();
        if (jMaxMemory <= byteCount) {
            getClass();
            LJIIL(-1, byteCount, (int) jMaxMemory, byteCount, scene, 0, "Insufficient remaining space");
            return null;
        }
        if (byteCount <= 0) {
            getClass();
            LJIIL(-3, byteCount, (int) jMaxMemory, byteCount, scene, 0, "requireBytes <= 0");
            return null;
        }
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteCount);
            int length = byteBufferAllocate.array().length;
            if (length < byteCount) {
                LJIIL(-4, byteCount, (int) jMaxMemory, byteCount, scene, length, "bufArraySize < requireBytes");
                return null;
            }
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            return bArrArray;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xra.fea.fea7", "bit3bytar", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("do bitmapByteArray: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ToolsLogUtil.e(featureAnalysis, StringBuilderCache.release(sb));
                String message = thM1869exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "throw exception or error when execute bitmap trans to byteArray";
                }
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                featureAnalysisManager.getClass();
                LJIIL(-2, byteCount, iFreeMemory, byteCount, scene, 0, message);
            }
            return null;
        }
    }

    public final byte[] LIZLLL(Bitmap bitmap, String scene) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(scene, "scene");
        long jMaxMemory = Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory());
        int byteCount = bitmap.getByteCount();
        if (jMaxMemory <= byteCount) {
            ToolsLogUtil.e(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "Insufficient remaining space");
            return null;
        }
        if (byteCount <= 0) {
            getClass();
            LJIIL(-3, byteCount, (int) jMaxMemory, byteCount, scene, 0, "requireBytes <= 0");
            return null;
        }
        try {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteCount);
            int length = byteBufferAllocateDirect.array().length;
            if (length < byteCount) {
                LJIIL(-4, byteCount, (int) jMaxMemory, byteCount, scene, length, "bufArraySize < requireBytes");
                return null;
            }
            bitmap.copyPixelsToBuffer(byteBufferAllocateDirect);
            byte[] bArr = new byte[byteBufferAllocateDirect.position()];
            byteBufferAllocateDirect.flip();
            byteBufferAllocateDirect.get(bArr);
            byteBufferAllocateDirect.clear();
            return bArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xra.fea.fea7", "bit3bytarbdir1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("do bitmapByteArray: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ToolsLogUtil.e(featureAnalysis, StringBuilderCache.release(sb));
            }
            return null;
        }
    }

    public static void LJIIJJI(final int i, final long j, final boolean z, final int i2, final String str, final String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CreativeMonitorExperiment.LJII("local_feature_analysis_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$reportFeatureAnalysis$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("count", i);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("success", Boolean.valueOf(z));
                creativeMobEvent.appendParam("error_code", i2);
                creativeMobEvent.appendParam("error_msg", str);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJFF(Asset asset, int i, int i2, boolean z, FeatureExtractorConfig scanConfig, InterfaceC1874840ymN interfaceC1874840ymN) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(scanConfig, "scanConfig");
        LJII();
        ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xhgg -- 执行 ");
        sb.append(asset.getILAId());
        sb.append(" 的特征提取，第 ");
        sb.append(i);
        sb.append(" 帧，ptsMs = ");
        sb.append(i2);
        sb.append(", isLastFrame = ");
        sb.append(z);
        ToolsLogUtil.i(featureAnalysis, StringBuilderCache.release(sb));
        RecommendImpl recommendImpl = (RecommendImpl) LIZJ.getValue();
        recommendImpl.getClass();
        ((SingleFrameFeatureManager) recommendImpl.LIZLLL.getValue()).LIZ(asset, scanConfig, interfaceC1874840ymN);
    }

    public static void LJIIL(final int i, final int i2, final int i3, final int i4, final String str, final int i5, final String str2) {
        CreativeMonitorExperiment.LJII("local_feature_bitmap_transform_failed", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$reportFeatureAnalysisRunningError$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("error_code", i);
                creativeMobEvent.appendParam("error_msg", str2);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str);
                creativeMobEvent.appendParam("require_memory", i2);
                creativeMobEvent.appendParam("free_memory", i3);
                creativeMobEvent.appendParam("require_bytes", i4);
                creativeMobEvent.appendParam("buf_array_size", i5);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIIZZ(final String resourceId, final ExtractFeatureEventType eventType, final String assetType, final boolean z, final long j, final Integer num, final String str, final MaterialFeatureBean materialFeatureBean) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        CreativeMonitorExperiment.LJII("tools_tarot_extract_feature_task", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager$mobExtractFeatureEnd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                boolean z2;
                boolean z3;
                List<Double> feature;
                List<Float> feature2;
                boolean z4;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("album_id", resourceId);
                creativeMobEvent.appendParam("event_type", eventType.getValue());
                creativeMobEvent.appendParam("asset_type", assetType);
                FeatureAnalysisManager featureAnalysisManager = FeatureAnalysisManager.LIZ;
                ArrayList arrayList = new ArrayList();
                if (((Boolean) LocalFeatureAnalysisVeExperiment.LIZ.getValue()).booleanValue()) {
                    arrayList.add("ve_base");
                }
                if (((Boolean) LocalFeatureAnalysisVeC3Experiment.LIZ.getValue()).booleanValue()) {
                    arrayList.add("ve_c3");
                }
                if (FeatureAnalysisManager.LJIILJJIL()) {
                    arrayList.add("c300");
                }
                if (FeatureAnalysisManager.LJIILLIIL()) {
                    arrayList.add("clip128");
                }
                if (FeatureAnalysisManager.LJIILL()) {
                    arrayList.add("clip128_30m");
                }
                Boolean boolValueOf = null;
                creativeMobEvent.appendParam("feature_type", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                creativeMobEvent.appendParam("hit_cache", Boolean.valueOf(z));
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_code", num);
                creativeMobEvent.appendParam("error_msg", str);
                MaterialFeatureBean materialFeatureBean2 = materialFeatureBean;
                if (materialFeatureBean2 != null) {
                    boolean z5 = false;
                    if (materialFeatureBean2.getVeFeatureInfoWrapper().getFeatureInfo() != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    creativeMobEvent.appendParam("has_ve_feature", Boolean.valueOf(z2));
                    List<ILAScanResult> scanResultList = materialFeatureBean2.getIlaFeatureInfoWrapper().getScanResultList();
                    if (scanResultList != null && !scanResultList.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    creativeMobEvent.appendParam("has_scan_result", Boolean.valueOf(!z3));
                    List<ILAScanResult> scanResultList2 = materialFeatureBean2.getIlaFeatureInfoWrapper().getScanResultList();
                    Boolean boolValueOf2 = null;
                    if (scanResultList2 != null) {
                        if ((scanResultList2 instanceof Collection) && scanResultList2.isEmpty()) {
                            z4 = false;
                            boolValueOf = Boolean.valueOf(z4);
                        } else {
                            Iterator<T> it = scanResultList2.iterator();
                            while (it.hasNext()) {
                                ILAClip12830M clip12830M = ((ILAScanResult) it.next()).getClip12830M();
                                if (clip12830M != null && (feature2 = clip12830M.getFeature()) != null && !feature2.isEmpty()) {
                                    z4 = true;
                                    break;
                                }
                            }
                            z4 = false;
                            boolValueOf = Boolean.valueOf(z4);
                        }
                    }
                    creativeMobEvent.appendParam("scan_clip_30_result", boolValueOf);
                    List<ILAScanResult> scanResultList3 = materialFeatureBean2.getIlaFeatureInfoWrapper().getScanResultList();
                    if (scanResultList3 != null) {
                        if (!(scanResultList3 instanceof Collection) || !scanResultList3.isEmpty()) {
                            Iterator<T> it2 = scanResultList3.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ILAClip128 clip128 = ((ILAScanResult) it2.next()).getClip128();
                                if (clip128 != null && (feature = clip128.getFeature()) != null && !feature.isEmpty()) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        boolValueOf2 = Boolean.valueOf(z5);
                    }
                    creativeMobEvent.appendParam("scan_clip_result", boolValueOf2);
                }
                return Unit.INSTANCE;
            }
        });
    }
}

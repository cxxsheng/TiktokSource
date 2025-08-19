package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C0GU1;
import X.C2268221DjV;
import X.C698970RNc;
import X.C699010RNg;
import android.app.Application;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ttve.vealgorithm.VECommonAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VECommonParam;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.im.IMShootTogetherFaceDetectConfig;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherChecker;
import com.ss.android.ugc.aweme.tools.infini.im.IMShootTogetherMob;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.algorithm.VEBachFaceDetectParam;
import com.ss.android.vesdk.algorithm.VEBachFaceDetectResult;
import com.ss.android.vesdk.algorithm.VEScanResult;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class IMShootTogetherChecker {
    public static volatile Effect LIZ;
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tt_face", "tt_face_extra"});

    public static final class FaceAlgResult implements Serializable {

        @SerializedName("index")
        public final Integer index = 0;

        @SerializedName("occlusion")
        public final Double occlusion = Double.valueOf(1.0d);

        public final Integer getIndex() {
            return this.index;
        }

        public final Double getOcclusion() {
            return this.occlusion;
        }
    }

    public static C0GU1 LJ() {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static IMShootTogetherFaceDetectConfig LIZLLL() {
        IMShootTogetherFaceDetectConfig iMShootTogetherFaceDetectConfigLJJLIL = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJLIL();
        if (iMShootTogetherFaceDetectConfigLJJLIL == null) {
            return new IMShootTogetherFaceDetectConfig(0, 0.0f, "65748354");
        }
        return iMShootTogetherFaceDetectConfigLJJLIL;
    }

    public static void LJFF(String str, String str2, Function1 function1) {
        VEBachFaceDetectResult vEBachFaceDetectResult;
        VEBachFaceDetectParam vEBachFaceDetectParam = new VEBachFaceDetectParam();
        vEBachFaceDetectParam.LIZ = str;
        List<VEScanResult> listScanPicture = VEUtils.scanPicture(vEBachFaceDetectParam);
        if (listScanPicture.isEmpty()) {
            C698970RNc c698970RNc = new C698970RNc();
            c698970RNc.LIZ = 0;
            c698970RNc.LIZIZ = 0;
            function1.invoke(c698970RNc);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Face detection is empty, scene: ");
            sb.append(str2);
            IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        Intrinsics.checkNotNull(listScanPicture);
        for (VEScanResult vEScanResult : listScanPicture) {
            if ((vEScanResult instanceof VEBachFaceDetectResult) && (vEBachFaceDetectResult = (VEBachFaceDetectResult) vEScanResult) != null) {
                List<C699010RNg> points = vEBachFaceDetectResult.getPoints();
                Intrinsics.checkNotNullExpressionValue(points, "getPoints(...)");
                for (C699010RNg c699010RNg : points) {
                    double d = c699010RNg.LIZ;
                    if (0.0d > d || d > 1.0d) {
                        break;
                    }
                    double d2 = c699010RNg.LIZIZ;
                    if (0.0d > d2 || d2 > 1.0d) {
                        break;
                    }
                }
                C698970RNc c698970RNc2 = new C698970RNc();
                c698970RNc2.LIZ = 1;
                c698970RNc2.LIZIZ = 0;
                function1.invoke(c698970RNc2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Incomplete face detection, scene: ");
                sb2.append(str2);
                IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb2));
                return;
            }
        }
        C698970RNc c698970RNc3 = new C698970RNc();
        c698970RNc3.LIZ = 0;
        c698970RNc3.LIZIZ = 0;
        function1.invoke(c698970RNc3);
    }

    public static void LIZJ(final String str, final String str2, final Function0 function0, final Function1 function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkImages2, scene: ");
        sb.append(str2);
        IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb));
        if (!StringsKt__StringsKt.isBlank(str)) {
            Task.callInBackground(new Callable() { // from class: X.0RNY
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    for (String str3 : IMShootTogetherChecker.LIZIZ) {
                        String strFindResourceUri = AlgorithmResourceManager.Companion.getInstance().getResourceFinder().findResourceUri(str3);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CheckModel: ");
                        sb2.append(str3);
                        sb2.append(" - ");
                        sb2.append(strFindResourceUri);
                        IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb2));
                        if (strFindResourceUri == null || strFindResourceUri.length() == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("face models NOT ready, scene: ");
                            sb3.append(str2);
                            IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb3));
                            Effect effect = IMShootTogetherChecker.LIZ;
                            final String str4 = str;
                            final String str5 = str2;
                            final Function1<C698970RNc, Unit> function12 = function1;
                            final Function0<Unit> function02 = function0;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("start load face models, scene: ");
                            sb4.append(str5);
                            IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb4));
                            DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, (String[]) IMShootTogetherChecker.LIZIZ.toArray(new String[0]), new FetchResourcesListener() { // from class: X.0REW
                                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                                public final void onSuccess() {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("face models load success, scene: ");
                                    sb5.append(str5);
                                    IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb5));
                                    Function0<Unit> function03 = function02;
                                    if (function03 != null) {
                                        function03.invoke();
                                    }
                                    Effect effect2 = IMShootTogetherChecker.LIZ;
                                    IMShootTogetherChecker.LJFF(str4, str5, function12);
                                }

                                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                                public final void onFailed(Exception exc) {
                                    String message;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("face models load failed:");
                                    if (exc != null) {
                                        message = exc.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    sb5.append(message);
                                    sb5.append(", scene: ");
                                    sb5.append(str5);
                                    IMShootTogetherMob.LIZ(StringBuilderCache.release(sb5));
                                    Function0<Unit> function03 = function02;
                                    if (function03 != null) {
                                        function03.invoke();
                                    }
                                    Function1<C698970RNc, Unit> function13 = function12;
                                    C698970RNc c698970RNc = new C698970RNc();
                                    c698970RNc.LIZ = 0;
                                    c698970RNc.LIZIZ = 0;
                                    function13.invoke(c698970RNc);
                                }
                            });
                            break;
                        }
                    }
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("face models ready, scene: ");
                    sb5.append(str2);
                    IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb5));
                    Effect effect2 = IMShootTogetherChecker.LIZ;
                    IMShootTogetherChecker.LJFF(str, str2, function1);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
        C698970RNc c698970RNc = new C698970RNc();
        c698970RNc.LIZ = 0;
        c698970RNc.LIZIZ = 0;
        function1.invoke(c698970RNc);
    }

    public static void LIZ(Effect effect, String imagePath, final String scene, final Function1 callback) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VECommonParam vECommonParam = new VECommonParam();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(effect.getUnzipPath());
        sb.append("/algorithmConfig.json");
        vECommonParam.configPath = StringBuilderCache.release(sb);
        vECommonParam.applicationName = "aweme-im-mix-photo-face-detect-android";
        VECommonParam.TimeRange timeRange = new VECommonParam.TimeRange();
        timeRange.startTime = 0L;
        timeRange.endTime = -1L;
        vECommonParam.timeRange = timeRange;
        vECommonParam.frameType = VECommonParam.VECommAlgoExtractFrameType.IMAGE_SINGLE.ordinal();
        vECommonParam.videoPath = imagePath;
        VECommonAlgorithm vECommonAlgorithm = new VECommonAlgorithm();
        vECommonAlgorithm.init(vECommonParam);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("veCommonAlgorithm, scene: ");
        sb2.append(scene);
        IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb2));
        vECommonAlgorithm.setCommAlgInfoListener(new VEListener.VECommAlgInfoListener() { // from class: X.0RNd
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:46:0x014d  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0190  */
            /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v53, types: [T, java.lang.String] */
            @Override // com.ss.android.vesdk.VEListener.VECommAlgInfoListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r20, java.util.HashMap<java.lang.String, com.ss.android.vesdk.algorithm.VECommAlgoInfo> r21) {
                /*
                    Method dump skipped, instructions count: 427
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C698980RNd.LIZ(int, java.util.HashMap):void");
            }
        });
        vECommonAlgorithm.start();
    }

    public static void LIZIZ(final String imagePath, final String scene, final Function0 function0, final Function1 callback) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZLLL().getExp() == 0) {
            LIZJ(imagePath, scene, null, callback);
            return;
        }
        Effect effect = LIZ;
        String effectId = LIZLLL().getEffectId();
        if (effectId == null) {
            effectId = "65748354";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (effect != null) {
            if (LJ().LJIJJ(effect)) {
                function0.invoke();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkImages isEffectDownload, scene: ");
                sb.append(scene);
                sb.append(", cost: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb));
                LIZ(effect, imagePath, scene, callback);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkImages download, scene: ");
            sb2.append(scene);
            IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb2));
            LJ().LJIILLIIL(effect, true, new IEffectDownloadProgressListener() { // from class: X.0RNe
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect2, int i, long j) {
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect effect3 = effect2;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("checkImages download effect onSuccess, response: ");
                    sb3.append(effect3);
                    sb3.append(", scene: ");
                    sb3.append(scene);
                    IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb3));
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    if (effect3 != null) {
                        Effect effect4 = IMShootTogetherChecker.LIZ;
                        IMShootTogetherChecker.LIZ(effect3, imagePath, scene, callback);
                    } else {
                        Effect effect5 = IMShootTogetherChecker.LIZ;
                        IMShootTogetherChecker.LIZJ(imagePath, scene, null, callback);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("checkImages download effect onSuccess, onFail, scene: ");
                    sb3.append(scene);
                    IMShootTogetherMob.LIZ(StringBuilderCache.release(sb3));
                    Effect effect3 = IMShootTogetherChecker.LIZ;
                    IMShootTogetherChecker.LIZJ(imagePath, scene, function0, callback);
                }
            });
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkImages fetch and download, scene: ");
        sb3.append(scene);
        IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb3));
        LJ().downloadEffect(effectId, new IEffectDownloadProgressListener() { // from class: X.0RNf
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                Effect effect3 = effect2;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("checkImages fetch and download effect onSuccess, response: ");
                sb4.append(effect3);
                sb4.append(", scene: ");
                sb4.append(scene);
                IMShootTogetherMob.LIZIZ(StringBuilderCache.release(sb4));
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                if (effect3 != null) {
                    Effect effect4 = IMShootTogetherChecker.LIZ;
                    IMShootTogetherChecker.LIZ = effect3;
                    IMShootTogetherChecker.LIZ(effect3, imagePath, scene, callback);
                } else {
                    Effect effect5 = IMShootTogetherChecker.LIZ;
                    IMShootTogetherChecker.LIZJ(imagePath, scene, null, callback);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("checkImages fetch and download effect onFail, scene: ");
                sb4.append(scene);
                IMShootTogetherMob.LIZ(StringBuilderCache.release(sb4));
                Effect effect3 = IMShootTogetherChecker.LIZ;
                IMShootTogetherChecker.LIZJ(imagePath, scene, function0, callback);
            }
        });
    }
}

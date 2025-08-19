package com.ss.android.ugc.aweme.detect;

import X.C0GDR;
import X.C0GOV;
import X.C0MDL;
import X.C1G59;
import X.C419250GPg;
import X.C549030LYk;
import X.C558760Lp1;
import X.InterfaceC419410GPw;
import X.InterfaceC549040LYl;
import android.os.Build;
import com.bytedance.byted_bach_sdk.BachAlgorithmSystem;
import com.bytedance.byted_bach_sdk.buffer.AlgorithmResultUnion;
import com.bytedance.byted_bach_sdk.buffer.BachAlgorithmOutput;
import com.bytedance.byted_bach_sdk.buffer.BachObject;
import com.bytedance.byted_bach_sdk.finder.EPResourceFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detect.DetectScene;
import com.ss.android.ugc.aweme.detect.DetectServiceImpl;
import com.ss.android.ugc.aweme.mob.DetectServiceMob;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* loaded from: classes6.dex */
public final class DetectServiceImpl implements InterfaceC419410GPw {
    public volatile EPResourceFinder LIZ;
    public volatile BachAlgorithmSystem LIZIZ;
    public volatile boolean LIZLLL;
    public final AtomicReference<Job> LIZJ = new AtomicReference<>(null);
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(81));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(133));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(181));

    public final DetectServiceMob LIZJ() {
        return (DetectServiceMob) this.LJ.getValue();
    }

    @Override // X.InterfaceC419410GPw
    public final void destroy() {
        C1G59.LJIILJJIL(C558760Lp1.LIZIZ, "DetectServiceImpl", "destroy");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LJFF.getValue(), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // X.InterfaceC419410GPw
    public final void fh() {
        C1G59.LJIILJJIL(C558760Lp1.LIZIZ, "DetectServiceImpl", "stopDetect");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LJFF.getValue(), null, null, new DetectServiceImpl$stopDetect$1(this, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.detect.DetectServiceImpl$destroy$1", f = "DetectServiceImpl.kt", i = {}, l = {353}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.detect.DetectServiceImpl$destroy$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DetectServiceImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Job andSet = DetectServiceImpl.this.LIZJ.getAndSet(null);
                if (andSet != null) {
                    this.label = 1;
                    if (JobKt.cancelAndJoin(andSet, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            EPResourceFinder ePResourceFinder = DetectServiceImpl.this.LIZ;
            if (ePResourceFinder != null) {
                ePResourceFinder.destroy();
            }
            BachAlgorithmSystem bachAlgorithmSystem = DetectServiceImpl.this.LIZIZ;
            if (bachAlgorithmSystem != null) {
                bachAlgorithmSystem.destroy();
            }
            DetectServiceImpl.this.LIZ = null;
            DetectServiceImpl.this.LIZIZ = null;
            DetectServiceImpl.this.LIZLLL = false;
            return Unit.INSTANCE;
        }
    }

    public final void LIZIZ(C549030LYk c549030LYk, InterfaceC549040LYl interfaceC549040LYl) {
        interfaceC549040LYl.LIZJ();
        if ((this.LIZIZ == null || this.LIZ == null) && (this.LIZIZ == null || this.LIZ == null)) {
            BachAlgorithmSystem.BachInitConfig bachInitConfig = new BachAlgorithmSystem.BachInitConfig();
            this.LIZ = new EPResourceFinder(AlgorithmResourceManager.Companion.getInstance().getResourceFinder().getNativeResourceFinder());
            bachInitConfig.finder = this.LIZ;
            bachInitConfig.deviceName = Build.DEVICE;
            this.LIZIZ = new BachAlgorithmSystem(bachInitConfig);
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LJFF.getValue(), null, null, new DetectServiceImpl$detectImage$1(this, c549030LYk, interfaceC549040LYl, null), 3, null);
    }

    @Override // X.InterfaceC419410GPw
    public final void LIZ(final C549030LYk config, final InterfaceC549040LYl callback) {
        String str;
        List<String> list;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        DetectServiceMob detectServiceMobLIZJ = LIZJ();
        detectServiceMobLIZJ.LIZ = null;
        detectServiceMobLIZJ.LIZIZ = -1L;
        detectServiceMobLIZJ.LIZJ = -1L;
        detectServiceMobLIZJ.LIZLLL = -1L;
        detectServiceMobLIZJ.LJ = -1L;
        detectServiceMobLIZJ.LJFF = null;
        detectServiceMobLIZJ.LIZIZ = System.currentTimeMillis();
        if (config.LIZIZ.isEmpty()) {
            DetectServiceMob detectServiceMobLIZJ2 = LIZJ();
            DetectError detectError = DetectError.INPUT_IMAGE_EMPTY;
            detectServiceMobLIZJ2.LJFF = detectError;
            detectServiceMobLIZJ2.LIZ = config;
            detectServiceMobLIZJ2.LIZJ(false);
            callback.LIZ(new IllegalArgumentException("NO Images"), detectError);
            return;
        }
        if (!config.LIZJ && (str3 = config.LJ) != null && str3.length() != 0) {
            C1G59.LJIILJJIL(C558760Lp1.LIZIZ, "DetectServiceImpl", "startDetectImage detectImage");
            LIZIZ(config, callback);
            return;
        }
        if (config.LIZJ && (str2 = config.LIZLLL) != null && str2.length() != 0) {
            C1G59.LJIILJJIL(C558760Lp1.LIZIZ, "DetectServiceImpl", "startDetectImage downloadAlgEffect");
            String str4 = config.LIZLLL;
            if (str4 == null) {
                return;
            }
            ((C0GDR) this.LJI.getValue()).downloadEffect(str4, new IEffectDownloadProgressListener(this) { // from class: X.0LYj
                public final /* synthetic */ DetectServiceImpl LIZJ;

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    callback.LIZLLL(effect2);
                    if (effect2 != null) {
                        C549030LYk c549030LYk = config;
                        DetectServiceImpl detectServiceImpl = this.LIZJ;
                        InterfaceC549040LYl interfaceC549040LYl = callback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(effect2.getUnzipPath());
                        sb.append("/algorithmConfig.json");
                        String strRelease = StringBuilderCache.release(sb);
                        String unzipPath = effect2.getUnzipPath();
                        DetectScene scene = c549030LYk.LIZ;
                        List<String> imageList = c549030LYk.LIZIZ;
                        String str5 = c549030LYk.LIZLLL;
                        String str6 = c549030LYk.LJFF;
                        List<String> list2 = c549030LYk.LJI;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(imageList, "imageList");
                        detectServiceImpl.LIZIZ(new C549030LYk(scene, imageList, false, str5, strRelease, str6, list2, unzipPath), interfaceC549040LYl);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DetectServiceMob detectServiceMobLIZJ3 = this.LIZJ.LIZJ();
                    DetectError detectError2 = DetectError.DOWNLOAD_ALG_EFFECT_FAILED;
                    detectServiceMobLIZJ3.LJFF = detectError2;
                    detectServiceMobLIZJ3.LIZJ(false);
                    InterfaceC549040LYl interfaceC549040LYl = callback;
                    Exception exception = e.getException();
                    Intrinsics.checkNotNullExpressionValue(exception, "getException(...)");
                    interfaceC549040LYl.LIZ(exception, detectError2);
                }

                {
                    this.LIZJ = this;
                }
            });
            return;
        }
        if (config.LIZJ && (str = config.LJFF) != null && str.length() != 0 && (list = config.LJI) != null && !list.isEmpty()) {
            C1G59.LJIILJJIL(C558760Lp1.LIZIZ, "DetectServiceImpl", "startDetectImage downloadAlgModels");
            List<String> list2 = config.LJI;
            if (list2 == null) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("models", list2);
            DownloadableModelSupport.getInstance().fetchResourcesByRequirementsAndModelNames(new String[]{""}, linkedHashMap, new IFetchResourceListener(this) { // from class: X.0LYi
                public final /* synthetic */ DetectServiceImpl LIZIZ;

                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onSuccess(long j) {
                    callback.LJ();
                    this.LIZIZ.LIZIZ(config, callback);
                }

                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onFailure(Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    DetectServiceMob detectServiceMobLIZJ3 = this.LIZIZ.LIZJ();
                    DetectError detectError2 = DetectError.DOWNLOAD_ALG_MODELS_FAILED;
                    detectServiceMobLIZJ3.LJFF = detectError2;
                    detectServiceMobLIZJ3.LIZJ(false);
                    callback.LIZ(exception, detectError2);
                }

                {
                    this.LIZIZ = this;
                }
            });
            return;
        }
        C1G59.LJIILJJIL(C558760Lp1.LIZIZ, "DetectServiceImpl", "startDetectImage callback DetectEmptyResultModel");
        DetectServiceMob detectServiceMobLIZJ3 = LIZJ();
        DetectError detectError2 = DetectError.DETECT_CONFIG_PARAMS_ERROR;
        detectServiceMobLIZJ3.LJFF = detectError2;
        detectServiceMobLIZJ3.LIZJ(false);
        callback.LIZ(new IllegalArgumentException("DetectConfig Error"), detectError2);
    }

    public final Object LJ(InterfaceC549040LYl interfaceC549040LYl, DetectError detectError, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(C0MDL.LIZ, new DetectServiceImpl$handleEmptyResult$2(this, interfaceC549040LYl, detectError, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public static void LIZLLL(String str, BachAlgorithmOutput bachAlgorithmOutput, InterfaceC549040LYl interfaceC549040LYl) {
        HashMap<String, BachObject>[] mapArr;
        if (bachAlgorithmOutput != null && (mapArr = bachAlgorithmOutput.m_dataMap) != null) {
            interfaceC549040LYl.LIZIZ(new C0GOV(str, ArraysKt___ArraysKt.toList(mapArr)));
        } else {
            C1G59.LJIILJJIL(C558760Lp1.LIZIZ, "DetectServiceImpl", "handleCustomResult detectImage result null");
            interfaceC549040LYl.LIZIZ(new C0GOV(str, null));
        }
    }

    public static void LJFF(String str, BachAlgorithmOutput bachAlgorithmOutput, BachAlgorithmSystem.BachErrorCode bachErrorCode, InterfaceC549040LYl interfaceC549040LYl) {
        HashMap<String, BachObject>[] mapArr;
        HashMap<String, BachObject>[] mapArr2;
        Double dValueOf;
        String str2;
        AlgorithmResultUnion algorithmResultUnion;
        AlgorithmResultUnion algorithmResultUnion2;
        AlgorithmResultUnion algorithmResultUnion3;
        C558760Lp1 c558760Lp1 = C558760Lp1.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detectImage result:");
        sb.append(bachAlgorithmOutput);
        sb.append(", map:");
        Long lValueOf = null;
        if (bachAlgorithmOutput != null) {
            mapArr = bachAlgorithmOutput.m_dataMap;
        } else {
            mapArr = null;
        }
        sb.append(mapArr);
        sb.append(", error:");
        sb.append(bachErrorCode);
        C1G59.LJIILJJIL(c558760Lp1, "DetectServiceImpl", StringBuilderCache.release(sb));
        if (bachAlgorithmOutput != null && (mapArr2 = bachAlgorithmOutput.m_dataMap) != null) {
            boolean z = false;
            HashMap map = (HashMap) ArraysKt___ArraysKt.getOrNull(mapArr2, 0);
            if (map != null) {
                BachObject bachObject = (BachObject) map.get("invalid");
                if (bachObject == null || (algorithmResultUnion3 = bachObject.valueResult) == null || !algorithmResultUnion3.boolVal) {
                    z = true;
                }
                BachObject bachObject2 = (BachObject) map.get("errorCode");
                if (bachObject2 != null && (algorithmResultUnion2 = bachObject2.valueResult) != null) {
                    dValueOf = Double.valueOf(algorithmResultUnion2.doubleVal);
                } else {
                    dValueOf = null;
                }
                BachObject bachObject3 = (BachObject) map.get("message");
                if (bachObject3 != null && (algorithmResultUnion = bachObject3.valueResult) != null) {
                    str2 = algorithmResultUnion.stringVal;
                } else {
                    str2 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("detectImage result valid:");
                sb2.append(z);
                sb2.append(", errorCode:");
                sb2.append(dValueOf);
                sb2.append(", message:");
                sb2.append(str2);
                C1G59.LJIILJJIL(c558760Lp1, "DetectServiceImpl", StringBuilderCache.release(sb2));
                if (dValueOf != null) {
                    lValueOf = Long.valueOf((long) dValueOf.doubleValue());
                }
                interfaceC549040LYl.LIZIZ(new C419250GPg(lValueOf, str, str2, str2, z));
                return;
            }
        }
        C1G59.LJIILJJIL(c558760Lp1, "DetectServiceImpl", "handleStandardResult detectImage result null");
        interfaceC549040LYl.LIZIZ(new C419250GPg(null, str, null, null, true));
    }
}

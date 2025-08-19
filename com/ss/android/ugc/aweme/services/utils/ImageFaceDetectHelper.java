package com.ss.android.ugc.aweme.services.utils;

import X.C0GU1;
import X.C2317371Fga;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.cache.Cache;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.services.bean.FaceDetectResult;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VERectF;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.algorithm.VEBachFaceDetectParam;
import com.ss.android.vesdk.algorithm.VEBachFaceDetectResult;
import com.ss.android.vesdk.algorithm.VEScanResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ImageFaceDetectHelper {
    public static final ImageFaceDetectHelper INSTANCE = new ImageFaceDetectHelper();
    public static final Lazy detectResultCache$delegate;
    public static final Lazy models$delegate;

    private final Cache<String, List<FaceDetectResult>> getDetectResultCache() {
        Object value = detectResultCache$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Cache) value;
    }

    public final List<String> getModels() {
        return (List) models$delegate.getValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        detectResultCache$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS333S0000000_35.get$arr$(235));
        models$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS333S0000000_35.get$arr$(236));
    }

    private final boolean isModelReady() {
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(AppContextManager.INSTANCE.getApplicationContext());
        C0GU1 c0gu1Create = iEffectPlatformFactoryLIZ.create(effectPlatformBuilder, true);
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setName("relation face detect");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = INSTANCE.getModels().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            Result.m1866constructorimpl(jSONObject.put("models", jSONArray));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ut.ima89", "ismodrea2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        effect.setModelNames(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return DownloadableModelSupport.getInstance().areRequirementsReady(c0gu1Create.getEffectManager(), effect);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.utils.ImageFaceDetectHelper$detectFace$1", f = "ImageFaceDetectHelper.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.services.utils.ImageFaceDetectHelper$detectFace$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends FaceDetectResult>>, Object> {
        public final /* synthetic */ Bitmap $bitmap;
        public final /* synthetic */ String $cacheKey;
        public final /* synthetic */ String $scene;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Bitmap bitmap, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$scene = str;
            this.$bitmap = bitmap;
            this.$cacheKey = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$scene, this.$bitmap, this.$cacheKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends FaceDetectResult>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<FaceDetectResult>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<FaceDetectResult>> continuation) {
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
                ImageFaceDetectHelper imageFaceDetectHelper = ImageFaceDetectHelper.INSTANCE;
                String str = this.$scene;
                this.label = 1;
                if (imageFaceDetectHelper.assertModelReady(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return ImageFaceDetectHelper.INSTANCE.detect(this.$bitmap, this.$cacheKey, this.$scene);
        }
    }

    public final Object assertModelReady(String str, Continuation<? super Unit> continuation) {
        C2317371Fga.LJ();
        if (isModelReady()) {
            log(str, "assertModelReady: model is ready.");
            return Unit.INSTANCE;
        }
        Object objDownloadModel = downloadModel(str, continuation);
        if (objDownloadModel == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objDownloadModel;
        }
        return Unit.INSTANCE;
    }

    public final void log(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene=");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        RelationLog.i("ImageFaceDetectHelper", StringBuilderCache.release(sb));
    }

    public final Object downloadModel(final String str, Continuation<? super Unit> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ImageFaceDetectHelper imageFaceDetectHelper = INSTANCE;
        imageFaceDetectHelper.log(str, "downloadModel: 开始下载模型");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, (String[]) imageFaceDetectHelper.getModels().toArray(new String[0]), new FetchResourcesListener() { // from class: com.ss.android.ugc.aweme.services.utils.ImageFaceDetectHelper$downloadModel$2$1
            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public void onSuccess() {
                ImageFaceDetectHelper imageFaceDetectHelper2 = ImageFaceDetectHelper.INSTANCE;
                String str2 = str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadModel：下载完成，耗时 ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms");
                imageFaceDetectHelper2.log(str2, StringBuilderCache.release(sb));
                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuation.resumeWith(unit);
            }

            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public void onFailed(Exception exc) {
                ImageFaceDetectHelper.INSTANCE.log(str, "downloadModel: 下载失败");
                if (exc == null) {
                    exc = new Exception("download fail");
                }
                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                Object objCreateFailure = ResultKt.createFailure(exc);
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuation.resumeWith(objCreateFailure);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return Unit.INSTANCE;
    }

    public final List<FaceDetectResult> detectFace(Bitmap bitmap, String str, String str2) {
        List<FaceDetectResult> ifPresent;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (ifPresent = getDetectResultCache().getIfPresent(str)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detectFace: 缓存中有，人脸个数=");
            sb.append(ifPresent.size());
            log(str2, StringBuilderCache.release(sb));
            return ifPresent;
        }
        return (List) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(str2, bitmap, str, null), 1, null);
    }

    public final List<FaceDetectResult> detect(Bitmap bitmap, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        log(str2, "detect: 开始检测人脸");
        VEBachFaceDetectParam vEBachFaceDetectParam = new VEBachFaceDetectParam();
        vEBachFaceDetectParam.bitmap = bitmap;
        List<VEScanResult> listScanPicture = VEUtils.scanPicture(vEBachFaceDetectParam);
        Intrinsics.checkNotNullExpressionValue(listScanPicture, "scanPicture(...)");
        ArrayList arrayList = new ArrayList();
        for (VEScanResult vEScanResult : listScanPicture) {
            if ((vEScanResult instanceof VEBachFaceDetectResult) && vEScanResult != null) {
                arrayList.add(vEScanResult);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            VEBachFaceDetectResult vEBachFaceDetectResult = (VEBachFaceDetectResult) it.next();
            VERectF rect = vEBachFaceDetectResult.getRect();
            if (rect == null) {
                rect = new VERectF();
            }
            float score = vEBachFaceDetectResult.getScore();
            float f = rect.fX;
            float f2 = 1;
            float f3 = rect.fY;
            arrayList2.add(new FaceDetectResult(score, new RectF(f, f2 - f3, rect.fWidth + f, (f2 - f3) + rect.fHeight)));
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            INSTANCE.getDetectResultCache().put(str, arrayList2);
        }
        log(str2, "detect: 检测结束，耗时 " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        return arrayList2;
    }
}

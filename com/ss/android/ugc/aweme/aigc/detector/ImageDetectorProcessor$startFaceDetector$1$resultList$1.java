package com.ss.android.ugc.aweme.aigc.detector;

import X.C0GF1;
import X.C676420QYj;
import X.C676430QYk;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VEImageDetectUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.detector.ImageDetectorProcessor$startFaceDetector$1$resultList$1", f = "ImageDetectorProcessor.kt", i = {0}, l = {MotionEventCompat.AXIS_GAS}, m = "invokeSuspend", n = {"veImageDetector"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class ImageDetectorProcessor$startFaceDetector$1$resultList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C0GF1>>, Object> {
    public final /* synthetic */ String $imagePath;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDetectorProcessor$startFaceDetector$1$resultList$1(String str, Continuation<? super ImageDetectorProcessor$startFaceDetector$1$resultList$1> continuation) {
        super(2, continuation);
        this.$imagePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageDetectorProcessor$startFaceDetector$1$resultList$1(this.$imagePath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C0GF1>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C0GF1>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C0GF1>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VEImageDetectUtils vEImageDetectUtils;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                vEImageDetectUtils = (VEImageDetectUtils) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            vEImageDetectUtils = new VEImageDetectUtils();
            vEImageDetectUtils.init();
            C676430QYk c676430QYk = new C676430QYk(vEImageDetectUtils);
            final C676420QYj c676420QYj = new C676420QYj(this.$imagePath, CollectionsKt__CollectionsKt.arrayListOf("face"));
            this.L$0 = vEImageDetectUtils;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, String.valueOf(c676420QYj));
            final ArrayList arrayList = new ArrayList();
            c676430QYk.LIZ.setDetectImageContentListener(new VEImageDetectUtils.IDetectImageResultListener() { // from class: X.0QYi
                @Override // com.ss.android.vesdk.VEImageDetectUtils.IDetectImageResultListener
                public final void onDetectResult(String str, String str2, String str3, boolean z) {
                    ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("path=");
                    sb.append(str2);
                    sb.append(",scanAlgorithm=");
                    sb.append(str3);
                    sb.append(",scanResult=");
                    sb.append(z);
                    ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
                    C676420QYj c676420QYj2 = c676420QYj;
                    if (Intrinsics.areEqual(c676420QYj2.LIZ, str2) && CollectionsKt___CollectionsKt.contains(c676420QYj2.LIZIZ, str3)) {
                        arrayList.add(new C0GF1(str, str2, str3, z));
                        if (arrayList.size() == c676420QYj.LIZIZ.size()) {
                            CancellableContinuation<List<C0GF1>> cancellableContinuation = cancellableContinuationImpl;
                            List<C0GF1> list = arrayList;
                            Result.m1866constructorimpl(list);
                            cancellableContinuation.resumeWith(list);
                        }
                    }
                }
            });
            c676430QYk.LIZ.detectImageContent("", c676420QYj.LIZ, c676420QYj.LIZIZ, c676420QYj.LIZJ, c676420QYj.LIZLLL);
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        vEImageDetectUtils.destroy();
        return obj;
    }
}

package com.ss.android.ugc.aweme.listen.v2.viewholder;

import X.C557470Lmw;
import android.graphics.Bitmap;
import com.bytedance.dux.image.DuxImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.viewholder.LACompilationGaussVH$bind$2$onCompleted$1$1$1", f = "LACompilationGaussVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LACompilationGaussVH$bind$2$onCompleted$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ DuxImageView $target;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACompilationGaussVH$bind$2$onCompleted$1$1$1(DuxImageView duxImageView, Bitmap bitmap, Continuation<? super LACompilationGaussVH$bind$2$onCompleted$1$1$1> continuation) {
        super(2, continuation);
        this.$target = duxImageView;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LACompilationGaussVH$bind$2$onCompleted$1$1$1 lACompilationGaussVH$bind$2$onCompleted$1$1$1 = new LACompilationGaussVH$bind$2$onCompleted$1$1$1(this.$target, this.$bitmap, continuation);
        lACompilationGaussVH$bind$2$onCompleted$1$1$1.L$0 = obj;
        return lACompilationGaussVH$bind$2$onCompleted$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DuxImageView duxImageView = this.$target;
            Bitmap bitmapLIZ = C557470Lmw.LIZ(duxImageView.getContext(), this.$bitmap, duxImageView.getWidth() / 18, duxImageView.getHeight() / 18);
            if (bitmapLIZ != null) {
                return C557470Lmw.LIZJ(bitmapLIZ);
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

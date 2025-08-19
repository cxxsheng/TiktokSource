package com.ss.android.ugc.aweme.feed.ui.colouring;

import X.C2293861Ejl;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.juggle.ab.FeedColouringExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring$fillBlur$1$1$blurBitmap$1", f = "HorizontalVideoColouring.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HorizontalVideoLocalColouring$fillBlur$1$1$blurBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ Bitmap $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoLocalColouring$fillBlur$1$1$blurBitmap$1(Bitmap bitmap, Continuation<? super HorizontalVideoLocalColouring$fillBlur$1$1$blurBitmap$1> continuation) {
        super(2, continuation);
        this.$it = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HorizontalVideoLocalColouring$fillBlur$1$1$blurBitmap$1(this.$it, continuation);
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
            return C2293861Ejl.LJFF(this.$it, FeedColouringExperiment.LIZ().getHorizontalBlurScale(), FeedColouringExperiment.LIZ().getHorizontalBlurRadius());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

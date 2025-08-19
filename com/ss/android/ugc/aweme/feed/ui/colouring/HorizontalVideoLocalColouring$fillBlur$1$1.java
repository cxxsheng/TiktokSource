package com.ss.android.ugc.aweme.feed.ui.colouring;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.juggle.ab.FeedColouringExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring$fillBlur$1$1", f = "HorizontalVideoColouring.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HorizontalVideoLocalColouring$fillBlur$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $it;
    public int label;
    public final /* synthetic */ HorizontalVideoLocalColouring this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoLocalColouring$fillBlur$1$1(HorizontalVideoLocalColouring horizontalVideoLocalColouring, Bitmap bitmap, Continuation<? super HorizontalVideoLocalColouring$fillBlur$1$1> continuation) {
        super(2, continuation);
        this.this$0 = horizontalVideoLocalColouring;
        this.$it = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HorizontalVideoLocalColouring$fillBlur$1$1(this.this$0, this.$it, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
            HorizontalVideoLocalColouring$fillBlur$1$1$blurBitmap$1 horizontalVideoLocalColouring$fillBlur$1$1$blurBitmap$1 = new HorizontalVideoLocalColouring$fillBlur$1$1$blurBitmap$1(this.$it, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, horizontalVideoLocalColouring$fillBlur$1$1$blurBitmap$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Bitmap bitmap = (Bitmap) obj;
        if (this.this$0.LIZIZ()) {
            return Unit.INSTANCE;
        }
        this.this$0.e.setImageBitmap(bitmap);
        this.this$0.e.setImageAlpha(FeedColouringExperiment.LIZ().getHorizontalColorTransparency());
        this.this$0.e.setVisibility(0);
        return Unit.INSTANCE;
    }
}

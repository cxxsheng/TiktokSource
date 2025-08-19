package com.ss.android.ugc.aweme.playlet.payment.presenter;

import X.C1777120wEl;
import X.C2293841Ejj;
import X.C817590VvW;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.payment.presenter.PlayletPaymentPresenter$gaussianBlur$2", f = "PlayletPaymentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PlayletPaymentPresenter$gaussianBlur$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ String $imageUrl;
    public int label;
    public final /* synthetic */ C817590VvW this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletPaymentPresenter$gaussianBlur$2(String str, C817590VvW c817590VvW, Continuation<? super PlayletPaymentPresenter$gaussianBlur$2> continuation) {
        super(2, continuation);
        this.$imageUrl = str;
        this.this$0 = c817590VvW;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletPaymentPresenter$gaussianBlur$2(this.$imageUrl, this.this$0, continuation);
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
            Drawable drawableLIZ = C1777120wEl.LIZ(this.$imageUrl);
            Intrinsics.checkNotNull(drawableLIZ, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap = ((BitmapDrawable) drawableLIZ).getBitmap();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            C2293841Ejj.LIZJ(bitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, this.this$0.getQContext().context(), 24);
            bitmap.recycle();
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

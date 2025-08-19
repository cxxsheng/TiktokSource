package com.ss.android.ugc.aweme.lvideo.theater;

import X.C09I5;
import X.C09I9;
import android.graphics.drawable.GradientDrawable;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2$parseTopMaskColor$1$1", f = "LVTheaterPageFragmentV2.kt", i = {}, l = {540}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageFragmentV2$parseTopMaskColor$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ UrlModel $cover;
    public int label;
    public final /* synthetic */ LVTheaterPageFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageFragmentV2$parseTopMaskColor$1$1(LVTheaterPageFragmentV2 lVTheaterPageFragmentV2, UrlModel urlModel, Continuation<? super LVTheaterPageFragmentV2$parseTopMaskColor$1$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageFragmentV2;
        this.$cover = urlModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTheaterPageFragmentV2$parseTopMaskColor$1$1(this.this$0, this.$cover, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            TheaterPageVM theaterPageVM = (TheaterPageVM) this.this$0.k.getValue();
            UrlModel urlModel = this.$cover;
            this.label = 1;
            obj = theaterPageVM.Yk1(urlModel, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C09I5 c09i5 = (C09I5) obj;
        if (c09i5 instanceof C09I9) {
            int iIntValue = ((Number) ((C09I9) c09i5).LIZIZ).intValue();
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iIntValue, iIntValue & ViewCompat.MEASURED_SIZE_MASK});
            ((HashMap) this.this$0.p.getValue()).put(this.$cover, gradientDrawable);
            this.this$0._$_findCachedViewById(R.id.sze).setBackground(gradientDrawable);
            this.this$0._$_findCachedViewById(R.id.sze).setVisibility(0);
        } else {
            this.this$0._$_findCachedViewById(R.id.sze).setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}

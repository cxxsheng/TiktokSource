package com.ss.android.ugc.aweme.im.streak.widget;

import X.C552420Len;
import X.C552500Lev;
import X.C552530Ley;
import android.graphics.Bitmap;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$iconDeferred$1", f = "ImStreakPetWidgetManager.kt", i = {}, l = {547}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$iconDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ C552500Lev $info;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$iconDeferred$1(C552500Lev c552500Lev, Continuation<? super ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$iconDeferred$1> continuation) {
        super(2, continuation);
        this.$info = c552500Lev;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$iconDeferred$1(this.$info, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZJ;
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
            C552420Len c552420LenLJII = this.$info.LJII();
            if (c552420LenLJII != null) {
                strLIZJ = c552420LenLJII.LIZJ();
            } else {
                strLIZJ = null;
            }
            float f = 32;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.label = 1;
            obj = C552530Ley.LJIIIIZZ(iRoundToInt, iRoundToInt2, strLIZJ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}

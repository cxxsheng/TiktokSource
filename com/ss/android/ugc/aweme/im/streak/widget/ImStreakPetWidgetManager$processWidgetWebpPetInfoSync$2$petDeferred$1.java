package com.ss.android.ugc.aweme.im.streak.widget;

import X.C1748600vUl;
import X.C552430Leo;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petDeferred$1", f = "ImStreakPetWidgetManager.kt", i = {}, l = {575}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ boolean $canShowStaticPetWithoutBg;
    public final /* synthetic */ C552430Leo $currentPetInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petDeferred$1(boolean z, C552430Leo c552430Leo, Continuation<? super ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petDeferred$1> continuation) {
        super(2, continuation);
        this.$canShowStaticPetWithoutBg = z;
        this.$currentPetInfo = c552430Leo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImStreakPetWidgetManager$processWidgetWebpPetInfoSync$2$petDeferred$1(this.$canShowStaticPetWithoutBg, this.$currentPetInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZLLL;
        String strLJ;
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
            obj = null;
            if (!this.$canShowStaticPetWithoutBg) {
                C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                C552430Leo c552430Leo = this.$currentPetInfo;
                if (c552430Leo != null) {
                    strLIZLLL = c552430Leo.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                C552430Leo c552430Leo2 = this.$currentPetInfo;
                if (c552430Leo2 != null) {
                    strLJ = c552430Leo2.LJ();
                } else {
                    strLJ = null;
                }
                String strLIZIZ = c1748600vUl.LIZIZ(strLIZLLL, strLJ);
                if (strLIZIZ != null) {
                    float f = 155;
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    this.label = 1;
                    obj = C552530Ley.LJIIIIZZ(iRoundToInt, iRoundToInt2, strLIZIZ, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return obj;
    }
}

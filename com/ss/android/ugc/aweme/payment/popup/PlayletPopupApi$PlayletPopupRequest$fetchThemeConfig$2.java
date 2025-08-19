package com.ss.android.ugc.aweme.payment.popup;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.payment.popup.PlayletPopupApi;
import com.ss.android.ugc.aweme.payment.popup.model.ThemeConfigResponse;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.popup.PlayletPopupApi$PlayletPopupRequest$fetchThemeConfig$2", f = "PlayletPopupApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PlayletPopupApi$PlayletPopupRequest$fetchThemeConfig$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends ThemeConfigResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $configKey;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletPopupApi$PlayletPopupRequest$fetchThemeConfig$2(String str, Continuation<? super PlayletPopupApi$PlayletPopupRequest$fetchThemeConfig$2> continuation) {
        super(2, continuation);
        this.$configKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletPopupApi$PlayletPopupRequest$fetchThemeConfig$2 playletPopupApi$PlayletPopupRequest$fetchThemeConfig$2 = new PlayletPopupApi$PlayletPopupRequest$fetchThemeConfig$2(this.$configKey, continuation);
        playletPopupApi$PlayletPopupRequest$fetchThemeConfig$2.L$0 = obj;
        return playletPopupApi$PlayletPopupRequest$fetchThemeConfig$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends ThemeConfigResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<ThemeConfigResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<ThemeConfigResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            Lazy lazy = PlayletPopupApi.PlayletPopupRequest.LIZ;
            Object value = PlayletPopupApi.PlayletPopupRequest.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String str = this.$configKey;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = ((PlayletPopupApi) value).fetchThemeConfig(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(obj);
        Result resultM1865boximpl = Result.m1865boximpl(obj);
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

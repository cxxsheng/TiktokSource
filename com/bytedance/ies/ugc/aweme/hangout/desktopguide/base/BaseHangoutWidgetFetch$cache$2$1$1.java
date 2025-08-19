package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetFetch$cache$2$1$1", f = "BaseHangoutWidgetFetch.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseHangoutWidgetFetch$cache$2$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $it;
    public final /* synthetic */ String $k;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHangoutWidgetFetch$cache$2$1$1(String str, Object obj, Continuation<? super BaseHangoutWidgetFetch$cache$2$1$1> continuation) {
        super(1, continuation);
        this.$k = str;
        this.$it = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BaseHangoutWidgetFetch$cache$2$1$1(this.$k, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            HangoutWidgetProcessHelper hangoutWidgetProcessHelper = HangoutWidgetProcessHelper.LIZ;
            String str = this.$k;
            Object obj2 = this.$it;
            hangoutWidgetProcessHelper.getClass();
            HangoutWidgetProcessHelper.LJ(obj2, str);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

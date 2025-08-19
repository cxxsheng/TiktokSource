package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS137S1200000_8;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction$performCheckShow$1", f = "BaseHangoutWidgetAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseHangoutWidgetAction$performCheckShow$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ BaseHangoutWidgetAction<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHangoutWidgetAction$performCheckShow$1(BaseHangoutWidgetAction<Object> baseHangoutWidgetAction, Context context, String str, Continuation<? super BaseHangoutWidgetAction$performCheckShow$1> continuation) {
        super(1, continuation);
        this.this$0 = baseHangoutWidgetAction;
        this.$context = context;
        this.$aid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BaseHangoutWidgetAction$performCheckShow$1(this.this$0, this.$context, this.$aid, continuation);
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
            BaseHangoutWidgetAction<Object> baseHangoutWidgetAction = this.this$0;
            Context context = this.$context;
            String aid = this.$aid;
            BaseHangoutWidgetRepository<Object> baseHangoutWidgetRepository = baseHangoutWidgetAction.j;
            ALambdaS137S1200000_8 aLambdaS137S1200000_8 = new ALambdaS137S1200000_8((BaseHangoutWidgetAction) baseHangoutWidgetAction, (BaseHangoutWidgetAction<Object>) aid, (String) context, (Context) 0);
            baseHangoutWidgetRepository.getClass();
            Intrinsics.checkNotNullParameter(aid, "aid");
            Lazy lazy = HangoutWidgetUtils.LIZ;
            HangoutWidgetUtils.LIZ(new BaseHangoutWidgetRepository$checkHistory$1(baseHangoutWidgetRepository, aid, aLambdaS137S1200000_8, null));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

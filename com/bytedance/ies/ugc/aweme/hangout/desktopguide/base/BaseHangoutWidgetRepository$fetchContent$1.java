package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository$fetchContent$1", f = "BaseHangoutWidgetRepository.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseHangoutWidgetRepository$fetchContent$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Object, Unit> $callback;
    public int label;
    public final /* synthetic */ BaseHangoutWidgetRepository<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHangoutWidgetRepository$fetchContent$1(BaseHangoutWidgetRepository<Object> baseHangoutWidgetRepository, Function1<Object, Unit> function1, Continuation<? super BaseHangoutWidgetRepository$fetchContent$1> continuation) {
        super(1, continuation);
        this.this$0 = baseHangoutWidgetRepository;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BaseHangoutWidgetRepository$fetchContent$1(this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x027e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a2 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 893
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository$fetchContent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

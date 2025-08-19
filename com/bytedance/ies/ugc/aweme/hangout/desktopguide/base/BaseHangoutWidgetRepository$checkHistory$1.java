package com.bytedance.ies.ugc.aweme.hangout.desktopguide.base;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository$checkHistory$1", f = "BaseHangoutWidgetRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseHangoutWidgetRepository$checkHistory$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Function0<Unit> $callback;
    public int label;
    public final /* synthetic */ BaseHangoutWidgetRepository<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHangoutWidgetRepository$checkHistory$1(BaseHangoutWidgetRepository<Object> baseHangoutWidgetRepository, String str, Function0<Unit> function0, Continuation<? super BaseHangoutWidgetRepository$checkHistory$1> continuation) {
        super(1, continuation);
        this.this$0 = baseHangoutWidgetRepository;
        this.$aid = str;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BaseHangoutWidgetRepository$checkHistory$1(this.this$0, this.$aid, this.$callback, continuation);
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
            BaseHangoutWidgetRepository<Object> baseHangoutWidgetRepository = this.this$0;
            String aid = this.$aid;
            baseHangoutWidgetRepository.getClass();
            Intrinsics.checkNotNullParameter(aid, "aid");
            List<Aweme> listLJIIIZ = baseHangoutWidgetRepository.LJIIIZ();
            if (listLJIIIZ != null && (!(listLJIIIZ instanceof Collection) || !listLJIIIZ.isEmpty())) {
                Iterator<T> it = listLJIIIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(aid, ((Aweme) it.next()).getAid())) {
                        this.this$0.log("checkHistory callback");
                        this.$callback.invoke();
                        break;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

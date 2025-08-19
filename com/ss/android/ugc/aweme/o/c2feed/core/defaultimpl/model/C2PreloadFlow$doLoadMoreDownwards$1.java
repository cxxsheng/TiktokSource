package com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.model;

import androidx.core.view.MotionEventCompat;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.model.C2PreloadFlow$doLoadMoreDownwards$1", f = "C2PreloadFlow.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class C2PreloadFlow$doLoadMoreDownwards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C2PreloadFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2PreloadFlow$doLoadMoreDownwards$1(C2PreloadFlow c2PreloadFlow, Continuation<? super C2PreloadFlow$doLoadMoreDownwards$1> continuation) {
        super(2, continuation);
        this.this$0 = c2PreloadFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2PreloadFlow$doLoadMoreDownwards$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List mutableList;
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
            C2PreloadFlow c2PreloadFlow = this.this$0;
            this.label = 1;
            c2PreloadFlow.getClass();
            obj = CollectionsKt__CollectionsKt.emptyList();
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        if (list != null && !list.isEmpty()) {
            C2PreloadFlow c2PreloadFlow2 = this.this$0;
            if (list != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList = null;
            }
            c2PreloadFlow2.yl1(mutableList, true);
        } else {
            this.this$0.xl1();
        }
        return Unit.INSTANCE;
    }
}

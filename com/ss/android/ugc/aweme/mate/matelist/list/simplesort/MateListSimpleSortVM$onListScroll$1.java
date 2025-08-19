package com.ss.android.ugc.aweme.mate.matelist.list.simplesort;

import X.C370730EYq;
import X.C370790EYw;
import X.InterfaceC375120EgV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$onListScroll$1", f = "MateListSimpleSortVM.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListSimpleSortVM$onListScroll$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC375120EgV $splitItem;
    public int label;
    public final /* synthetic */ MateListSimpleSortVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListSimpleSortVM$onListScroll$1(InterfaceC375120EgV interfaceC375120EgV, MateListSimpleSortVM mateListSimpleSortVM, Continuation<? super MateListSimpleSortVM$onListScroll$1> continuation) {
        super(2, continuation);
        this.$splitItem = interfaceC375120EgV;
        this.this$0 = mateListSimpleSortVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListSimpleSortVM$onListScroll$1(this.$splitItem, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<C370730EYq> mutableStateFlowInvoke;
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
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onListScroll_emit_slide_index_");
            sb.append(this.$splitItem.getClass());
            socialLog.LIZLLL("mate_list_sort", StringBuilderCache.release(sb));
            Function0<? extends MutableStateFlow<C370730EYq>> function0 = this.this$0.e;
            if (function0 != null && (mutableStateFlowInvoke = function0.invoke()) != null) {
                C370730EYq c370730EYq = new C370730EYq(C370790EYw.LIZ(this.$splitItem), false);
                this.label = 1;
                if (mutableStateFlowInvoke.emit(c370730EYq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}

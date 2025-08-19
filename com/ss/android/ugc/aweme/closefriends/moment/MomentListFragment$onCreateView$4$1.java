package com.ss.android.ugc.aweme.closefriends.moment;

import X.InterfaceC1403840mWh;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment$onCreateView$4$1", f = "MomentListFragment.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MomentListFragment$onCreateView$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $clickFrom;
    public int label;
    public final /* synthetic */ MomentListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentListFragment$onCreateView$4$1(MomentListFragment momentListFragment, String str, Continuation<? super MomentListFragment$onCreateView$4$1> continuation) {
        super(2, continuation);
        this.this$0 = momentListFragment;
        this.$clickFrom = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentListFragment$onCreateView$4$1(this.this$0, this.$clickFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        MutableLiveData mutableLiveDataLJIJI;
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
            MomentMemoryManager momentMemoryManagerVV = this.this$0.vV();
            FragmentActivity activity = this.this$0.getActivity();
            InterfaceC1403840mWh interfaceC1403840mWh = this.this$0.k;
            if (interfaceC1403840mWh != null && (mutableLiveDataLJIJI = interfaceC1403840mWh.LJIJI()) != null) {
                list = (List) mutableLiveDataLJIJI.getValue();
            } else {
                list = null;
            }
            String str = this.$clickFrom;
            this.label = 1;
            if (momentMemoryManagerVV.LJ(activity, list, str, "moment_memory_aggregation_page") == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

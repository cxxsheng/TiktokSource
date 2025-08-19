package com.ss.android.ugc.aweme.closefriends.moment;

import X.C1402420mUP;
import X.C1405530mZQ;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment$memoryFetchSelf$1$result$1$1", f = "MomentListFragment.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MomentListFragment$memoryFetchSelf$1$result$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ String $clickFrom;
    public final /* synthetic */ C1405530mZQ $it;
    public int label;
    public final /* synthetic */ MomentListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentListFragment$memoryFetchSelf$1$result$1$1(C1405530mZQ c1405530mZQ, MomentListFragment momentListFragment, Activity activity, String str, Continuation<? super MomentListFragment$memoryFetchSelf$1$result$1$1> continuation) {
        super(2, continuation);
        this.$it = c1405530mZQ;
        this.this$0 = momentListFragment;
        this.$activity = activity;
        this.$clickFrom = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentListFragment$memoryFetchSelf$1$result$1$1(this.$it, this.this$0, this.$activity, this.$clickFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            List<Aweme> listLIZ = this.$it.LIZ();
            if (listLIZ != null && !listLIZ.isEmpty()) {
                MomentMemoryManager momentMemoryManagerVV = this.this$0.vV();
                Activity activity = this.$activity;
                List listLIZIZ = C1402420mUP.LIZIZ(this.$it.LIZ());
                String str = this.$clickFrom;
                this.label = 1;
                if (momentMemoryManagerVV.LJ(activity, listLIZIZ, str, "moment_memory_aggregation_page") == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.this$0.vV().LJI(R.string.__res_0x7f112d87, this.$activity);
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}

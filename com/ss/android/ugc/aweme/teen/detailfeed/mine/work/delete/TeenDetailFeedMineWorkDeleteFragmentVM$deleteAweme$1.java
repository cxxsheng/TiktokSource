package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.delete;

import X.C0LSA;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.detailfeed.mine.work.delete.TeenDetailFeedMineWorkDeleteFragmentVM$deleteAweme$1", f = "TeenDetailFeedMineWorkDeleteFragmentVM.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TeenDetailFeedMineWorkDeleteFragmentVM$deleteAweme$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public int label;
    public final /* synthetic */ TeenDetailFeedMineWorkDeleteFragmentVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenDetailFeedMineWorkDeleteFragmentVM$deleteAweme$1(TeenDetailFeedMineWorkDeleteFragmentVM teenDetailFeedMineWorkDeleteFragmentVM, String str, Continuation<? super TeenDetailFeedMineWorkDeleteFragmentVM$deleteAweme$1> continuation) {
        super(2, continuation);
        this.this$0 = teenDetailFeedMineWorkDeleteFragmentVM;
        this.$aid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenDetailFeedMineWorkDeleteFragmentVM$deleteAweme$1(this.this$0, this.$aid, continuation);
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
            this.this$0.a.postValue(new C0LSA(1, null));
            TeenDetailFeedMineWorkDeleteFragmentVM teenDetailFeedMineWorkDeleteFragmentVM = this.this$0;
            String str = this.$aid;
            this.label = 1;
            teenDetailFeedMineWorkDeleteFragmentVM.getClass();
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TeenDetailFeedMineWorkDeleteFragmentVM$deleteAwemeInner$2(str, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            this.this$0.a.postValue(new C0LSA(0, baseResponse));
        } else {
            this.this$0.Zk1(this.$aid, null);
        }
        return Unit.INSTANCE;
    }
}

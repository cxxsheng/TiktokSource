package com.ss.android.ugc.aweme.payment.adcharge.bottomaction;

import X.C1691750u14;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.request.CustomizedFreeStrategyRequest;
import java.util.HashSet;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil$onStrategyResult$2", f = "NewIAAClickFreeUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class NewIAAClickFreeUtil$onStrategyResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ C1691750u14 $chargeVM;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewIAAClickFreeUtil$onStrategyResult$2(Aweme aweme, C1691750u14 c1691750u14, Continuation<? super NewIAAClickFreeUtil$onStrategyResult$2> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$chargeVM = c1691750u14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewIAAClickFreeUtil$onStrategyResult$2(this.$aweme, this.$chargeVM, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<Pair<String, String>> mutableLiveData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            HashSet<String> hashSet = CustomizedFreeStrategyRequest.LIZ;
            String aid = this.$aweme.getAid();
            if (aid != null) {
                CustomizedFreeStrategyRequest.LIZ.add(aid);
            }
            C1691750u14 c1691750u14 = this.$chargeVM;
            if (c1691750u14 != null && (mutableLiveData = c1691750u14.f) != null) {
                String aid2 = this.$aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                mutableLiveData.postValue(new Pair<>(aid2, "feed_watch_free"));
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

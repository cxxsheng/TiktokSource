package com.ss.android.ugc.aweme.playlet.pocket.pagetask;

import X.C1694220u53;
import X.C1695620u7J;
import androidx.fragment.app.FragmentActivity;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.pocket.pagetask.PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$2", f = "PlayletPlayIAAPageTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $context;
    public final /* synthetic */ Map<String, String> $mobParams;
    public final /* synthetic */ C1694220u53 $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$2(FragmentActivity fragmentActivity, C1694220u53 c1694220u53, Map<String, String> map, Continuation<? super PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$2> continuation) {
        super(2, continuation);
        this.$context = fragmentActivity;
        this.$params = c1694220u53;
        this.$mobParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletPlayIAAPageTask$openGrowthAd$2$1$onHasFullRight$2(this.$context, this.$params, this.$mobParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1695620u7J c1695620u7J = C1695620u7J.LIZIZ;
            FragmentActivity fragmentActivity = this.$context;
            if (fragmentActivity != null) {
                numBoxInt = Boxing.boxInt(fragmentActivity.hashCode());
            } else {
                numBoxInt = null;
            }
            c1695620u7J.LJII(String.valueOf(numBoxInt), this.$params.LIZLLL, this.$mobParams);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

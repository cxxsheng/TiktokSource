package com.ss.android.ugc.aweme.watchlater.fragment;

import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment$resetWatchLaterInfoByIds$1", f = "BaseListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BaseListFragment$resetWatchLaterInfoByIds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Set<String> $set;
    public int label;
    public final /* synthetic */ BaseListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseListFragment$resetWatchLaterInfoByIds$1(Set<String> set, BaseListFragment baseListFragment, Continuation<? super BaseListFragment$resetWatchLaterInfoByIds$1> continuation) {
        super(2, continuation);
        this.$set = set;
        this.this$0 = baseListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseListFragment$resetWatchLaterInfoByIds$1(this.$set, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Set<String> set = this.$set;
            if (set != null) {
                BaseListFragment baseListFragment = this.this$0;
                for (String str : set) {
                    Object value = baseListFragment.q.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Aweme awemeById = ((IAwemeService) value).getAwemeById(str);
                    if (awemeById != null) {
                        awemeById.watchLaterInfo = null;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

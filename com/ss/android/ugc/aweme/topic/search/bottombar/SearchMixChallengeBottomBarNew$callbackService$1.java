package com.ss.android.ugc.aweme.topic.search.bottombar;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.topic.util.ShootUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.topic.search.bottombar.SearchMixChallengeBottomBarNew$callbackService$1", f = "SearchMixChallengeBottomBarNew.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SearchMixChallengeBottomBarNew$callbackService$1 extends SuspendLambda implements Function1<Continuation<? super ICallbackService>, Object> {
    public int label;
    public final /* synthetic */ SearchMixChallengeBottomBarNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMixChallengeBottomBarNew$callbackService$1(SearchMixChallengeBottomBarNew searchMixChallengeBottomBarNew, Continuation<? super SearchMixChallengeBottomBarNew$callbackService$1> continuation) {
        super(1, continuation);
        this.this$0 = searchMixChallengeBottomBarNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SearchMixChallengeBottomBarNew$callbackService$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ICallbackService> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FragmentActivity fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context);
            if (fragmentActivityAsFragmentActivity != null) {
                ShootUtils shootUtils = ShootUtils.LIZ;
                this.label = 1;
                obj = shootUtils.LIZ(fragmentActivityAsFragmentActivity, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return null;
            }
        }
        return obj;
    }
}

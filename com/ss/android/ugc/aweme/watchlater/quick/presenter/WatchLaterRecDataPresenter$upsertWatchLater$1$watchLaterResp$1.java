package com.ss.android.ugc.aweme.watchlater.quick.presenter;

import X.C2199921Awd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterStruct;
import com.ss.android.ugc.aweme.watchlater.service.IWatchLaterNetApiService;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterRecDataPresenter$upsertWatchLater$1$watchLaterResp$1", f = "WatchLaterRecDataPresenter.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class WatchLaterRecDataPresenter$upsertWatchLater$1$watchLaterResp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WatchLaterStruct>, Object> {
    public final /* synthetic */ List<Aweme> $awemeList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WatchLaterRecDataPresenter$upsertWatchLater$1$watchLaterResp$1(List<? extends Aweme> list, Continuation<? super WatchLaterRecDataPresenter$upsertWatchLater$1$watchLaterResp$1> continuation) {
        super(2, continuation);
        this.$awemeList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterRecDataPresenter$upsertWatchLater$1$watchLaterResp$1(this.$awemeList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WatchLaterStruct> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                IWatchLaterNetApiService iWatchLaterNetApiServiceLIZLLL = C2199921Awd.LIZIZ.LIZLLL();
                List<Aweme> list = this.$awemeList;
                this.label = 1;
                obj = iWatchLaterNetApiServiceLIZLLL.LIZLLL(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (WatchLaterStruct) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.q.pre.WatchLaterRecDataPresenter$upsertWatchLater$1$watchLaterResp$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}

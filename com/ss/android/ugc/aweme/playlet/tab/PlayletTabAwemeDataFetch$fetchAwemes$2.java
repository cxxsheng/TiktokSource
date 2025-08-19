package com.ss.android.ugc.aweme.playlet.tab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.QueryAwemeDetailParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.tab.PlayletTabAwemeDataFetch$fetchAwemes$2", f = "PlayletTabAwemeDataFetch.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PlayletTabAwemeDataFetch$fetchAwemes$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $finalIds;
    public final /* synthetic */ String $imprId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletTabAwemeDataFetch$fetchAwemes$2(Ref.ObjectRef<String> objectRef, String str, Continuation<? super PlayletTabAwemeDataFetch$fetchAwemes$2> continuation) {
        super(2, continuation);
        this.$finalIds = objectRef;
        this.$imprId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletTabAwemeDataFetch$fetchAwemes$2(this.$finalIds, this.$imprId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        List<Aweme> items;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<String> objectRef = this.$finalIds;
            try {
                DetailFeedManager.LIZ.getClass();
                DetailFeedService detailFeedServiceLIZ = DetailFeedManager.LIZ();
                QueryAwemeDetailParam queryAwemeDetailParam = new QueryAwemeDetailParam();
                queryAwemeDetailParam.LJIIIIZZ("[" + objectRef.element + ']');
                queryAwemeDetailParam.LJIIIZ(300);
                objCreateFailure = detailFeedServiceLIZ.queryBatchAweme(queryAwemeDetailParam);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.tab.PlayletTabAwemeDataFetch$fetchAwemes$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String str = this.$imprId;
            if (Result.m1873isSuccessimpl(objCreateFailure) && (items = ((BatchDetailList) objCreateFailure).getItems()) != null) {
                for (Aweme aweme : items) {
                    aweme.setRequestId(str);
                    AwemeService.LJIJI().LLIIIZ(aweme);
                }
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

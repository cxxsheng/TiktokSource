package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020740cYn;
import X.C1020750cYo;
import X.C142P;
import X.C20218813x9;
import X.InterfaceC1020340cY9;
import X.InterfaceC1022320cbL;
import X.InterfaceC410620Fwf;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes17.dex */
public final class NotifySuccessHandler extends FollowFeedResponseHandler {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.NotifySuccessHandler$handle$2", f = "NotifySuccessHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.NotifySuccessHandler$handle$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FollowFeedList $data;
        public final /* synthetic */ FollowFeedModelV2 $model;
        public final /* synthetic */ C20218813x9 $params;
        public final /* synthetic */ C1020750cYo<FollowFeedList> $response;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FollowFeedModelV2 followFeedModelV2, C20218813x9 c20218813x9, FollowFeedList followFeedList, C1020750cYo<FollowFeedList> c1020750cYo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$model = followFeedModelV2;
            this.$params = c20218813x9;
            this.$data = followFeedList;
            this.$response = c1020750cYo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotifySuccessHandler.this.new AnonymousClass2(this.$model, this.$params, this.$data, this.$response, continuation);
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
                NotifySuccessHandler.this.notifySuccess(this.$model, this.$params, this.$data, C1020740cYn.LIZJ(this.$response));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1020750cYo<FollowFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
        FollowFeedList followFeedList = c1020750cYoRequest.LIZ;
        if (followFeedList == null) {
            return Unit.INSTANCE;
        }
        C20218813x9 c20218813x9 = followFeedModelV2LIZIZ.n;
        if (c20218813x9 == null) {
            return Unit.INSTANCE;
        }
        C142P c142p = C142P.LIZ;
        C142P.LJIIJ = 0;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(followFeedModelV2LIZIZ, c20218813x9, followFeedList, c1020750cYoRequest, null), 3, null);
        Object objLIZ = interfaceC1020340cY9.LIZ(c1020750cYoRequest, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    public final void notifySuccess(FollowFeedModelV2 followFeedModelV2, C20218813x9 c20218813x9, FollowFeedList followFeedList, boolean z) {
        followFeedModelV2.mIsLoading = false;
        int listQueryType = followFeedModelV2.getListQueryType();
        FollowFeedListWrapper followFeedListWrapper = new FollowFeedListWrapper(c20218813x9, followFeedList, followFeedModelV2.p);
        if (followFeedModelV2.u && followFeedModelV2.mListQueryType == 4) {
            followFeedModelV2.mListQueryType = 1;
            ALog.i("FollowFeedModelV2", "修改ListQueryType: LoadMore -> Refresh");
        }
        Iterator<InterfaceC1022320cbL<FollowFeedListWrapper>> it = followFeedModelV2.y.iterator();
        while (it.hasNext()) {
            it.next().LIZ(listQueryType, followFeedListWrapper);
        }
        if (z) {
            List<InterfaceC410620Fwf> mNotifyListeners = followFeedModelV2.mNotifyListeners;
            Intrinsics.checkNotNullExpressionValue(mNotifyListeners, "mNotifyListeners");
            Iterator<InterfaceC410620Fwf> it2 = mNotifyListeners.iterator();
            while (it2.hasNext()) {
                it2.next().onSuccess();
            }
        }
    }
}

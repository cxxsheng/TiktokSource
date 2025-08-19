package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020740cYn;
import X.C1020750cYo;
import X.C20218813x9;
import X.C20218913xA;
import X.C20220513xQ;
import X.C20220713xS;
import X.C2178201A6l;
import X.InterfaceC1020340cY9;
import X.InterfaceC1022320cbL;
import X.InterfaceC410620Fwf;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.follow.monitor.FollowMonitorException;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes36.dex */
public final class ExceptionRequestHandler extends FollowFeedResponseHandler {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.ExceptionRequestHandler$handle$2", f = "ExceptionRequestHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.ExceptionRequestHandler$handle$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FollowFeedModelV2 $model;
        public final /* synthetic */ Ref.ObjectRef<Exception> $obj;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FollowFeedModelV2 followFeedModelV2, Ref.ObjectRef<Exception> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$model = followFeedModelV2;
            this.$obj = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExceptionRequestHandler.this.new AnonymousClass2(this.$model, this.$obj, continuation);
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
                ExceptionRequestHandler.this.notifyFailed(this.$model, this.$obj.element);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void notifyFailed(FollowFeedModelV2 followFeedModelV2, Exception exc) {
        followFeedModelV2.mIsLoading = false;
        if (followFeedModelV2.u && followFeedModelV2.mListQueryType == 4) {
            followFeedModelV2.mListQueryType = 1;
            ALog.i("FollowFeedModelV2", "修改ListQueryType: LoadMore -> Refresh");
        }
        Iterator<InterfaceC1022320cbL<FollowFeedListWrapper>> it = followFeedModelV2.y.iterator();
        while (it.hasNext()) {
            it.next().onFail();
        }
        List<InterfaceC410620Fwf> mNotifyListeners = followFeedModelV2.mNotifyListeners;
        Intrinsics.checkNotNullExpressionValue(mNotifyListeners, "mNotifyListeners");
        Iterator<InterfaceC410620Fwf> it2 = mNotifyListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onFailed(exc);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, java.lang.Exception] */
    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FollowMonitorException followMonitorException;
        C20218813x9 feedParams;
        int followingCount;
        int followingCount2;
        int followerCount;
        C1020750cYo<FollowFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
        if (!C1020740cYn.LIZJ(c1020750cYoRequest)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r5 = c1020750cYoRequest.LIZIZ;
            objectRef.element = r5;
            int followerCount2 = -1;
            if (r5 instanceof FollowMonitorException) {
                followMonitorException = (FollowMonitorException) r5;
                objectRef.element = followMonitorException.getOrigin();
                feedParams = followMonitorException.getFeedParams();
                C20220713xS.LIZ.getClass();
                C20218813x9 feedParams2 = followMonitorException.getFeedParams();
                if (feedParams2 == null) {
                    CrashlyticsWrapper.log("follow_feed_fail", "feedParams is null, return");
                } else {
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (curUser != null) {
                        followingCount2 = curUser.getFollowingCount();
                    } else {
                        followingCount2 = -1;
                    }
                    User curUser2 = AccountProxyService.userService().getCurUser();
                    if (curUser2 != null) {
                        followerCount = curUser2.getFollowerCount();
                    } else {
                        followerCount = -1;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("following_count=");
                    sb.append(followingCount2);
                    sb.append("follower_count=");
                    sb.append(followerCount);
                    sb.append("exception_message=");
                    sb.append(followMonitorException.getOrigin().getMessage());
                    sb.append("feedParams=");
                    sb.append(feedParams2);
                    CrashlyticsWrapper.log("follow_feed_fail", StringBuilderCache.release(sb));
                }
            } else {
                followMonitorException = null;
                feedParams = null;
            }
            C20218913xA.LIZLLL(followFeedModelV2LIZIZ.s, 1, 0, "", String.valueOf(((Throwable) objectRef.element).getMessage()));
            if (feedParams == null) {
                CrashlyticsWrapper.log("FollowMonitor", "feedParams is null, return");
            } else {
                if (followMonitorException == null) {
                    CrashlyticsWrapper.log("FollowMonitor", "followMonitorException is null, return");
                } else {
                    int iLIZ = C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), followMonitorException.getOrigin());
                    User curUser3 = AccountProxyService.userService().getCurUser();
                    if (curUser3 != null) {
                        followingCount = curUser3.getFollowingCount();
                    } else {
                        followingCount = -1;
                    }
                    User curUser4 = AccountProxyService.userService().getCurUser();
                    if (curUser4 != null) {
                        followerCount2 = curUser4.getFollowerCount();
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("feed_pull_type", feedParams.LJIIZILJ);
                    eventMapBuilderNewBuilder.appendParam("feed_is_cold_start", Boolean.valueOf(feedParams.LJIILL));
                    eventMapBuilderNewBuilder.appendParam("following_count", followingCount);
                    eventMapBuilderNewBuilder.appendParam("error_code", iLIZ);
                    eventMapBuilderNewBuilder.appendParam("is_request_success", Boolean.FALSE);
                    eventMapBuilderNewBuilder.appendParam("follower_count", followerCount2);
                    eventMapBuilderNewBuilder.appendParam("following_and_follower_diff", followingCount - followerCount2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_feed_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.monitor.FollowMonitor", "com.ss.android.ugc.aweme.follow.monitor.FollowMonitor", "monitorFeedServerError", "(Lcom/ss/android/ugc/aweme/follow/presenter/FollowFeedParams;Lcom/ss/android/ugc/aweme/follow/monitor/FollowMonitorException;)V", "0");
                }
                C20220513xQ.LIZ(feedParams.LJIIZILJ).LIZLLL(followMonitorException);
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(followFeedModelV2LIZIZ, objectRef, null), 3, null);
            return Unit.INSTANCE;
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}

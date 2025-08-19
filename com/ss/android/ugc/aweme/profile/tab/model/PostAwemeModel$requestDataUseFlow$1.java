package com.ss.android.ugc.aweme.profile.tab.model;

import X.C2262581DaP;
import X.C2262601DaR;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.api.PostAwemeRepo;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$processNetworkData$2;
import com.ss.android.ugc.aweme.profile.util.SmartPostLoadCntHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$requestDataUseFlow$1", f = "PostAwemeModel.kt", i = {}, l = {786}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PostAwemeModel$requestDataUseFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2262601DaR $requestParam;
    public int label;
    public final /* synthetic */ PostAwemeModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostAwemeModel$requestDataUseFlow$1(PostAwemeModel postAwemeModel, C2262601DaR c2262601DaR, Continuation<? super PostAwemeModel$requestDataUseFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = postAwemeModel;
        this.$requestParam = c2262601DaR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PostAwemeModel$requestDataUseFlow$1(this.this$0, this.$requestParam, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$requestDataUseFlow$1$1", f = "PostAwemeModel.kt", i = {0}, l = {790, 798}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$requestDataUseFlow$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C2262601DaR $requestParam;
        public long J$0;
        public int label;
        public final /* synthetic */ PostAwemeModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C2262601DaR c2262601DaR, PostAwemeModel postAwemeModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestParam = c2262601DaR;
            this.this$0 = postAwemeModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestParam, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$requestDataUseFlow$1$1$2", f = "PostAwemeModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$requestDataUseFlow$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super FeedItemList>, Throwable, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ PostAwemeModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(PostAwemeModel postAwemeModel, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = postAwemeModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super FeedItemList> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new AnonymousClass2(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestDataUseRxjava() onCompletion, thread: ");
                    sb.append(ThreadMethodProxy.currentThread());
                    PandaLog.LIZLLL("PostAwemeModel", StringBuilderCache.release(sb));
                    this.this$0.b = true;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$requestDataUseFlow$1$1$1", f = "PostAwemeModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$requestDataUseFlow$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03451 extends SuspendLambda implements Function3<FlowCollector<? super FeedItemList>, Throwable, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ PostAwemeModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03451(PostAwemeModel postAwemeModel, Continuation<? super C03451> continuation) {
                super(3, continuation);
                this.this$0 = postAwemeModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super FeedItemList> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C03451 c03451 = new C03451(this.this$0, continuation);
                c03451.L$0 = th;
                return c03451.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = this.L$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestDataUseRxjava() exception, thread: ");
                    sb.append(ThreadMethodProxy.currentThread());
                    sb.append(", stackTrace: ");
                    sb.append(Log.getStackTraceString(new Throwable()));
                    PandaLog.LIZLLL("PostAwemeModel", StringBuilderCache.release(sb));
                    this.this$0.LJJLIIIJ(obj2);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            final long jCurrentTimeMillis;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C2262601DaR c2262601DaR = this.$requestParam;
                C2262581DaP c2262581DaP = this.this$0.C;
                if (c2262581DaP != null) {
                    i = c2262581DaP.LIZ;
                } else {
                    i = 1;
                }
                c2262601DaR.LJIILLIIL = i;
                jCurrentTimeMillis = System.currentTimeMillis();
                PostAwemeRepo postAwemeRepo = this.this$0.B;
                C2262601DaR c2262601DaR2 = this.$requestParam;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = postAwemeRepo.LIZ(c2262601DaR2);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Flow flowOnCompletion = FlowKt.onCompletion(FlowKt.m3542catch((Flow) obj, new C03451(this.this$0, null)), new AnonymousClass2(this.this$0, null));
            final C2262601DaR c2262601DaR3 = this.$requestParam;
            final PostAwemeModel postAwemeModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0M4a
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int size;
                    List<Aweme> items;
                    FeedItemList feedItemList = (FeedItemList) obj2;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    int i3 = c2262601DaR3.LJ;
                    FeedItemList feedItemList2 = postAwemeModel.k;
                    if (feedItemList2 != null && (items = feedItemList2.getItems()) != null) {
                        size = items.size();
                    } else {
                        size = 0;
                    }
                    boolean z = postAwemeModel.d;
                    C2262601DaR c2262601DaR4 = c2262601DaR3;
                    SmartPostLoadCntHelper.LIZJ(i3, size, false, z, c2262601DaR4.LJI, c2262601DaR4.LIZIZ, jCurrentTimeMillis2);
                    PostAwemeModel postAwemeModel2 = postAwemeModel;
                    C2262601DaR c2262601DaR5 = c2262601DaR3;
                    postAwemeModel2.getClass();
                    Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PostAwemeModel$processNetworkData$2(feedItemList, c2262601DaR5, postAwemeModel2, null), continuation);
                    if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objWithContext = Unit.INSTANCE;
                    }
                    if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return Unit.INSTANCE;
                    }
                    return objWithContext;
                }
            };
            this.label = 2;
            if (flowOnCompletion.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$requestParam, this.this$0, null);
                this.label = 1;
                if (TimeoutKt.withTimeout(5000L, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (TimeoutCancellationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.mo.PostAwemeModel$requestDataUseFlow$1", "invokeSuspend", "kotlinx/coroutines/TimeoutCancellationException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request Time out, e = ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
            PandaLog.LIZIZ("PostAwemeModel", StringBuilderCache.release(sb));
            this.this$0.LJJLIIIJ(e);
        }
        return Unit.INSTANCE;
    }
}

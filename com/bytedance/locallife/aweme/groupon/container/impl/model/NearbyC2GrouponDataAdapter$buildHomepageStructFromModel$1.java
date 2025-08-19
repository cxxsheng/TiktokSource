package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C501310JeY;
import X.C972460bIv;
import X.C973460bKX;
import X.C973690bKu;
import X.C975700bO9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1", f = "NearbyC2GrouponDataAdapter.kt", i = {}, l = {807, 814}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C973690bKu $model;
    public final /* synthetic */ NearbyPageType $pageType;
    public final /* synthetic */ C975700bO9 $params;
    public final /* synthetic */ C973460bKX $struct;
    public final /* synthetic */ C972460bIv $trace;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NearbyC2GrouponDataAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1(C972460bIv c972460bIv, NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter, C973460bKX c973460bKX, C973690bKu c973690bKu, C975700bO9 c975700bO9, NearbyPageType nearbyPageType, Continuation<? super NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1> continuation) {
        super(2, continuation);
        this.$trace = c972460bIv;
        this.this$0 = nearbyC2GrouponDataAdapter;
        this.$struct = c973460bKX;
        this.$model = c973690bKu;
        this.$params = c975700bO9;
        this.$pageType = nearbyPageType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1 nearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1 = new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1(this.$trace, this.this$0, this.$struct, this.$model, this.$params, this.$pageType, continuation);
        nearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1.L$0 = obj;
        return nearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1", f = "NearbyC2GrouponDataAdapter.kt", i = {}, l = {832}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CoroutineExceptionHandler $coroutineHandler;
        public final /* synthetic */ C973690bKu $model;
        public final /* synthetic */ C973460bKX $struct;
        public final /* synthetic */ C972460bIv $trace;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ NearbyC2GrouponDataAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CoroutineExceptionHandler coroutineExceptionHandler, C972460bIv c972460bIv, NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter, C973460bKX c973460bKX, C973690bKu c973690bKu, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$coroutineHandler = coroutineExceptionHandler;
            this.$trace = c972460bIv;
            this.this$0 = nearbyC2GrouponDataAdapter;
            this.$struct = c973460bKX;
            this.$model = c973690bKu;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$coroutineHandler, this.$trace, this.this$0, this.$struct, this.$model, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Job[]{BuildersKt__Builders_commonKt.launch$default(coroutineScope, this.$coroutineHandler, null, new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$1(this.$trace, this.this$0, this.$struct, this.$model, null), 2, null), BuildersKt__Builders_commonKt.launch$default(coroutineScope, this.$coroutineHandler, null, new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$2(this.$trace, this.this$0, this.$struct, this.$model, null), 2, null), BuildersKt__Builders_commonKt.launch$default(coroutineScope, this.$coroutineHandler, null, new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$3(this.$trace, this.this$0, this.$struct, this.$model, null), 2, null)});
                this.label = 1;
                if (AwaitKt.joinAll(listListOf, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.mo.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("caught fatal exception ");
            sb.append(e);
            CrashlyticsWrapper.log("GrouponDataParserTask", StringBuilderCache.release(sb));
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objAwait);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        } else {
            ResultKt.throwOnFailure(objAwait);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$coreTask$1(this.$trace, this.this$0, this.$struct, this.$model, this.$params, this.$pageType, null), 3, null);
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(new C501310JeY(CoroutineExceptionHandler.Key), this.$trace, this.this$0, this.$struct, this.$model, null);
        this.label = 2;
        if (SupervisorKt.supervisorScope(anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

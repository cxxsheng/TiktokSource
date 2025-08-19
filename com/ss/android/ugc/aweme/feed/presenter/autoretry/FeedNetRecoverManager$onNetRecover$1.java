package com.ss.android.ugc.aweme.feed.presenter.autoretry;

import X.AbstractC1020580cYX;
import X.C1020510cYQ;
import X.C1020840cYx;
import X.InterfaceC1020820cYv;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$onNetRecover$1", f = "FeedNetRecoverManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class FeedNetRecoverManager$onNetRecover$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FeedNetRecoverManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedNetRecoverManager$onNetRecover$1(FeedNetRecoverManager feedNetRecoverManager, Continuation<? super FeedNetRecoverManager$onNetRecover$1> continuation) {
        super(2, continuation);
        this.this$0 = feedNetRecoverManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedNetRecoverManager$onNetRecover$1 feedNetRecoverManager$onNetRecover$1 = new FeedNetRecoverManager$onNetRecover$1(this.this$0, continuation);
        feedNetRecoverManager$onNetRecover$1.L$0 = obj;
        return feedNetRecoverManager$onNetRecover$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$onNetRecover$1$1", f = "FeedNetRecoverManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$onNetRecover$1$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AbstractC1020580cYX $request;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AbstractC1020580cYX abstractC1020580cYX, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$request = abstractC1020580cYX;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (this.$request instanceof C1020510cYQ) {
                    str = "open";
                } else {
                    str = "load_more";
                }
                eventMapBuilderNewBuilder.appendParam("type", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("rec_feed_recover_retry", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager", "com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$onNetRecover$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            FeedNetRecoverManager feedNetRecoverManager = this.this$0;
            if (!feedNetRecoverManager.d) {
                return Unit.INSTANCE;
            }
            if (!feedNetRecoverManager.a.isLoading() && this.this$0.i != null && this.this$0.k) {
                C1020840cYx c1020840cYx = (C1020840cYx) this.this$0.f.getValue();
                if (c1020840cYx != null && !c1020840cYx.c) {
                    this.this$0.l = true;
                    this.this$0.getClass();
                    return Unit.INSTANCE;
                }
                if (this.this$0.f10008m >= 3) {
                    FeedNetRecoverManager feedNetRecoverManager2 = this.this$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Same request have retried ");
                    sb.append(this.this$0.f10008m);
                    sb.append(" times, drop it");
                    StringBuilderCache.release(sb);
                    feedNetRecoverManager2.getClass();
                    this.this$0.LIZ(true);
                    return Unit.INSTANCE;
                }
                AbstractC1020580cYX abstractC1020580cYX = this.this$0.i;
                Intrinsics.checkNotNull(abstractC1020580cYX);
                this.this$0.j = abstractC1020580cYX;
                this.this$0.LIZ(false);
                FeedNetRecoverManager feedNetRecoverManager3 = this.this$0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Start retry request:");
                sb2.append(abstractC1020580cYX);
                StringBuilderCache.release(sb2);
                feedNetRecoverManager3.getClass();
                this.this$0.f10008m++;
                InterfaceC1020820cYv interfaceC1020820cYv = this.this$0.e;
                if (interfaceC1020820cYv != null) {
                    interfaceC1020820cYv.LJJII(abstractC1020580cYX);
                }
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(abstractC1020580cYX, null), 2, null);
                return Unit.INSTANCE;
            }
            FeedNetRecoverManager feedNetRecoverManager4 = this.this$0;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Can not recover: isLoading:");
            sb3.append(this.this$0.a.isLoading());
            sb3.append(", lastRequest:");
            sb3.append(this.this$0.i);
            sb3.append(", canRetry:");
            sb3.append(this.this$0.k);
            StringBuilderCache.release(sb3);
            feedNetRecoverManager4.getClass();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

package com.ss.android.ugc.aweme.face2face.v2;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$loadLastFavoriteAweme$1", f = "F2FUserViewModel.kt", i = {}, l = {435}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class F2FUserViewModel$loadLastFavoriteAweme$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ F2FUserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FUserViewModel$loadLastFavoriteAweme$1(F2FUserViewModel f2FUserViewModel, Continuation<? super F2FUserViewModel$loadLastFavoriteAweme$1> continuation) {
        super(2, continuation);
        this.this$0 = f2FUserViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FUserViewModel$loadLastFavoriteAweme$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$loadLastFavoriteAweme$1$1", f = "F2FUserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$loadLastFavoriteAweme$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super FeedItemList>, Throwable, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ F2FUserViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(F2FUserViewModel f2FUserViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.this$0 = f2FUserViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super FeedItemList> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass1(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                F2FUserViewModel f2FUserViewModel = this.this$0;
                f2FUserViewModel.al1(f2FUserViewModel.n, VideoShareState.FAILED);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
            F2FFavoriteModel f2FFavoriteModel = new F2FFavoriteModel();
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("user_id", AccountProxyService.userService().getCurUserId());
            pairArr[1] = TuplesKt.to("count", "20");
            if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[2] = TuplesKt.to("location_permission", str);
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flowOn(FlowKt.flow(new F2FFavoriteModel$getFavoriteList$1(f2FFavoriteModel, MapsKt__MapsKt.mutableMapOf(pairArr), null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), new AnonymousClass1(this.this$0, null));
            final F2FUserViewModel f2FUserViewModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.09Ew
                /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        com.ss.android.ugc.aweme.feed.model.FeedItemList r6 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r6
                        java.util.List r0 = r6.getItems()
                        r4 = 0
                        if (r0 == 0) goto L34
                        com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel r3 = r1
                        java.util.Iterator r1 = r0.iterator()
                    Lf:
                        boolean r0 = r1.hasNext()
                        if (r0 == 0) goto L32
                        java.lang.Object r2 = r1.next()
                        r0 = r2
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
                        r3.getClass()
                        boolean r0 = X.C1389490m9Y.LIZ(r0)
                        if (r0 == 0) goto Lf
                    L25:
                        com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
                        if (r2 == 0) goto L34
                        com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel r1 = r1
                        r0 = 2
                        com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel.kl1(r1, r2, r4, r0)
                    L2f:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L32:
                        r2 = r4
                        goto L25
                    L34:
                        com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel r2 = r1
                        kotlinx.coroutines.flow.MutableSharedFlow<com.ss.android.ugc.aweme.face2face.v2.VideoShareState> r1 = r2.n
                        com.ss.android.ugc.aweme.face2face.v2.VideoShareState r0 = com.ss.android.ugc.aweme.face2face.v2.VideoShareState.EMPTY
                        r2.al1(r1, r0)
                        goto L2f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2381909Ew.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

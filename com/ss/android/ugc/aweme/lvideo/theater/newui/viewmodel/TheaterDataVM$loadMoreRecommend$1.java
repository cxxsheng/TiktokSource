package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import X.C09G8;
import X.C2388009Hf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.newui.TheaterApiV3;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntRecommendFeedResp;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$loadMoreRecommend$1", f = "TheaterDataVM.kt", i = {0}, l = {251, 273}, m = "invokeSuspend", n = {"st"}, s = {"J$0"})
/* loaded from: classes45.dex */
public final class TheaterDataVM$loadMoreRecommend$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $afterRequest;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TheaterDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterDataVM$loadMoreRecommend$1(TheaterDataVM theaterDataVM, Function0<Unit> function0, Continuation<? super TheaterDataVM$loadMoreRecommend$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterDataVM;
        this.$afterRequest = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterDataVM$loadMoreRecommend$1 theaterDataVM$loadMoreRecommend$1 = new TheaterDataVM$loadMoreRecommend$1(this.this$0, this.$afterRequest, continuation);
        theaterDataVM$loadMoreRecommend$1.L$0 = obj;
        return theaterDataVM$loadMoreRecommend$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$loadMoreRecommend$1$1", f = "TheaterDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$loadMoreRecommend$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $afterRequest;
        public final /* synthetic */ Object $ret;
        public int label;
        public final /* synthetic */ TheaterDataVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TheaterDataVM theaterDataVM, Object obj, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = theaterDataVM;
            this.$ret = obj;
            this.$afterRequest = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$ret, this.$afterRequest, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean zAreEqual;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                TheaterDataVM theaterDataVM = this.this$0;
                Object obj2 = this.$ret;
                EntRecommendFeedResp entRecommendFeedResp = theaterDataVM.l;
                if (entRecommendFeedResp != null) {
                    zAreEqual = Intrinsics.areEqual(entRecommendFeedResp.getHasMore(), Boxing.boxBoolean(true));
                } else {
                    zAreEqual = false;
                }
                theaterDataVM.el1(false, obj2, zAreEqual, this.$afterRequest);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        int i;
        Object obj2;
        int iIntValue;
        Integer appletOffset;
        Integer offset;
        Object entTheaterRecommendFeed = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.vie1.TheaterDataVM$loadMoreRecommend$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            i = i2;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    ResultKt.throwOnFailure(entTheaterRecommendFeed);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = this.J$0;
            ResultKt.throwOnFailure(entTheaterRecommendFeed);
            i2 = j;
        } else {
            ResultKt.throwOnFailure(entTheaterRecommendFeed);
            long jCurrentTimeMillis = System.currentTimeMillis();
            TheaterDataVM theaterDataVM = this.this$0;
            System.currentTimeMillis();
            theaterDataVM.getClass();
            TheaterApiV3.Api apiLIZ = TheaterApiV3.LIZ();
            EntRecommendFeedResp entRecommendFeedResp = theaterDataVM.l;
            int iIntValue2 = 0;
            if (entRecommendFeedResp != null && (offset = entRecommendFeedResp.getOffset()) != null) {
                iIntValue = offset.intValue();
            } else {
                iIntValue = 0;
            }
            EntRecommendFeedResp entRecommendFeedResp2 = theaterDataVM.l;
            if (entRecommendFeedResp2 != null && (appletOffset = entRecommendFeedResp2.getAppletOffset()) != null) {
                iIntValue2 = appletOffset.intValue();
            }
            int i3 = theaterDataVM.b;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            entTheaterRecommendFeed = apiLIZ.getEntTheaterRecommendFeed(iIntValue, iIntValue2, 10, i3, this);
            i2 = jCurrentTimeMillis;
            if (entTheaterRecommendFeed == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objCreateFailure = (EntRecommendFeedResp) entTheaterRecommendFeed;
        Result.m1866constructorimpl(objCreateFailure);
        i = i2;
        TheaterDataVM theaterDataVM2 = this.this$0;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = null;
        } else {
            obj2 = objCreateFailure;
        }
        theaterDataVM2.l = (EntRecommendFeedResp) obj2;
        this.this$0.g = System.currentTimeMillis();
        EntRecommendFeedResp entRecommendFeedResp3 = this.this$0.l;
        TrackUtils.LJIIJJI(entRecommendFeedResp3, !C09G8.LIZ(entRecommendFeedResp3) ? 1 : 0, 1, System.currentTimeMillis() - i, Result.m1869exceptionOrNullimpl(objCreateFailure));
        EntRecommendFeedResp entRecommendFeedResp4 = this.this$0.l;
        C2388009Hf.LJI(entRecommendFeedResp4, !C09G8.LIZ(entRecommendFeedResp4) ? 1 : 0, 1, System.currentTimeMillis() - i, Result.m1869exceptionOrNullimpl(objCreateFailure));
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, objCreateFailure, this.$afterRequest, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.newui.TheaterApiV3;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntRecommendFeedResp;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshPage$1$recommendResp$1", f = "TheaterDataVM.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterDataVM$refreshPage$1$recommendResp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends EntRecommendFeedResp>>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TheaterDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterDataVM$refreshPage$1$recommendResp$1(TheaterDataVM theaterDataVM, Continuation<? super TheaterDataVM$refreshPage$1$recommendResp$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterDataVM$refreshPage$1$recommendResp$1 theaterDataVM$refreshPage$1$recommendResp$1 = new TheaterDataVM$refreshPage$1$recommendResp$1(this.this$0, continuation);
        theaterDataVM$refreshPage$1$recommendResp$1.L$0 = obj;
        return theaterDataVM$refreshPage$1$recommendResp$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends EntRecommendFeedResp>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<EntRecommendFeedResp>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<EntRecommendFeedResp>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        int iIntValue;
        Integer appletOffset;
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
                TheaterDataVM theaterDataVM = this.this$0;
                System.currentTimeMillis();
                theaterDataVM.getClass();
                TheaterApiV3.Api apiLIZ = TheaterApiV3.LIZ();
                EntRecommendFeedResp entRecommendFeedResp = theaterDataVM.l;
                if (entRecommendFeedResp != null && (appletOffset = entRecommendFeedResp.getAppletOffset()) != null) {
                    iIntValue = appletOffset.intValue();
                } else {
                    iIntValue = 0;
                }
                int i2 = theaterDataVM.b;
                this.label = 1;
                obj = apiLIZ.getEntTheaterRecommendFeed(0, iIntValue, 5, i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (EntRecommendFeedResp) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.vie1.TheaterDataVM$refreshPage$1$recommendResp$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}

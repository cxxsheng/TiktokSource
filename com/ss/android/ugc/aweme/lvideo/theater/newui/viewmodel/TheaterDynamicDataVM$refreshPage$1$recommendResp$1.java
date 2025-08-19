package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import X.C2388209Hh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.lvideo.theater.newui.TheaterApiV3;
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
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshPage$1$recommendResp$1", f = "TheaterDynamicDataVM.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterDynamicDataVM$refreshPage$1$recommendResp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends JSONObject>>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TheaterDynamicDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterDynamicDataVM$refreshPage$1$recommendResp$1(TheaterDynamicDataVM theaterDynamicDataVM, Continuation<? super TheaterDynamicDataVM$refreshPage$1$recommendResp$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterDynamicDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterDynamicDataVM$refreshPage$1$recommendResp$1 theaterDynamicDataVM$refreshPage$1$recommendResp$1 = new TheaterDynamicDataVM$refreshPage$1$recommendResp$1(this.this$0, continuation);
        theaterDynamicDataVM$refreshPage$1$recommendResp$1.L$0 = obj;
        return theaterDynamicDataVM$refreshPage$1$recommendResp$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends JSONObject>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                TheaterDynamicDataVM theaterDynamicDataVM = this.this$0;
                System.currentTimeMillis();
                theaterDynamicDataVM.getClass();
                obj2 = C2388209Hh.LIZ;
                TheaterApiV3.Api apiLIZ = TheaterApiV3.LIZ();
                JSONObject jSONObject = theaterDynamicDataVM.l;
                obj2.getClass();
                int iLIZLLL = C2388209Hh.LIZLLL(jSONObject, "applet_offset");
                int i2 = theaterDynamicDataVM.b;
                this.L$0 = obj2;
                this.label = 1;
                obj = apiLIZ.getEntTheaterDynamicRecommendFeed(0, iLIZLLL, 5, i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            obj2.getClass();
            objCreateFailure = C2388209Hh.LIZ((JsonObject) obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.vie1.TheaterDynamicDataVM$refreshPage$1$recommendResp$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}

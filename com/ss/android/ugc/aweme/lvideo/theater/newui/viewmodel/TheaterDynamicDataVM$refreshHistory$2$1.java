package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import X.C09L5;
import X.C2388209Hh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.PageCardManager;
import com.ss.android.ugc.aweme.lvideo.theater.newui.TheaterApiV3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$2$1", f = "TheaterDynamicDataVM.kt", i = {}, l = {367, 372}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterDynamicDataVM$refreshHistory$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Result<? extends List<C09L5>>> $coroutine;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TheaterDynamicDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TheaterDynamicDataVM$refreshHistory$2$1(TheaterDynamicDataVM theaterDynamicDataVM, CancellableContinuation<? super Result<? extends List<C09L5>>> cancellableContinuation, Continuation<? super TheaterDynamicDataVM$refreshHistory$2$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterDynamicDataVM;
        this.$coroutine = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterDynamicDataVM$refreshHistory$2$1 theaterDynamicDataVM$refreshHistory$2$1 = new TheaterDynamicDataVM$refreshHistory$2$1(this.this$0, this.$coroutine, continuation);
        theaterDynamicDataVM$refreshHistory$2$1.L$0 = obj;
        return theaterDynamicDataVM$refreshHistory$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$2$1$1", f = "TheaterDynamicDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CancellableContinuation<Result<? extends List<C09L5>>> $coroutine;
        public final /* synthetic */ JSONObject $newData;
        public final /* synthetic */ List<C09L5> $pageCards;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(JSONObject jSONObject, CancellableContinuation<? super Result<? extends List<C09L5>>> cancellableContinuation, List<C09L5> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$newData = jSONObject;
            this.$coroutine = cancellableContinuation;
            this.$pageCards = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$newData, this.$coroutine, this.$pageCards, continuation);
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
                if (this.$newData != null) {
                    CancellableContinuation<Result<? extends List<C09L5>>> cancellableContinuation = this.$coroutine;
                    List<C09L5> list = this.$pageCards;
                    Result.m1866constructorimpl(list);
                    Result resultM1865boximpl = Result.m1865boximpl(list);
                    Result.m1866constructorimpl(resultM1865boximpl);
                    cancellableContinuation.resumeWith(resultM1865boximpl);
                } else {
                    CancellableContinuation<Result<? extends List<C09L5>>> cancellableContinuation2 = this.$coroutine;
                    Object objCreateFailure = ResultKt.createFailure(new Exception("no data"));
                    Result.m1866constructorimpl(objCreateFailure);
                    Result resultM1865boximpl2 = Result.m1865boximpl(objCreateFailure);
                    Result.m1866constructorimpl(resultM1865boximpl2);
                    cancellableContinuation2.resumeWith(resultM1865boximpl2);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objCreateFailure;
        JSONObject jSONObjectLIZ;
        List listLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.vie1.TheaterDynamicDataVM$refreshHistory$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            TheaterDynamicDataVM theaterDynamicDataVM = this.this$0;
            TheaterApiV3.Api apiLIZ = TheaterApiV3.LIZ();
            String str = theaterDynamicDataVM.a;
            if (str == null) {
                str = "";
            }
            int i2 = theaterDynamicDataVM.b;
            String str2 = theaterDynamicDataVM.d;
            this.label = 1;
            obj = apiLIZ.getEntTheaterDynamicData(str, i2, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objCreateFailure = (JsonObject) obj;
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JsonObject jsonObject = (JsonObject) objCreateFailure;
        if (jsonObject != null) {
            C2388209Hh.LIZ.getClass();
            jSONObjectLIZ = C2388209Hh.LIZ(jsonObject);
        } else {
            jSONObjectLIZ = null;
        }
        if (jSONObjectLIZ != null) {
            Map<Integer, Integer> map = PageCardManager.LIZ;
            listLIZIZ = PageCardManager.LIZIZ(jSONObjectLIZ, new ArrayList());
        } else {
            listLIZIZ = null;
        }
        this.this$0.getClass();
        TheaterDynamicDataVM.fl1(listLIZIZ);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(jSONObjectLIZ, this.$coroutine, listLIZIZ, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.newui.TheaterApiV3;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$2$1", f = "TheaterDataVM.kt", i = {}, l = {393, 398}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterDataVM$refreshHistory$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Result<EntTheaterResp>> $coroutine;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TheaterDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TheaterDataVM$refreshHistory$2$1(TheaterDataVM theaterDataVM, CancellableContinuation<? super Result<EntTheaterResp>> cancellableContinuation, Continuation<? super TheaterDataVM$refreshHistory$2$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterDataVM;
        this.$coroutine = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterDataVM$refreshHistory$2$1 theaterDataVM$refreshHistory$2$1 = new TheaterDataVM$refreshHistory$2$1(this.this$0, this.$coroutine, continuation);
        theaterDataVM$refreshHistory$2$1.L$0 = obj;
        return theaterDataVM$refreshHistory$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$2$1$1", f = "TheaterDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshHistory$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CancellableContinuation<Result<EntTheaterResp>> $coroutine;
        public final /* synthetic */ EntTheaterResp $newData;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(EntTheaterResp entTheaterResp, CancellableContinuation<? super Result<EntTheaterResp>> cancellableContinuation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$newData = entTheaterResp;
            this.$coroutine = cancellableContinuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$newData, this.$coroutine, continuation);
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
                EntTheaterResp entTheaterResp = this.$newData;
                if (entTheaterResp != null) {
                    CancellableContinuation<Result<EntTheaterResp>> cancellableContinuation = this.$coroutine;
                    Result.m1866constructorimpl(entTheaterResp);
                    Result resultM1865boximpl = Result.m1865boximpl(entTheaterResp);
                    Result.m1866constructorimpl(resultM1865boximpl);
                    cancellableContinuation.resumeWith(resultM1865boximpl);
                } else {
                    CancellableContinuation<Result<EntTheaterResp>> cancellableContinuation2 = this.$coroutine;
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
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.vie1.TheaterDataVM$refreshHistory$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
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
            TheaterDataVM theaterDataVM = this.this$0;
            TheaterApiV3.Api apiLIZ = TheaterApiV3.LIZ();
            String str = theaterDataVM.a;
            if (str == null) {
                str = "";
            }
            int i2 = theaterDataVM.b;
            String str2 = theaterDataVM.d;
            this.label = 1;
            obj = apiLIZ.getEntTheaterData(str, i2, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objCreateFailure = (EntTheaterResp) obj;
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        EntTheaterResp entTheaterResp = (EntTheaterResp) objCreateFailure;
        this.this$0.getClass();
        TheaterDataVM.fl1(entTheaterResp);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(entTheaterResp, this.$coroutine, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

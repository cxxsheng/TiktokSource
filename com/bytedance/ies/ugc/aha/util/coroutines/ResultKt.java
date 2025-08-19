package com.bytedance.ies.ugc.aha.util.coroutines;

import X.C09I5;
import X.C09I9;
import X.C09IA;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class ResultKt {
    public static final <T extends BaseResponse> Flow<C09I5<T>> LIZ(Call<T> call) {
        Intrinsics.checkNotNullParameter(call, "<this>");
        return FlowKt.flow(new ResultKt$asFlowResult$1(call, null));
    }

    public static final <T> T LIZJ(C09I5<? extends T> c09i5) {
        C09I9 c09i9;
        Intrinsics.checkNotNullParameter(c09i5, "<this>");
        if (!(c09i5 instanceof C09I9) || (c09i9 = (C09I9) c09i5) == null) {
            return null;
        }
        return c09i9.LIZIZ;
    }

    public static final <T> Exception LIZLLL(C09I5<? extends T> c09i5) {
        C09IA c09ia;
        Intrinsics.checkNotNullParameter(c09i5, "<this>");
        if (!(c09i5 instanceof C09IA) || (c09ia = (C09IA) c09i5) == null) {
            return null;
        }
        return c09ia.LIZIZ;
    }

    public static final boolean LJ(C09I5<?> c09i5) {
        Intrinsics.checkNotNullParameter(c09i5, "<this>");
        if ((c09i5 instanceof C09I9) && ((C09I9) c09i5).LIZIZ != 0) {
            return true;
        }
        return false;
    }

    public static final <T extends BaseResponse> C09I5<T> LIZIZ(Call<T> call) {
        Intrinsics.checkNotNullParameter(call, "<this>");
        SsResponse<T> ssResponseExecute = call.execute();
        T tBody = ssResponseExecute.body();
        if (ssResponseExecute.isSuccessful() && tBody.status_code == 0) {
            C09I9 c09i9 = new C09I9(tBody);
            c09i9.LIZJ = ssResponseExecute.headers();
            return c09i9;
        }
        C09IA c09ia = new C09IA(new Exception(ssResponseExecute.body().message));
        c09ia.LIZJ = tBody;
        c09ia.LIZLLL = ssResponseExecute.headers();
        return c09ia;
    }

    public static final <T> Flow<C09I5<T>> LJFF(Flow<? extends C09I5<? extends T>> flow, Function1<? super Exception, Unit> onFail) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        return FlowKt.onEach(flow, new ResultKt$onFail$1(onFail, null));
    }

    public static final <T> Flow<C09I5<T>> LJI(Flow<? extends C09I5<? extends T>> flow, Function1<? super T, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        return FlowKt.onEach(flow, new ResultKt$onSuccess$1(onSuccess, null));
    }
}

package com.ss.android.ugc.aweme.feelgood.client;

import X.C2322008wZ;
import X.C2322108wa;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feelgood.client.RecommendFeedbackSubmitApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes45.dex */
public final class RecommendFeedbackSubmitApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(430));
    public static final C2322008wZ LIZIZ = new C2322008wZ(CoroutineExceptionHandler.Key);
    public static final C2322108wa LIZJ = new CoroutineScope() { // from class: X.08wa
        public final CoroutineContext a = Dispatchers.getMain().plus(RecommendFeedbackSubmitApi.LIZIZ).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

        @Override // kotlinx.coroutines.CoroutineScope
        public final CoroutineContext getCoroutineContext() {
            return this.a;
        }
    };

    public static void LIZ(JsonObject param) {
        Intrinsics.checkNotNullParameter(param, "param");
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new RecommendFeedbackSubmitApi$report$1(param, null, null, null, null, null), 3, null);
    }

    public static void LIZIZ(JsonObject param) {
        Intrinsics.checkNotNullParameter(param, "param");
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new RecommendFeedbackSubmitApi$submit$1(param, null, null, null, null, null), 3, null);
    }
}

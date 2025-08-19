package com.ss.android.ugc.aweme.feed.llm.api;

import X.C2029207qR;
import X.C2049407th;
import X.C2322208wb;
import X.C2322308wc;
import com.ss.android.ugc.aweme.feed.llm.api.LLMApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes45.dex */
public final class LLMApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(383));
    public static final C2322308wc LIZIZ = new C2322308wc(CoroutineExceptionHandler.Key);
    public static final C2322208wb LIZJ = new CoroutineScope() { // from class: X.08wb
        public final CoroutineContext a = Dispatchers.getMain().plus(LLMApi.LIZIZ).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

        @Override // kotlinx.coroutines.CoroutineScope
        public final CoroutineContext getCoroutineContext() {
            return this.a;
        }
    };

    public static LLMRecommendWordApi LIZIZ() {
        return (LLMRecommendWordApi) LIZ.getValue();
    }

    public static void LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new LLMApi$showCardWords$1(aweme, null, null, null, null, null), 3, null);
    }

    public static void LJI(C2029207qR recWordListRequestBody) {
        Intrinsics.checkNotNullParameter(recWordListRequestBody, "recWordListRequestBody");
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new LLMApi$showWord$1(recWordListRequestBody, null, null, null, null, null), 3, null);
    }

    public static void LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new LLMApi$showWordV2$1(aweme, null, null, null, null, null), 3, null);
    }

    public static void LIZLLL(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new LLMApi$reactCardWord$1(aweme, z, 0, null, null, null, null, null), 3, null);
    }

    public static void LIZJ(Function0 function0, Function0 function02, Function1 function1, Function1 function12) {
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new LLMApi$getWordList$1(2, function0, function1, function02, function12, null), 3, null);
    }

    public static void LJIIIIZZ(int i, C2049407th recWordRequestBody, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(recWordRequestBody, "recWordRequestBody");
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new LLMApi$updateWord$1(i, recWordRequestBody, null, function1, null, function12, null), 3, null);
    }

    public static void LJ(Aweme aweme, int i, int i2, int i3) {
        int i4 = i2;
        int i5 = i;
        if ((i3 & 2) != 0) {
            i5 = 0;
        }
        if ((i3 & 4) != 0) {
            i4 = 0;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new LLMApi$reactWordV2$1(aweme, i5, i4, null, null, null, null, null), 3, null);
    }

    public static void LIZ(int i, String str, String str2, Function0 function0, Function0 function02, Function1 function1, Function1 function12) {
        BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new LLMApi$chat$1(i, str, str2, function0, function1, function02, function12, null), 3, null);
    }
}

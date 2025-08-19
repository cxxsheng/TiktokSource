package com.ss.android.ugc.aweme.commerce.sdk.assistant.input;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugRequest;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes40.dex */
public final class InputViewModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(79));
    public final MutableLiveData<Pair<InputSuggestSugRequest, InputSuggestSugResponse>> b = new MutableLiveData<>();
    public Call<InputSuggestSugResponse> c;
}

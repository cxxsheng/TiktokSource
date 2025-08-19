package com.ss.android.ugc.aweme.account.ui.theme;

import X.C411600FyF;
import com.bytedance.retrofit2.Call;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import retrofit2.http.GET;
import retrofit2.http.Header;

/* loaded from: classes2.dex */
public interface FetchThemeConfigApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<String> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(50));
    }

    @GET("/passport/login/panel_theme/")
    Call<C411600FyF> fetchthemeDataConfig(@Header("x-tt-request-tag") String str);
}

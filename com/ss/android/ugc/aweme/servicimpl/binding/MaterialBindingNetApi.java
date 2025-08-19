package com.ss.android.ugc.aweme.servicimpl.binding;

import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public interface MaterialBindingNetApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<MaterialBindingNetApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(644));
    }

    @GET("/aweme/v1/shoot/bind/")
    Observable<MaterialBindingResponse> getMaterialBinding(@Query("params") String str, @Query("enterFrom") String str2, @Query("effectSdkVersion") String str3, @ExtraInfo Object obj);
}

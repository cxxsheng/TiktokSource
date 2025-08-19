package com.ss.android.ugc.flow.impl.auth;

import X.C383501Ug;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.flow.impl.net.IAwemeHttpConnection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public interface FlowAwemeAuthApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/alice/user/aweme_silent_auth")
    Object flowSilentAuth(@Body SilentAuthRequest silentAuthRequest, Continuation<? super C383501Ug<SilentAuthData>> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IAwemeHttpConnection> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1006));
        public static final Lazy<FlowAwemeAuthApi> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1005));

        public static FlowAwemeAuthApi LIZ() {
            LIZIZ.getValue().getClass();
            return (FlowAwemeAuthApi) RetrofitUtils.createSsRetrofit("https://api-normal.doubao.com", CollectionsKt__CollectionsJVMKt.listOf(IAwemeHttpConnection.LIZIZ), null).create(FlowAwemeAuthApi.class);
        }
    }
}

package com.ss.android.ugc.aweme.homepage.touch.api;

import X.C1013460cN3;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import kotlin.coroutines.Continuation;
import retrofit2.http.Header;

/* loaded from: classes17.dex */
public interface MsgReachApi {
    public static final Companion LIZ = Companion.LIZJ;

    @POST("aweme/inner_reach/data")
    Object getData(@Body C1013460cN3 c1013460cN3, @Header("x-tt-request-tag") String str, Continuation<? super MsgReachResponse> continuation);

    public static final class Companion implements MsgReachApi {
        public static final /* synthetic */ Companion LIZJ = new Companion();
        public final /* synthetic */ MsgReachApi LIZIZ;

        @Override // com.ss.android.ugc.aweme.homepage.touch.api.MsgReachApi
        @POST("aweme/inner_reach/data")
        public Object getData(@Body C1013460cN3 c1013460cN3, @Header("x-tt-request-tag") String str, Continuation<? super MsgReachResponse> continuation) {
            return this.LIZIZ.getData(c1013460cN3, str, continuation);
        }

        public Companion() {
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append("aweme.snssdk.com");
            this.LIZIZ = (MsgReachApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(MsgReachApi.class);
        }
    }
}

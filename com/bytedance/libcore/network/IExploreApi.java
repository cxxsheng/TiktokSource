package com.bytedance.libcore.network;

import X.C1274940jAn;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public interface IExploreApi {
    public static final Companion LIZ = Companion.LIZ;

    @Headers({"Content-Type: application/json"})
    @POST("/metrics/api/v1/explore")
    Observable<String> report(@Body RequestBody requestBody, @HeaderList List<Header> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ;
        public static final /* synthetic */ KProperty<Object>[] LIZIZ;
        public static final Lazy<IExploreApi> LIZJ;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "exploreApi", "getExploreApi()Lcom/bytedance/libcore/network/IExploreApi;");
            Reflection.property1(propertyReference1Impl);
            LIZIZ = new KProperty[]{propertyReference1Impl};
            LIZ = new Companion();
            LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(139));
        }
    }

    /* renamed from: com.bytedance.libcore.network.IExploreApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = IExploreApi.LIZ;
        }

        @JvmStatic
        public static void reportSampled(int[] type) {
            IExploreApi.LIZ.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            C1274940jAn.LIZ(new ALambdaS858S0100000_27(type, 30));
        }
    }
}

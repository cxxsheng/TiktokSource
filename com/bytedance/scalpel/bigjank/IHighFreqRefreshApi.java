package com.bytedance.scalpel.bigjank;

import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public interface IHighFreqRefreshApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/explore/api/v1/highFreqRefresh")
    Observable<String> reportHighFregRefresh(@Body TypedOutput typedOutput, @MaxLength int i, @HeaderList List<Header> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ;
        public static final /* synthetic */ KProperty<Object>[] LIZIZ;
        public static final Lazy<IHighFreqRefreshApi> LIZJ;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "highFreqRefreshApi", "getHighFreqRefreshApi()Lcom/bytedance/scalpel/bigjank/IHighFreqRefreshApi;");
            Reflection.property1(propertyReference1Impl);
            LIZIZ = new KProperty[]{propertyReference1Impl};
            LIZ = new Companion();
            LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(225));
        }
    }
}

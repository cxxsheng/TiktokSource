package com.bytedance.scalpel.slowlaunch;

import X.C1274940jAn;
import X.InterfaceC1274990jAs;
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
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public interface ISlowLaunchApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/explore/api/v1/slowLaunch")
    Observable<String> reportSlowLaunch(@Body TypedOutput typedOutput, @MaxLength int i, @HeaderList List<Header> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ;
        public static final /* synthetic */ KProperty<Object>[] LIZIZ;
        public static final Lazy<ISlowLaunchApi> LIZJ;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "slowLaunchApi", "getSlowLaunchApi()Lcom/bytedance/scalpel/slowlaunch/ISlowLaunchApi;");
            Reflection.property1(propertyReference1Impl);
            LIZIZ = new KProperty[]{propertyReference1Impl};
            LIZ = new Companion();
            LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(251));
        }

        public static void LIZ(InterfaceC1274990jAs session) {
            Intrinsics.checkNotNullParameter(session, "session");
            C1274940jAn.LIZ(new ALambdaS858S0100000_27(session, 42));
        }
    }
}

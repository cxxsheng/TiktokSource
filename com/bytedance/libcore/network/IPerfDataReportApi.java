package com.bytedance.libcore.network;

import X.C1274920jAl;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public interface IPerfDataReportApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/atom/api/v1/perf")
    Observable<String> reportPerfData(@Body TypedOutput typedOutput, @MaxLength int i, @HeaderList List<Header> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ;
        public static final /* synthetic */ KProperty<Object>[] LIZIZ;
        public static final Lazy<IPerfDataReportApi> LIZJ;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "perfDataReportApi", "getPerfDataReportApi()Lcom/bytedance/libcore/network/IPerfDataReportApi;");
            Reflection.property1(propertyReference1Impl);
            LIZIZ = new KProperty[]{propertyReference1Impl};
            LIZ = new Companion();
            LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(142));
        }

        @JvmStatic
        public static void LIZ(C1274920jAl session) {
            Intrinsics.checkNotNullParameter(session, "session");
            C1274940jAn.LIZ(new ALambdaS858S0100000_27((InterfaceC1274990jAs) session, 31));
        }
    }
}

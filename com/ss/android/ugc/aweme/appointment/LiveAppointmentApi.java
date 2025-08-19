package com.ss.android.ugc.aweme.appointment;

import X.C943440aY7;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import retrofit2.http.GET;

/* loaded from: classes16.dex */
public interface LiveAppointmentApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<LiveAppointmentApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(706));
    }

    @GET("/webcast/appointment/status/")
    Observable<Response<C943440aY7>> getAppointmentStatus(@Query("appointment_id") long j, @Query("without_detail") boolean z);
}

package com.ss.android.ugc.aweme.dito.api;

import X.C1495870ov8;
import Y.AConsumerS118S0100000_31;
import com.GlobalProxyLancet;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PoiUpdateNeverUserRequest {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(308));

    public interface PoiUpdateNeverUserApi {
        public static final C1495870ov8 LIZ = C1495870ov8.LIZ;

        @POST("/aweme/v1/poi_api/anchor_entry_show_ack/")
        Observable<Object> updateNeverUser(@Body RequestBody requestBody);
    }

    public static void LIZ(final Function1 function1, String ack, final Function0 function0) {
        Intrinsics.checkNotNullParameter(ack, "ack");
        RxJavaPlugins.LIZLLL(new AConsumerS118S0100000_31((Function1) AFLambdaS383S0000000_25.get$arr$(295), 19));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ack_type", Integer.parseInt(ack));
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        PoiUpdateNeverUserApi poiUpdateNeverUserApi = (PoiUpdateNeverUserApi) LIZ.getValue();
        Intrinsics.checkNotNull(requestBodyCreate);
        poiUpdateNeverUserApi.updateNeverUser(requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.01mr
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        }, new AConsumerS118S0100000_31((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.dito.api.PoiUpdateNeverUserRequest$request$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function12 = function1;
                if (function12 != null) {
                    Intrinsics.checkNotNull(th2);
                    function12.invoke(th2);
                }
                return Unit.INSTANCE;
            }
        }, 19));
    }
}

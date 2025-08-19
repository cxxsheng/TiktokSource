package com.bytedance.android.shopping.store.tabkit.brandmall;

import X.C603170NeS;
import X.C603490Ney;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes7.dex */
public interface TabKitApi {
    public static final C603170NeS LIZ = C603170NeS.LIZ;

    @GET
    Observable<C603490Ney> fetchCustomTab(@Url String str, @QueryMap HashMap<String, Object> map);
}

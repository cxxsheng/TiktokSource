package com.bytedance.android.shopping.store.hybrid.csp;

import X.C0NTS;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes7.dex */
public interface ECStoreCspApi {
    public static final C0NTS LIZ = C0NTS.LIZ;

    @Headers({"content-type: application/reports+json"})
    @POST
    Observable<String> report(@Url String str, @Body Map<String, Object>[] mapArr);
}

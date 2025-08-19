package com.bytedance.android.shopping.store.tabkit.mixframe;

import X.C0NKY;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes7.dex */
public interface TabKitMixFrameApi {
    public static final C0NKY LIZ = C0NKY.LIZ;

    @GET
    Observable<ECTabKitMixFrameResponse> getMixFrameData(@Url String str, @Query("cursor") Long l, @QueryMap HashMap<String, Object> map);
}

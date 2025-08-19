package com.ss.android.ugc.aweme.playlet.api;

import X.C412250FzI;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.QueryMap;

/* loaded from: classes2.dex */
public interface PlayletTabSkyWindowApi {
    public static final C412250FzI LIZ = C412250FzI.LIZ;

    @GET("/aweme/v1/series/tab/window/")
    Observable<JsonObject> getPlayletSkyWindowData(@QueryMap Map<String, String> map, @Header("x-tt-request-tag") String str);
}

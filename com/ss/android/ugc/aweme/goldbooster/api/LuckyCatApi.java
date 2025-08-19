package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C1143240fkN;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes19.dex */
public interface LuckyCatApi {
    public static final C1143240fkN LIZ = C1143240fkN.LIZ;

    @GET
    Observable<C1139710feg<JsonElement>> get(@Url String str, @QueryMap Map<String, String> map);

    @POST
    Observable<C1139710feg<JsonElement>> post(@Url String str, @QueryMap Map<String, String> map, @Body JsonObject jsonObject);
}

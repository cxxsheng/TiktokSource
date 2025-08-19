package com.ss.android.ugc.aweme.language;

import X.C2022107pI;
import X.C2322301FoX;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* loaded from: classes47.dex */
public interface RegionApi {
    public static final C2322301FoX LIZ = C2322301FoX.LIZ;

    @GET("/obj/ttfe-maliva/ttarch/{country_json_file}")
    Observable<C2022107pI> getCountryDetail(@Path("country_json_file") String str);
}

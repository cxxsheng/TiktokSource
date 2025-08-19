package com.ss.android.ugc.pendant_base.enhance_pendant;

import X.C1132630fTG;
import X.C1139710feg;
import X.C608402It;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* loaded from: classes19.dex */
public interface EnhanceInfoRequest {
    @POST
    Observable<C1139710feg<C608402It>> getEnhanceInfo(@Url String str, @Body JsonObject jsonObject);

    @POST
    Observable<C1139710feg<C1132630fTG>> getUserEduInfo(@Url String str, @Query("unique_key") String str2);
}

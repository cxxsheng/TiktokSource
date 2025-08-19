package com.ss.android.ugc.pendant_base.dylite_video_task;

import X.C368901Oq;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* loaded from: classes2.dex */
public interface IDyliteVideoTaskApi {
    @POST
    Observable<C368901Oq> dyliteVideoTaskPolling(@Url String str, @Body JsonObject jsonObject);
}

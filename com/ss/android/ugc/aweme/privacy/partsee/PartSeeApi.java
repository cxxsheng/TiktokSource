package com.ss.android.ugc.aweme.privacy.partsee;

import X.C1316350kFa;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.privacy.model.PartSeeListBean;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface PartSeeApi {
    public static final C1316350kFa LIZ = C1316350kFa.LIZ;

    @GET("aweme/v1/partsee/list/")
    Observable<PartSeeListBean> getPartSeeList(@Query(Scene.SCENE_SERVICE) int i, @Query("aweme_id") String str);
}

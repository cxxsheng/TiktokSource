package com.bytedance.android.ug.expore.widget.live;

import X.C20993084e;
import com.bytedance.retrofit2.http.DELETE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes45.dex */
public interface LiveWidgetRedDotApi {
    @DELETE("/webcast/widget/red_dot")
    Observable<C20993084e> deleteWidgetRedDotResponse(@Query(Scene.SCENE_SERVICE) String str);

    @GET("/webcast/widget/red_dot")
    Observable<C20993084e> getWidgetRedDotResponse(@Query(Scene.SCENE_SERVICE) String str);
}

package com.bytedance.android.livesdk.slideuptip;

import X.C12M5;
import X.C2515909mk;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes51.dex */
public interface SlideUpTipsApi {
    @FormUrlEncoded
    @POST("/webcast/distribution/room_enter/backend/")
    Observable<C12M5<C2515909mk>> getSlideUpTips(@Field("room_id") long j, @Field("cu_score") String str, @Field("cu_type") int i, @Field("next_room_id") long j2, @FieldMap Map<String, String> map);
}

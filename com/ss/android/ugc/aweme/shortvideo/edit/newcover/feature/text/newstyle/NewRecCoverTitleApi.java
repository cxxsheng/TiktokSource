package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle;

import X.C1358700lLt;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes.dex */
public interface NewRecCoverTitleApi {
    @FormUrlEncoded
    @POST("/aweme/v1/title/recommend/")
    Observable<C1358700lLt> getRecommendTitle(@Field("creation_id") String str, @Field("action_type") int i, @Field("frames_uri") String str2, @Field("select_cover_uri") String str3, @Field(MiPushMessage.KEY_TITLE) String str4, @Field(MiPushMessage.KEY_EXTRA) Map<String, String> map);
}

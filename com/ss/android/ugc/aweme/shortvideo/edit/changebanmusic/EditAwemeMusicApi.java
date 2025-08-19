package com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes5.dex */
public interface EditAwemeMusicApi {
    @FormUrlEncoded
    @POST("/aweme/v1/edit/aweme/music/")
    Observable<BaseResponse> editAwemeMusic(@Field("item_id") long j, @Field("original_vid") String str, @Field("new_music_info") String str2, @Field("edit_original_audio_info") String str3, @Field(Scene.SCENE_SERVICE) int i);
}

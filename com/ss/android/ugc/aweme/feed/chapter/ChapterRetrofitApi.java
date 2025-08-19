package com.ss.android.ugc.aweme.feed.chapter;

import X.C412620Fzt;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface ChapterRetrofitApi {
    public static final C412620Fzt LIZ = C412620Fzt.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/chapter/delete/")
    Observable<BaseResponse> deleteAllChapters(@Field("item_id") String str, @Field("is_recommend_chapter") boolean z);

    @FormUrlEncoded
    @POST("/aweme/v1/chapter/recommend/push/remove")
    Observable<BaseResponse> removeChapterNotice(@Field("item_id") String str, @Field("chapter_tools_info") String str2, @Field(Scene.SCENE_SERVICE) String str3);

    @FormUrlEncoded
    @POST("/aweme/v1/chapter/upsert")
    Observable<BaseResponse> updateChapter(@Field("item_id") String str, @Field("chapter_list") String str2, @Field("chapter_abstract") String str3, @Field("chapter_type") Integer num, @Field("chapter_bar_color") String str4);
}

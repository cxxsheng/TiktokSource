package com.ss.android.ugc.aweme.sticker.repository.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface IStickerSugAPI {
    @GET("/aweme/v1/search/sug/")
    Observable<StickerSugResponse> getStickerSugList(@Query("keyword") String str, @Query("source") String str2, @Query("from_group_id") String str3, @Query("enter_from") String str4, @Query("need_personal_recommend") int i);
}

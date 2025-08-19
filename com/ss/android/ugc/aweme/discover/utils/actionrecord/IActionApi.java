package com.ss.android.ugc.aweme.discover.utils.actionrecord;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes18.dex */
public interface IActionApi {
    @FormUrlEncoded
    @POST("/aweme/v2/ecom/search/show_docs/")
    Observable<Object> searchRecordShowDocs(@Field("enter_from") String str, @Field("enter_from_second") String str2, @Field("search_source") String str3, @Field("search_channel") String str4, @Field("keyword") String str5, @Field("show_docs") String str6);
}

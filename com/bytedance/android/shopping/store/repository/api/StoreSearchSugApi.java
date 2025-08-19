package com.bytedance.android.shopping.store.repository.api;

import X.C612470NtS;
import com.bytedance.android.shopping.store.repository.dto.StoreSearchSugResponseDTO;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import java.util.List;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface StoreSearchSugApi {
    public static final C612470NtS LIZ = C612470NtS.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/search/sug/")
    Object getStoreSearchSugList(@Query("keyword") String str, @Query("source") String str2, @Query("enter_from") String str3, @Query("sug_server_extra") String str4, @Field("cursor_pos") int i, @Field("sug_after_search") int i2, @Field("last_prefix") List<JSONObject> list, @Field("sug_session_id") String str5, @Field("last_search_query") List<JSONObject> list2, @Field("sug_gap_time") double d, @Field("sug_enter_type") int i3, Continuation<? super StoreSearchSugResponseDTO> continuation);
}

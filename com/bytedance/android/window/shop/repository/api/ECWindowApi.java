package com.bytedance.android.window.shop.repository.api;

import X.C607140Nkr;
import com.bytedance.android.ec.window.base.shop.ECWindowFansClubResponse;
import com.bytedance.android.window.shop.repository.dto.WindowAuthorInfoResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowComponentResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowExtensionDataListResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowFollowCommitDTO;
import com.bytedance.android.window.shop.repository.dto.WindowFollowDeleteDTO;
import com.bytedance.android.window.shop.repository.dto.WindowHeaderResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.android.window.shop.repository.dto.WindowProductExtDataDTO;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes7.dex */
public interface ECWindowApi {
    public static final C607140Nkr LIZ = C607140Nkr.LIZ;

    @GET("/window/follow/commit/")
    Observable<WindowFollowCommitDTO> followShop(@Query("sec_author_id") String str, @Query("pass_through_api") String str2, @Query("follow_entrance") String str3, @Query("coupon_id") String str4);

    @GET("/window/author_info/")
    Observable<WindowAuthorInfoResponseDTO> getAuthorInfo(@Query("sec_author_id") String str, @Query("tab_type") int i, @Query("pass_through_api") String str2);

    @GET("/window/product/refresh/")
    Observable<WindowProductExtDataDTO> getCardExtData(@Query("sec_author_id") String str, @Query("pass_through_api") String str2, @Query("refresh_param") String str3);

    @GET("/window/component/")
    Observable<WindowComponentResponseDTO> getComponentData(@Header("Ec-Native-Prefetch") Integer num, @Query("sec_author_id") String str, @Query("pass_through_api") String str2, @Query("source_type") Integer num2, @Query("extra_schema") String str3, @Query("scene_name") String str4, @Query("scene_params") String str5);

    @GET("/ecom/fansclub/entrance/")
    Observable<ECWindowFansClubResponse> getFansClubInfo(@Query("author_id") String str, @Query(Scene.SCENE_SERVICE) Integer num, @Query("need_switch") Boolean bool);

    @GET("{path}")
    Observable<WindowTabDataListResponseDTODeprecated> getGuessLike(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Query("sec_author_id") String str2, @Query("target_tab_type") int i, @Query("cursor") int i2, @Query("size") Integer num, @Query("pass_through_api") String str3, @Query("sort_type") Long l, @Query("sort") Integer num2, @Query("common_pass_through") String str4, @Query("is_first_enter") Boolean bool, @Query("click_products") String str5, @Query("target_category") String str6, @Query("force_insert_info") String str7);

    @GET("/window/header/bff/")
    Observable<WindowHeaderResponseDTO> getShopHeader(@Header("Ec-Native-Prefetch") Integer num, @Query("sec_author_id") String str, @Query("source_type") Integer num2, @Query("pass_through_api") String str2, @Query("upgrade_version") Integer num3, @Query("scene_type") Integer num4, @Query("ec_extra") String str3);

    @GET("/window/tab/")
    Observable<WindowTabDataListResponseDTODeprecated> getShopTabDataList(@Header("Ec-Native-Prefetch") Integer num, @Query("sec_author_id") String str, @Query("target_tab_type") int i, @Query("cursor") int i2, @Query("size") Integer num2, @Query("pass_through_api") String str2, @Query("sort_type") Long l, @Query("sort") Integer num3, @Query("target_filter_type") String str3, @Query("common_pass_through") String str4, @Query("is_first_enter") Boolean bool, @Query("click_products") String str5, @Query("target_category") String str6, @Query("upgrade_version") Integer num4, @Query("force_insert_info") String str7, @Query("target_sub_category") String str8, @Query("selected_filter") String str9);

    @Deprecated(message = "server已经不用了")
    @GET("/window/tab/verify/")
    Observable<WindowTabDataListResponseDTODeprecated> getShopTabDataListVerify(@Header("Ec-Native-Prefetch") Integer num, @Query("sec_author_id") String str, @Query("target_tab_type") int i, @Query("cursor") int i2, @Query("size") Integer num2, @Query("pass_through_api") String str2, @Query("sort_type") Long l, @Query("sort") Integer num3, @Query("common_pass_through") String str3, @Query("is_first_enter") Boolean bool, @Query("click_products") String str4, @Query("target_category") String str5, @Query("upgrade_version") Integer num4, @Query("force_insert_info") String str6, @Query("target_sub_category") String str7, @Query("selected_filter") String str8);

    @GET("/window/dynamic_insert_card/")
    Observable<WindowTabDataListResponseDTODeprecated> getShopTabInsertData(@Query("sec_author_id") String str, @Query("target_category") String str2, @Query("filter_pids") String str3, @Query("pass_through_api") String str4, @QueryMap(encode = true) Map<String, String> map);

    @GET("/window/dynamic_insert_card/bff/")
    Observable<WindowHybridTabDataListResponseDTO> getShopTabInsertDataBff(@Query("sec_author_id") String str, @Query("target_category") String str2, @Query("filter_pids") String str3, @Query("pass_through_api") String str4, @Query("ec_extra") String str5, @QueryMap(encode = true) Map<String, String> map);

    @GET("/window/extensioncard/")
    Observable<WindowExtensionDataListResponseDTO> getWindowExtensionData(@Query("sec_author_id") String str, @Query("extension_card_param") String str2);

    @Deprecated(message = "server已经不用了")
    @GET("/window/extensioncard/verify/")
    Observable<WindowExtensionDataListResponseDTO> getWindowExtensionDataVerify(@Query("sec_author_id") String str, @Query("extension_card_param") String str2);

    @GET("/window/tab/bff/")
    Observable<WindowHybridTabDataListResponseDTO> getWindowTabBffDataList(@Header("Ec-Native-Prefetch") Integer num, @Query("sec_author_id") String str, @Query("target_tab_type") int i, @Query("cursor") int i2, @Query("size") Integer num2, @Query("pass_through_api") String str2, @Query("sort_type") Long l, @Query("sort") Integer num3, @Query("target_filter_type") String str3, @Query("common_pass_through") String str4, @Query("is_first_enter") Boolean bool, @Query("click_products") String str5, @Query("target_category") String str6, @Query("upgrade_version") Integer num4, @Query("force_insert_info") String str7, @Query("ec_extra") String str8, @Query("local_card_versions") String str9, @Query("target_sub_category") String str10, @Query("selected_filter") String str11);

    @GET("{path}")
    Observable<WindowHybridTabDataListResponseDTO> getWindowTabExtBffDataList(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Query("sec_author_id") String str2, @Query("target_tab_type") int i, @Query("cursor") int i2, @Query("size") Integer num, @Query("pass_through_api") String str3, @Query("sort_type") Long l, @Query("sort") Integer num2, @Query("target_filter_type") String str4, @Query("common_pass_through") String str5, @Query("is_first_enter") Boolean bool, @Query("click_products") String str6, @Query("target_category") String str7, @Query("upgrade_version") Integer num3, @Query("force_insert_info") String str8, @Query("ec_extra") String str9, @Query("local_card_versions") String str10, @Query("target_sub_category") String str11, @Query("selected_filter") String str12);

    @GET("/window/follow/delete/")
    Observable<WindowFollowDeleteDTO> unfollowShop(@Query("sec_author_id") String str, @Query("pass_through_api") String str2);
}

package com.bytedance.android.shopping.feed.repository.api;

import X.C0D2V;
import X.C0D2W;
import X.C0D2X;
import X.C0D2Y;
import X.C0DFD;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.ec.core.utils.ECLocationHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.LubanParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.android.shopping.feed.repository.api.RequestCacheStorage;
import com.bytedance.android.shopping.feed.repository.dto.PreviewWillListResponse;
import com.bytedance.android.shopping.feed.repository.dto.SearchSuggestWordResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface AnchorV3Api {
    public static final Companion LIZ = Companion.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/shop/coupon/apply/auto/")
    Observable<Object> applyCouponAuto(@Field("product_id") String str, @Field("shop_id") String str2, @Field("price") long j, @Field("marketing_channel") String str3, @Field("author_id") String str4, @Field("sec_author_id") String str5);

    @GET("/aweme/v1/promotion/appoint/")
    Observable<CommerceBaseResponse> appointPromotion(@Query("promotion_id") String str, @Query("aweme_id") String str2, @Query("kol_id") String str3, @Query("sec_kol_id") String str4, @Query("author_open_id") String str5, @Query("user_open_id") String str6, @Query("op_type") int i, @Query("meta_param") String str7);

    @Headers({"Content-Type: application/json"})
    @POST("/ecom/video/inner/product")
    Observable<String> getFullProductFlowPromotion(@Query("user_id") String str, @Query("user_open_id") String str2, @Query("sec_user_id") String str3, @Query("item_id") String str4, @Query("video_id") String str5, @Query("sec_author_id") String str6, @Query("enter_from") String str7, @Query("meta_param") String str8, @Query("author_id") String str9, @Query("author_open_id") String str10, @Query("width") Integer num, @Query("height") Integer num2, @Query("rank_id") String str11, @Query("internal_feed_ab") Integer num3, @Query("source_type") String str12, @Query("qianchuan_ab") String str13, @Query("use_new_price") Integer num4, @Query("cps_track") String str14, @Query("user_addr_id") String str15, @Query("marketing_channel") String str16, @Query("gps_on") Integer num5, @Query("product_id") String str17, @Query("creative_id") String str18, @Query("promotion_id") String str19, @Query("inflow_meta_param") String str20, @QueryMap Map<String, String> map, @Query("video_page_source") String str21, @Query("same_product_scene") Integer num6, @Query("is_preload") Integer num7, @Query("agg_params") String str22, @Query("ecom_entrance_form") String str23, @QueryMap Map<String, Object> map2, @Body JsonObject jsonObject);

    @GET("/aweme/v2/shop/promotion/group/")
    Observable<Object> getGroupInfo(@Query("item_id") String str, @Query("sec_author_id") String str2, @Query("promotion_id") String str3, @Query("meta_param") String str4, @Query("enter_from") String str5);

    @GET("https://tsearch.snssdk.com/api/suggest_words/")
    Observable<SearchSuggestWordResponse> getSearchSuggestWords(@Query("business_id") String str, @Query("pd") String str2, @Query("category_name") String str3, @Query("words_source") String str4, @Query("from_group_id") String str5);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/promotion/pack/inner/")
    Observable<PromotionPackResponse> getShopPromotionInner(@Field("user_id") String str, @Field("user_open_id") String str2, @Field("sec_user_id") String str3, @Field("promotion_ids") List<String> list, @Field("item_id") String str4, @Field("sec_author_id") String str5, @Field("enter_from") String str6, @Field("meta_param") String str7, @Field("author_id") String str8, @Field("author_open_id") String str9, @Field("width") Integer num, @Field("height") Integer num2, @Field("rank_id") String str10, @Field("internal_feed_ab") Integer num3, @Field("source_type") String str11, @Field("qianchuan_ab") String str12, @Field("use_new_price") Integer num4, @Field("cps_track") String str13, @Field("user_addr_id") String str14, @Field("marketing_channel") String str15, @Field("gps_on") Integer num5, @Field("product_id") String str16, @Field("creative_id") String str17, @Field("promotion_id") String str18, @Field("inflow_meta_param") String str19, @FieldMap Map<String, String> map, @Field("video_page_source") String str20, @Field("same_product_scene") Integer num6, @Field("is_preload") Integer num7, @Field("agg_params") String str21);

    @GET("https://report.snssdk.com/aweme/track/report")
    Observable<CommerceBaseResponse> reportTrackParams(@Query("product_id") String str, @Query("cps_track") String str2, @Query("report_type") int i);

    @FormUrlEncoded
    @POST("https://ecom.snssdk.com/aweme/v2/shop/like")
    Observable<Object> shopLikeList(@Field("target_id") String str, @Field(Scene.SCENE_SERVICE) int i, @Field("action") int i2, @Field("item_type") int i3, @Field("commission_info") String str2);

    @POST("https://ecom.snssdk.com/aweme/v2/shop/want")
    Observable<PreviewWillListResponse> shopWillList(@Query("aweme_id") String str, @Query("promotion_id") String str2, @Query("product_id") String str3, @Query("author_id") String str4, @Query("sec_author_id") String str5, @Query("type") int i, @Query("meta_param") String str6, @Query("item_type") Integer num, @Query("item_id") String str7, @Query("page_source") String str8, @Query("extra_info") String str9);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final AnchorV3Api LIZIZ = (AnchorV3Api) ECNetworkService.INSTANCE.create(C0D2V.LIZ(), AnchorV3Api.class);

        public static C0D2W LIZIZ(AnchorV3PromotionRequestParam req, Map map) {
            C0D2Y c0d2y;
            String strLIZ;
            C0D2W c0d2w;
            Intrinsics.checkNotNullParameter(req, "req");
            ConcurrentHashMap<String, RequestCacheStorage.CacheHolder<?, ?>> concurrentHashMap = RequestCacheStorage.LIZIZ;
            RequestCacheStorage.CacheHolder cacheHolderLIZ = RequestCacheStorage.LIZ(AnchorV3PromotionRequestParam.class, String.class);
            CollectionsKt__MutableCollectionsKt.removeAll(cacheHolderLIZ.LIZIZ.entrySet(), AFLambdaS359S0000000_7.get$arr$(197));
            SoftReference<C0D2Y<REQUEST>> softReference = cacheHolderLIZ.LIZJ;
            if (softReference != 0 && (c0d2y = (C0D2Y) softReference.get()) != null && (strLIZ = c0d2y.LIZ(req)) != null && (c0d2w = (C0D2W) cacheHolderLIZ.LIZIZ.remove(strLIZ)) != null && c0d2w.LIZ()) {
                return c0d2w;
            }
            return C0D2X.LIZ(LIZLLL(req, map));
        }

        public static long LIZJ(AnchorV3PromotionRequestParam req, Map requestExtras) {
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(requestExtras, "requestExtras");
            Map mapPlus = MapsKt__MapsKt.plus(requestExtras, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cursor", 0)));
            ConcurrentHashMap<String, RequestCacheStorage.CacheHolder<?, ?>> concurrentHashMap = RequestCacheStorage.LIZIZ;
            RequestCacheStorage.CacheHolder cacheHolderLIZ = RequestCacheStorage.LIZ(AnchorV3PromotionRequestParam.class, String.class);
            C0D2Y<AnchorV3PromotionRequestParam> c0d2y = new C0D2Y<AnchorV3PromotionRequestParam>() { // from class: X.0D2U
                @Override // X.C0D2Y
                public final String LIZ(AnchorV3PromotionRequestParam anchorV3PromotionRequestParam) {
                    String strJoinToString$default;
                    AnchorV3PromotionRequestParam request = anchorV3PromotionRequestParam;
                    Intrinsics.checkNotNullParameter(request, "request");
                    List<String> promotionIds = request.getPromotionIds();
                    if (promotionIds == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(promotionIds, "_", null, null, 0, null, null, 62, null)) == null) {
                        return String.valueOf(request.hashCode());
                    }
                    return strJoinToString$default;
                }
            };
            ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(req, (AnchorV3PromotionRequestParam) mapPlus, (Map<String, ? extends Object>) 98);
            String strLIZ = c0d2y.LIZ(req);
            cacheHolderLIZ.LIZJ = new SoftReference<>(c0d2y);
            C0D2W c0d2w = (C0D2W) cacheHolderLIZ.LIZIZ.get(strLIZ);
            if (c0d2w != null && c0d2w.LIZ()) {
                return c0d2w.LIZ;
            }
            C0D2W c0d2wLIZ = C0D2X.LIZ((Observable) aLambdaS480S0200000_7.invoke(req));
            cacheHolderLIZ.LIZIZ.put(strLIZ, c0d2wLIZ);
            return c0d2wLIZ.LIZ;
        }

        public static Observable LIZLLL(AnchorV3PromotionRequestParam anchorV3PromotionRequestParam, Map map) {
            JsonArray jsonArray;
            String authorId;
            JsonObject jsonObject = new JsonObject();
            List<String> promotionIds = anchorV3PromotionRequestParam.getPromotionIds();
            String qianchuanAB = null;
            if (promotionIds != null) {
                jsonArray = new JsonArray();
                Iterator<String> it = promotionIds.iterator();
                while (it.hasNext()) {
                    jsonArray.add(it.next());
                }
            } else {
                jsonArray = null;
            }
            jsonObject.add("promotion_ids", jsonArray);
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("scene_type", (Number) 1);
            jsonObject.add("inner_product_scene", jsonObject2);
            AnchorV3Api anchorV3Api = LIZIZ;
            if (anchorV3Api != null) {
                String userId = anchorV3PromotionRequestParam.getUserId();
                String userId2 = anchorV3PromotionRequestParam.getUserId();
                String secUserId = anchorV3PromotionRequestParam.getSecUserId();
                String itemId = anchorV3PromotionRequestParam.getItemId();
                String itemId2 = anchorV3PromotionRequestParam.getItemId();
                String secAuthorId = anchorV3PromotionRequestParam.getSecAuthorId();
                String enterFrom = anchorV3PromotionRequestParam.getEnterFrom();
                String metaParam = anchorV3PromotionRequestParam.getMetaParam();
                String authorId2 = anchorV3PromotionRequestParam.getAuthorId();
                if (StringUtilsKt.isNonNullOrEmpty(anchorV3PromotionRequestParam.getAuthorOpenId())) {
                    authorId = anchorV3PromotionRequestParam.getAuthorOpenId();
                } else {
                    authorId = anchorV3PromotionRequestParam.getAuthorId();
                }
                String rankId = anchorV3PromotionRequestParam.getRankId();
                Integer internalFeedAB = anchorV3PromotionRequestParam.getInternalFeedAB();
                String sourceType = anchorV3PromotionRequestParam.getSourceType();
                LubanParam lubanParam = anchorV3PromotionRequestParam.getLubanParam();
                if (lubanParam != null) {
                    qianchuanAB = lubanParam.getQianchuanAB();
                }
                Observable<String> fullProductFlowPromotion = anchorV3Api.getFullProductFlowPromotion(userId, userId2, secUserId, itemId, itemId2, secAuthorId, enterFrom, metaParam, authorId2, authorId, null, null, rankId, internalFeedAB, sourceType, qianchuanAB, 1, anchorV3PromotionRequestParam.getCpsTrack(), anchorV3PromotionRequestParam.getAddressId(), anchorV3PromotionRequestParam.getMarketChannel(), Integer.valueOf(ECLocationHelper.INSTANCE.isLocationEnabled(ECAppInfoService.INSTANCE.getApplicationContext()) ? 1 : 0), anchorV3PromotionRequestParam.getProductId(), anchorV3PromotionRequestParam.getCreativeId(), anchorV3PromotionRequestParam.getPromotionId(), anchorV3PromotionRequestParam.getInflowMetaParam(), anchorV3PromotionRequestParam.getPackApiImagesConstraint(), anchorV3PromotionRequestParam.getSourcePage(), anchorV3PromotionRequestParam.getSameProductScene(), Integer.valueOf(Intrinsics.areEqual(anchorV3PromotionRequestParam.isPreload(), Boolean.TRUE) ? 1 : 0), C0DFD.LIZ(anchorV3PromotionRequestParam.getAggParams(), false, false), anchorV3PromotionRequestParam.getEcomEntranceForm(), map, jsonObject);
                if (fullProductFlowPromotion != null) {
                    return fullProductFlowPromotion;
                }
            }
            Observable observableError = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }

        public static Observable LIZ(String awemeId, Integer num, String authorId, String secAuthorId, String str, String str2, int i, String str3) throws JSONException {
            JSONObject jSONObject;
            String btmShowId;
            Intrinsics.checkNotNullParameter(awemeId, "awemeId");
            Intrinsics.checkNotNullParameter(authorId, "authorId");
            Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
            String str4 = "";
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            if (i == 1) {
                jSONObject = new JSONObject();
                BtmPageInfo btmPageInfo = BtmSDK.INSTANCE.getBtmPageInfo(null);
                if (btmPageInfo == null || (btmShowId = btmPageInfo.getBtmShowId()) == null) {
                    btmShowId = "";
                }
                jSONObject.put("btm_show_id", btmShowId);
            } else {
                jSONObject = null;
            }
            AnchorV3Api anchorV3Api = LIZIZ;
            if (anchorV3Api != null) {
                if (str3 != null) {
                    str4 = str3;
                }
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                Observable<PreviewWillListResponse> observableShopWillList = anchorV3Api.shopWillList(awemeId, "", str4, authorId, secAuthorId, i, str, num, str2, " product_flow_page", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (observableShopWillList != null) {
                    return observableShopWillList;
                }
            }
            Observable observableError = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
    }
}

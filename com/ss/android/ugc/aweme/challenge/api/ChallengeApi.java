package com.ss.android.ugc.aweme.challenge.api;

import X.C1292890jdk;
import X.C1330500kcP;
import X.C21426618mT;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.challenge.ab.ChallengeCoverShrinkAb;
import com.ss.android.ugc.aweme.challenge.ab.ChallengeRemoveMac;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import com.ss.android.ugc.aweme.challenge.model.ChallengeCreateResponse;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.LiveChallengeRecommendResponse;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: classes22.dex */
public final class ChallengeApi {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final RealApi LJI;
    public static final RealApi LJII;

    public interface RealApi {
        @GET("/aweme/v1/challenge/create/")
        ListenableFuture<ChallengeCreateResponse> createChallenge(@Query("source_type") int i, @Query("challenge_name") String str, @Query("creation_id") String str2);

        @GET("/aweme/v1/challenge/detail/")
        Task<ChallengeDetail> fetchChallengeDetail(@Query("ch_id") String str, @Query("hashtag_name") String str2, @Query("query_type") int i, @Query("click_reason") int i2);

        @GET("/aweme/v1/commerce/challenge/detail/")
        Task<ChallengeDetail> fetchCommerceChallengeDetail(@Query("ch_id") String str, @Query("hashtag_name") String str2, @Query("query_type") int i, @Query("click_reason") int i2);

        @GET
        ListenableFuture<ChallengeAwemeList> getChallengeAwemeList(@Url String str, @QueryMap Map<String, String> map);

        @GET
        ListenableFuture<ChallengeDetail> getChallengeDetail(@Url String str, @QueryMap Map<String, String> map);

        @GET("/aweme/v1/live/challenge/recommend/")
        ListenableFuture<LiveChallengeRecommendResponse> getRecommendLiveChallenge(@Query("room_id") String str, @Query("creation_id") String str2);

        @GET("/aweme/v1/live/challenge/recommend/")
        ListenableFuture<LiveChallengeRecommendResponse> getRecommendLiveChallenge_v2(@Query("room_id") String str, @Query("creation_id") String str2, @Query("top_challenge_id") String str3);

        @GET("/aweme/v1/search/challengesug/")
        ListenableFuture<SearchSugChallengeList> searchSugChallenge(@Query("keyword") String str, @Query("source") String str2);
    }

    static {
        String str = Api.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/aweme/v1/commit/challenge/");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("/aweme/v1/challenge/detail/");
        LIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("/aweme/v1/challenge/aweme/");
        LIZIZ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("/aweme/v1/challenge/fresh/aweme/");
        LIZJ = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append("/aweme/v1/commerce/challenge/detail/");
        LIZLLL = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append("/aweme/v1/commerce/challenge/aweme/");
        LJ = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(str);
        sb7.append("/aweme/v1/commerce/challenge/fresh/aweme/");
        LJFF = StringBuilderCache.release(sb7);
        Intrinsics.checkNotNullParameter(str, "<this>");
        LJI = (RealApi) RetrofitFactoryExtKt.LIZ().create(str).create(RealApi.class);
        IBuilder iBuilderCreateRetrofitBuilder = RetrofitFactoryExtKt.createRetrofitBuilder(str);
        C1292890jdk c1292890jdk = new C1292890jdk();
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(15000, 1, 16, null));
        LJII = (RealApi) iBuilderCreateRetrofitBuilder.setCommonExtraInfo(c1292890jdk).build().create(RealApi.class);
    }

    public static ChallengeAwemeList LIZ(String str, String str2, long j, int i, int i2, boolean z, String str3, String str4, int i3, String str5, String str6, long j2, boolean z2, boolean z3) throws ExecutionException, InterruptedException {
        String str7;
        Object obj;
        Object obj2;
        boolean zLJIIJ = CommerceChallengeServiceImpl.LJJ().LJIIJ(str);
        if (i2 == 2) {
            if (zLJIIJ) {
                str7 = LJ;
                C21426618mT.LIZIZ("商业化挑战页", "请求挑战赛视频列表");
            } else {
                str7 = LIZIZ;
            }
        } else if (zLJIIJ) {
            str7 = LJFF;
            C21426618mT.LIZIZ("商业化挑战页", "请求挑战赛视频列表");
        } else {
            str7 = LIZJ;
        }
        HashMap map = new HashMap();
        if (z) {
            map.put("hashtag_name", str);
            map.put("query_type", String.valueOf(1));
        } else {
            map.put("ch_id", str);
            map.put("query_type", String.valueOf(0));
        }
        if (str4 != null) {
            map.put("search_id", str4);
        }
        String str8 = ProfileManager.VERSION;
        if (!z3) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("show_type", obj);
        map.put("cursor", String.valueOf(j));
        map.put("count", String.valueOf(i));
        map.put("type", String.valueOf(5));
        map.put("source", String.valueOf(str3));
        map.put("enter_from", str6);
        Lazy lazy = ChallengeRemoveMac.LIZ;
        if (!((Boolean) ChallengeRemoveMac.LIZ.getValue()).booleanValue()) {
            TrackMacUtils trackMacUtils = TrackMacUtils.LIZ;
            map.put("mac_address", TrackMacUtils.LIZ());
        }
        Lazy lazy2 = ChallengeCoverShrinkAb.LIZ;
        if (((Boolean) ChallengeCoverShrinkAb.LIZ.getValue()).booleanValue()) {
            map.put("video_cover_shrink", "372_496");
        }
        map.put("sort_type", String.valueOf(i3));
        map.put("from_group_id", str2);
        if (!TextUtils.isEmpty(str5)) {
            map.put("top_item_id", str5);
        }
        if (!SimpleLocationHelper.isLocationEnabled()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("location_permission", obj2);
        if (FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL() != 1) {
            str8 = "0";
        }
        map.put("is_order_flow", str8);
        if (j2 > 0) {
            map.put("last_visit_time", String.valueOf(j2));
        }
        if (z2) {
            map.put("is_from_im_friend_recommend", "true");
        }
        ChallengeAwemeList challengeAwemeList = LJII.getChallengeAwemeList(str7, map).get();
        if (challengeAwemeList.getRequestInfo() != null) {
            long j3 = challengeAwemeList.getRequestInfo().totalTime;
            if (C1330500kcP.LJIIIIZZ == 0) {
                C1330500kcP.LJIIIIZZ = j3;
            }
        }
        return challengeAwemeList;
    }
}

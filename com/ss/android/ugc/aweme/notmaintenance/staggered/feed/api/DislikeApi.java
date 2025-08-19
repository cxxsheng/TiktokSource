package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.api;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.retrofit2.Call;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.HashMap;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class DislikeApi {
    public static final RealApi LIZ = (RealApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(RealApi.class);

    public interface RealApi {
        @FormUrlEncoded
        @POST("/aweme/v1/commit/dislike/item/")
        Call<BaseResponse> disLikeAweme(@Query("aweme_id") String str, @FieldMap Map<String, String> map);
    }

    public static String LIZ(Aweme aweme) {
        String strValueOf;
        String strValueOf2;
        String logExtra;
        String str;
        if (aweme == null) {
            return "";
        }
        HashMap map = new HashMap();
        String aid = aweme.getAid();
        String authorUid = aweme.getAuthorUid();
        if (!aweme.isAd()) {
            strValueOf = "";
            strValueOf2 = "";
            logExtra = "";
        } else {
            strValueOf = String.valueOf(AwemeRawAdExtensions.LIZIZ(aweme).getAdId());
            strValueOf2 = String.valueOf(AwemeRawAdExtensions.LIZIZ(aweme).getCreativeId());
            logExtra = AwemeRawAdExtensions.LIZIZ(aweme).getLogExtra();
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            map.put("ad_id", strValueOf);
        }
        if (!TextUtils.isEmpty(strValueOf2)) {
            map.put("creative_id", strValueOf2);
        }
        if (!TextUtils.isEmpty("")) {
            map.put("ad_category", "");
        }
        if (!TextUtils.isEmpty(logExtra)) {
            map.put("log_extra", logExtra);
        }
        if (!TextUtils.isEmpty("")) {
            map.put("dislike_source", "");
        }
        if (!TextUtils.isEmpty(authorUid)) {
            map.put("author_id", authorUid);
        }
        map.put("channel_id", "21");
        if (aweme.isLive()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("video_type", str);
        LIZ.disLikeAweme(aid, map).execute();
        return aid;
    }
}

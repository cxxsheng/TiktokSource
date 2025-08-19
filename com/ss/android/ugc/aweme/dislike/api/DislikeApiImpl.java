package com.ss.android.ugc.aweme.dislike.api;

import X.C16EP;
import X.C840490WrM;
import Y.AConsumerS131S0100000_44;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.ugc.aweme.MusicCardInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DislikeApiImpl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String eventType, String enterMethod, List list, String refer, int i, Map map) {
        String strValueOf;
        String logExtra;
        String strValueOf2;
        String str;
        String str2;
        Long adId;
        Long creativeId;
        User author;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(refer, "refer");
        HashMap map2 = new HashMap();
        String aid = aweme.getAid();
        if (!aweme.isAd()) {
            strValueOf = "";
            logExtra = "";
            strValueOf2 = "";
        } else {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            logExtra = null;
            if (awemeRawAdLIZIZ != null) {
                adId = awemeRawAdLIZIZ.getAdId();
            } else {
                adId = null;
            }
            strValueOf = String.valueOf(adId);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                creativeId = awemeRawAdLIZIZ2.getCreativeId();
            } else {
                creativeId = null;
            }
            strValueOf2 = String.valueOf(creativeId);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                logExtra = awemeRawAdLIZIZ3.getLogExtra();
            }
            if (aweme.getAuthor() != null && (author = aweme.getAuthor()) != null && author.isLive()) {
                map2.put("dislike_ad_type", "aweme_webcast");
            } else {
                map2.put("dislike_ad_type", "aweme_video");
            }
            map2.put("tag", "draw_ad");
            map2.put("event", "dislike");
            map2.put("refer", refer);
        }
        map2.put("ad_id", strValueOf);
        map2.put("creative_id", strValueOf2);
        if (!TextUtils.isEmpty("")) {
            map2.put("ad_category", "");
        }
        if (logExtra != null) {
            map2.put("log_extra", logExtra);
        }
        if (list != null) {
            map2.put("dimensions", list.toString());
        }
        if (!TextUtils.isEmpty("")) {
            map2.put("dislike_source", "");
        }
        if (aweme.getHotListStruct() != null) {
            HotListStruct hotListStruct = aweme.getHotListStruct();
            Intrinsics.checkNotNull(hotListStruct);
            if (hotListStruct.getSentenceId() != null) {
                HotListStruct hotListStruct2 = aweme.getHotListStruct();
                Intrinsics.checkNotNull(hotListStruct2);
                map2.put("dislike_reason_id", hotListStruct2.getSentenceId().toString());
            }
        }
        map2.put("enter_method", enterMethod);
        map2.put("channel_id", String.valueOf(C16EP.LIZ(eventType)));
        map2.put("author_id", aweme.getAuthorUid());
        if (SchoolService.INSTANCE.LJIILJJIL(aweme)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("new_school", str);
        if (MusicCardExtKt.LIZIZ(aweme)) {
            MusicCardInfo musicCardInfo = aweme.musicCardInfo;
            if (musicCardInfo == null || (str2 = musicCardInfo.songId) == null) {
                str2 = "";
            }
            map2.put("track_id", str2);
        }
        C840490WrM.LIZ = map2;
        if (map != null) {
            map2.putAll(map);
        }
        if (aweme.isAd()) {
            FeedDislikeApi.LIZ.getClass();
            FeedDislikeApi.Companion.LIZJ.getValue().adDislikeAweme(i, map2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS888S0100000_4(aweme, 181), 33), new AConsumerS131S0100000_44((Function1) AFLambdaS383S0000000_25.get$arr$(293), 33));
            return;
        }
        FeedDislikeApi.LIZ.getClass();
        FeedDislikeApi feedDislikeApiLIZIZ = FeedDislikeApi.Companion.LIZIZ();
        if (aid == null) {
            aid = "";
        }
        feedDislikeApiLIZIZ.disLikeAweme(aid, map2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS888S0100000_4(aweme, 182), 33), new AConsumerS131S0100000_44((Function1) AFLambdaS383S0000000_25.get$arr$(294), 33));
    }
}

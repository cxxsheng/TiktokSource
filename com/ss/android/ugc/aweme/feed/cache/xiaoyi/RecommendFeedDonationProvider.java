package com.ss.android.ugc.aweme.feed.cache.xiaoyi;

import X.C084T;
import X.C0LTI;
import X.C0LTJ;
import X.C1234970i8K;
import X.C135E;
import X.C169200e7;
import X.C223200mp;
import X.C463810I0q;
import X.C463860I0v;
import X.C463920I1b;
import X.InterfaceC20018113Ea;
import X.InterfaceC463880I0x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.model.DonationTiming;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.XiaoyiRecommendDonationConfig;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow.OftenWatchDonationProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.xiaoyi.DonationInfoStore;
import com.ss.android.ugc.aweme.xiaoyi.FACardType;
import com.ss.android.ugc.aweme.xiaoyi.FeatureType;
import com.ss.android.ugc.aweme.xiaoyi.experiment.RecommendDonationDataOpt;
import com.ss.android.ugc.aweme.xiaoyi.report.DonationReportHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class RecommendFeedDonationProvider implements C0LTI {
    public static final Lazy<Keva> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(354));
    public JSONArray LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(355));
    public InterfaceC463880I0x LIZJ;

    @Override // X.C0LTI
    public final FeatureType LIZLLL() {
        return FeatureType.VIDEO_RECOMMEND;
    }

    public final boolean LJI() {
        return ((Boolean) this.LIZIZ.getValue()).booleanValue();
    }

    @Override // X.C0LTI
    public final JSONArray LIZ() {
        if (SettingsManager.getInstance().getBooleanValue("hit_donate_and_show_opt", false)) {
            return null;
        }
        if (SettingsManager.getInstance().getBooleanValue("xiaoyi_donation_from_server_exp", false)) {
            return C463860I0v.LIZIZ(new C463810I0q(), this.LIZJ, FormatExtensionKtKt.toJSONString(getRequestParams()));
        }
        if (!LJFF()) {
            return null;
        }
        return LJII();
    }

    public final boolean LJFF() {
        if ((C223200mp.LIZ && (this.LIZJ instanceof C463920I1b)) || System.currentTimeMillis() > LIZLLL.getValue().getLong("last_recommend_time", 0L) + ((XiaoyiRecommendDonationConfig.RecommendConfig) XiaoyiRecommendDonationConfig.LIZIZ.getValue()).getInterval()) {
            return true;
        }
        return false;
    }

    @Override // X.C0LTI
    public final C084T getRequestParams() {
        Long lValueOf = Long.valueOf(LIZLLL.getValue().getLong("last_recommend_time", 0L));
        Lazy lazy = DonationInfoStore.LIZ;
        OftenWatchDonationProvider oftenWatchDonationProvider = OftenWatchDonationProvider.LIZ;
        return new C084T(lValueOf, Integer.valueOf(DonationInfoStore.LIZIZ(FeatureType.FREQUENT_BROWSE)), null, null, null, "v0");
    }

    public final JSONArray LJII() throws JSONException {
        List<Aweme> items;
        int i;
        FeedItemList feedItemListLJ;
        JSONArray jSONArrayLJIIIIZZ;
        List<Aweme> items2;
        List<Aweme> items3;
        if (this.LIZJ instanceof C463920I1b) {
            return C463860I0v.LIZ(new C463810I0q());
        }
        if (C169200e7.LIZ) {
            FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
            feedCacheLoader.getClass();
            synchronized (FeedCacheLoader.LIZJ) {
                feedCacheLoader.getClass();
                i = 0;
                feedItemListLJ = FeedCacheLoader.LIZLLL().LJ(false);
            }
            if (feedItemListLJ != null && (items3 = feedItemListLJ.getItems()) != null) {
                jSONArrayLJIIIIZZ = LJIIIIZZ(items3);
            } else {
                jSONArrayLJIIIIZZ = null;
            }
            ALog.i("xiaoyi_donation_smp", "getDonationInfo in main cacheInfo:" + jSONArrayLJIIIIZZ);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (jSONArrayLJIIIIZZ != null) {
                i = 1;
            }
            eventMapBuilderNewBuilder.appendParam("result", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_donation_use_cache_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.xiaoyi.RecommendFeedDonationProvider", "com.ss.android.ugc.aweme.feed.cache.xiaoyi.RecommendFeedDonationProvider", "getDonationInfo", "()Lorg/json/JSONArray;", "0");
            if (jSONArrayLJIIIIZZ != null) {
                return jSONArrayLJIIIIZZ;
            }
            Lazy lazy = XiaoyiRecommendDonationConfig.LIZIZ;
            FeedItemList feedItemListLIZIZ = C1234970i8K.LIZIZ(((XiaoyiRecommendDonationConfig.RecommendConfig) lazy.getValue()).getItemNumber(), ((XiaoyiRecommendDonationConfig.RecommendConfig) lazy.getValue()).getPullType());
            if (feedItemListLIZIZ == null || (items2 = feedItemListLIZIZ.getItems()) == null) {
                return null;
            }
            return LJIIIIZZ(items2);
        }
        Lazy lazy2 = XiaoyiRecommendDonationConfig.LIZIZ;
        FeedItemList feedItemListLIZIZ2 = C1234970i8K.LIZIZ(((XiaoyiRecommendDonationConfig.RecommendConfig) lazy2.getValue()).getItemNumber(), ((XiaoyiRecommendDonationConfig.RecommendConfig) lazy2.getValue()).getPullType());
        if (feedItemListLIZIZ2 == null || (items = feedItemListLIZIZ2.getItems()) == null) {
            return null;
        }
        return LJIIIIZZ(items);
    }

    @Override // X.C0LTI
    public final boolean LIZJ(InterfaceC463880I0x trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZJ = trigger;
        return LJFF();
    }

    @Override // X.C0LTI
    public final C0LTJ LJ(InterfaceC463880I0x trigger) throws JSONException {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZJ = trigger;
        final JSONArray jSONArrayLJII = LJII();
        if (jSONArrayLJII == null) {
            return null;
        }
        LIZLLL.getValue().storeLong("last_recommend_time", System.currentTimeMillis());
        if (LJI()) {
            ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
            C135E.LIZJ = this.LIZ;
        }
        final DonationTiming donationTimingLIZ = trigger.LIZ();
        return new C0LTJ(jSONArrayLJII, donationTimingLIZ) { // from class: X.13Im
            public final JSONArray LIZ;
            public final DonationTiming LIZIZ;

            @Override // X.C0LTJ
            public final DonationTiming LIZ() {
                return this.LIZIZ;
            }

            @Override // X.C0LTJ
            public final JSONArray LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0LTJ
            public final FACardType getCardType() {
                return FACardType.ONE_MULTI_TWO;
            }

            {
                Intrinsics.checkNotNullParameter(jSONArrayLJII, "donationInfo");
                Intrinsics.checkNotNullParameter(donationTimingLIZ, "donationTiming");
                this.LIZ = jSONArrayLJII;
                this.LIZIZ = donationTimingLIZ;
            }
        };
    }

    @Override // X.C0LTI
    public final JSONArray LIZIZ(JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2;
        if (jSONArray.length() <= 0) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                jSONObjectOptJSONObject = jSONObject.optJSONObject("publisher_info");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jSONObject2 = new JSONObject();
            } catch (Exception e) {
                e = e;
            }
            try {
                jSONObject2.put("coverAddress", jSONObject.optString("cover_image"));
                jSONObject2.put("videoDesc", jSONObject.optString(MiPushMessage.KEY_CONTENT));
                jSONObject2.put("videoId", jSONObject.optString("id"));
                jSONObject2.put("authorName", jSONObjectOptJSONObject.optString("name"));
                jSONObject2.put("authorAvatar", jSONObjectOptJSONObject.optString("avatar_url"));
                jSONArray2.put(jSONObject2);
                if (LJI()) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("videoDesc", jSONObject.optString(MiPushMessage.KEY_CONTENT));
                    jSONObject3.put("videoId", jSONObject.optString("id"));
                    jSONObject3.put("authorName", jSONObjectOptJSONObject.optString("name"));
                    jSONArray3.put(jSONObject3);
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.xia.rec82", "recdonti", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (LJI()) {
            if (jSONArray3.length() <= 0) {
                jSONArray3 = null;
            }
            this.LIZ = jSONArray3;
        }
        if (jSONArray2.length() > 0) {
            LIZLLL.getValue().storeLong("last_recommend_time", System.currentTimeMillis());
            if (LJI()) {
                ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
                C135E.LIZJ = this.LIZ;
            }
        }
        return jSONArray2;
    }

    public final JSONArray LJIIIIZZ(List<? extends Aweme> list) throws JSONException {
        Video video;
        UrlModel cover;
        List<String> urlList;
        String str;
        String desc;
        User author;
        Object objFirstOrNull;
        List<String> urlList2;
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (Aweme aweme : list) {
            if (aweme != null) {
                JSONObject jSONObject = new JSONObject();
                String aid = aweme.getAid();
                if (aid != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && (desc = aweme.getDesc()) != null && (author = aweme.getAuthor()) != null) {
                    UrlModel avatarThumb = author.getAvatarThumb();
                    String str2 = "";
                    if (avatarThumb == null || (urlList2 = avatarThumb.getUrlList()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2)) == null) {
                        objFirstOrNull = "";
                    }
                    String strLIZIZ = UserNameUtils.LIZIZ(author, "");
                    String uid = author.getUid();
                    if (uid != null) {
                        str2 = uid;
                    }
                    String strSubstring = desc.substring(0, Math.min(desc.length(), 24));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (!((Boolean) RecommendDonationDataOpt.LIZ.getValue()).booleanValue() || (strSubstring.length() != 0 && str.length() != 0)) {
                        jSONObject.put("coverAddress", str);
                        jSONObject.put("videoDesc", strSubstring);
                        jSONObject.put("videoId", aid);
                        jSONObject.put("authorId", str2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("RecommendFeedDonationProvider videoId: ");
                        sb.append(aid);
                        sb.append("  and authorId : ");
                        sb.append(str2);
                        DonationReportHelper.LJFF(StringBuilderCache.release(sb));
                        jSONObject.put("authorAvatar", objFirstOrNull);
                        jSONObject.put("authorName", strLIZIZ);
                        jSONArray.put(jSONObject);
                        if (LJI()) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("videoDesc", strSubstring);
                            jSONObject2.put("videoId", aid);
                            jSONObject2.put("authorName", strLIZIZ);
                            jSONObject2.put("videoType", aweme.getAwemeType());
                            jSONObject2.put("videoTitle", aweme.getTitle());
                            jSONObject2.put("videoDuration", aweme.duration);
                            jSONArray2.put(jSONObject2);
                        }
                    }
                }
            }
        }
        if (LJI()) {
            if (jSONArray2.length() <= 0) {
                jSONArray2 = null;
            }
            this.LIZ = jSONArray2;
        }
        if (jSONArray.length() <= 0) {
            return null;
        }
        return jSONArray;
    }
}

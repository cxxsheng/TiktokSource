package com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow;

import X.C084T;
import X.C0LTI;
import X.C0LTJ;
import X.C135E;
import X.C19923012qX;
import X.C223200mp;
import X.C439140H3t;
import X.C463820I0r;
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
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.user.engagement.service.model.DonationTiming;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.XiaoyiOftenWatchDonationConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.xiaoyi.DonationInfoStore;
import com.ss.android.ugc.aweme.xiaoyi.FACardType;
import com.ss.android.ugc.aweme.xiaoyi.FeatureType;
import com.ss.android.ugc.aweme.xiaoyi.experiment.TimeRandom;
import com.ss.android.ugc.aweme.xiaoyi.report.DonationReportHelper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class OftenWatchDonationProvider implements C0LTI {
    public static boolean LIZIZ;
    public static JSONArray LIZJ;
    public static JSONArray LIZLLL;
    public static InterfaceC463880I0x LJFF;
    public static final OftenWatchDonationProvider LIZ = new OftenWatchDonationProvider();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(356));

    @Override // X.C0LTI
    public final FeatureType LIZLLL() {
        return FeatureType.FREQUENT_BROWSE;
    }

    public final boolean LJFF() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static boolean LJII() {
        if (C223200mp.LIZ && (LJFF instanceof C463920I1b)) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = DonationStatusRecord.LIZ;
        long j = ((Keva) lazy.getValue()).getLong("donation_time", 0L);
        long j2 = ((Keva) lazy.getValue()).getLong("enter_follow_time", 0L);
        if (jCurrentTimeMillis - j > ((XiaoyiOftenWatchDonationConfig.OftenWatchConfig) XiaoyiOftenWatchDonationConfig.LIZIZ.getValue()).getInterval() || j2 > j) {
            return true;
        }
        return false;
    }

    @Override // X.C0LTI
    public final JSONArray LIZ() {
        JSONArray jSONArrayLJI;
        if (!((XiaoyiOftenWatchDonationConfig.OftenWatchConfig) XiaoyiOftenWatchDonationConfig.LIZIZ.getValue()).getEnableLoadUpdate() || SettingsManager.getInstance().getBooleanValue("hit_donate_and_show_opt", false)) {
            return null;
        }
        if (SettingsManager.getInstance().getBooleanValue("xiaoyi_donation_from_server_exp", false)) {
            JSONArray jSONArrayLIZIZ = C463860I0v.LIZIZ(new C463820I0r(), LJFF, FormatExtensionKtKt.toJSONString(getRequestParams()));
            if (jSONArrayLIZIZ == null || jSONArrayLIZIZ.length() <= 0) {
                return null;
            }
            Lazy lazy = DonationStatusRecord.LIZ;
            ((Keva) DonationStatusRecord.LIZ.getValue()).storeLong("donation_time", System.currentTimeMillis());
            return jSONArrayLIZIZ;
        }
        if (!LJII() || (jSONArrayLJI = LJI()) == null || jSONArrayLJI.length() <= 0) {
            return null;
        }
        Lazy lazy2 = DonationStatusRecord.LIZ;
        ((Keva) DonationStatusRecord.LIZ.getValue()).storeLong("donation_time", System.currentTimeMillis());
        return jSONArrayLJI;
    }

    @Override // X.C0LTI
    public final C084T getRequestParams() {
        boolean z;
        System.currentTimeMillis();
        Lazy lazy = DonationStatusRecord.LIZ;
        long j = ((Keva) lazy.getValue()).getLong("donation_time", 0L);
        long j2 = ((Keva) lazy.getValue()).getLong("enter_follow_time", 0L);
        Long lValueOf = Long.valueOf(j);
        Lazy lazy2 = DonationInfoStore.LIZ;
        Integer numValueOf = Integer.valueOf(DonationInfoStore.LIZIZ(FeatureType.FREQUENT_BROWSE));
        if (j2 > j) {
            z = true;
        } else {
            z = false;
        }
        return new C084T(lValueOf, numValueOf, Boolean.valueOf(z), null, null, "v0");
    }

    public final JSONArray LJI() throws JSONException {
        OftenWatchCard oftenWatchCardBody;
        List<Aweme> item_list;
        User author;
        boolean z;
        String aid;
        Object objFirstOrNull;
        String uid;
        List<String> urlList;
        final SsResponse<OftenWatchCard> ssResponseExecute;
        if (LJFF instanceof C463920I1b) {
            return C463860I0v.LIZ(new C463820I0r());
        }
        String uid2 = AccountProxyService.userService().getCurUserId();
        C19923012qX c19923012qX = DonationDataApi.LIZ;
        Intrinsics.checkNotNull(uid2);
        c19923012qX.getClass();
        Intrinsics.checkNotNullParameter(uid2, "uid");
        try {
            ssResponseExecute = C19923012qX.LIZJ.getFollowFeedListNew(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_id", uid2))).execute();
            C439140H3t.LIZ(new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow.DonationDataApi$Companion$getOftenWatchFeedList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(ssResponseExecute.isSuccessful());
                    sb.append('/');
                    sb.append(ssResponseExecute.body());
                    return StringBuilderCache.release(sb);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.xia.fo.don2", "goftwatfeli", "java/lang/Exception", ProfileManager.VERSION);
            C439140H3t.LIZ(new ALambdaS843S0100000_12(e, 91));
        }
        if (ssResponseExecute.isSuccessful()) {
            oftenWatchCardBody = ssResponseExecute.body();
        } else {
            oftenWatchCardBody = null;
        }
        if (oftenWatchCardBody == null || (item_list = oftenWatchCardBody.getItem_list()) == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (Aweme aweme : item_list) {
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                String str = "";
                String strLIZIZ = UserNameUtils.LIZIZ(author, "");
                if (strLIZIZ.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (aid = aweme.getAid()) != null) {
                    if (((Boolean) TimeRandom.LJFF.getValue()).booleanValue()) {
                        Lazy lazy = DonationStatusRecord.LIZ;
                        Set<String> stringSet = ((Keva) DonationStatusRecord.LIZ.getValue()).getStringSet("donation_video_id_set", new LinkedHashSet());
                        Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
                        if (true ^ stringSet.contains(aid)) {
                        }
                    }
                    UrlModel avatarThumb = author.getAvatarThumb();
                    if (avatarThumb == null || (urlList = avatarThumb.getUrlList()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) == null) {
                        objFirstOrNull = "";
                    }
                    User author2 = aweme.getAuthor();
                    if (author2 != null && (uid = author2.getUid()) != null) {
                        str = uid;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("videoId", aid);
                    jSONObject.put("authorId", str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OftenWatchDonationProvider videoId: ");
                    sb.append(aid);
                    sb.append("  and authorId : ");
                    sb.append(str);
                    DonationReportHelper.LJFF(StringBuilderCache.release(sb));
                    jSONObject.put("name", strLIZIZ);
                    jSONObject.put("avatar", objFirstOrNull);
                    jSONArray.put(jSONObject);
                    if (LIZ.LJFF()) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("videoId", aid);
                        jSONObject2.put("name", strLIZIZ);
                        jSONObject2.put("type", aweme.getAwemeType());
                        jSONArray2.put(jSONObject2);
                    }
                }
            }
        }
        if (!LJFF()) {
            return jSONArray;
        }
        LIZLLL = jSONArray2;
        return jSONArray;
    }

    @Override // X.C0LTI
    public final boolean LIZJ(InterfaceC463880I0x trigger) throws JSONException {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        LJFF = trigger;
        if (LJII()) {
            LIZIZ = false;
            JSONArray jSONArrayLJI = LJI();
            if (jSONArrayLJI != null && jSONArrayLJI.length() > 0) {
                LIZJ = jSONArrayLJI;
                return true;
            }
            return false;
        }
        LIZIZ = true;
        return false;
    }

    @Override // X.C0LTI
    public final C0LTJ LJ(InterfaceC463880I0x trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        LJFF = trigger;
        if (LIZIZ) {
            LIZJ = LJI();
        }
        final JSONArray jSONArray = LIZJ;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        Lazy lazy = DonationStatusRecord.LIZ;
        ((Keva) DonationStatusRecord.LIZ.getValue()).storeLong("donation_time", System.currentTimeMillis());
        if (LJFF()) {
            ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
            C135E.LIZLLL = LIZLLL;
        }
        final DonationTiming donationTimingLIZ = trigger.LIZ();
        return new C0LTJ(jSONArray, donationTimingLIZ) { // from class: X.13Il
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
                Intrinsics.checkNotNullParameter(jSONArray, "payload");
                Intrinsics.checkNotNullParameter(donationTimingLIZ, "donationTiming");
                this.LIZ = jSONArray;
                this.LIZIZ = donationTimingLIZ;
            }
        };
    }

    @Override // X.C0LTI
    public final JSONArray LIZIZ(JSONArray jSONArray) throws JSONException {
        if (jSONArray.length() <= 0) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("publisher_info");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("videoId", jSONObject.optString("id"));
                jSONObject2.put("name", jSONObjectOptJSONObject.optString("name"));
                jSONObject2.put("avatar", jSONObjectOptJSONObject.optString("avatar_url"));
                jSONArray2.put(jSONObject2);
                if (LJFF()) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("videoId", jSONObject.optString("id"));
                    jSONObject3.put("name", jSONObject.optString("name"));
                    jSONArray3.put(jSONObject3);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.xia.fo.oft", "recdonti", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (LJFF()) {
            LIZLLL = jSONArray3;
        }
        if (jSONArray2.length() > 0) {
            Lazy lazy = DonationStatusRecord.LIZ;
            ((Keva) DonationStatusRecord.LIZ.getValue()).storeLong("donation_time", System.currentTimeMillis());
            if (LJFF()) {
                ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
                C135E.LIZLLL = LIZLLL;
            }
        }
        return jSONArray2;
    }
}

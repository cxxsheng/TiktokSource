package com.ss.android.ugc.aweme.detail.param;

import X.C0UUW;
import X.C1027220cjF;
import X.C10W6;
import X.C2387491IRk;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class DetailFeedParam extends FeedParam {
    public static final C2387491IRk Companion = new Object() { // from class: X.1IRk
    };
    public static final String NAME = "DetailFeedParam";
    public final String REFER_PAGE_CHALLENGE_MENTION = "page_challenge_mention";
    public transient C0UUW a;
    public String eventRefer;
    public Aweme initAweme;

    @Deprecated(message = "可能会造成bundle过大跳转失败")
    public static /* synthetic */ void getInitAweme$annotations() {
    }

    public final Aweme getInitAweme() {
        return this.initAweme;
    }

    public final String getREFER_PAGE_CHALLENGE_MENTION() {
        return this.REFER_PAGE_CHALLENGE_MENTION;
    }

    public final C0UUW getVideoClickPrerenderParams() {
        return this.a;
    }

    public final String getDetailEventType() {
        String eventType = getEventType();
        if (eventType == null || eventType.length() == 0) {
            setEventType(LIZ());
        }
        String eventType2 = getEventType();
        if (eventType2 == null) {
            return "";
        }
        return eventType2;
    }

    public DetailFeedParam() {
        setRateType(1);
        setPageSize(20);
        setVideoType(-1);
        setCount(10);
        setCommentLabelType(-1);
        setUnreadCount(-1);
        setSearchGuideDuration(-1);
        setFromRecommendCardImprOrder(-1);
        setInitIndex(-1);
        setEnterFromHashCode(-1);
        setAwemeCreateTime(-1L);
        setFromAwemeType(-1);
        setIndex(-1);
        setNoticeAtMeMsgSubType(-1);
        setMsgTypeFromNoticePage(0);
        setNearbySubEnterFrom(0);
        setNeedScroll(true);
        setEnterBarFrom("");
        setChallengeTabName("");
        setCommentListTab(-1);
        setAwemeType(ProfileManager.VERSION);
        setSpecialTopicRegion("");
        setEnterFrom("");
    }

    public final String LIZ() {
        try {
            if (TextUtils.equals(this.eventRefer, this.REFER_PAGE_CHALLENGE_MENTION)) {
                if (!TextUtils.isEmpty(getEnterFrom())) {
                    String enterFrom = getEnterFrom();
                    Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
                    return enterFrom;
                }
                String str = this.eventRefer;
                Intrinsics.checkNotNull(str);
                return str;
            }
            String enterFrom2 = this.eventRefer;
            if (enterFrom2 == null) {
                enterFrom2 = getEnterFrom();
            }
            Intrinsics.checkNotNull(enterFrom2);
            return enterFrom2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.par1.det14", "cal3ety", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final void setEventRefer(String str) {
        this.eventRefer = str;
    }

    public final void setInitAweme(Aweme aweme) {
        this.initAweme = aweme;
    }

    public final void setVideoClickPrerenderParams(C0UUW c0uuw) {
        this.a = c0uuw;
    }

    public final void setFeedParamExtra(HashMap<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        setExtra(extra);
    }

    public final void setFeedParamExtra(String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        try {
            setExtra(LIZIZ(extra));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.par1.det14", "sefeparex", "java/lang/Exception", ProfileManager.VERSION);
            e.toString();
        }
    }

    public static HashMap LIZIZ(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.par1.det14", "jstrtstrma", "java/lang/Exception", ProfileManager.VERSION);
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            itKeys.remove();
            map.put(next, strOptString);
        }
        return map;
    }

    public final void fillDefaultValue(FeedParam feedParam) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(feedParam, "<this>");
        String eventType = feedParam.getEventType();
        boolean z3 = true;
        if (eventType == null || eventType.length() == 0) {
            feedParam.setEventType(LIZ());
        }
        if (feedParam.getUid() == null) {
            feedParam.setUid("");
        }
        if (!C1027220cjF.LIZIZ().isHitNewProductCardExp()) {
            feedParam.setCommerceNewProductCardStyle(false);
        }
        if (feedParam.getHotEnterMethod() == null) {
            feedParam.setHotEnterMethod(feedParam.getEnterFrom());
        }
        if (feedParam.getTaskType() == 2) {
            z = true;
        } else {
            z = false;
        }
        feedParam.setShowCommentAfterOpen(z);
        if (feedParam.getTaskType() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        feedParam.setShowShareAfterOpen(z2);
        feedParam.setFromNearbyRedEnvelope(TextUtils.equals(feedParam.getEnterFrom(), "nearby_red_envelope"));
        if (!feedParam.isFromProfileMention()) {
            if (!Intrinsics.areEqual("from_profile_self", feedParam.getFrom()) && ((!TextUtils.equals("personal_diary", feedParam.getFrom()) || !C10W6.LJJ(feedParam.getUid())) && !TextUtils.equals(feedParam.getFrom(), "from_fanstong_self_refresh") && !TextUtils.equals(feedParam.getFrom(), "from_fanstong_self_cache"))) {
                z3 = false;
            }
            feedParam.setMyProfile(z3);
        }
    }
}

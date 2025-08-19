package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class HomePageLandingParam implements Serializable {
    public String homepageEnterFrom = "";
    public String homepageEnterMethod = "";
    public String homepageEntranceStatus = "";
    public String homepageGroupId = "";
    public String homepageBizId = "";
    public String homepageComponentId = "";
    public String homepageRightRecommend = "";

    public final String getHomepageBizId() {
        return this.homepageBizId;
    }

    public final String getHomepageComponentId() {
        return this.homepageComponentId;
    }

    public final String getHomepageEnterFrom() {
        return this.homepageEnterFrom;
    }

    public final String getHomepageEnterMethod() {
        return this.homepageEnterMethod;
    }

    public final String getHomepageEntranceStatus() {
        return this.homepageEntranceStatus;
    }

    public final String getHomepageGroupId() {
        return this.homepageGroupId;
    }

    public final String getHomepageRightRecommend() {
        return this.homepageRightRecommend;
    }

    public final String toJson() throws JSONException {
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("homepage_enter_from", this.homepageEnterFrom);
            jSONObject2.put("homepage_enter_method", this.homepageEnterMethod);
            jSONObject2.put("homepage_entrance_status", this.homepageEntranceStatus);
            jSONObject2.put("homepage_group_id", this.homepageGroupId);
            jSONObject2.put("homepage_biz_id", this.homepageBizId);
            jSONObject2.put("homepage_component_id", this.homepageComponentId);
            jSONObject = jSONObject2.put("sidebar_card_recommend", this.homepageRightRecommend);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.fir3.mo.hom41", "tj", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setHomepageBizId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homepageBizId = str;
    }

    public final void setHomepageComponentId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homepageComponentId = str;
    }

    public final void setHomepageEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homepageEnterFrom = str;
    }

    public final void setHomepageEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homepageEnterMethod = str;
    }

    public final void setHomepageEntranceStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homepageEntranceStatus = str;
    }

    public final void setHomepageGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homepageGroupId = str;
    }

    public final void setHomepageRightRecommend(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homepageRightRecommend = str;
    }
}

package com.ss.android.ugc.aweme.feed.anchor;

import X.C1289540jYL;
import X.C1972707hK;
import X.InterfaceC818030VwE;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.image.ImageTemplateService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ImageTemplateFeedAnchor extends BaseFeedsAnchor implements InterfaceC818030VwE {
    public final Activity x;
    public final String y;

    @Override // X.InterfaceC818030VwE
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC818030VwE
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", LJJIFFI(), "com.ss.android.ugc.aweme.feed.anchor.ImageTemplateFeedAnchor", "com.ss.android.ugc.aweme.feed.anchor.ImageTemplateFeedAnchor", "mobAnchorShowRealImpl", "()V", "0");
    }

    public final String LJJI() {
        AnchorInfo anchorInfo;
        String extra;
        Aweme aweme = this.l;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (extra = anchorInfo.getExtra()) == null) {
            return "";
        }
        try {
            String strOptString = new JSONObject(extra).optString("template_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.ima100", "gimtem1id", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final JSONObject LJJIFFI() {
        String strOptString;
        String authorUid;
        String aid;
        String str;
        String repostFromGroupId;
        String repostFromUserId;
        String title;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        C1289540jYL c1289540jYL = new C1289540jYL();
        JSONObject jSONObject = this.f8671m;
        String str2 = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        String strLIZ = C1972707hK.LIZ.LIZ(logPbBean);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "formatLogPb(...)");
        c1289540jYL.LIZIZ("log_pb", strLIZ);
        c1289540jYL.LIZIZ("author_type", "xingtu");
        Aweme aweme = this.l;
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        c1289540jYL.LIZIZ("author_id", authorUid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        c1289540jYL.LIZIZ("group_id", aid);
        String str3 = this.y;
        if (str3 == null) {
            str3 = "";
        }
        c1289540jYL.LIZIZ("enter_from", str3);
        Aweme aweme3 = this.l;
        if (aweme3 != null && aweme3.isForwardAweme()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1289540jYL.LIZIZ("is_reposted", str);
        Aweme aweme4 = this.l;
        Integer type = null;
        if (aweme4 != null) {
            repostFromGroupId = aweme4.getRepostFromGroupId();
        } else {
            repostFromGroupId = null;
        }
        c1289540jYL.LIZIZ("repost_from_group_id", repostFromGroupId);
        Aweme aweme5 = this.l;
        if (aweme5 != null) {
            repostFromUserId = aweme5.getRepostFromUserId();
        } else {
            repostFromUserId = null;
        }
        c1289540jYL.LIZIZ("repost_from_user_id", repostFromUserId);
        String strLJJI = LJJI();
        if (strLJJI != null) {
            str2 = strLJJI;
        }
        c1289540jYL.LIZIZ("photo_mv_id", str2);
        c1289540jYL.LIZIZ("anchor_type", "xingtu");
        Aweme aweme6 = this.l;
        if (aweme6 != null && (anchorInfo2 = aweme6.getAnchorInfo()) != null) {
            title = anchorInfo2.getTitle();
        } else {
            title = null;
        }
        c1289540jYL.LIZIZ("sub_page_title", title);
        Aweme aweme7 = this.l;
        if (aweme7 != null && (anchorInfo = aweme7.getAnchorInfo()) != null) {
            type = anchorInfo.getType();
        }
        c1289540jYL.LIZ(type, "sub_page_type");
        if (this.v == QUIModuleBusinessScene.COMMENT) {
            c1289540jYL.LIZIZ("show_from", "comment_panel");
        }
        if (this.v == QUIModuleBusinessScene.FEED_LAYER_MASK) {
            c1289540jYL.LIZIZ("show_from", "title_toast");
        }
        JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
        Intrinsics.checkNotNullExpressionValue(jSONObjectLIZJ, "build(...)");
        return jSONObjectLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", LJJIFFI(), "com.ss.android.ugc.aweme.feed.anchor.ImageTemplateFeedAnchor", "com.ss.android.ugc.aweme.feed.anchor.ImageTemplateFeedAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        ImageTemplateService imageTemplateService;
        String aid;
        AnchorInfo anchorInfo;
        super.onClick(view);
        String extra = null;
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.x, "photo_mv_page", "click_image_template_anchor", null, null);
            return;
        }
        String strLJJI = LJJI();
        if (strLJJI != null && strLJJI.length() != 0 && (imageTemplateService = (ImageTemplateService) ServiceManagerExt.getOrNull(ImageTemplateService.class)) != null) {
            Activity activity = this.x;
            Aweme aweme = this.l;
            if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                extra = anchorInfo.getExtra();
            }
            String str = this.y;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            Aweme aweme2 = this.l;
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                str2 = aid;
            }
            JSONObject jSONObject = this.f8671m;
            if (jSONObject != null && !JSONObjectProtectorUtils.getString(jSONObject, "enter_from").equals("message") && !JSONObjectProtectorUtils.getString(jSONObject, "enter_method").equals("click_comment_icon")) {
                JSONObjectProtectorUtils.getString(jSONObject, "enter_method").equals("click_danmu");
            }
            imageTemplateService.LIZ(activity, aweme, strLJJI, extra, str, str2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageTemplateFeedAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = activity;
        this.y = str;
    }
}

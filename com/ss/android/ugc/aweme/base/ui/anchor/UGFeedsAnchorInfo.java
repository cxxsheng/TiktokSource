package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1007470cDO;
import X.C1544500qBZ;
import X.C1554270qRK;
import X.C1972707hK;
import android.app.Activity;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class UGFeedsAnchorInfo extends BaseFeedsAnchor {
    public final Activity x;
    public final String y;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        String strOptString;
        String authorUid;
        String id;
        String aid;
        AnchorInfo anchorInfo;
        JSONObject jSONObject = this.f8671m;
        String str = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            C1007470cDO c1007470cDO = new C1007470cDO();
            c1007470cDO.LJFF("enter_from", "homepage_hot");
            Aweme aweme = this.l;
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            c1007470cDO.LJFF("author_id", authorUid);
            Aweme aweme2 = this.l;
            if (aweme2 == null || (anchorInfo = aweme2.getAnchorInfo()) == null || (id = anchorInfo.getId()) == null) {
                id = "";
            }
            c1007470cDO.LJFF("anchor_id", id);
            c1007470cDO.LJFF("anchor_type", "internal_ad");
            c1007470cDO.LJFF("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
            Aweme aweme3 = this.l;
            if (aweme3 != null && (aid = aweme3.getAid()) != null) {
                str = aid;
            }
            c1007470cDO.LJFF("group_id", str);
            c1007470cDO.LJFF("scene_id", "1002");
            LJJI(c1007470cDO);
            iAppLogDepend.onEventV3Map("anchor_entrance_show", c1007470cDO.LIZ);
        }
    }

    public final void LJJI(C1007470cDO c1007470cDO) {
        AnchorInfo anchorInfo;
        String webUrl;
        String openUrl;
        Uri uri;
        Uri uri2;
        Intrinsics.checkNotNullParameter(c1007470cDO, "<this>");
        if (this.v == QUIModuleBusinessScene.COMMENT) {
            c1007470cDO.LIZLLL("show_from", "comment_panel");
        }
        if (this.v == QUIModuleBusinessScene.FEED_LAYER_MASK) {
            c1007470cDO.LIZLLL("show_from", "title_toast");
        }
        if (this.v == QUIModuleBusinessScene.FEED) {
            c1007470cDO.LIZLLL("show_from", "feed");
        }
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && ((((webUrl = anchorInfo.getWebUrl()) != null && webUrl.length() > 0) || ((openUrl = anchorInfo.getOpenUrl()) != null && openUrl.length() > 0 && (uri = Uri.parse(openUrl)) != null && (webUrl = uri.getQueryParameter("url")) != null)) && (uri2 = Uri.parse(webUrl)) != null)) {
            c1007470cDO.LIZLLL("pick_app_id", uri2.getQueryParameter("pick_app_id"));
            c1007470cDO.LIZLLL("anchor_title", uri2.getQueryParameter("anchor_title"));
            c1007470cDO.LIZLLL("is_pick_new", uri2.getQueryParameter("is_pick_new"));
        }
        c1007470cDO.LIZLLL("enter_from_real", this.y);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String strOptString;
        String authorUid;
        String id;
        String aid;
        AnchorInfo anchorInfo;
        JSONObject jSONObject = this.f8671m;
        String str = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            C1007470cDO c1007470cDO = new C1007470cDO();
            c1007470cDO.LJFF("enter_from", "homepage_hot");
            Aweme aweme = this.l;
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            c1007470cDO.LJFF("author_id", authorUid);
            Aweme aweme2 = this.l;
            if (aweme2 == null || (anchorInfo = aweme2.getAnchorInfo()) == null || (id = anchorInfo.getId()) == null) {
                id = "";
            }
            c1007470cDO.LJFF("anchor_id", id);
            c1007470cDO.LJFF("anchor_type", "internal_ad");
            c1007470cDO.LJFF("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
            Aweme aweme3 = this.l;
            if (aweme3 != null && (aid = aweme3.getAid()) != null) {
                str = aid;
            }
            c1007470cDO.LJFF("group_id", str);
            c1007470cDO.LJFF("scene_id", "1001");
            LJJI(c1007470cDO);
            iAppLogDepend.onEventV3Map("anchor_entrance_click", c1007470cDO.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String openUrl;
        String mpUrl;
        String openUrl2;
        String str;
        String webUrl;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        AnchorInfo anchorInfo5;
        super.onClick(view);
        if (this.x == null) {
            return;
        }
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJ(this.l);
        Aweme aweme = this.l;
        String title = null;
        if (aweme != null && (anchorInfo5 = aweme.getAnchorInfo()) != null) {
            openUrl = anchorInfo5.getOpenUrl();
        } else {
            openUrl = null;
        }
        c1554270qRK.LJIJ(openUrl);
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo4 = aweme2.getAnchorInfo()) != null) {
            mpUrl = anchorInfo4.getMpUrl();
        } else {
            mpUrl = null;
        }
        c1554270qRK.LJIILLIIL(mpUrl);
        Aweme aweme3 = this.l;
        if (aweme3 != null && (anchorInfo3 = aweme3.getAnchorInfo()) != null) {
            openUrl2 = anchorInfo3.getOpenUrl();
        } else {
            openUrl2 = null;
        }
        if (BdpApiUtils.isAppBrandSchema(openUrl2)) {
            str = "open_url";
        } else {
            str = "mp_url";
        }
        c1554270qRK.LJIIZILJ(str);
        Aweme aweme4 = this.l;
        if (aweme4 != null && (anchorInfo2 = aweme4.getAnchorInfo()) != null) {
            webUrl = anchorInfo2.getWebUrl();
        } else {
            webUrl = null;
        }
        c1554270qRK.LJJIFFI(webUrl);
        Aweme aweme5 = this.l;
        if (aweme5 != null && (anchorInfo = aweme5.getAnchorInfo()) != null) {
            title = anchorInfo.getTitle();
        }
        c1554270qRK.LJJI(title);
        AdRouterTaskFactoryServiceImpl.LJIILIIL().LIZIZ(c1554270qRK.LIZ, this.x).execute();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGFeedsAnchorInfo(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
    }
}

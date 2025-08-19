package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1007470cDO;
import X.C1544500qBZ;
import X.C1554270qRK;
import X.C1554520qRj;
import X.C16B6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BrandWikiAnchorInfo extends BaseFeedsAnchor {
    public final String x;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        String aid;
        String authorUid;
        AnchorInfo anchorInfo;
        String id;
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            C1007470cDO c1007470cDO = new C1007470cDO();
            c1007470cDO.LJFF("enter_from", this.x);
            Aweme aweme = this.l;
            String str = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            c1007470cDO.LJFF("group_id", aid);
            Aweme aweme2 = this.l;
            if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                authorUid = "";
            }
            c1007470cDO.LJFF("author_id", authorUid);
            c1007470cDO.LJFF("anchor_type", "task_activity");
            Aweme aweme3 = this.l;
            if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null && (id = anchorInfo.getId()) != null) {
                str = id;
            }
            c1007470cDO.LJFF("anchor_id", str);
            LJJI(c1007470cDO);
            iAppLogDepend.onEventV3Map("anchor_entrance_show", c1007470cDO.LIZ);
        }
    }

    public final void LJJI(C1007470cDO c1007470cDO) {
        QUIModuleBusinessScene qUIModuleBusinessScene;
        Intrinsics.checkNotNullParameter(c1007470cDO, "<this>");
        C16B6 c16b6 = this.o;
        if (c16b6 != null && (qUIModuleBusinessScene = c16b6.LIZ) != null) {
            if (qUIModuleBusinessScene == QUIModuleBusinessScene.COMMENT) {
                c1007470cDO.LIZLLL("show_from", "comment_panel");
            }
            if (qUIModuleBusinessScene == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c1007470cDO.LIZLLL("show_from", "title_toast");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String aid;
        String authorUid;
        AnchorInfo anchorInfo;
        String id;
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            C1007470cDO c1007470cDO = new C1007470cDO();
            c1007470cDO.LJFF("enter_from", this.x);
            Aweme aweme = this.l;
            String str = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            c1007470cDO.LJFF("group_id", aid);
            Aweme aweme2 = this.l;
            if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                authorUid = "";
            }
            c1007470cDO.LJFF("author_id", authorUid);
            c1007470cDO.LJFF("anchor_type", "task_activity");
            Aweme aweme3 = this.l;
            if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null && (id = anchorInfo.getId()) != null) {
                str = id;
            }
            c1007470cDO.LJFF("anchor_id", str);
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
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLJIILIIL = AdRouterTaskFactoryServiceImpl.LJIILIIL();
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iAdRouterTaskFactoryServiceLJIILIIL.LJIIJJI(c1554520qRj, context).execute();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrandWikiAnchorInfo(ViewGroup parent, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = str;
    }
}

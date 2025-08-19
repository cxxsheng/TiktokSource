package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1289540jYL;
import X.C16B6;
import X.C1972707hK;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class SoloKtvFeedAnchor extends BaseFeedsAnchor {
    public String A;
    public String B;
    public final Activity x;
    public final String y;
    public long z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", LJJI(), "com.ss.android.ugc.aweme.base.ui.anchor.SoloKtvFeedAnchor", "com.ss.android.ugc.aweme.base.ui.anchor.SoloKtvFeedAnchor", "mobAnchorShowRealImpl", "()V", "0");
    }

    public final JSONObject LJJI() {
        String strOptString;
        String authorUid;
        String aid;
        String id;
        String title;
        QUIModuleBusinessScene qUIModuleBusinessScene;
        AnchorInfo anchorInfo;
        String titleTag;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        JSONObject jSONObject = this.f8671m;
        String str = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZIZ("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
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
        String str2 = this.y;
        if (str2 == null) {
            str2 = "";
        }
        c1289540jYL.LIZIZ("enter_from", str2);
        Aweme aweme3 = this.l;
        if (aweme3 == null || (anchorInfo3 = aweme3.getAnchorInfo()) == null || (id = anchorInfo3.getId()) == null) {
            id = "";
        }
        c1289540jYL.LIZIZ("anchor_id", id);
        c1289540jYL.LIZIZ("anchor_type", "solo_ktv");
        c1289540jYL.LIZIZ("song_id", this.A);
        c1289540jYL.LIZIZ("song_name", this.B);
        Aweme aweme4 = this.l;
        if (aweme4 == null || (anchorInfo2 = aweme4.getAnchorInfo()) == null || (title = anchorInfo2.getTitle()) == null) {
            title = "";
        }
        c1289540jYL.LIZIZ("anchor_title", title);
        Aweme aweme5 = this.l;
        if (aweme5 != null && (anchorInfo = aweme5.getAnchorInfo()) != null && (titleTag = anchorInfo.getTitleTag()) != null) {
            str = titleTag;
        }
        c1289540jYL.LIZIZ("anchor_title_tag", str);
        C16B6 c16b6 = this.o;
        if (c16b6 != null && (qUIModuleBusinessScene = c16b6.LIZ) != null) {
            if (qUIModuleBusinessScene == QUIModuleBusinessScene.COMMENT) {
                c1289540jYL.LIZIZ("show_from", "comment_panel");
            }
            if (qUIModuleBusinessScene == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c1289540jYL.LIZIZ("show_from", "title_toast");
            }
        }
        JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
        Intrinsics.checkNotNullExpressionValue(jSONObjectLIZJ, "build(...)");
        return jSONObjectLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", LJJI(), "com.ss.android.ugc.aweme.base.ui.anchor.SoloKtvFeedAnchor", "com.ss.android.ugc.aweme.base.ui.anchor.SoloKtvFeedAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) throws NumberFormatException {
        long j;
        Aweme aweme;
        String str;
        if (System.currentTimeMillis() - this.z < 2000) {
            return;
        }
        super.onClick(view);
        try {
            str = this.A;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.sol14", "ocl", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (str != null) {
            j = Long.parseLong(str);
        } else {
            j = 0;
        }
        Activity activity = this.x;
        if (activity != null && (aweme = this.l) != null && j != 0) {
            new Bundle();
            LiveOuterService.LLLLLLIL().LLILII(activity, aweme, Long.valueOf(j));
            this.z = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        String id;
        super.LJIILLIIL(jSONObject, aweme);
        if (aweme != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            String title = null;
            if (anchorInfo != null) {
                id = anchorInfo.getId();
            } else {
                id = null;
            }
            this.A = id;
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            if (anchorInfo2 != null) {
                title = anchorInfo2.getTitle();
            }
            this.B = title;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoloKtvFeedAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
    }
}

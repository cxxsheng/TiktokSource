package com.ss.android.ugc.aweme.feed.anchor;

import X.C1289540jYL;
import X.C1339220kqT;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class VideoDiaryAnchor extends BaseFeedsAnchor {
    public final Activity x;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", LJJI(), "com.ss.android.ugc.aweme.feed.anchor.VideoDiaryAnchor", "com.ss.android.ugc.aweme.feed.anchor.VideoDiaryAnchor", "mobAnchorShowRealImpl", "()V", "0");
    }

    public final JSONObject LJJI() {
        String groupIdForMob;
        String authorUid;
        Music music;
        AnchorInfo anchorInfo;
        String id;
        C1289540jYL c1289540jYL = new C1289540jYL();
        Aweme aweme = this.l;
        String str = "";
        if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        c1289540jYL.LIZIZ("group_id", groupIdForMob);
        Aweme aweme2 = this.l;
        Long lValueOf = null;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1289540jYL.LIZIZ("author_id", authorUid);
        c1289540jYL.LIZIZ("enter_method", "");
        Aweme aweme3 = this.l;
        if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null && (id = anchorInfo.getId()) != null) {
            str = id;
        }
        c1289540jYL.LIZIZ("prop_id", str);
        Aweme aweme4 = this.l;
        if (aweme4 != null && (music = aweme4.getMusic()) != null) {
            lValueOf = Long.valueOf(music.getId());
        }
        c1289540jYL.LIZ(lValueOf, "music_id");
        c1289540jYL.LIZIZ("anchor_type", "diary");
        c1289540jYL.LIZIZ("enter_from", this.x.getIntent().getStringExtra("enter_from"));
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", LJJI(), "com.ss.android.ugc.aweme.feed.anchor.VideoDiaryAnchor", "com.ss.android.ugc.aweme.feed.anchor.VideoDiaryAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String authorUid;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        super.onClick(view);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        Aweme aweme = this.l;
        String openUrl = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (iAccountUserServiceUserService.isMe(authorUid)) {
            Activity context = this.x;
            Aweme aweme2 = this.l;
            if (aweme2 != null && (anchorInfo2 = aweme2.getAnchorInfo()) != null) {
                openUrl = anchorInfo2.getOpenUrl();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            if (SmartRouter.canOpen(openUrl)) {
                SmartRouter.buildRoute(context, openUrl).open();
                return;
            }
            return;
        }
        Activity activity = this.x;
        Aweme aweme3 = this.l;
        if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null) {
            openUrl = anchorInfo.getOpenUrl();
        }
        C1339220kqT.LIZ(activity, openUrl, this.l, this.x.getIntent(), this.x.getIntent().getStringExtra("enter_from"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDiaryAnchor(ViewGroup parent, Activity activity) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = activity;
    }
}

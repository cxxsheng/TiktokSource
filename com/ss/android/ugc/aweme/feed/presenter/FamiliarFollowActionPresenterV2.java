package com.ss.android.ugc.aweme.feed.presenter;

import X.C19315810an;
import X.C19421810rt;
import X.C19422310ry;
import X.C19422910s4;
import X.C19423210s7;
import X.C302900zg;
import X.C431201fH;
import X.C817760Vvn;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarFollowActionPresenterV2 extends FamiliarFollowActionPresenter {
    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public final int LJJLI() {
        return 20;
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public final String LJJJZ() {
        String strLIZ = C302900zg.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            return strLIZ;
        }
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112e51);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public final int LJJL() {
        String str = this.h;
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case -710131922:
                if (!str.equals("search_sug")) {
                    return -1;
                }
                return 14;
            case 809483594:
                if (!str.equals("others_homepage")) {
                    return -1;
                }
                return 19;
            case 998835423:
                if (!str.equals("general_search")) {
                    return -1;
                }
                return 14;
            case 1425879700:
                if (!str.equals("search_result")) {
                    return -1;
                }
                return 14;
            default:
                return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter, com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public final void LJJLIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        FamiliarFollowButtonPresenter.LJJJLIIL(this, true, 1);
        C19422310ry c19422310ryLJJLIIIJ = LJJLIIIJ();
        if (c19422310ryLJJLIIIJ != null) {
            c19422310ryLJJLIIIJ.b = true;
        }
        if (LJJJLL()) {
            return;
        }
        String uid = user.getUid();
        Keva kevaLIZ = C431201fH.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_click_not_follow_btn_timestamp_");
        sb.append(uid);
        kevaLIZ.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        String uid2 = user.getUid();
        LJJIZ().getAweme().getAid();
        EventBusWrapper.post(new C19422910s4(uid2));
        LJJLIIIJLJLI(user, "delete");
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter, com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public final boolean LJJLL(VideoItemParams videoItemParams) {
        String from;
        User author;
        String aid;
        String aid2;
        String aid3;
        Aweme aweme;
        String aid4;
        String aid5;
        C19422310ry c19422310ryLJJLIIIJ;
        HashMap<String, String> extra;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        FeedParam feedParamLJJ = LJJIZ().LJJ();
        String str = null;
        if (feedParamLJJ != null) {
            from = feedParamLJJ.getFrom();
        } else {
            from = null;
        }
        if (Intrinsics.areEqual(from, "from_relation_list_card")) {
            FeedParam feedParamLJJ2 = LJJIZ().LJJ();
            if (feedParamLJJ2 != null && (extra = feedParamLJJ2.getExtra()) != null) {
                str = extra.get("relation_post_aweme_scene");
            }
            if (Intrinsics.areEqual(str, "fans_list")) {
                if (!C19315810an.LIZIZ(videoItemParams.getAweme().getAuthor()) && ((c19422310ryLJJLIIIJ = LJJLIIIJ()) == null || !c19422310ryLJJLIIIJ.b)) {
                    return true;
                }
                return false;
            }
        }
        RelationService relationService = RelationService.INSTANCE;
        if (relationService.abService().LJIJ(videoItemParams.getEventType())) {
            if (videoItemParams.LJJ().isShowFollowReqeustBottomBar()) {
                Aweme aweme2 = videoItemParams.getAweme();
                if (aweme2 != null && (aid5 = aweme2.getAid()) != null) {
                    FamiliarFollowActionPresenter.C.put(aid5, 6);
                }
                this.s.LIZIZ("enableShowFamiliarFeedBtnInFullScene");
                return false;
            }
            int iLJIJJLI = relationService.feedService().LJIJJLI(new C19423210s7(videoItemParams.getAweme(), videoItemParams.getEventType(), LJJIZ().LJJ(), new ALambdaS563S0200000_38(this, videoItemParams, 41)));
            if (iLJIJJLI == 0) {
                C19421810rt c19421810rt = this.s;
                c19421810rt.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[CheckShow] ");
                sb.append("show");
                sb.append(' ');
                sb.append(c19421810rt.LIZ());
                RelationLog.i("Social_Rec_Video", StringBuilderCache.release(sb));
                return true;
            }
            if (!FamiliarFollowActionPresenter.D.contains(Integer.valueOf(iLJIJJLI)) && (aweme = videoItemParams.getAweme()) != null && (aid4 = aweme.getAid()) != null) {
                FamiliarFollowActionPresenter.C.put(aid4, Integer.valueOf(iLJIJJLI));
            }
            this.s.LIZIZ("not show");
            return false;
        }
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 == null || (author = aweme3.getAuthor()) == null) {
            return false;
        }
        if (C19315810an.LIZIZ(author)) {
            Aweme aweme4 = videoItemParams.getAweme();
            if (aweme4 != null && (aid3 = aweme4.getAid()) != null) {
                FamiliarFollowActionPresenter.C.put(aid3, 16);
            }
            this.s.LIZIZ("user hasFollowed() = true");
            return false;
        }
        if (author.isBlock) {
            Aweme aweme5 = videoItemParams.getAweme();
            if (aweme5 != null && (aid2 = aweme5.getAid()) != null) {
                FamiliarFollowActionPresenter.C.put(aid2, 7);
            }
            this.s.LIZIZ("user isBlock = true");
            return false;
        }
        if (Intrinsics.areEqual(LJJIZ().LJJ().getFrom(), "from_rec_large_card")) {
            return true;
        }
        Aweme aweme6 = videoItemParams.getAweme();
        if (aweme6 != null && (aid = aweme6.getAid()) != null) {
            FamiliarFollowActionPresenter.C.put(aid, 8);
        }
        this.s.LIZIZ("from != from_rec_large_card");
        return false;
    }
}

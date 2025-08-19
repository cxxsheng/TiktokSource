package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.player.seekbar;

import X.C03K4;
import X.C2326908xM;
import X.C2327008xN;
import X.C2337008yz;
import X.C2337208z1;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.abs.BaseFeedVideoPlayerCtrlPresenter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;

/* loaded from: classes45.dex */
public final class FeedVideoPlayerModeSeekBarPresenter extends BaseFeedVideoPlayerCtrlPresenter {
    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        C2337208z1 c2337208z1;
        NextLiveData<C2337008yz> nextLiveData;
        if (fragment != null && (c2337208z1 = (C2337208z1) this.u.getValue()) != null && (nextLiveData = c2337208z1.a) != null) {
            nextLiveData.observe(fragment, new C03K4(new ALambdaS477S0200000_4(fragment, this, 29)));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        C2337208z1 c2337208z1 = (C2337208z1) this.u.getValue();
        if (c2337208z1 != null) {
            C2327008xN c2327008xN = new C2327008xN();
            C2326908xM c2326908xM = new C2326908xM();
            c2326908xM.LIZ = "click_progress_bar";
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to("is_pause_mode", ProfileManager.VERSION);
            pairArr[1] = TuplesKt.to("enter_from", this.g.getEventType());
            String aid = this.g.getAweme().getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            pairArr[2] = TuplesKt.to("group_id", aid);
            String authorUid = this.g.getAweme().getAuthorUid();
            if (authorUid != null) {
                str = authorUid;
            }
            pairArr[3] = TuplesKt.to("author_id", str);
            LogPbBean logPbBean = new LogPbBean();
            logPbBean.setImprId(this.g.getAweme().getRequestId());
            pairArr[4] = TuplesKt.to("log_pb", GsonUtil.toJson(logPbBean));
            pairArr[5] = TuplesKt.to("enter_method", "click_icon");
            c2326908xM.LIZIZ = MapsKt__MapsKt.mutableMapOf(pairArr);
            c2327008xN.LIZ = c2326908xM;
            c2337208z1.o = c2327008xN;
        }
    }
}

package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C1695730u7U;
import X.C1972707hK;
import X.C882420Ycn;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.mob.LVideoTipClickEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes45.dex */
public /* synthetic */ class OLandscapePayTipPresenter$getTipText$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public OLandscapePayTipPresenter$getTipText$1$1(Object obj) {
        super(0, obj, OLandscapePayTipPresenter.class, "onClick", "onClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Integer numValueOf;
        String groupIdForMob;
        String authorUid;
        String strLJIIZILJ;
        String strLJIJJLI;
        Aweme aweme;
        Aweme aweme2;
        String requestId;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        Aweme aweme6;
        Aweme aweme7;
        Aweme aweme8;
        Aweme aweme9;
        OLandscapePayTipPresenter oLandscapePayTipPresenter = (OLandscapePayTipPresenter) this.receiver;
        oLandscapePayTipPresenter.getClass();
        LVideoTipClickEvent lVideoTipClickEvent = new LVideoTipClickEvent();
        lVideoTipClickEvent.LJJI(oLandscapePayTipPresenter.LLJZ().g1);
        lVideoTipClickEvent.LJJIJ();
        lVideoTipClickEvent.LJJIJIIJIL(oLandscapePayTipPresenter.LLJZ().u1);
        LandscapeFeedItem landscapeFeedItem = oLandscapePayTipPresenter.u;
        String aid = null;
        if (landscapeFeedItem != null && (aweme9 = landscapeFeedItem.getAweme()) != null) {
            numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(aweme9));
        } else {
            numValueOf = null;
        }
        lVideoTipClickEvent.LJJIII(numValueOf);
        LandscapeFeedItem landscapeFeedItem2 = oLandscapePayTipPresenter.u;
        if (landscapeFeedItem2 != null && (aweme8 = landscapeFeedItem2.getAweme()) != null) {
            groupIdForMob = aweme8.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        lVideoTipClickEvent.LJJII(groupIdForMob);
        LandscapeFeedItem landscapeFeedItem3 = oLandscapePayTipPresenter.u;
        if (landscapeFeedItem3 != null && (aweme7 = landscapeFeedItem3.getAweme()) != null) {
            authorUid = aweme7.getAuthorUid();
        } else {
            authorUid = null;
        }
        lVideoTipClickEvent.LJJ(authorUid);
        LandscapeFeedItem landscapeFeedItem4 = oLandscapePayTipPresenter.u;
        if (landscapeFeedItem4 != null && (aweme6 = landscapeFeedItem4.getAweme()) != null) {
            strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme6);
        } else {
            strLJIIZILJ = null;
        }
        lVideoTipClickEvent.LJIJJLI(strLJIIZILJ);
        LandscapeFeedItem landscapeFeedItem5 = oLandscapePayTipPresenter.u;
        if (landscapeFeedItem5 != null && (aweme5 = landscapeFeedItem5.getAweme()) != null) {
            strLJIJJLI = C1695730u7U.LJIJJLI(aweme5);
        } else {
            strLJIJJLI = null;
        }
        lVideoTipClickEvent.LJJIFFI(strLJIJJLI);
        LandscapeFeedItem landscapeFeedItem6 = oLandscapePayTipPresenter.u;
        if (landscapeFeedItem6 != null) {
            aweme = landscapeFeedItem6.getAweme();
        } else {
            aweme = null;
        }
        lVideoTipClickEvent.LJJIJIIJI(C1695730u7U.LJJIJLIJ(aweme));
        lVideoTipClickEvent.LJJIIJ("trail_toast");
        lVideoTipClickEvent.LJJIIZI(AccountProxyService.userService().isLogin());
        lVideoTipClickEvent.LJJIIJZLJL();
        LandscapeFeedItem landscapeFeedItem7 = oLandscapePayTipPresenter.u;
        if (landscapeFeedItem7 != null) {
            aweme2 = landscapeFeedItem7.getAweme();
        } else {
            aweme2 = null;
        }
        if (C1695730u7U.LJJIII(aweme2)) {
            lVideoTipClickEvent.LJIL("highlight_id", C1695730u7U.LJIIIIZZ(aweme2));
            lVideoTipClickEvent.LJIL("highlight_item_id", C1695730u7U.LJIIIZ(aweme2));
        }
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        LandscapeFeedItem landscapeFeedItem8 = oLandscapePayTipPresenter.u;
        if (landscapeFeedItem8 != null && (aweme4 = landscapeFeedItem8.getAweme()) != null) {
            requestId = aweme4.getRequestId();
        } else {
            requestId = null;
        }
        lVideoTipClickEvent.LJJIIZ(c882420Ycn.LIZIZ(requestId));
        lVideoTipClickEvent.post();
        LandscapeActivityVM landscapeActivityVMLLJZ = oLandscapePayTipPresenter.LLJZ();
        LandscapeFeedItem landscapeFeedItem9 = oLandscapePayTipPresenter.u;
        if (landscapeFeedItem9 != null && (aweme3 = landscapeFeedItem9.getAweme()) != null) {
            aid = aweme3.getAid();
        }
        landscapeActivityVMLLJZ.H = aid;
        FragmentActivity activity = oLandscapePayTipPresenter.getFragment().getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}

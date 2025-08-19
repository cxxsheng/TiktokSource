package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.ability;

import X.AbstractC1691150u06;
import X.C03O8;
import X.C1025120cfr;
import X.C1681230tk6;
import X.C1681250tk8;
import X.C1690790tzW;
import X.C1691240u0F;
import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1691470u0c;
import X.C1691750u14;
import X.C1693640u47;
import X.C1697090u9g;
import X.InterfaceC1691260u0H;
import Y.AObjectS170S0100000_33;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonName;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.payment.util.PreloadAdUtils;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public abstract class BaseIaaBottomActionAbility extends AbstractC1691150u06 {
    public C1681230tk6 e;
    public final AObjectS170S0100000_33 f;
    public final Set<InterfaceC1691260u0H> g;

    public abstract void LIZLLL(Map<String, String> map);

    public void LJIILLIIL() {
        NextLiveData<C1693640u47> nextLiveData;
        C1681230tk6 c1681230tk6 = this.e;
        if (c1681230tk6 != null && (nextLiveData = c1681230tk6.e) != null) {
            nextLiveData.removeObserver(this.f);
        }
        this.e = null;
        this.g.clear();
        this.b = null;
        this.c = null;
        this.d = null;
    }

    public final void LJIILL() {
        FeedParam feedParamLJJ;
        String eventType;
        FeedParam feedParamLJJ2;
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        String string = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LJFF = C1691380u0T.LJFF(aweme, feedParamLJJ, CePaidEntrance.FEED_FREEBTN, "SeriesPlayAheadBottomActionAbility");
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        } else {
            eventType = null;
        }
        Map<String, String> mapLIZIZ = c03o8LJFF.LIZIZ();
        Aweme aweme2 = this.b;
        LifecycleOwner lifecycleOwnerLIZ = LIZ();
        if (lifecycleOwnerLIZ != null) {
            string = Integer.valueOf(lifecycleOwnerLIZ.hashCode()).toString();
        }
        C1690790tzW.LIZIZ(aweme2, eventType, "ce_iaacontent_innerblock_show_once", string, mapLIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseIaaBottomActionAbility(IFeedBottomBtnAbility feedBottomActionAbility) {
        super(feedBottomActionAbility);
        Intrinsics.checkNotNullParameter(feedBottomActionAbility, "feedBottomActionAbility");
        this.f = new AObjectS170S0100000_33(this, 315);
        this.g = new LinkedHashSet();
    }

    public final void LJIIIIZZ(CeWatchStatus watchStatus) {
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        Intrinsics.checkNotNullParameter(watchStatus, "watchStatus");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        String eventType = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LIZJ = C1691380u0T.LIZJ(aweme, feedParamLJJ, CeButtonName.CANCEL, watchStatus);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_iaacontent_leftbutton_show", c03o8LIZJ.LIZIZ(), this.b, null);
    }

    public final void LJIIZILJ(C1691350u0Q buttonInfo) {
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        LIZLLL(C1691380u0T.LIZ(aweme, feedParamLJJ, CeButtonClickType.CLICK, buttonInfo, "SeriesPlayAheadBottomActionAbility").LIZIZ());
    }

    public final void LIZJ(C03O8 c03o8) {
        String eventType;
        String eventType2;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        VideoItemParams videoItemParams = this.c;
        String string = null;
        if (videoItemParams != null && (feedParamLJJ2 = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_iaacontent_button_show", c03o8.LIZIZ(), this.b, null);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            eventType2 = feedParamLJJ.getEventType();
        } else {
            eventType2 = null;
        }
        Map<String, String> mapLIZIZ = c03o8.LIZIZ();
        Aweme aweme = this.b;
        LifecycleOwner lifecycleOwnerLIZ = LIZ();
        if (lifecycleOwnerLIZ != null) {
            string = Integer.valueOf(lifecycleOwnerLIZ.hashCode()).toString();
        }
        C1690790tzW.LIZIZ(aweme, eventType2, "ce_iaacontent_button_show_once", string, mapLIZIZ);
    }

    public final void LJ(CeWatchStatus watchStatus) {
        FeedParam feedParamLJJ;
        String aid;
        FeedParam feedParamLJJ2;
        Intrinsics.checkNotNullParameter(watchStatus, "watchStatus");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        String eventType = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LIZJ = C1691380u0T.LIZJ(aweme, feedParamLJJ, CeButtonName.CANCEL, watchStatus);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_iaacontent_leftbutton_click", c03o8LIZJ.LIZIZ(), this.b, null);
        Pair[] pairArr = new Pair[1];
        Aweme aweme2 = this.b;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        pairArr[0] = TuplesKt.to("ce_item_id", aid);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(c03o8LIZJ.LIZIZ());
        this.a.LIZJ(false, BtnUnitType.LEFT_OF_DOUBLE, mapMutableMapOf);
    }

    public final void LJIIJJI(C1691350u0Q buttonInfo) {
        FeedParam feedParamLJJ;
        String eventType;
        String str;
        LifecycleCoroutineScope lifecycleScope;
        FeedParam feedParamLJJ2;
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LIZLLL = C1691380u0T.LIZLLL(aweme, feedParamLJJ, false, buttonInfo, "SeriesPlayAheadBottomActionAbility", null, 32);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        } else {
            eventType = null;
        }
        Map<String, String> mapLJII = C1697090u9g.LJII(eventType, null, null, null, null, Boolean.FALSE);
        if (mapLJII != null) {
            str = mapLJII.get("innerplay_enter_method");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "feed_freebtn")) {
            LifecycleOwner lifecycleOwnerLIZ = LIZ();
            if (lifecycleOwnerLIZ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLIZ)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new BaseIaaBottomActionAbility$mobIaaContentButtonShowEvent$1(this, c03o8LIZLLL, null), 3, null);
            return;
        }
        LIZJ(c03o8LIZLLL);
    }

    public final void LJIIL(BtnUnitType btnUnitType) {
        FeedParam feedParamLJJ;
        String aid;
        Aweme aweme;
        FeedParam feedParamLJJ2;
        Intrinsics.checkNotNullParameter(btnUnitType, "btnUnitType");
        Aweme aweme2 = this.b;
        VideoItemParams videoItemParams = this.c;
        String eventType = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LJFF = C1691380u0T.LJFF(aweme2, feedParamLJJ, CePaidEntrance.FEED_FREEBTN, "SeriesPlayAheadBottomActionAbility");
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_iaacontent_innerblock_click", c03o8LJFF.LIZIZ(), this.b, null);
        Pair[] pairArr = new Pair[1];
        VideoItemParams videoItemParams3 = this.c;
        if (videoItemParams3 == null || (aweme = videoItemParams3.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[0] = TuplesKt.to("ce_item_id", aid);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(c03o8LJFF.LIZIZ());
        this.a.LIZJ(false, btnUnitType, mapMutableMapOf);
    }

    public final void LJIJJ(String watchStatus, String totalCount) {
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(watchStatus, "watchStatus");
        Intrinsics.checkNotNullParameter(totalCount, "totalCount");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        Map<String, String> mapLIZIZ = C1691380u0T.LIZ(aweme, feedParamLJJ, CeButtonClickType.AUTO, new C1691350u0Q(CeButtonStatus.EMPHASIZE, CeWatchStatus.valueOf(watchStatus), CePaidEntrance.AUTO_UNLOCK_NEXT_BUTTON, true), "SeriesPlayAheadBottomActionAbility").LIZIZ();
        mapLIZIZ.put("ce_total_second", totalCount);
        mapLIZIZ.put("ce_left_second", "0");
        LIZLLL(mapLIZIZ);
    }

    @Override // X.AbstractC1691150u06
    public void LIZIZ(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        C1681230tk6 c1681230tk6;
        C1691750u14 c1691750u14;
        C1681250tk8 c1681250tk8;
        String aid;
        String string;
        FragmentActivity activity;
        NextLiveData<C1693640u47> nextLiveData;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LIZIZ(qContext, videoItemParams, aweme);
        if (Intrinsics.areEqual(videoItemParams.mFeedContext.getFeedParamP().getEventType(), "playlet")) {
            c1681230tk6 = (C1681230tk6) ViewModelProviders.of(qContext.activity()).get(C1691240u0F.class);
        } else if (Intrinsics.areEqual(videoItemParams.mFeedContext.getFeedParamP().getEventType(), "compilation_play")) {
            c1681230tk6 = (C1681230tk6) ViewModelProviders.of(qContext.activity()).get(C1691470u0c.class);
        } else {
            c1681230tk6 = (C1681230tk6) ViewModelProviders.of(qContext.activity()).get(C1681250tk8.class);
        }
        this.e = c1681230tk6;
        if (c1681230tk6 != null && (nextLiveData = c1681230tk6.e) != null) {
            nextLiveData.observeForever(this.f, false);
        }
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null && (activity = c1025120cfr.getActivity()) != null) {
            c1691750u14 = (C1691750u14) ViewModelProviders.of(activity).get(C1691750u14.class);
        } else {
            c1691750u14 = null;
        }
        Aweme aweme2 = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        FragmentActivity fragmentActivityActivity = qContext.activity();
        C1681230tk6 c1681230tk62 = this.e;
        if (c1681230tk62 instanceof C1681250tk8) {
            c1681250tk8 = (C1681250tk8) c1681230tk62;
        } else {
            c1681250tk8 = null;
        }
        if (!PreloadAdUtils.LIZLLL(aweme2, eventType, fragmentActivityActivity, c1681250tk8, c1691750u14)) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            LifecycleOwner lifecycleOwnerLIZ = LIZ();
            if (lifecycleOwnerLIZ != null) {
                string = Integer.valueOf(lifecycleOwnerLIZ.hashCode()).toString();
            } else {
                string = null;
            }
            C1690790tzW.LIZLLL(aid, string, null);
        }
        this.g.clear();
    }

    public final void LJIJ(C1691350u0Q buttonInfo, CeButtonClickType clickType, int i, int i2) {
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        Map<String, String> mapLIZIZ = C1691380u0T.LIZ(aweme, feedParamLJJ, clickType, buttonInfo, "SeriesPlayAheadBottomActionAbility").LIZIZ();
        mapLIZIZ.put("ce_total_second", String.valueOf(i));
        mapLIZIZ.put("ce_left_second", String.valueOf(i2));
        LIZLLL(mapLIZIZ);
    }

    public static void LJIIIZ(BaseIaaBottomActionAbility baseIaaBottomActionAbility, C1691350u0Q buttonInfo, CeButtonClickType ceButtonClickType, BtnUnitType btnUnitType, int i) {
        FeedParam feedParamLJJ;
        String aid;
        Aweme aweme;
        FeedParam feedParamLJJ2;
        CeButtonClickType clickType = ceButtonClickType;
        if ((i & 2) != 0) {
            clickType = CeButtonClickType.CLICK;
        }
        if ((i & 4) != 0) {
            btnUnitType = BtnUnitType.SINGLE;
        }
        baseIaaBottomActionAbility.getClass();
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(btnUnitType, "btnUnitType");
        Aweme aweme2 = baseIaaBottomActionAbility.b;
        VideoItemParams videoItemParams = baseIaaBottomActionAbility.c;
        String eventType = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LIZIZ = C1691380u0T.LIZIZ(64, aweme2, feedParamLJJ, clickType, buttonInfo, null, "SeriesPlayAheadBottomActionAbility", false);
        VideoItemParams videoItemParams2 = baseIaaBottomActionAbility.c;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_iaacontent_button_click", c03o8LIZIZ.LIZIZ(), baseIaaBottomActionAbility.b, null);
        Pair[] pairArr = new Pair[1];
        VideoItemParams videoItemParams3 = baseIaaBottomActionAbility.c;
        if (videoItemParams3 == null || (aweme = videoItemParams3.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[0] = TuplesKt.to("ce_item_id", aid);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(c03o8LIZIZ.LIZIZ());
        baseIaaBottomActionAbility.a.LIZJ(false, btnUnitType, mapMutableMapOf);
    }
}

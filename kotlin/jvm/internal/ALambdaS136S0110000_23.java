package kotlin.jvm.internal;

import X.C1002310c54;
import X.C1002590c5W;
import X.C1008860cFd;
import X.C1B2O;
import X.C2401111IsM;
import X.C972480bIx;
import X.C972830bJW;
import X.C974010bLQ;
import X.C985020bdB;
import X.C985030bdC;
import X.C993790brK;
import X.InterfaceC1057950dWo;
import X.InterfaceC984800bcp;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.guesslike.GuessLikeFeedUIAbility;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleKeva;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes17.dex */
public class ALambdaS136S0110000_23 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS136S0110000_23 aLambdaS136S0110000_23) {
        C2401111IsM.LIZIZ.LJJJLIIL(((GrouponTabMovingReminder) aLambdaS136S0110000_23.l0).LJ(), false, true);
        if (aLambdaS136S0110000_23.z1) {
            ((GrouponTabMovingReminder) aLambdaS136S0110000_23.l0).getClass();
            GrouponTabMovingReminder.LJIIJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS136S0110000_23 aLambdaS136S0110000_23) {
        InterfaceC984800bcp interfaceC984800bcp = ((GuessLikeFeedUIAbility) aLambdaS136S0110000_23.l0).a.LJ;
        if (interfaceC984800bcp != null) {
            interfaceC984800bcp.LJJJJJL(aLambdaS136S0110000_23.z1);
        }
        ((GuessLikeFeedUIAbility) aLambdaS136S0110000_23.l0).LIZIZ(0, 0, false, false);
        InterfaceC984800bcp interfaceC984800bcp2 = ((GuessLikeFeedUIAbility) aLambdaS136S0110000_23.l0).a.LJ;
        if (interfaceC984800bcp2 != null) {
            interfaceC984800bcp2.LJJIJLIJ(aLambdaS136S0110000_23.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS136S0110000_23 aLambdaS136S0110000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLib End: ");
        sb.append(((C974010bLQ) aLambdaS136S0110000_23.l0).LIZ);
        sb.append(" -> ");
        sb.append(aLambdaS136S0110000_23.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS136S0110000_23 aLambdaS136S0110000_23) throws JSONException {
        C1B2O c1b2o;
        String str;
        Map<String, String> mapLIZLLL;
        InterfaceC1057950dWo searchEntranceAbility;
        String str2;
        C993790brK undertakeParams;
        FragmentTransaction fragmentTransactionBeginTransaction = ((NearbyContainerFragment) aLambdaS136S0110000_23.l0).getChildFragmentManager().beginTransaction();
        NearbyContainerFragment nearbyContainerFragment = (NearbyContainerFragment) aLambdaS136S0110000_23.l0;
        boolean z = aLambdaS136S0110000_23.z1;
        Map<String, String> mapLIZIZ = null;
        if (Intrinsics.areEqual(nearbyContainerFragment.z, nearbyContainerFragment.x)) {
            if (z) {
                NearbyFeedStyleKeva nearbyFeedStyleKevaLIZ = NearbyFeedStyleKeva.LIZJ.LIZ(nearbyContainerFragment.getPageType(), true);
                if (nearbyFeedStyleKevaLIZ != null) {
                    nearbyFeedStyleKevaLIZ.LIZJ(NearbyFeedStyle.FULL);
                }
                nearbyContainerFragment.OV(NearbyFeedStyle.FULL);
            }
            NearbyFeedStyle nearbyFeedStyle = NearbyFeedStyle.FULL;
            nearbyContainerFragment.FV().LIZJ().LIZLLL(nearbyFeedStyle);
            NearbyC2BaseFragment nearbyC2BaseFragment = nearbyContainerFragment.x;
            Intrinsics.checkNotNull(nearbyC2BaseFragment);
            fragmentTransactionBeginTransaction.hide(nearbyC2BaseFragment);
            NearByFullScreenFragment nearByFullScreenFragment = nearbyContainerFragment.y;
            Intrinsics.checkNotNull(nearByFullScreenFragment);
            fragmentTransactionBeginTransaction.show(nearByFullScreenFragment);
            NearByFullScreenFragment nearByFullScreenFragment2 = nearbyContainerFragment.y;
            Intrinsics.checkNotNull(nearByFullScreenFragment2);
            NearbyC2BaseFragment nearbyC2BaseFragment2 = nearbyContainerFragment.x;
            Intrinsics.checkNotNull(nearbyC2BaseFragment2);
            NearbyContainerFragment.JV(nearByFullScreenFragment2, nearbyC2BaseFragment2);
            NearbyFeedStyle nearbyFeedStyleGV = nearbyContainerFragment.GV();
            C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
            NearbyPageType pageType = nearbyContainerFragment.getPageType();
            c972480bIx.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
            if (newNearbyUndertakeManagerLIZ != null && (undertakeParams = newNearbyUndertakeManagerLIZ.getUndertakeParams()) != null) {
                str2 = undertakeParams.LJJJJJL;
            } else {
                str2 = null;
            }
            if (nearbyFeedStyleGV == nearbyFeedStyle) {
                C1008860cFd.LJIILL(nearbyContainerFragment, "a2552.b15297", str2);
            } else {
                C1008860cFd.LJIILL(nearbyContainerFragment, "a2552.b809975", str2);
            }
            c1b2o = nearbyContainerFragment.y;
            Intrinsics.checkNotNull(c1b2o);
        } else {
            if (z) {
                NearbyFeedStyleKeva nearbyFeedStyleKevaLIZ2 = NearbyFeedStyleKeva.LIZJ.LIZ(nearbyContainerFragment.getPageType(), true);
                if (nearbyFeedStyleKevaLIZ2 != null) {
                    nearbyFeedStyleKevaLIZ2.LIZJ(NearbyFeedStyle.DUAL);
                }
                nearbyContainerFragment.OV(NearbyFeedStyle.DUAL);
            }
            nearbyContainerFragment.FV().LIZJ().LIZLLL(NearbyFeedStyle.DUAL);
            NearByFullScreenFragment nearByFullScreenFragment3 = nearbyContainerFragment.y;
            Intrinsics.checkNotNull(nearByFullScreenFragment3);
            fragmentTransactionBeginTransaction.hide(nearByFullScreenFragment3);
            NearbyC2BaseFragment nearbyC2BaseFragment3 = nearbyContainerFragment.x;
            Intrinsics.checkNotNull(nearbyC2BaseFragment3);
            fragmentTransactionBeginTransaction.show(nearbyC2BaseFragment3);
            NearbyC2BaseFragment nearbyC2BaseFragment4 = nearbyContainerFragment.x;
            Intrinsics.checkNotNull(nearbyC2BaseFragment4);
            NearByFullScreenFragment nearByFullScreenFragment4 = nearbyContainerFragment.y;
            Intrinsics.checkNotNull(nearByFullScreenFragment4);
            NearbyContainerFragment.JV(nearbyC2BaseFragment4, nearByFullScreenFragment4);
            c1b2o = nearbyContainerFragment.x;
            Intrinsics.checkNotNull(c1b2o);
        }
        nearbyContainerFragment.z = c1b2o;
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        ((NearbyContainerFragment) aLambdaS136S0110000_23.l0).getClass();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.e31();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.refreshTheme(Boolean.FALSE);
        }
        FragmentActivity activity = ((NearbyContainerFragment) aLambdaS136S0110000_23.l0).getActivity();
        if (activity != null && (searchEntranceAbility = SearchEntranceService.INSTANCE.getSearchEntranceAbility(activity)) != null) {
            searchEntranceAbility.vi0(!r4.FV().LIZJ().LJI(), false);
        }
        C2401111IsM.LIZIZ.LLLLLLZ(((NearbyContainerFragment) aLambdaS136S0110000_23.l0).GV());
        NearbyPageType pageType2 = ((NearbyContainerFragment) aLambdaS136S0110000_23.l0).getPageType();
        Intrinsics.checkNotNullParameter(pageType2, "pageType");
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        if (pageType2 == nearbyPageType) {
            if (C1002590c5W.LIZIZ(nearbyPageType).isFullScreen()) {
                str = "full";
            } else {
                str = "life_dual";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
            eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", str);
            eventMapBuilderNewBuilder.appendParam("tab_city", NearbyC2CardMobUtils.LJI());
            C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
            NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(nearbyPageType);
            if (nearbyMobCommonManagerLIZ != null) {
                mapLIZLLL = nearbyMobCommonManagerLIZ.LIZLLL("");
            } else {
                mapLIZLLL = null;
            }
            eventMapBuilderNewBuilder.appendParam(mapLIZLLL);
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW2 = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(nearbyPageType);
            if (nearbyTabPopupMenuManagerLIZ != null) {
                mapLIZIZ = nearbyTabPopupMenuManagerLIZ.LIZIZ();
            }
            eventMapBuilderNewBuilder.appendParam(mapLIZIZ);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("homepage_fresh_refresh_type", mapBuilder);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0110000_23(GrouponTabMovingReminder grouponTabMovingReminder, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = grouponTabMovingReminder;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0110000_23(NearbyContainerFragment nearbyContainerFragment, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = nearbyContainerFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0110000_23(GuessLikeFeedUIAbility guessLikeFeedUIAbility, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = guessLikeFeedUIAbility;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0110000_23(C974010bLQ c974010bLQ, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c974010bLQ;
        this.z1 = z;
    }
}

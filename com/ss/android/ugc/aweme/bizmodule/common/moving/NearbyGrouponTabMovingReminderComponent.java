package com.ss.android.ugc.aweme.bizmodule.common.moving;

import X.C08DB;
import X.C08DC;
import X.C1001030c30;
import X.C1002590c5W;
import X.C1009660cGv;
import X.C1BN0;
import X.C318830CVa;
import X.C405770Foq;
import X.C547560LSt;
import X.C635702Tg;
import X.C787900Uoj;
import X.C976390bPG;
import X.C980830bWQ;
import X.C992520bpH;
import X.C993750brG;
import X.C998930bzc;
import X.C998940bzd;
import X.C998950bze;
import X.C998980bzh;
import X.C998990bzi;
import X.C999000bzj;
import X.C999310c0E;
import X.InterfaceC1659530tB6;
import X.InterfaceC989220bjx;
import X.InterfaceC999150bzy;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfOptSetting;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS167S0101000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class NearbyGrouponTabMovingReminderComponent extends AbsFeedComponent implements InterfaceC999150bzy, InterfaceC989220bjx {
    public static Boolean w = Boolean.FALSE;
    public GrouponTabMovingReminder j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8728m;
    public boolean n;
    public boolean o;
    public String p;
    public String q;
    public final C998930bzc r;
    public final GuideTypeModel s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8729t;
    public final Lazy u;
    public final Lazy v;

    @Override // X.InterfaceC989220bjx
    public final void Ls0(NearbySettingResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC989220bjx
    public final void er0(C993750brG requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "NearbyGrouponTabMovingReminderComponent";
    }

    public final NearbySkylightDiamondPresenterV2 LJJZ() {
        NearByFullScreenFragment nearByFullScreenFragment;
        NearbyFullScreenSkyLightManager nearbyFullScreenSkyLightManager;
        boolean z = GrouponTabMovingReminder.LJII;
        if (!C998980bzh.LJ()) {
            return null;
        }
        Fragment fragment = getFragment();
        if (!(fragment instanceof NearByFullScreenFragment) || (nearByFullScreenFragment = (NearByFullScreenFragment) fragment) == null || (nearbyFullScreenSkyLightManager = nearByFullScreenFragment.L.k4) == null) {
            return null;
        }
        return nearbyFullScreenSkyLightManager.LJIILJJIL;
    }

    public final boolean LJL() {
        if ((AppMonitor.INSTANCE.getCurrentActivity() instanceof IMainActivity) && Intrinsics.areEqual(this.q, "homepage_home")) {
            return C980830bWQ.LIZJ(NearbyPageType.TAB_NEARBY);
        }
        return false;
    }

    @Override // X.InterfaceC999150bzy
    public final void onShow() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C635702Tg.LIZ(C992520bpH.LIZ(fragment).b1, 4);
        }
    }

    @Override // X.InterfaceC999150bzy
    public final String canShow() {
        Boolean boolValueOf;
        C999310c0E c999310c0E;
        MutableLiveData<C1001030c30> mutableLiveData;
        C1001030c30 value;
        NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2LJJZ = LJJZ();
        if (nearbySkylightDiamondPresenterV2LJJZ != null && (c999310c0E = nearbySkylightDiamondPresenterV2LJJZ.LJIIL) != null && (mutableLiveData = c999310c0E.A) != null && (value = mutableLiveData.getValue()) != null) {
            boolValueOf = Boolean.valueOf(value.LIZIZ());
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false) && !Intrinsics.areEqual(w, Boolean.TRUE)) {
            if (LJL()) {
                return null;
            }
            return "enter_other_page";
        }
        return "closed_when_show";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        NearByFullScreenFragment nearByFullScreenFragment;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        if (C1002590c5W.LIZ(nearbyPageType).isRegistered(this)) {
            C1002590c5W.LIZ(nearbyPageType).unregister(this);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.zM0((C998950bze) this.u.getValue(), "homepage_home");
        }
        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility2 != null) {
            mPFTabChangeAbility2.zM0((C998940bzd) this.v.getValue(), "root");
        }
        Fragment fragment = getFragment();
        if ((fragment instanceof NearByFullScreenFragment) && (nearByFullScreenFragment = (NearByFullScreenFragment) fragment) != null) {
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = nearByFullScreenFragment.L;
            nearbyFullScreenFragmentPanel.getClass();
            ((ArrayList) nearbyFullScreenFragmentPanel.K4).remove(this);
            C999310c0E c999310c0E = nearByFullScreenFragment.L.l4;
            if (c999310c0E != null) {
                ((ArrayList) c999310c0E.a).remove(this);
                C1009660cGv.LIZJ(this);
            }
        }
    }

    @Override // X.InterfaceC989220bjx
    public final void U10(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GrouponTabMovingReminder grouponTabMovingReminder = this.j;
        if (grouponTabMovingReminder != null) {
            grouponTabMovingReminder.LJI();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNearbyOrGrouponSwitchCityDialogShow(C08DC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.k = true;
        LJLJI(3, true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFMPFinished(C08DB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.l) {
            boolean z = GrouponTabMovingReminder.LJII;
            if (!C998980bzh.LJ()) {
                this.l = true;
                LJLJI(4, true);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNearbyOrGrouponSwitchCityDialogDismiss(C787900Uoj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f8728m = true;
        LJLJI(3, true);
        if (this.k && this.f8728m) {
            this.k = false;
            this.f8728m = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyGrouponTabMovingReminderComponent(InterfaceC1659530tB6 feedContext) {
        GuideTypeModel guideTypeModelNearbyFirstGuide;
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.p = "homepage_nearby";
        this.q = "homepage_home";
        this.r = new C998930bzc();
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        if (nearbyPageConfigLIZ != null) {
            guideTypeModelNearbyFirstGuide = nearbyPageConfigLIZ.nearbyFirstGuide();
        } else {
            guideTypeModelNearbyFirstGuide = null;
        }
        this.s = guideTypeModelNearbyFirstGuide;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 260));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 259));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        NearByFullScreenFragment nearByFullScreenFragment;
        C999310c0E c999310c0E;
        super.onCreate(bundle);
        C1002590c5W.LIZ(NearbyPageType.TAB_NEARBY).register(this);
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV((C998950bze) this.u.getValue(), "homepage_home");
        }
        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility2 != null) {
            mPFTabChangeAbility2.yV((C998940bzd) this.v.getValue(), "root");
        }
        Fragment fragment = getFragment();
        if ((fragment instanceof NearByFullScreenFragment) && (nearByFullScreenFragment = (NearByFullScreenFragment) fragment) != null && (c999310c0E = nearByFullScreenFragment.L.l4) != null) {
            c999310c0E.Yk1(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDiamondRender(C318830CVa param) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(NearbyHalfOptSetting.LIZ().getGroup(param.LIZ, NearbyPageType.TAB_NEARBY), "top_life_service_entrance") || Intrinsics.areEqual(param.LIZ, "offline_move_banner")) {
            C998930bzc c998930bzc = this.r;
            if (c998930bzc.LIZJ == 0) {
                c998930bzc.LIZJ = System.currentTimeMillis();
            }
            if (this.o) {
                LJLJI(1, false);
            } else if (!this.n) {
                HashSet<Integer> hashSet = C998990bzi.LIZ;
                GuideTypeModel guideTypeModel = this.s;
                if (guideTypeModel != null) {
                    numValueOf = Integer.valueOf(guideTypeModel.getGuideType());
                } else {
                    numValueOf = null;
                }
                int iLIZIZ = C547560LSt.LIZIZ(5, numValueOf);
                C999000bzj c999000bzjLIZ = this.r.LIZ(1, true);
                c999000bzjLIZ.LJII = "skylight_closed";
                C998990bzi.LJ(false, iLIZIZ, c999000bzjLIZ);
            }
            this.n = true;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSkyLightShow(C405770Foq event) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event.LIZ;
        this.o = z;
        C998930bzc c998930bzc = this.r;
        if (!c998930bzc.LIZ) {
            if (z) {
                int i = c998930bzc.LIZIZ + 1;
                c998930bzc.LIZIZ = i;
                if (i == 0) {
                    System.currentTimeMillis();
                }
            }
        } else if (!z && c998930bzc.LIZLLL == 0) {
            c998930bzc.LIZLLL = System.currentTimeMillis();
        }
        c998930bzc.LIZ = z;
        if (this.o) {
            if (this.n) {
                LJLJI(2, false);
            } else {
                HashSet<Integer> hashSet = C998990bzi.LIZ;
                GuideTypeModel guideTypeModel = this.s;
                if (guideTypeModel != null) {
                    numValueOf = Integer.valueOf(guideTypeModel.getGuideType());
                } else {
                    numValueOf = null;
                }
                int iLIZIZ = C547560LSt.LIZIZ(5, numValueOf);
                C999000bzj c999000bzjLIZ = this.r.LIZ(2, false);
                c999000bzjLIZ.LJII = "diamond_not_render";
                C998990bzi.LJ(false, iLIZIZ, c999000bzjLIZ);
            }
        }
        w = Boolean.FALSE;
    }

    public final void LJLIL(int i, String str) {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        Integer numValueOf = null;
        if (topTabAbility != null && topTabAbility.getTabView("homepage_groupon") != null) {
            HashSet<Integer> hashSet = C998990bzi.LIZ;
            GuideTypeModel guideTypeModel = this.s;
            if (guideTypeModel != null) {
                numValueOf = Integer.valueOf(guideTypeModel.getGuideType());
            }
            int iLIZIZ = C547560LSt.LIZIZ(5, numValueOf);
            C999000bzj c999000bzjLIZ = this.r.LIZ(i, false);
            c999000bzjLIZ.LJII = str;
            C998990bzi.LJ(false, iLIZIZ, c999000bzjLIZ);
        }
    }

    public final void LJLJI(int i, boolean z) {
        long j;
        if (this.k && !this.f8728m) {
            LJLIL(i, "switch_city_dialog");
            return;
        }
        boolean z2 = GrouponTabMovingReminder.LJII;
        if (!C998980bzh.LJ() && !this.l) {
            return;
        }
        if (!LJL()) {
            LJLIL(i, "nearby_invisible");
            return;
        }
        if (z) {
            j = 1000;
        } else {
            j = 0;
        }
        MapModeKtxKt.runOnUiThread(this, j, new ALambdaS167S0101000_23(this, i, 3));
    }
}

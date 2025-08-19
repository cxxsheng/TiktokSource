package com.ss.android.ugc.aweme.playlet.tab;

import X.C0UST;
import X.C1009220cGD;
import X.C1233810i6S;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C1299360joB;
import X.C13390055t;
import X.C1345300l0H;
import X.C1690660tzJ;
import X.C1700620uFN;
import X.C1979707iS;
import X.C1B17;
import X.C1B1A;
import X.C1B22;
import X.C1B2O;
import X.C2202011B0a;
import X.C2202031B0c;
import X.C2202041B0d;
import X.C2202471B1u;
import X.C2202481B1v;
import X.C2202491B1w;
import X.C2202501B1x;
import X.C677050QaK;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC2137908Ja;
import X.InterfaceC933860aIf;
import X.InterfaceC994480bsR;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S0100000_29;
import Y.ATListenerS635S0100000_29;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment;
import com.ss.android.ugc.aweme.playlet.exp.PlayletTabCinemaUserExp;
import com.ss.android.ugc.aweme.playlet.exp.PlayletTabDefaultStyleExp;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletTabSwitchCardTypeExp;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabLandingParam;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabContainerFragment;
import com.ss.android.ugc.aweme.playlet.tab.exp.FixPlayletContainerFragmentAdded;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabChangeCinemaBySkylightExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class PlayletTabContainerFragment extends C1B2O implements InterfaceC202384140t, InterfaceC2137908Ja, InterfaceC933860aIf, InterfaceC994480bsR, LazyFragmentPagerAdapter.Laziable {
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public C1B22 f11650m;
    public PlayletCinemaFragment n;
    public boolean o;
    public boolean p;
    public InterfaceC202449143g q;
    public boolean r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f11651t;
    public View u;
    public View v;
    public View w;
    public float x = 128.0f;
    public final MutableLiveData<Aweme> y = new MutableLiveData<>();
    public final Lazy z = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(819));
    public final C2202481B1v A = new JsEventSubscriber() { // from class: X.1B1v
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params == null || (string = params.getString("enter_from")) == null) {
                string = "";
            }
            if (TextUtils.equals("playlet_skylight_tab_click", jsEvent.getEventName()) && TextUtils.equals(string, "homepage_playlet_cinema")) {
                this.a.BV();
                this.a.OV();
            }
        }
    };
    public final C2202501B1x B = new JsEventSubscriber() { // from class: X.1B1x
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (jsEvent.getParams() != null) {
                this.a.x = r1.getInt("skyViewHeight");
            }
        }
    };
    public final C2202491B1w C = new InterfaceC202449143g() { // from class: X.1B1w
        @Override // X.InterfaceC202449143g
        public final void onReleaseAndRefresh() {
            this.LIZ.getClass();
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onReleaseAndRefresh();
            }
        }

        @Override // X.InterfaceC202449143g
        public final void onReleaseAndScrollBack() {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onReleaseAndScrollBack();
            }
        }

        @Override // X.InterfaceC202449143g
        public final void onRefreshStartManually() {
            InterfaceC202449143g interfaceC202449143g;
            this.LIZ.getClass();
            View view = this.LIZ.v;
            if ((view != null && view.getVisibility() == 0) || (interfaceC202449143g = this.LIZ.q) == null) {
                return;
            }
            interfaceC202449143g.onRefreshStartManually();
        }

        @Override // X.InterfaceC202449143g
        public final void onRefreshFinish() {
            InterfaceC202449143g interfaceC202449143g;
            this.LIZ.getClass();
            View view = this.LIZ.v;
            if ((view == null || view.getVisibility() != 0 || !this.LIZ.p) && (interfaceC202449143g = this.LIZ.q) != null) {
                interfaceC202449143g.onRefreshFinish();
            }
        }

        @Override // X.InterfaceC202449143g
        public final void LIZ(boolean z) {
            InterfaceC202449143g interfaceC202449143g;
            this.LIZ.getClass();
            View view = this.LIZ.v;
            if ((view == null || view.getVisibility() != 0 || !this.LIZ.p) && (interfaceC202449143g = this.LIZ.q) != null) {
                interfaceC202449143g.LIZ(z);
            }
        }

        @Override // X.InterfaceC202449143g
        public final void onOverScroll(float f, float f2) {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onOverScroll(f, f2);
            }
        }
    };
    public final C2202471B1u D = new InterfaceC202449143g() { // from class: X.1B1u
        @Override // X.InterfaceC202449143g
        public final void onRefreshStartManually() {
            PlayletTabContainerFragment playletTabContainerFragment = this.LIZ;
            playletTabContainerFragment.p = true;
            InterfaceC202449143g interfaceC202449143g = playletTabContainerFragment.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onRefreshStartManually();
            }
        }

        @Override // X.InterfaceC202449143g
        public final void onReleaseAndScrollBack() {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onReleaseAndScrollBack();
            }
        }

        @Override // X.InterfaceC202449143g
        public final void onRefreshFinish() {
            Aweme currentAweme;
            C1009220cGD c1009220cGDWV;
            C1B22 c1b22GV;
            PlayletTabContainerFragment playletTabContainerFragment = this.LIZ;
            playletTabContainerFragment.p = false;
            InterfaceC202449143g interfaceC202449143g = playletTabContainerFragment.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onRefreshFinish();
            }
            View view = this.LIZ.v;
            if (view != null && view.getVisibility() == 0) {
                PlayletTabContainerFragment playletTabContainerFragment2 = this.LIZ;
                if (playletTabContainerFragment2.r && (c1b22GV = playletTabContainerFragment2.GV()) != null) {
                    c1b22GV.cW(true);
                }
            }
            PlayletTabContainerFragment playletTabContainerFragment3 = this.LIZ;
            MutableLiveData<Aweme> mutableLiveData = playletTabContainerFragment3.y;
            C1B22 c1b22 = playletTabContainerFragment3.f11650m;
            if (c1b22 != null && (c1009220cGDWV = c1b22.WV()) != null) {
                currentAweme = c1009220cGDWV.getCurrentAweme();
            } else {
                currentAweme = null;
            }
            mutableLiveData.setValue(currentAweme);
        }

        @Override // X.InterfaceC202449143g
        public final void onReleaseAndRefresh() {
            PlayletTabContainerFragment playletTabContainerFragment = this.LIZ;
            playletTabContainerFragment.p = true;
            InterfaceC202449143g interfaceC202449143g = playletTabContainerFragment.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onReleaseAndRefresh();
            }
            View view = this.LIZ.v;
            if (view != null && view.getVisibility() == 8) {
                return;
            }
            PlayletTabContainerFragment playletTabContainerFragment2 = this.LIZ;
            if (playletTabContainerFragment2.r) {
                C1B22 c1b22 = playletTabContainerFragment2.f11650m;
                if (c1b22 == null) {
                    return;
                }
                c1b22.nf(true);
                return;
            }
            PlayletCinemaFragment playletCinemaFragment = playletTabContainerFragment2.n;
            if (playletCinemaFragment == null) {
                return;
            }
            C1B1A c1b1aCV = playletCinemaFragment.CV();
            c1b1aCV.getClass();
            c1b1aCV.wM(new C1B17());
        }

        @Override // X.InterfaceC202449143g
        public final void LIZ(boolean z) {
            Aweme currentAweme;
            C1009220cGD c1009220cGDWV;
            PlayletTabContainerFragment playletTabContainerFragment = this.LIZ;
            playletTabContainerFragment.p = false;
            InterfaceC202449143g interfaceC202449143g = playletTabContainerFragment.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.LIZ(z);
            }
            PlayletTabContainerFragment playletTabContainerFragment2 = this.LIZ;
            MutableLiveData<Aweme> mutableLiveData = playletTabContainerFragment2.y;
            C1B22 c1b22 = playletTabContainerFragment2.f11650m;
            if (c1b22 != null && (c1009220cGDWV = c1b22.WV()) != null) {
                currentAweme = c1009220cGDWV.getCurrentAweme();
            } else {
                currentAweme = null;
            }
            mutableLiveData.setValue(currentAweme);
        }

        @Override // X.InterfaceC202449143g
        public final void onOverScroll(float f, float f2) {
            InterfaceC202449143g interfaceC202449143g = this.LIZ.q;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onOverScroll(f, f2);
            }
        }
    };

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/playlet/tab/PlayletTabContainerFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PlayletTabContainerFragment";
    }

    public final C1B22 GV() {
        C1B22 c1b22 = this.f11650m;
        if (!(c1b22 instanceof C1B22)) {
            return null;
        }
        return c1b22;
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        View view = this.v;
        if (view != null && view.getVisibility() == 0) {
            return "homepage_playlet_stream";
        }
        return "homepage_playlet_cinema";
    }

    public final C1B2O FV() {
        View view = this.v;
        if (view != null && view.getVisibility() == 8) {
            return this.n;
        }
        return this.f11650m;
    }

    public final void OV() {
        View view = this.v;
        if (view != null && view.getVisibility() == 8) {
            PlayletTabLogger.LIZIZ("homepage_playlet_cinema");
        } else {
            PlayletTabLogger.LIZIZ("homepage_playlet_stream");
        }
    }

    public static boolean NV() {
        PlayletTabLandingParam playletTabLandingParamLJJI = PlayletTabService.LJJIJIIJI().LJJI();
        if ((playletTabLandingParamLJJI == null || (playletTabLandingParamLJJI.getStyle() != 1 && !playletTabLandingParamLJJI.isPlayletTabDefaultStream())) && !((Boolean) PlayletTabDefaultStyleExp.LIZIZ.getValue()).booleanValue() && ((Boolean) PlayletTabCinemaUserExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean PV() {
        if (((Keva) this.z.getValue()).getBoolean("playlet_tab_container_skylight_show", false) && !Intrinsics.areEqual(PlayletTabLogger.LJII.getValue(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public final void BV() {
        Aweme currentAweme;
        C1009220cGD c1009220cGDWV;
        if (this.n == null) {
            IV();
            JV();
        }
        View view = this.v;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.s;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.f11651t;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.u;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        MutableLiveData<Aweme> mutableLiveData = this.y;
        C1B22 c1b22 = this.f11650m;
        if (c1b22 != null && (c1009220cGDWV = c1b22.WV()) != null) {
            currentAweme = c1009220cGDWV.getCurrentAweme();
        } else {
            currentAweme = null;
        }
        mutableLiveData.setValue(currentAweme);
        PlayletCinemaFragment playletCinemaFragment = this.n;
        if (playletCinemaFragment != null) {
            playletCinemaFragment.EV();
        }
        C1B22 c1b222 = this.f11650m;
        if (c1b222 != null) {
            c1b222.handlePageStop(false);
        }
        C1B22 c1b223 = this.f11650m;
        if (c1b223 != null) {
            c1b223.setUserVisibleHint(false);
        }
        PlayletCinemaFragment playletCinemaFragment2 = this.n;
        if (playletCinemaFragment2 != null) {
            playletCinemaFragment2.setUserVisibleHint(true);
        }
        PlayletCinemaFragment playletCinemaFragment3 = this.n;
        if (playletCinemaFragment3 != null) {
            playletCinemaFragment3.handlePageResume(true);
        }
    }

    public final float HV() {
        float dp2px;
        int iLIZ;
        float fLIZ;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (PlayletTabSwitchCardTypeExp.LIZ()) {
            PlayletCinemaFragment playletCinemaFragment = this.n;
            if (playletCinemaFragment != null) {
                View view = playletCinemaFragment.getView();
                if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyz)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                    fLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight()));
                } else {
                    fLIZ = 190.0f;
                }
            } else {
                fLIZ = 0.0f;
            }
            dp2px = UnitExtKt.getDp2px(this.x + 44.0f + fLIZ + 32.0f);
            iLIZ = C1345300l0H.LIZ();
        } else {
            dp2px = UnitExtKt.getDp2px(this.x + 44.0f);
            iLIZ = C1345300l0H.LIZ();
        }
        return dp2px + iLIZ;
    }

    public final void KV() {
        if (!NV()) {
            C1297240jkl.LIZIZ("homepage_playlet_stream").LIZLLL(System.currentTimeMillis(), true);
        }
        C1B22 c1b22LIZIZ = C2202011B0a.LIZIZ(this.l);
        Intrinsics.checkNotNull(c1b22LIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.playlet.tab.PlayletTabFullFeedFragment");
        this.f11650m = c1b22LIZIZ;
        c1b22LIZIZ.Pf(this.D);
        FragmentBundleDataDelegateKt.put(new Bundle(), "FullFeedExtensionsFactoryKey", "homepage_playlet_stream");
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        C1B22 c1b22 = this.f11650m;
        Intrinsics.checkNotNull(c1b22);
        fragmentTransactionBeginTransaction.add(R.id.i61, c1b22);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initStreamFragment() add fragment, isCommitNow:");
        sb.append(FixPlayletContainerFragmentAdded.LIZ());
        ALog.i("PlayletTabContainerFragment", StringBuilderCache.release(sb));
        if (FixPlayletContainerFragmentAdded.LIZ()) {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
        C1B22 c1b222 = this.f11650m;
        if (c1b222 != null) {
            c1b222.setUserVisibleHint(true);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ALog.i("PlayletTabContainerFragment", "onDestroyView()");
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("playlet_skylight_tab_click", this.A);
        EventCenter.unregisterJsEventSubscriber("updatePlayletSkyView", this.B);
        C1B22 c1b22 = this.f11650m;
        if (c1b22 != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.remove(c1b22);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        this.f11650m = null;
        PlayletCinemaFragment playletCinemaFragment = this.n;
        if (playletCinemaFragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
            fragmentTransactionBeginTransaction2.remove(playletCinemaFragment);
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        this.n = null;
    }

    public final void IV() {
        String from;
        PlayletCinemaFragment playletCinemaFragment;
        if (NV()) {
            C1297240jkl.LIZIZ("homepage_playlet_cinema").LIZLLL(System.currentTimeMillis(), true);
        } else {
            C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_cinema");
            if (c1297660jlRLIZIZ.LJIJJ == null) {
                c1297660jlRLIZIZ.LJIJJ = Boolean.TRUE;
            }
        }
        IPlayletCinemaService.LIZ.getClass();
        PlayletCinemaFragment playletCinemaFragmentFragment = C1700620uFN.LIZ().fragment();
        Intrinsics.checkNotNull(playletCinemaFragmentFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment");
        this.n = playletCinemaFragmentFragment;
        String from2 = null;
        if ((playletCinemaFragmentFragment instanceof InterfaceC202384140t) && playletCinemaFragmentFragment != null) {
            playletCinemaFragmentFragment.A = this.C;
        }
        C1700620uFN.LIZ().LJI();
        IPlayletCinemaService iPlayletCinemaServiceLIZ = C1700620uFN.LIZ();
        HashMap map = new HashMap();
        map.put("rank_num", String.valueOf(this.l));
        String strLJIILLIIL = C1700620uFN.LIZ().LJIILLIIL();
        if (strLJIILLIIL == null) {
            strLJIILLIIL = "";
        }
        map.put("first_page_openway", strLJIILLIIL);
        iPlayletCinemaServiceLIZ.LIZ(map);
        PlayletTabLandingParam playletTabLandingParamLJJI = PlayletTabService.LJJIJIIJI().LJJI();
        PlayletCinemaFragment playletCinemaFragment2 = this.n;
        if (playletCinemaFragment2 != null) {
            playletCinemaFragment2.w = this.l;
        }
        if (playletTabLandingParamLJJI != null) {
            from = playletTabLandingParamLJJI.getFrom();
        } else {
            from = null;
        }
        if (ColdStartManager.LJFF(from) && (playletCinemaFragment = this.n) != null) {
            if (playletTabLandingParamLJJI != null) {
                from2 = playletTabLandingParamLJJI.getFrom();
            }
            playletCinemaFragment.n = from2;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        PlayletCinemaFragment playletCinemaFragment3 = this.n;
        Intrinsics.checkNotNull(playletCinemaFragment3);
        fragmentTransactionBeginTransaction.add(R.id.iws, playletCinemaFragment3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initCinemaFragment() add fragment, isCommitNow:");
        sb.append(FixPlayletContainerFragmentAdded.LIZ());
        ALog.i("PlayletTabContainerFragment", StringBuilderCache.release(sb));
        if (FixPlayletContainerFragmentAdded.LIZ()) {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public final void JV() {
        View view;
        C2202041B0d c2202041B0d = C2202031B0c.LIZ;
        if (c2202041B0d != null && c2202041B0d.LIZ()) {
            EV(false);
            View view2 = this.s;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (((Boolean) PlayletTabChangeCinemaBySkylightExp.LIZIZ.getValue()).booleanValue()) {
            View view3 = this.s;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 3361));
                return;
            }
            return;
        }
        View view4 = this.s;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS66S0100000_29(this, 42));
        }
        View view5 = this.u;
        if (view5 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view5, new ATListenerS635S0100000_29(this, 9));
        }
        if (PlayletTabSwitchCardTypeExp.LIZ() && (view = this.f11651t) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3362));
        }
        if (PV()) {
            SV(false);
        } else {
            EV(true);
        }
        PlayletTabLogger.LJII.observe(getViewLifecycleOwner(), new C13390055t(new ALambdaS913S0100000_29(this, 468)));
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        MV(z);
        super.handlePageResume(z);
        OV();
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        C1B2O c1b2oFV = FV();
        if (c1b2oFV != null) {
            c1b2oFV.handlePageStop(false);
        }
        super.handlePageStop(z);
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.q = interfaceC202449143g;
        PlayletCinemaFragment playletCinemaFragment = this.n;
        if ((playletCinemaFragment instanceof InterfaceC202384140t) && playletCinemaFragment != null) {
            playletCinemaFragment.A = this.C;
        }
        C1B22 c1b22 = this.f11650m;
        if ((c1b22 instanceof InterfaceC202384140t) && c1b22 != null) {
            c1b22.Pf(this.D);
        }
    }

    @Override // X.InterfaceC2137908Ja
    public final void Uj(Aweme aweme) {
        Aweme currentAweme;
        C1009220cGD c1009220cGDWV;
        MutableLiveData<Aweme> mutableLiveData = this.y;
        C1B22 c1b22 = this.f11650m;
        if (c1b22 != null && (c1009220cGDWV = c1b22.WV()) != null) {
            currentAweme = c1009220cGDWV.getCurrentAweme();
        } else {
            currentAweme = null;
        }
        mutableLiveData.setValue(currentAweme);
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        PlayletCinemaFragment playletCinemaFragment = this.n;
        if (playletCinemaFragment != null) {
            C1B1A c1b1aCV = playletCinemaFragment.CV();
            c1b1aCV.getClass();
            c1b1aCV.wM(new C1B17());
        }
        C1B22 c1b22GV = GV();
        if (c1b22GV != null) {
            return c1b22GV.nf(z);
        }
        return false;
    }

    @Subscribe
    public final void onPlayletSingleTabFirstFrameEvent(C1299360joB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, "homepage_playlet_stream") && this.n == null) {
            IV();
            JV();
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.o == z) {
            return;
        }
        this.o = z;
        RV(FV(), z, 1);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1B1v] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1B1x] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1B1w] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1B1u] */
    public PlayletTabContainerFragment(int i) {
        this.l = i;
    }

    public final void MV(boolean z) {
        if (!this.o) {
            EnsureManager.ensureNotReachHere("innerHandlePageResume, 有拦截行为.");
            return;
        }
        C1B2O c1b2oFV = FV();
        if (c1b2oFV != null && c1b2oFV.getView() != null) {
            c1b2oFV.handlePageResume(z);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletTabContainerFragment innerHandlePageResume, view null, ");
        sb.append(c1b2oFV);
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        MV(z);
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        C1B2O c1b2oFV = FV();
        if (c1b2oFV == null) {
            EnsureManager.ensureNotReachHere("innerHandlePauseP, fragment null.");
            return;
        }
        boolean zPush = SceneContextTracker.push(c1b2oFV, "handlePauseP", "fragment");
        c1b2oFV.handlePauseP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
    }

    @Subscribe
    public final void onFeedPlayletCinemaEvent(C1979707iS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZJ, "homepage_playlet_stream") && !event.LIZIZ) {
            BV();
        }
        if (event.LIZIZ) {
            CV(true);
        }
        OV();
    }

    @Subscribe
    public final void onPlayletCinemaFirstAppearEvent(C1233810i6S event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, "homepage_playlet_cinema") && this.f11650m == null) {
            KV();
            C1B22 c1b22 = this.f11650m;
            if (c1b22 != null) {
                c1b22.nf(true);
            }
            JV();
        }
    }

    public final void CV(boolean z) {
        PlayletCinemaFragment playletCinemaFragment;
        if (this.f11650m == null) {
            KV();
            JV();
        }
        View view = this.v;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.s;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        C1B22 c1b22 = this.f11650m;
        if (c1b22 != null) {
            c1b22.setUserVisibleHint(true);
        }
        C1B22 c1b222 = this.f11650m;
        if (c1b222 != null) {
            c1b222.handlePageResume(true);
        }
        PlayletCinemaFragment playletCinemaFragment2 = this.n;
        if (playletCinemaFragment2 != null) {
            playletCinemaFragment2.handlePageStop(false);
        }
        PlayletCinemaFragment playletCinemaFragment3 = this.n;
        if (playletCinemaFragment3 != null) {
            playletCinemaFragment3.setUserVisibleHint(false);
        }
        View view3 = this.v;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
        View view4 = this.f11651t;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        EV(false);
        if (z && !((Boolean) PlayletTabChangeCinemaBySkylightExp.LIZIZ.getValue()).booleanValue() && (playletCinemaFragment = this.n) != null) {
            C1B1A c1b1aCV = playletCinemaFragment.CV();
            c1b1aCV.getClass();
            c1b1aCV.wM(new C1B17());
        }
    }

    public final void EV(boolean z) {
        View view = this.v;
        if (view != null && view.getVisibility() == 0) {
            if (z) {
                View view2 = this.v;
                if (view2 != null) {
                    view2.setTranslationY(0.0f);
                }
                View view3 = this.u;
                if (view3 != null) {
                    view3.setTranslationY(0.0f);
                }
            }
            this.r = false;
            View view4 = this.s;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = this.u;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            View view6 = this.f11651t;
            if (view6 != null) {
                view6.setVisibility(8);
            }
            C1B22 c1b22GV = GV();
            if (c1b22GV != null) {
                c1b22GV.cW(false);
            }
            C1B22 c1b22GV2 = GV();
            if (c1b22GV2 != null) {
                c1b22GV2.eW(false);
            }
            PlayletCinemaFragment playletCinemaFragment = this.n;
            if (playletCinemaFragment != null) {
                playletCinemaFragment.EV();
            }
            EventBusWrapper.post(new C0UST(false));
        }
    }

    public final void SV(boolean z) {
        View view = this.v;
        if (view != null && view.getVisibility() == 0) {
            View view2 = this.v;
            if (view2 != null) {
                view2.setTranslationY(HV());
            }
            View view3 = this.u;
            if (view3 != null) {
                view3.setTranslationY(HV());
            }
            this.r = true;
            View view4 = this.s;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            View view5 = this.u;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            if (PlayletTabSwitchCardTypeExp.LIZ()) {
                View view6 = this.f11651t;
                if (view6 != null) {
                    view6.setTranslationY(HV());
                }
                View view7 = this.f11651t;
                if (view7 != null) {
                    view7.setVisibility(0);
                }
                PlayletTabLogger.LIZJ();
            }
            C1B22 c1b22GV = GV();
            if (c1b22GV != null) {
                c1b22GV.cW(true);
            }
            C1B22 c1b22GV2 = GV();
            if (c1b22GV2 != null) {
                c1b22GV2.eW(false);
            }
            PlayletCinemaFragment playletCinemaFragment = this.n;
            if (playletCinemaFragment != null) {
                playletCinemaFragment.HV(z);
            }
            ((Keva) this.z.getValue()).storeBoolean("playlet_tab_container_skylight_show", true);
            EventBusWrapper.post(new C0UST(true));
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        if (this.o) {
            C1B2O c1b2oFV = FV();
            if (c1b2oFV == null) {
                EnsureManager.ensureNotReachHere("innerHandleResume, currentFragment null.");
                return;
            }
            if (c1b2oFV.getView() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PlayletTabContainerFragment innerHandleResume, view null, ");
                sb.append(c1b2oFV);
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                boolean zPush = SceneContextTracker.push(this, "handleResumeP", "fragment");
                handleResumeP(c1690660tzJ);
                SceneContextTracker.pop(zPush);
                return;
            }
            if (c1690660tzJ == null) {
                return;
            }
            boolean zPush2 = SceneContextTracker.push(c1b2oFV, "handleResumeP", "fragment");
            c1b2oFV.handleResumeP(c1690660tzJ);
            SceneContextTracker.pop(zPush2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01a6  */
    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.tab.PlayletTabContainerFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void RV(C1B2O c1b2o, boolean z, int i) {
        if (c1b2o == null) {
            return;
        }
        if (c1b2o.isViewValid()) {
            c1b2o.setUserVisibleHint(z);
        } else {
            if (i > 3) {
                return;
            }
            RV(c1b2o, z, i + 1);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZ = C677050QaK.LIZ(R.layout.__res_0x7f0d2846, getActivity());
        if (viewLIZ == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2846, viewGroup, false);
        }
        return viewLIZ;
    }
}

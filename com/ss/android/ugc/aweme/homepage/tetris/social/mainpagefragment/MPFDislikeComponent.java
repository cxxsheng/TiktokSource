package com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C1318760kJT;
import X.C1671620tUb;
import X.C1681290tkC;
import X.C1681490tkW;
import X.C21626919dg;
import X.C2209831BUc;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1339640kr9;
import X.InterfaceC1681300tkD;
import X.InterfaceC1681310tkE;
import Y.AObserverS263S0100000_33;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.experiment.LPPEnableCleanModeAB;
import com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.BottomTabScrollExperiment;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.MainSeekBarDrawRegionAB;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarLongPressAB;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarLongPressPadFixAB;
import com.ss.android.ugc.aweme.feed.ui.seekbar.maintab.FeedVideoSeekBarControlDelegate;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFDislikeComponent;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class MPFDislikeComponent extends BaseComponent<ViewModel> implements InterfaceC1681310tkE {
    public static final /* synthetic */ Collection l;
    public DisLikeAwemeLayout a;
    public C21626919dg b;
    public AbstractC21647719h2 c;
    public C1318760kJT d;
    public FeedVideoSeekBarControlDelegate e;
    public DialogShowingManager f;
    public C1681290tkC g;
    public Integer h = 0;
    public View i;
    public OptionsDialogV2 j;
    public boolean k;

    static {
        ArrayList arrayList = new ArrayList(3);
        l = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return l;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFDislikeComponent";
    }

    public final String getEnterFrom() {
        InterfaceC1339640kr9 interfaceC1339640kr9;
        String enterFrom;
        String strCurrentShowTab = null;
        if (LPPEnableCleanModeAB.LIZ()) {
            EzHomePage.INSTANCE.getIMFPageAbility();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab(true);
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_pad_hot")) {
                return "homepage_trending";
            }
        }
        ActivityResultCaller fragment = getFragment();
        if (!(fragment instanceof InterfaceC1339640kr9) || (interfaceC1339640kr9 = (InterfaceC1339640kr9) fragment) == null || (enterFrom = interfaceC1339640kr9.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    public final void LLFZ() {
        Integer numValueOf;
        C1681290tkC c1681290tkC;
        C1681290tkC c1681290tkC2;
        View viewLJIIIIZZ = C2209831BUc.LJIIIIZZ();
        if (viewLJIIIIZZ != null) {
            numValueOf = Integer.valueOf(viewLJIIIIZZ.getWidth());
        } else {
            numValueOf = null;
        }
        this.h = numValueOf;
        if (SeekBarLongPressAB.LIZ().LIZIZ() && (c1681290tkC2 = this.g) != null) {
            Rect rect = new Rect();
            View viewLJIIIIZZ2 = C2209831BUc.LJIIIIZZ();
            if (viewLJIIIIZZ2 != null) {
                viewLJIIIIZZ2.getGlobalVisibleRect(rect);
            }
            c1681290tkC2.a = rect;
        }
        if (((C1681490tkW) BottomTabScrollExperiment.LIZIZ.getValue()).LIZ() == 1 && (c1681290tkC = this.g) != null) {
            c1681290tkC.Yk1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T11() {
        /*
            r8 = this;
            X.19dg r1 = r8.b
            if (r1 == 0) goto L7
            r0 = -1
            r1.l = r0
        L7:
            com.ss.android.ugc.aweme.feed.ui.seekbar.maintab.FeedVideoSeekBarControlDelegate r7 = r8.e
            r6 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r2 = 1
            r3 = 0
            if (r7 == 0) goto L47
            r7.LIZ(r3)
            com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1 r0 = r7.LIZIZ
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar r5 = r0.a
            if (r5 == 0) goto L47
            boolean r0 = r0.LJIJJ(r6)
            if (r0 == r2) goto L47
            com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1 r0 = r7.LIZIZ
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.E
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.E
            if (r0 == 0) goto L6e
            java.lang.Integer r0 = r0.duration
        L2d:
            boolean r0 = X.C1675870tbS.LIZ(r1, r0)
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1 r0 = r7.LIZIZ
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar r0 = r0.a
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState$State r6 = r0.getState()
        L3f:
            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState$State r0 = com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState.State.DEFAULT
            if (r6 == r0) goto L47
        L43:
            r0 = 0
            X.C2128408Fj.LIZ(r0, r4, r5)
        L47:
            android.view.View r5 = X.C2209831BUc.LJII()
            com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r1 = r8.f
            if (r1 == 0) goto L67
            r0 = 1
            boolean r0 = r1.isSwipeUpGuideShowing(r0)
            if (r0 != r2) goto L67
        L56:
            android.view.View r0 = r8.i
            if (r0 == 0) goto L5d
            r0.setAlpha(r4)
        L5d:
            com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService r1 = com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(r3)
            java.lang.String r0 = "MPFDislikeComponent"
            r1.setTitleTabVisibility(r2, r0)
            return
        L67:
            if (r5 == 0) goto L56
            r5.setAlpha(r4)
            goto L56
        L6d:
            r1 = r6
        L6e:
            r0 = r6
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFDislikeComponent.T11():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDislikeAwemeEvent(final X.C1351460lAD r24) {
        /*
            Method dump skipped, instructions count: 1392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFDislikeComponent.onDislikeAwemeEvent(X.0lAD):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        FeedVideoSeekBarControlDelegate feedVideoSeekBarControlDelegate;
        DisLikeAwemeLayout disLikeAwemeLayoutDj0;
        View view;
        LinearLayout linearLayout;
        RoundImageView roundImageView;
        ViewGroup viewGroup;
        T tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC1681310tkE.class, this, activity);
            return;
        }
        if (i == 102) {
            this.d = C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), getActivity());
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity activity2 = getActivity();
            c788130Up62.getClass();
            InterfaceC1681300tkD interfaceC1681300tkD = (InterfaceC1681300tkD) C788130Up6.LJFF(InterfaceC1681300tkD.class, activity2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (interfaceC1681300tkD != null) {
                disLikeAwemeLayoutDj0 = interfaceC1681300tkD.dj0();
            } else {
                disLikeAwemeLayoutDj0 = null;
            }
            if (!(disLikeAwemeLayoutDj0 instanceof DisLikeAwemeLayout)) {
                disLikeAwemeLayoutDj0 = null;
            }
            this.a = disLikeAwemeLayoutDj0;
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity3 = getActivity();
            c565630M0g.getClass();
            this.c = C565630M0g.LIZ(activity3);
            this.b = C0M4G.LIZ(getActivity());
            this.f = DialogShowingManager.Companion.getInstance(getActivity());
            this.g = (C1681290tkC) ViewModelProviders.of(getActivity()).get(C1681290tkC.class);
            Fragment fragment = getFragment();
            if (fragment != null) {
                view = fragment.getView();
            } else {
                view = null;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (view != null) {
                    tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4i__res_0x7f0ac61d);
                } else {
                    tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = 0;
                }
                callResult.value = tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            CustomizedUISeekBar customizedUISeekBar = (CustomizedUISeekBar) callScope.getCallResult().value;
            if (((Boolean) MainSeekBarDrawRegionAB.LIZ.getValue()).booleanValue() && customizedUISeekBar != null) {
                customizedUISeekBar.setTranslationZ(0.0f);
            }
            if (view != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4i__res_0x7f0ac61e);
                roundImageView = (RoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qer);
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ufd);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4i9_res_0x7f0ac61c);
            } else {
                linearLayout = null;
                roundImageView = null;
                viewGroup = null;
            }
            if (customizedUISeekBar != null && linearLayout != null) {
                this.e = new FeedVideoSeekBarControlDelegate(new C1671620tUb(customizedUISeekBar, linearLayout, roundImageView, viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
            }
            if (view == null) {
                EnsureManager.ensureNotReachHere("MPFDislikeComponent fragment view is null");
            } else {
                this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_e_res_0x7f0a12fd);
            }
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.0tkA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewTreeObserver viewTreeObserver;
                    final MPFDislikeComponent mPFDislikeComponent = this.a;
                    mPFDislikeComponent.getClass();
                    View viewLJIIJ = C2209831BUc.LJIIJ("PUBLISH");
                    if (viewLJIIJ != null && (viewTreeObserver = viewLJIIJ.getViewTreeObserver()) != null) {
                        if (IPadCommonServiceDelegate.INSTANCE.isPad() && ((Boolean) SeekBarLongPressPadFixAB.LIZ.getValue()).booleanValue() && !mPFDislikeComponent.k) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0tk9
                                @Override // android.view.ViewTreeObserver.OnDrawListener
                                public final void onDraw() {
                                    Integer numValueOf;
                                    View viewLJIIIIZZ = C2209831BUc.LJIIIIZZ();
                                    if (viewLJIIIIZZ != null) {
                                        numValueOf = Integer.valueOf(viewLJIIIIZZ.getWidth());
                                    } else {
                                        numValueOf = null;
                                    }
                                    if (Intrinsics.areEqual(numValueOf, mPFDislikeComponent.h)) {
                                        return;
                                    }
                                    mPFDislikeComponent.LLFZ();
                                }
                            });
                            mPFDislikeComponent.k = true;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0tkB
                            @Override // android.view.ViewTreeObserver.OnPreDrawListener
                            public final boolean onPreDraw() {
                                ViewTreeObserver viewTreeObserver2;
                                mPFDislikeComponent.LLFZ();
                                View viewLJIIJ2 = C2209831BUc.LJIIJ("PUBLISH");
                                if (viewLJIIJ2 != null && (viewTreeObserver2 = viewLJIIJ2.getViewTreeObserver()) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                                }
                                OnPreDrawLancet.cancelCount = 0;
                                return true;
                            }
                        });
                    }
                }
            }, "bottom_tab");
            C1318760kJT c1318760kJT = this.d;
            if (c1318760kJT != null) {
                c1318760kJT.al1("ENTER_DISLIKE_MODE", new AObserverS263S0100000_33(this, NitaOptAB.OPEN_ALL), false);
            }
            EventBusWrapper.register(this);
            return;
        }
        if (i == 103) {
            EventBusWrapper.unregister(this);
            if (ABManager.getInstance().getBooleanValue(true, "seekbar_memory_leak_opt", 31744, true) && (feedVideoSeekBarControlDelegate = this.e) != null) {
                feedVideoSeekBarControlDelegate.LIZIZ();
            }
        }
    }
}

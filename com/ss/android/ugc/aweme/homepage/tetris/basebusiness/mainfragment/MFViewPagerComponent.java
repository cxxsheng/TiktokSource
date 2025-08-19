package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC21633419ej;
import X.C039G;
import X.C0O4K;
import X.C1100704Cc;
import X.C1147690frY;
import X.C1299990jpC;
import X.C18DZ;
import X.C1B2O;
import X.C1BNR;
import X.C1BQP;
import X.C1BRN;
import X.C1BRP;
import X.C1BS2;
import X.C1BTA;
import X.C1BTG;
import X.C21626919dg;
import X.C21647919h4;
import X.C2208361BOl;
import X.C2208461BOv;
import X.C2208691BPs;
import X.C2209101BRh;
import X.C2209121BRj;
import X.C2209211BRs;
import X.C2209221BRt;
import X.C2397141Ilx;
import X.C788130Up6;
import X.InterfaceC1009270cGI;
import X.InterfaceC1109200erT;
import X.InterfaceC1109440err;
import X.InterfaceC1147250fqq;
import X.InterfaceC1660210tCC;
import X.InterfaceC1676770tcu;
import X.InterfaceC21633519ek;
import X.InterfaceC2209201BRr;
import X.InterfaceC2209461BSr;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.SmartSlideOpt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.experiment.HpTopTabFragLoadCheck;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFViewPagerComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MFViewPagerComponent extends ViewBaseComponent<ViewModel> implements C1BS2, IMFPageAbility {
    public static final /* synthetic */ Collection p;
    public C1299990jpC j;
    public C1BRN k;
    public FlippableViewPager l;

    /* renamed from: m, reason: collision with root package name */
    public C2209121BRj f10395m;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(339));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 287));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 285));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 810));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 286));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 287));
    public final MutableLiveData<SparseArray<Fragment>> n = new MutableLiveData<>();
    public final C2209101BRh o = new InterfaceC2209461BSr() { // from class: X.1BRh
        @Override // X.InterfaceC2209461BSr
        public final String zg() {
            return null;
        }

        @Override // X.InterfaceC2209461BSr
        public final boolean Da(Bundle args, String to) {
            int tabPosition;
            Intrinsics.checkNotNullParameter(to, "to");
            Intrinsics.checkNotNullParameter(args, "args");
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (iMFPageAbility != null) {
                tabPosition = iMFPageAbility.vU();
            } else {
                tabPosition = 1;
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                C2208691BPs.LIZ.getClass();
                String strLIZLLL = C2208691BPs.LIZLLL(to);
                Intrinsics.checkNotNull(strLIZLLL);
                tabPosition = topTabAbility.getTabPosition(strLIZLLL);
            }
            return V6(tabPosition, args);
        }

        /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlin.Unit] */
        @Override // X.InterfaceC2209461BSr
        public final boolean V6(int i, Bundle args) throws Resources.NotFoundException {
            String strEd;
            InterfaceC2209201BRr interfaceC2209201BRrUE;
            Intrinsics.checkNotNullParameter(args, "args");
            if (i < 0) {
                IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                if (iMFPageAbility != null) {
                    i = iMFPageAbility.vU();
                } else {
                    i = 1;
                }
            }
            if (this.a.l == null) {
                return false;
            }
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            C1BS2 iMFViewPagerAbility = ezHomePage.getIMFViewPagerAbility();
            if (iMFViewPagerAbility == null || (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) == null || (strEd = interfaceC2209201BRrUE.Ed(i)) == null) {
                strEd = "";
            }
            if (strEd.length() > 0 && !C1BNC.LIZ(args, strEd)) {
                C1BN2.LIZIZ.LIZ("MFViewPagerComponent", "TabGatewayManager return false");
                return false;
            }
            boolean z = args.getBoolean("smoothScroll", false);
            if (args.getBoolean("checkShowing", false)) {
                FlippableViewPager flippableViewPager = this.a.l;
                Intrinsics.checkNotNull(flippableViewPager);
                if (flippableViewPager.getCurrentItem() == i) {
                    return false;
                }
                C1BSW iMainFragmentPageStateAbility = ezHomePage.getIMainFragmentPageStateAbility();
                if (iMainFragmentPageStateAbility != null) {
                    iMainFragmentPageStateAbility.handlePageStop(true);
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        topTabAbility.setTabEnterMethod(1, i);
                    }
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                FlippableViewPager flippableViewPager2 = this.a.l;
                Intrinsics.checkNotNull(flippableViewPager2);
                flippableViewPager2.LJJJ(i, z);
                return true;
            }
            if (z) {
                FlippableViewPager flippableViewPager3 = this.a.l;
                Intrinsics.checkNotNull(flippableViewPager3);
                flippableViewPager3.LJJJ(i, true);
                return true;
            }
            FlippableViewPager flippableViewPager4 = this.a.l;
            Intrinsics.checkNotNull(flippableViewPager4);
            flippableViewPager4.LJJJ(i, false);
            return true;
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        p = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(203, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(204, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), p);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFViewPagerComponent";
    }

    @Override // X.C1BS2
    public final MutableLiveData<SparseArray<Fragment>> BM0() {
        return this.n;
    }

    @Override // X.C1BS2
    public final PagerAdapter S4() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final Fragment Dq0() {
        return Xo0(true);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean Fk1() {
        return LLIILII(34);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean G01() {
        return LLIILII(1);
    }

    @Override // X.C1BS2
    public final boolean I40() {
        if (this.k != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean Nx0() {
        return LLIILII(37);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean Td1() {
        return LLIILII(31);
    }

    @Override // X.C1BS2
    public final InterfaceC2209201BRr UE() {
        C1BRN c1brn = this.k;
        if (!(c1brn instanceof InterfaceC2209201BRr)) {
            return null;
        }
        return c1brn;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean W70() {
        return LLIILII(52);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final int XP0() {
        return EM0(true);
    }

    @Override // X.C1BS2
    public final boolean ah1() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final int d61() {
        return LLIIJLIL(1, -1, true);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean gV() {
        return LLIILII(64);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean ju0() {
        return LLIILII(49);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean onFeedPage() {
        return HE(true);
    }

    @Override // X.C1BS2
    public final void requestLayout() {
        FlippableViewPager flippableViewPager = this.l;
        if (flippableViewPager != null) {
            flippableViewPager.requestLayout();
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean vu0() {
        return LLIILII(46);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean wu0() {
        return LLIILII(72);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean z70() {
        return LLIILII(7);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean zS() {
        return LLIILII(44);
    }

    public final AbsFragment LLIIIZ() {
        return (AbsFragment) this.e.getValue();
    }

    public final C18DZ LLIIJI() {
        return (C18DZ) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final int SJ() {
        if (LLIIJI() == null) {
            return 0;
        }
        return LLIIJI().a;
    }

    @Override // X.C1BS2
    public final int U30() {
        FlippableViewPager flippableViewPager = this.l;
        if (flippableViewPager != null) {
            return flippableViewPager.getCurrentItem();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final Aweme getAweme() {
        ActivityResultCaller activityResultCallerLLIIIZ = LLIIIZ();
        Intrinsics.checkNotNull(activityResultCallerLLIIIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.ability.IMainFragmentAbility");
        return ((InterfaceC1676770tcu) activityResultCallerLLIIIZ).getCurrentAweme();
    }

    @Override // X.C1BS2
    public final int getCount() {
        C1BRN c1brn = this.k;
        if (c1brn != null) {
            return c1brn.d.length;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean F80() {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        return Intrinsics.areEqual(strCurrentShowTab, "homepage_groupon");
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final Fragment Pc1() {
        try {
            C1BRN c1brn = this.k;
            Intrinsics.checkNotNull(c1brn, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
            return c1brn.Hd(LLIIJI().a);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.bas8.mai6.mf", "gcufin3frinmaitab", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final Fragment fA0() {
        int currentItem;
        C1BRN c1brn = this.k;
        if (!(c1brn instanceof InterfaceC2209201BRr) || c1brn == null) {
            return null;
        }
        FlippableViewPager flippableViewPager = this.l;
        if (flippableViewPager != null) {
            currentItem = flippableViewPager.getCurrentItem();
        } else {
            currentItem = LLIIJI().a;
        }
        return c1brn.Hd(currentItem);
    }

    @Override // X.C1BS2
    public final FlippableViewPager getViewPager() {
        FlippableViewPager flippableViewPager;
        if (this.l == null) {
            View view = LLIIIZ().getView();
            if (view != null) {
                flippableViewPager = (FlippableViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
            } else {
                flippableViewPager = null;
            }
            this.l = flippableViewPager;
        }
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean mM() {
        Fragment fragmentLIZ = C2209211BRs.LIZ(getActivity()).d.LIZ("HOME");
        if (fragmentLIZ != null) {
            return C2397141Ilx.LIZIZ.LJJJJ(fragmentLIZ);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final String rL0() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        if (C2208461BOv.LIZIZ().LIZLLL().contains("homepage_hot_container")) {
            C2208691BPs.LIZ.getClass();
            return C2208691BPs.LJ("homepage_hot_container");
        }
        Object obj = ((HashMap) InterfaceC1147250fqq.LIZ).get(0);
        Intrinsics.checkNotNull(obj);
        return (String) obj;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final int vU() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        if (C2208461BOv.LIZIZ().LIZLLL().contains("homepage_hot_container")) {
            C2208691BPs.LIZ.getClass();
            return LLIIJLIL(C2208691BPs.LIZIZ("homepage_hot_container"), 1, false);
        }
        return LLIIJLIL(0, 1, true);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final String D10() {
        String eventType;
        String eventType2;
        IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
        FragmentActivity activity = getActivity();
        companion.getClass();
        ActivityResultCaller activityResultCallerLIZ = IMFPageAbility.Companion.LIZ(activity);
        if (activityResultCallerLIZ == null && this.f.getValue() != null) {
            String eventType3 = ((C21626919dg) this.f.getValue()).getEventType();
            if (eventType3 == null) {
                return "";
            }
            return eventType3;
        }
        if (activityResultCallerLIZ instanceof InterfaceC1009270cGI) {
            activityResultCallerLIZ = ((InterfaceC1009270cGI) activityResultCallerLIZ).getFragment();
        }
        if (!(activityResultCallerLIZ instanceof C1B2O)) {
            eventType = "";
        } else {
            eventType = ((C1B2O) activityResultCallerLIZ).getEventType();
        }
        if (Intrinsics.areEqual("nearby", eventType)) {
            return "homepage_fresh";
        }
        if (eventType != null) {
            return eventType;
        }
        if (this.f.getValue() == null || (eventType2 = ((C21626919dg) this.f.getValue()).getEventType()) == null) {
            return "";
        }
        return eventType2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    @Override // X.C1BS2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z1() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.base.ui.FlippableViewPager r0 = r7.l
            if (r0 != 0) goto L5
            return
        L5:
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            if (r0 == 0) goto L13
            java.lang.String r2 = r0.D10()
            if (r2 != 0) goto L15
        L13:
            java.lang.String r2 = ""
        L15:
            com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r3 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r6 = r3.getPinchViewModel(r0, r2)
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.businessService()
            boolean r0 = r0.isGuestMode()
            r5 = 1
            r4 = 0
            if (r0 != 0) goto L59
            boolean r0 = com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()
            if (r0 == 0) goto L59
            kotlin.Lazy r0 = r7.h
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto La2
            kotlin.Lazy r0 = r7.h
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r1 = (com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager) r1
            r0 = 1
            boolean r0 = r1.isSwipeUpGuideShowing(r0)
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.ability.IMFPageAbility$Companion r1 = com.ss.android.ugc.aweme.ability.IMFPageAbility.LLZ
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            r1.getClass()
            androidx.fragment.app.Fragment r0 = com.ss.android.ugc.aweme.ability.IMFPageAbility.Companion.LIZ(r0)
            boolean r0 = r0 instanceof X.InterfaceC1676750tcs
            if (r0 == 0) goto La2
        L59:
            r1 = 0
        L5a:
            com.ss.android.ugc.aweme.base.ui.FlippableViewPager r0 = r7.l
            if (r0 == 0) goto L61
            r0.LJJJJI(r1)
        L61:
            com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy r0 = com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy.INSTANCE
            boolean r0 = r0.isLeftSideBarPageInMain()
            if (r0 == 0) goto L93
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            boolean r0 = r3.isPinchStableView(r0, r2)
            if (r0 != 0) goto L7f
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r1 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            boolean r0 = r1.isSlidesGalleryMode(r0, r2)
            if (r0 == 0) goto L80
        L7f:
            r4 = 1
        L80:
            kotlin.Lazy r0 = r7.f
            java.lang.Object r0 = r0.getValue()
            X.19dg r0 = (X.C21626919dg) r0
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.r
            r0 = r4 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.setValue(r0)
        L93:
            X.118y r0 = X.C194953118y.a
            r0.getClass()
            boolean r0 = X.C194953118y.b
            if (r0 == 0) goto Ld8
            com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager r0 = com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager.a
            r0.LIZJ()
            return
        La2:
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            boolean r0 = r3.isPinchStableView(r0, r2)
            if (r0 != 0) goto L59
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r1 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            androidx.fragment.app.FragmentActivity r0 = r7.getActivity()
            boolean r0 = r1.isSlidesGalleryMode(r0, r2)
            if (r0 != 0) goto L59
            if (r6 == 0) goto Lc0
            boolean r0 = r6.XA0()
            if (r0 != 0) goto L59
        Lc0:
            X.0tR7 r0 = r3.getSpeedService()
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L59
            java.lang.String r0 = "homepage_square"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Ld6
            boolean r0 = com.ss.android.ugc.aweme.c2feed.helper.C2FrameworkHelper.LIZIZ
            if (r0 != 0) goto L59
        Ld6:
            r1 = 1
            goto L5a
        Ld8:
            X.C194953118y.b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFViewPagerComponent.Z1():void");
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final Fragment cq0(int i) {
        return LLIIIL(i, true);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final int iY(int i) {
        return gc1(i, true);
    }

    @Override // X.C1BS2
    public final void m90(boolean z) {
        FlippableViewPager flippableViewPager = this.l;
        if (flippableViewPager != null) {
            flippableViewPager.LJJJJI(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final Fragment Xo0(boolean z) {
        Fragment fragmentLLIIIL = LLIIIL(LLIIJI().a, z);
        if (z && (fragmentLLIIIL instanceof InterfaceC1109200erT)) {
            return ((InterfaceC1109440err) fragmentLLIIIL).getCurrentFragment();
        }
        return fragmentLLIIIL;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final Fragment v71(int i) {
        try {
            C1BRN c1brn = this.k;
            Intrinsics.checkNotNull(c1brn, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
            return c1brn.Hd(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.bas8.mai6.mf", "gfin3frinmaitab", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final int EM0(boolean z) {
        String strCurrentShowTab;
        try {
            C1BRN c1brn = this.k;
            Intrinsics.checkNotNull(c1brn, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
            int pageType = c1brn.getPageType(LLIIJI().a);
            if (z && pageType == C1BTA.LIZIZ.LJIJI("homepage_hot_container")) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab(true);
                } else {
                    strCurrentShowTab = null;
                }
                return C1BNR.LIZ(strCurrentShowTab);
            }
            return pageType;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.bas8.mai6.mf", "gcupagty", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final Fragment Ke1(int i) {
        try {
            C1BRN c1brn = this.k;
            Intrinsics.checkNotNull(c1brn, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
            Fragment fragmentCd = c1brn.Cd(i);
            if (fragmentCd instanceof InterfaceC1109200erT) {
                return ((InterfaceC1109440err) fragmentCd).getCurrentFragment();
            }
            return fragmentCd;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.bas8.mai6.mf", "glasfrinmaitabblasty", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean HE(boolean z) {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        String strCurrentShowTab = null;
        if (C2208461BOv.LIZIZ().LIZLLL().contains("homepage_hot_container")) {
            if (z) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab(true);
                }
                return Intrinsics.areEqual(strCurrentShowTab, "homepage_hot");
            }
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                strCurrentShowTab = topTabAbility2.currentShowTab();
            }
            return Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container");
        }
        if (C2208461BOv.LIZIZ().LIZLLL().contains("homepage_square")) {
            ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
            if (topTabAbility3 != null) {
                strCurrentShowTab = topTabAbility3.currentShowTab(true);
            }
            if (z) {
                return Intrinsics.areEqual(strCurrentShowTab, "homepage_hot");
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot") || Intrinsics.areEqual(strCurrentShowTab, "homepage_square")) {
                return true;
            }
            return false;
        }
        return LLIILII(0);
    }

    public final boolean LLIILII(int i) {
        InterfaceC1009270cGI interfaceC1009270cGI;
        if (i != 0 && i != 1 && i != 22 && i != 44 && i != 37 && i != 50 && i != 53 && i != 54 && i != 57 && i != 55 && i != 63 && i != 72 && i != 52 && i != 74) {
            if (i == 64) {
                String strLIZJ = C2209211BRs.LIZ(getActivity()).d.LIZJ("HOME");
                if (strLIZJ == null) {
                    return false;
                }
                if (!Intrinsics.areEqual(strLIZJ, ((HashMap) InterfaceC1147250fqq.LIZ).get(Integer.valueOf(i)))) {
                    return false;
                }
                return true;
            }
            if (i != 49 && i != 51 && i != 61 && i != 62) {
                C1BTA c1bta = C1BTA.LIZIZ;
                if (i != c1bta.LJIJI("homepage_pad_kids_v2") && i != c1bta.LJIJI("homepage_playlet_stream") && i != c1bta.LJIJI("homepage_mediumvideo_feed")) {
                    if ((i != 7 && i != 35 && i != 39 && i != 31 && i != 34 && i != 46) || this.k == null) {
                        return false;
                    }
                    int iGc1 = gc1(LLIIJI().a, true);
                    if (iGc1 == i) {
                        return true;
                    }
                    if (iGc1 != 30) {
                        return false;
                    }
                    ActivityResultCaller activityResultCallerLLIIIL = LLIIIL(LLIIJI().a, true);
                    if (!(activityResultCallerLLIIIL instanceof InterfaceC1009270cGI) || (interfaceC1009270cGI = (InterfaceC1009270cGI) activityResultCallerLLIIIL) == null || interfaceC1009270cGI.j6() != i) {
                        return false;
                    }
                    return true;
                }
            }
            if (this.k == null || gc1(LLIIJI().a, true) != i) {
                return false;
            }
            return true;
        }
        String strLIZJ2 = C2209211BRs.LIZ(getActivity()).d.LIZJ("HOME");
        if (strLIZJ2 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(strLIZJ2, ((HashMap) InterfaceC1147250fqq.LIZ).get(Integer.valueOf(i)))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final int cI0(int i, int i2) {
        return LLIIJLIL(i, i2, true);
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final void Vq0(final String channelName, final TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        FlippableViewPager flippableViewPager = this.l;
        if (flippableViewPager != null) {
            TimonTransmit.android_view_View_post(flippableViewPager, new Runnable() { // from class: X.1BRf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18DZ c18dzLLIIJI = this.a.LLIIJI();
                    String str = channelName;
                    c18dzLLIIJI.c = str;
                    if (this.a.k != null && !TextUtils.isEmpty(str)) {
                        Integer num = (Integer) ((HashMap) C1BQM.LIZIZ).get(channelName);
                        C1BRN c1brn = this.a.k;
                        Intrinsics.checkNotNull(c1brn);
                        int length = c1brn.d.length;
                        for (int i = 0; i < length; i++) {
                            if ((num != null && this.a.gc1(i, true) == num.intValue()) || (Intrinsics.areEqual("douyin_mall", channelName) && this.a.gc1(i, true) == 37)) {
                                FlippableViewPager flippableViewPager2 = this.a.l;
                                if (flippableViewPager2 != null) {
                                    Intrinsics.checkNotNull(flippableViewPager2);
                                    if (flippableViewPager2.getCurrentItem() != i) {
                                        Bundle bundle = new Bundle();
                                        bundle.putBoolean("checkShowing", true);
                                        C1BQP.LJI(routeConfig, bundle);
                                        C2209211BRs.LIZ(this.a.getActivity()).e.LIZIZ(i, bundle);
                                        if (Intrinsics.areEqual("douyin_mall", channelName) && this.a.gc1(i, true) == 37) {
                                            this.a.LLIIJI().c = null;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Fragment LLIIIL(int i, boolean z) {
        try {
            C1BRN c1brn = this.k;
            Intrinsics.checkNotNull(c1brn, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
            Fragment fragment = c1brn.getFragment(i);
            if (z && (fragment instanceof InterfaceC1109200erT)) {
                return ((InterfaceC1109440err) fragment).getCurrentFragment();
            }
            return fragment;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.bas8.mai6.mf", "gfrinmaitab", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final int gc1(int i, boolean z) {
        String tabId;
        try {
            C1BRN c1brn = this.k;
            Intrinsics.checkNotNull(c1brn, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
            int pageType = c1brn.getPageType(i);
            if (z && pageType == C1BTA.LIZIZ.LJIJI("homepage_hot_container")) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    tabId = topTabAbility.getTabId(i);
                } else {
                    tabId = null;
                }
                return C1BNR.LIZ(tabId);
            }
            return pageType;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.bas8.mai6.mf", "gpagtyinmaitab", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final void Wa0(String tabId, TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        if (this.k != null && ((IActivityTopicTabService) this.d.getValue()).LIZLLL(tabId)) {
            if (LLIIJI() != null && LLIIJI().f != null) {
                C18DZ c18dzLLIIJI = LLIIJI();
                Bundle bundle = LLIIJI().f;
                Intrinsics.checkNotNull(bundle);
                c18dzLLIIJI.g = bundle.getString("enter_from");
                LLIIJI().f = null;
            }
            C2208691BPs.LIZ.getClass();
            Xx(routeConfig, C2208691BPs.LJ(tabId));
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IMFPageAbility
    public final boolean Xx(TabRouteConfig routeConfig, String str) {
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        C1BRN c1brn = this.k;
        boolean z = true;
        if (c1brn == null) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("jumpToTab:");
            sb.append(str);
            sb.append(" failed by pager:");
            if (this.k != null) {
                z = false;
            }
            sb.append(z);
            c1btg.LIZ("MFViewPagerComponent", StringBuilderCache.release(sb));
            return false;
        }
        Intrinsics.checkNotNull(c1brn);
        int length = c1brn.d.length;
        for (int i = 0; i < length; i++) {
            if (gc1(i, false) == C1147690frY.LIZ(str)) {
                FlippableViewPager flippableViewPager = this.l;
                if (flippableViewPager != null) {
                    Intrinsics.checkNotNull(flippableViewPager);
                    if (flippableViewPager.getCurrentItem() != i) {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("checkShowing", true);
                        bundle.putBoolean("smoothScroll", false);
                        C1BQP.LJI(routeConfig, bundle);
                        boolean zLIZIZ = C2209211BRs.LIZ(getActivity()).e.LIZIZ(i, bundle);
                        C1BTG c1btg2 = C1BTG.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("jumpTo:");
                        sb2.append(str);
                        sb2.append(" smooth:");
                        sb2.append(false);
                        sb2.append(", switch result:");
                        sb2.append(zLIZIZ);
                        c1btg2.LIZLLL("MFViewPagerComponent", StringBuilderCache.release(sb2));
                        return zLIZIZ;
                    }
                }
                C1BTG c1btg3 = C1BTG.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("jumpTo:");
                sb3.append(str);
                sb3.append(" smooth:");
                sb3.append(false);
                sb3.append(", already in.");
                c1btg3.LIZLLL("MFViewPagerComponent", StringBuilderCache.release(sb3));
                return true;
            }
            C1BTG c1btg4 = C1BTG.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("jumpTo:");
            sb4.append(str);
            sb4.append(" failed by not exist tab.");
            c1btg4.LIZ("MFViewPagerComponent", StringBuilderCache.release(sb4));
        }
        return false;
    }

    public final int LLIIJLIL(int i, int i2, boolean z) {
        C1BRN c1brn;
        if (LLIIIZ().isViewValid() && (c1brn = this.k) != null) {
            int length = c1brn.d.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (gc1(i3, z) == i) {
                    return i3;
                }
            }
        }
        return i2;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.1BRQ] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.1BRR] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        FlippableViewPager flippableViewPager;
        FlippableViewPager flippableViewPager2;
        FlippableViewPager flippableViewPager3;
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.j = (C1299990jpC) ViewModelProviders.of(activity, new ViewModelProvider.Factory() { // from class: X.0jpB
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new C1299990jpC();
                }
            }).get(C1299990jpC.class);
            return;
        }
        if (i == 202) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            LifecycleOwner viewLifecycleOwner = LLIIIZ().getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c788130Up6.getClass();
            C788130Up6.LJ(C1BS2.class, this, viewLifecycleOwner);
            FragmentActivity activity2 = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(IMFPageAbility.class, this, activity2);
            return;
        }
        FlippableViewPager flippableViewPager4 = null;
        if (i == 203) {
            View view = LLIIIZ().getView();
            if (view != null) {
                flippableViewPager4 = (FlippableViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
            }
            this.l = flippableViewPager4;
            final AbsFragment fragment = LLIIIZ();
            final ?? r5 = new C1BRP() { // from class: X.1BRR
                @Override // X.C1BRP
                public final void LIZ(SparseArray<Fragment> fragments) {
                    Intrinsics.checkNotNullParameter(fragments, "fragments");
                    this.LIZ.n.setValue(fragments);
                }
            };
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Context context = fragment.getContext();
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            ?? r1 = new C1BRP() { // from class: X.1BRQ
                @Override // X.C1BRP
                public final void LIZ(SparseArray<Fragment> fragments) {
                    Intrinsics.checkNotNullParameter(fragments, "fragments");
                    C1BRP c1brp = r5;
                    if (c1brp != null) {
                        c1brp.LIZ(fragments);
                    }
                }
            };
            List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
            this.k = new C1BRN(fragment, context, childFragmentManager, r1);
            FragmentActivity activity3 = fragment.getActivity();
            Intrinsics.checkNotNull(activity3);
            C2209101BRh c2209101BRh = this.o;
            C2209221BRt c2209221BRtLIZ = C2209211BRs.LIZ(activity3);
            c2209221BRtLIZ.g.LJ("HOME", c2209101BRh);
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindSwitcher tetrisPage:");
            sb.append(c2209221BRtLIZ.hashCode());
            sb.append(" tabSwitcher:");
            sb.append(c2209101BRh.hashCode());
            sb.append(" activity:");
            sb.append(activity3.hashCode());
            c1btg.LIZLLL("MFViewPagerComponent", StringBuilderCache.release(sb));
            FlippableViewPager flippableViewPager5 = this.l;
            C1BRN c1brn = this.k;
            Intrinsics.checkNotNull(c1brn);
            C21647919h4.LIZ(fragment, flippableViewPager5, c1brn);
            FlippableViewPager flippableViewPager6 = this.l;
            if (flippableViewPager6 != null) {
                flippableViewPager6.LIZJ(new InterfaceC1660210tCC() { // from class: X.0tlo
                    @Override // X.InterfaceC1660210tCC
                    public final String getListenerId() {
                        return "MFViewPagerComponent#initInteractionDataStream";
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i2) {
                        ((AbstractC21633419ej) this.a.i.getValue()).l.setValue(Integer.valueOf(i2));
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i2) {
                        MutableLiveData<Integer> mutableLiveData;
                        C1BTG c1btg2 = C1BTG.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onPageSelected position:");
                        sb2.append(i2);
                        c1btg2.LIZLLL("MFViewPagerComponent", StringBuilderCache.release(sb2));
                        C1299990jpC c1299990jpC = this.a.j;
                        if (c1299990jpC != null && (mutableLiveData = c1299990jpC.a) != null) {
                            mutableLiveData.setValue(Integer.valueOf(i2));
                        }
                        FragmentActivity activity4 = fragment.getActivity();
                        Intrinsics.checkNotNull(activity4);
                        C2209371BSi.LJ(C2209211BRs.LIZ(activity4).f, "HOME", i2);
                        ((AbstractC21633419ej) this.a.i.getValue()).f4537m.setValue(Integer.valueOf(i2));
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i2, float f, int i3) {
                        ((AbstractC21633419ej) this.a.i.getValue()).k.setValue(new Triple<>(Integer.valueOf(i2), Float.valueOf(f), Integer.valueOf(i3)));
                    }
                });
            }
            AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) this.i.getValue();
            InterfaceC21633519ek interfaceC21633519ek = new InterfaceC21633519ek() { // from class: X.1BRg
                @Override // X.InterfaceC21633519ek
                public final int LIZ(int i2) {
                    C1BRN c1brn2 = this.LIZ.k;
                    if ((c1brn2 instanceof InterfaceC2209201BRr) && c1brn2 != null) {
                        return c1brn2.getPageType(i2);
                    }
                    return 0;
                }
            };
            abstractC21633419ej.getClass();
            abstractC21633419ej.n = interfaceC21633519ek;
            FlippableViewPager flippableViewPager7 = this.l;
            if (flippableViewPager7 != null) {
                Intrinsics.checkNotNull(flippableViewPager7);
                flippableViewPager7.c = true;
                FlippableViewPager flippableViewPager8 = this.l;
                Intrinsics.checkNotNull(flippableViewPager8);
                flippableViewPager8.LIZJ(new InterfaceC1660210tCC() { // from class: X.0tlp
                    @Override // X.InterfaceC1660210tCC
                    public final String getListenerId() {
                        return "MFViewPagerComponent#updatePaging";
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i2, float f, int i3) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i2) {
                        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
                        if (iMFViewPagerAbility != null) {
                            iMFViewPagerAbility.Z1();
                        }
                    }
                });
                FlippableViewPager flippableViewPager9 = this.l;
                Intrinsics.checkNotNull(flippableViewPager9);
                flippableViewPager9.LIZJ(new InterfaceC1660210tCC() { // from class: X.1BRi
                    @Override // X.InterfaceC1660210tCC
                    public final String getListenerId() {
                        return "MFViewPagerComponent#DraggingAngel";
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i2, float f, int i3) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i2) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i2) {
                        InterfaceC2209201BRr interfaceC2209201BRrUE;
                        InterfaceC2209201BRr interfaceC2209201BRrUE2;
                        C1BS2 iMFViewPagerAbility;
                        InterfaceC2209201BRr interfaceC2209201BRrUE3;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 == 2 && (iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility()) != null && (interfaceC2209201BRrUE3 = iMFViewPagerAbility.UE()) != null) {
                                    FlippableViewPager flippableViewPager10 = this.a.l;
                                    Intrinsics.checkNotNull(flippableViewPager10);
                                    String strEd = interfaceC2209201BRrUE3.Ed(flippableViewPager10.getCurrentItem());
                                    if (strEd != null) {
                                        MFViewPagerComponent mFViewPagerComponent = this.a;
                                        int iLIZ = SmartSlideOpt.LIZ(strEd);
                                        FlippableViewPager flippableViewPager11 = mFViewPagerComponent.l;
                                        Intrinsics.checkNotNull(flippableViewPager11);
                                        flippableViewPager11.setMaxSettleDuration(iLIZ);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            C1BS2 iMFViewPagerAbility2 = EzHomePage.INSTANCE.getIMFViewPagerAbility();
                            if (iMFViewPagerAbility2 == null || (interfaceC2209201BRrUE2 = iMFViewPagerAbility2.UE()) == null) {
                                return;
                            }
                            interfaceC2209201BRrUE2.Jd(SystemClock.uptimeMillis());
                            return;
                        }
                        C1BS2 iMFViewPagerAbility3 = EzHomePage.INSTANCE.getIMFViewPagerAbility();
                        if (iMFViewPagerAbility3 == null || (interfaceC2209201BRrUE = iMFViewPagerAbility3.UE()) == null) {
                            return;
                        }
                        interfaceC2209201BRrUE.Jd(0L);
                    }
                });
            }
            if (((Boolean) HpTopTabFragLoadCheck.LIZ.getValue()).booleanValue()) {
                if (this.f10395m == null) {
                    this.f10395m = new C2209121BRj();
                }
                C2209121BRj c2209121BRj = this.f10395m;
                if (c2209121BRj != null && (flippableViewPager3 = this.l) != null) {
                    c2209121BRj.LIZ = new WeakReference<>(flippableViewPager3);
                    flippableViewPager3.setOnScrollAddLazyItemListener(c2209121BRj.LIZLLL);
                    flippableViewPager3.LIZJ(c2209121BRj.LJ);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 204) {
            this.k = null;
            C2209121BRj c2209121BRj2 = this.f10395m;
            if (c2209121BRj2 != null) {
                WeakReference<FlippableViewPager> weakReference = c2209121BRj2.LIZ;
                if (weakReference != null && (flippableViewPager2 = weakReference.get()) != null) {
                    if (flippableViewPager2.n4 == c2209121BRj2.LIZLLL) {
                        flippableViewPager2.n4 = null;
                    }
                }
                WeakReference<FlippableViewPager> weakReference2 = c2209121BRj2.LIZ;
                if (weakReference2 != null && (flippableViewPager = weakReference2.get()) != null) {
                    flippableViewPager.LJJIJLIJ(c2209121BRj2.LJ);
                }
            }
        }
    }
}

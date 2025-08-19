package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.AnonymousClass1415;
import X.C039G;
import X.C0O4K;
import X.C1328330kYu;
import X.C140P;
import X.C1690660tzJ;
import X.C1B2O;
import X.C1BNR;
import X.C20206013v5;
import X.C20206313v8;
import X.C20234513zg;
import X.C202375140k;
import X.C202380140p;
import X.C202382140r;
import X.InterfaceC20137713k4;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC927910a94;
import X.InterfaceC994480bsR;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.keva.Keva;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow.DonationStatusRecord;
import com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow.OftenWatchDonationProvider;
import com.ss.android.ugc.aweme.feed.double_column.experiment.DoubleColumnEntranceExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FollowPageLoadOpt;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageViewComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowAidCheckUIOptComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowAidTriggerPreloadComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedAidCacheRecallReportComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedDetectUpdateComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedGlobalUnwatchHandlerComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedPendantComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedPullToRefreshComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedRelocatedDetectedComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowLaunchInfoRecordComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowLiveConsumeComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageBcmComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageEnterOutComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageLastViewComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageLoadReporterComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPagePublishLandingComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.JXFollowPageWidgetGuideComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.childfragment.ChildFragmentVO;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.follow.double_column.FollowDoubleColumnGuideComponent;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.service.IHtsFollowFeedService;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXFollowWidgetInstallExp;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes36.dex */
public final class FollowPageFeedComponent extends AbsFollowPageViewComponent implements C140P {
    public static final /* synthetic */ Collection h;
    public C202380140p f;
    public C20206013v5 g;

    static {
        ArrayList arrayList = new ArrayList(7);
        h = arrayList;
        arrayList.add(new C0O4K(201, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(202, 0, FollowPageState.ON_HANDLE_PAGE_RESUME, false, "onHandlePageResume"));
        arrayList.add(new C0O4K(203, 0, FollowPageState.ON_HANDLE_RESUME_P, false, "onHandlePageResumeP"));
        arrayList.add(new C0O4K(204, 0, FollowPageState.ON_HANDLE_PAUSE_P, false, "onHandlePagePauseP"));
        arrayList.add(new C0O4K(205, 0, FollowPageState.ON_HANDLE_PAGE_STOP, false, "onHandlePageStop"));
        arrayList.add(new C0O4K(206, 0, FollowPageState.USER_VISIBLE_HINT, false, "onHandleUserVisibleHint"));
        arrayList.add(new C0O4K(207, 0, FollowPageState.ON_DESTROY, false, "onHandleDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowPageFeedComponent";
    }

    @Override // X.C140P
    public final C1B2O W81() {
        return LJIIZILJ();
    }

    @Override // X.C140P
    public final View I5() {
        C202380140p c202380140p = this.f;
        if (c202380140p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            c202380140p = null;
        }
        return c202380140p.I5();
    }

    public final C1B2O LJIIZILJ() {
        C202380140p c202380140p = this.f;
        if (c202380140p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            c202380140p = null;
        }
        return c202380140p.LIZ();
    }

    @Override // X.C140P
    public final View v8() {
        C202380140p c202380140p = this.f;
        if (c202380140p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            c202380140p = null;
        }
        return c202380140p.v8();
    }

    @Override // X.C140P
    public final Long Au0() {
        C1B2O c1b2oLJIIZILJ = LJIIZILJ();
        if (!(c1b2oLJIIZILJ instanceof C20234513zg) || c1b2oLJIIZILJ == null) {
            return null;
        }
        return Long.valueOf(c1b2oLJIIZILJ.c);
    }

    @Override // X.C140P
    public final Boolean LS0() {
        boolean z;
        C1B2O c1b2oLJIIZILJ = LJIIZILJ();
        if (c1b2oLJIIZILJ != null) {
            if (HtsFollowTwoColumnsAb.LIZ()) {
                z = false;
            } else {
                z = c1b2oLJIIZILJ instanceof C20234513zg;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    @Override // X.C140P
    public final String f1() {
        InterfaceC994480bsR interfaceC994480bsR;
        String strF1;
        ActivityResultCaller activityResultCallerLJIIZILJ = LJIIZILJ();
        if (activityResultCallerLJIIZILJ == null || !(activityResultCallerLJIIZILJ instanceof InterfaceC994480bsR) || (interfaceC994480bsR = (InterfaceC994480bsR) activityResultCallerLJIIZILJ) == null || (strF1 = interfaceC994480bsR.f1()) == null) {
            return "";
        }
        return strF1;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.13v5] */
    @Override // X.C140P
    public final InterfaceC20137713k4 gZ0() {
        if (this.g == null) {
            C1B2O c1b2oLJIIZILJ = LJIIZILJ();
            if (c1b2oLJIIZILJ instanceof C20234513zg) {
                final C20234513zg c20234513zg = (C20234513zg) c1b2oLJIIZILJ;
                this.g = new InterfaceC20137713k4(c20234513zg) { // from class: X.13v5
                    public final C20234513zg LIZ;
                    public final FollowFeedDataContextImpl LIZIZ;
                    public final C20205913v4 LIZJ;
                    public final C20206113v6 LIZLLL;
                    public final C20206213v7 LJ;

                    @Override // X.InterfaceC20137713k4
                    public final C20206213v7 LIZIZ() {
                        return this.LJ;
                    }

                    @Override // X.InterfaceC20137713k4
                    public final C20206113v6 LIZJ() {
                        return this.LIZLLL;
                    }

                    @Override // X.InterfaceC20137713k4
                    public final C20205913v4 LIZLLL() {
                        return this.LIZJ;
                    }

                    @Override // X.InterfaceC20137713k4
                    public final FollowFeedDataContextImpl getDataContext() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC20137713k4
                    public final DmtStatusView LIZ() {
                        DmtStatusView dmtStatusViewIV = this.LIZ.IV(true);
                        Intrinsics.checkNotNullExpressionValue(dmtStatusViewIV, "getStatusViewSafely(...)");
                        return dmtStatusViewIV;
                    }

                    @Override // X.InterfaceC20137713k4
                    public final C20234613zh getFeedContext() {
                        C20234613zh c20234613zhVV = this.LIZ.VV();
                        Intrinsics.checkNotNullExpressionValue(c20234613zhVV, "getFragmentPanel(...)");
                        return c20234613zhVV;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c20234513zg, "followFragment");
                        this.LIZ = c20234513zg;
                        this.LIZIZ = new FollowFeedDataContextImpl(c20234513zg);
                        this.LIZJ = new C20205913v4(c20234513zg);
                        this.LIZLLL = new C20206113v6(c20234513zg);
                        this.LJ = new C20206213v7(c20234513zg);
                    }
                };
            }
        }
        return this.g;
    }

    @Override // X.C140P
    public final boolean isViewValid() {
        Boolean boolValueOf;
        C1B2O c1b2oLJIIZILJ = LJIIZILJ();
        if (c1b2oLJIIZILJ != null && (boolValueOf = Boolean.valueOf(c1b2oLJIIZILJ.isViewValid())) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // X.C140P
    public final boolean nf(boolean z) {
        Boolean boolValueOf;
        C1B2O c1b2oLJIIZILJ = LJIIZILJ();
        if (c1b2oLJIIZILJ != null && (boolValueOf = Boolean.valueOf(c1b2oLJIIZILJ.nf(z))) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // X.C140P
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        InterfaceC202384140t interfaceC202384140t;
        C202380140p c202380140p = this.f;
        if (c202380140p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            c202380140p = null;
        }
        WeakReference<InterfaceC202449143g> weakReference = new WeakReference<>(interfaceC202449143g);
        c202380140p.getClass();
        c202380140p.a = weakReference;
        ActivityResultCaller activityResultCallerLJIIZILJ = LJIIZILJ();
        if (activityResultCallerLJIIZILJ != null && (activityResultCallerLJIIZILJ instanceof InterfaceC202384140t) && (interfaceC202384140t = (InterfaceC202384140t) activityResultCallerLJIIZILJ) != null) {
            interfaceC202384140t.Pf(interfaceC202449143g);
        }
    }

    @Override // X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C202380140p c202380140p = this.f;
        if (c202380140p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            c202380140p = null;
        }
        Fragment fragment = this.b;
        Intrinsics.checkNotNull(fragment);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.iza);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        Fragment fragment2 = this.b;
        Intrinsics.checkNotNull(fragment2);
        Bundle arguments = fragment2.getArguments();
        if (C1328330kYu.LIZIZ.LJ()) {
            i = 2;
        } else {
            i = 0;
        }
        c202380140p.getClass();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.getChildFragmentManager().registerFragmentLifecycleCallbacks(c202380140p.f, false);
        c202380140p.c = i;
        c202380140p.d = fragment;
        c202380140p.e = arguments;
        if (arguments == null && AnonymousClass1415.LIZ()) {
            Bundle bundle = new Bundle();
            bundle.putString("extra_tab_id", "homepage_follow");
            bundle.putInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", C1BNR.LIZ("homepage_follow"));
            bundle.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "homepage_follow");
            c202380140p.e = bundle;
        }
        ChildFragmentVO childFragmentVO = c202380140p.b.get(i);
        if (childFragmentVO != null) {
            Bundle arguments2 = childFragmentVO.LIZLLL().getArguments();
            if (arguments2 == null) {
                arguments2 = new Bundle();
            }
            Bundle bundle2 = c202380140p.e;
            if (bundle2 != null) {
                arguments2.putAll(bundle2);
            }
            childFragmentVO.LIZLLL().setArguments(arguments2);
            FragmentTransaction fragmentTransactionBeginTransaction = fragment.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.iza, childFragmentVO.LIZLLL(), Reflection.getOrCreateKotlinClass(childFragmentVO.LIZLLL().getClass()).getSimpleName());
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        throw new RuntimeException("initPos Fragment is not register !");
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILJJIL(Fragment fragment, Fragment root) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJIILJJIL(fragment, root);
        C202380140p c202380140p = new C202380140p();
        this.f = c202380140p;
        c202380140p.LIZLLL(0, new ChildFragmentVO() { // from class: X.140M
            @Override // com.ss.android.ugc.aweme.feed.pioneer.component.childfragment.ChildFragmentVO
            public final C202375140k LIZ() {
                C202375140k c202375140k;
                if (HtsFollowTwoColumnsAb.LIZ()) {
                    c202375140k = new C202375140k(new AbstractC20205613v1() { // from class: X.13jw
                        @Override // X.AbstractC20205613v1
                        public final void LIZ(Fragment fragment2) {
                            Intrinsics.checkNotNullParameter(fragment2, "fragment");
                            LIZJ(new FollowPagePublishLandingComponent());
                        }
                    });
                } else {
                    c202375140k = new C202375140k(new AbstractC20205613v1() { // from class: X.13jv
                        @Override // X.AbstractC20205613v1
                        public final void LIZ(Fragment fragment2) {
                            Intrinsics.checkNotNullParameter(fragment2, "fragment");
                            FollowPageLastViewComponent followPageLastViewComponent = new FollowPageLastViewComponent();
                            LIZJ(followPageLastViewComponent);
                            AbstractC20205613v1.LIZIZ(InterfaceC1400260mQv.class, followPageLastViewComponent, fragment2);
                            LIZJ(new FollowPagePublishLandingComponent());
                            LIZJ(new FollowFeedPendantComponent());
                            if (C20137313k0.LIZIZ) {
                                LIZJ(new FollowFeedGlobalUnwatchHandlerComponent());
                            }
                            Keva keva = ViewOnTouchListenerC1079020e4n.j;
                            if (C03AT.LIZ("homepage_follow") && (((Number) DoubleColumnEntranceExperiment.LIZ.getValue()).intValue() & 2) == 2 && !ComplianceServiceProvider.businessService().isGuestMode()) {
                                LIZJ(new FollowDoubleColumnGuideComponent());
                            }
                            if (C20136513js.LIZ) {
                                LIZJ(new FollowFeedDetectUpdateComponent());
                            }
                            LIZJ(new FollowLiveConsumeComponent());
                            if (((Boolean) FollowPageLoadOpt.LIZ.getValue()).booleanValue()) {
                                LIZJ(new FollowPageLoadReporterComponent());
                            }
                            LIZJ(new FollowFeedAidCacheRecallReportComponent());
                            if (C202377140m.LJIILIIL) {
                                LIZJ(new FollowAidCheckUIOptComponent());
                            }
                            if (C202377140m.LJIIIZ || C202377140m.LJIIJ) {
                                LIZJ(new FollowAidTriggerPreloadComponent());
                            }
                            if (C087100Eg.LIZ) {
                                LIZJ(new FollowFeedRelocatedDetectedComponent());
                            }
                            if (C3191015m.LIZ()) {
                                LIZJ(new FollowPageEnterOutComponent());
                            }
                            LIZJ(new FollowPageBcmComponent());
                            if (C1233890i6a.LIZ) {
                                LIZJ(new FollowLaunchInfoRecordComponent());
                            }
                            if (AnonymousClass1415.LIZ()) {
                                LIZJ(new FollowFeedPullToRefreshComponent());
                            }
                            if (JXFollowWidgetInstallExp.LIZ()) {
                                LIZJ(new JXFollowPageWidgetGuideComponent());
                            }
                        }
                    });
                }
                C1B2O c1b2oLIZLLL = LIZLLL();
                Fragment fragment2 = this.LIZJ.b;
                Intrinsics.checkNotNull(fragment2);
                c202375140k.LIZLLL(c1b2oLIZLLL, fragment2);
                return c202375140k;
            }

            @Override // com.ss.android.ugc.aweme.feed.pioneer.component.childfragment.ChildFragmentVO
            public final C1B2O LIZIZ() {
                if (HtsFollowTwoColumnsAb.LIZ()) {
                    Fragment fragmentLIZ = ((IHtsFollowFeedService) ServiceManager.get().getService(IHtsFollowFeedService.class)).LIZ();
                    Intrinsics.checkNotNull(fragmentLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.FeedFragment");
                    return (C1B2O) fragmentLIZ;
                }
                return new C20234513zg();
            }
        });
        if (C1328330kYu.LIZIZ.LJ()) {
            C202380140p c202380140p2 = this.f;
            if (c202380140p2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
                c202380140p2 = null;
            }
            c202380140p2.LIZLLL(2, new ChildFragmentVO() { // from class: X.140N
                @Override // com.ss.android.ugc.aweme.feed.pioneer.component.childfragment.ChildFragmentVO
                public final C1B2O LIZIZ() {
                    Fragment fragmentLIZLLL = C1328330kYu.LIZIZ.LIZLLL();
                    Intrinsics.checkNotNull(fragmentLIZLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.FeedFragment");
                    return (C1B2O) fragmentLIZLLL;
                }

                @Override // com.ss.android.ugc.aweme.feed.pioneer.component.childfragment.ChildFragmentVO
                public final C202375140k LIZ() {
                    C202375140k c202375140k = new C202375140k(new AbstractC20205613v1() { // from class: X.13v2
                        @Override // X.AbstractC20205613v1
                        public final void LIZ(Fragment fragment2) {
                            Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        }
                    });
                    C1B2O c1b2oLIZLLL = LIZLLL();
                    Fragment fragment2 = this.LIZJ.b;
                    Intrinsics.checkNotNull(fragment2);
                    c202375140k.LIZLLL(c1b2oLIZLLL, fragment2);
                    return c202375140k;
                }
            });
            AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.140o
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "FollowPageFeedComponent";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z, int i2, User user) {
                    if (i == 1) {
                        C202380140p c202380140p3 = this.a.f;
                        if (c202380140p3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
                            c202380140p3 = null;
                        }
                        int i3 = c202380140p3.c;
                        if (i3 != 0) {
                            C1B2O c1b2oLIZLLL = c202380140p3.b.get(i3).LIZLLL();
                            c1b2oLIZLLL.setUserVisibleHint(false);
                            C20206313v8 c20206313v8 = new C20206313v8(Boolean.FALSE, null, null, 6);
                            C202375140k c202375140kLIZJ = c202380140p3.LIZJ(c1b2oLIZLLL);
                            if (c202375140kLIZJ != null) {
                                c202375140kLIZJ.LIZ(FollowPageState.USER_VISIBLE_HINT, null, c20206313v8);
                            }
                            c202380140p3.c = 0;
                            C1B2O c1b2oLIZLLL2 = c202380140p3.b.get(0).LIZLLL();
                            Bundle arguments = c1b2oLIZLLL2.getArguments();
                            if (arguments == null) {
                                arguments = new Bundle();
                            }
                            arguments.putAll(c202380140p3.e);
                            c1b2oLIZLLL2.setArguments(arguments);
                            Fragment fragment2 = c202380140p3.d;
                            if (fragment2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentFragment");
                                fragment2 = null;
                            }
                            FragmentTransaction fragmentTransactionBeginTransaction = fragment2.getChildFragmentManager().beginTransaction();
                            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                            fragmentTransactionBeginTransaction.replace(R.id.iza, c1b2oLIZLLL2, Reflection.getOrCreateKotlinClass(c1b2oLIZLLL2.getClass()).getSimpleName());
                            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            c1b2oLIZLLL2.setUserVisibleHint(true);
                            C20206313v8 c20206313v82 = new C20206313v8(Boolean.TRUE, null, null, 6);
                            C202375140k c202375140kLIZJ2 = c202380140p3.LIZJ(c1b2oLIZLLL2);
                            if (c202375140kLIZJ2 != null) {
                                c202375140kLIZJ2.LIZ(FollowPageState.USER_VISIBLE_HINT, null, c20206313v82);
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        FragmentManager childFragmentManager;
        C202375140k c202375140kLIZJ;
        Boolean bool;
        C202375140k c202375140kLIZJ2;
        Boolean bool2;
        C202375140k c202375140kLIZJ3;
        C202375140k c202375140kLIZJ4;
        C202375140k c202375140kLIZJ5;
        Boolean bool3;
        MutableLiveData mutableLiveDataOB0;
        if (i == 201) {
            InterfaceC927910a94 interfaceC927910a94 = (InterfaceC927910a94) LJIIJ(InterfaceC927910a94.class);
            if (interfaceC927910a94 != null && (mutableLiveDataOB0 = interfaceC927910a94.oB0()) != null) {
                Fragment fragment = this.b;
                Intrinsics.checkNotNull(fragment);
                mutableLiveDataOB0.observe(fragment, new C202382140r(new ALambdaS924S0100000_40(this, 89)));
                return;
            }
            return;
        }
        C202380140p c202380140p = null;
        if (i == 202) {
            C1B2O c1b2oLJIIZILJ = LJIIZILJ();
            if (c1b2oLJIIZILJ != null && (c039g instanceof C20206313v8) && (bool3 = ((C20206313v8) c039g).LIZIZ) != null) {
                c1b2oLJIIZILJ.handlePageResume(bool3.booleanValue());
            }
            C202380140p c202380140p2 = this.f;
            if (c202380140p2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            } else {
                c202380140p = c202380140p2;
            }
            ChildFragmentVO childFragmentVOLIZIZ = c202380140p.LIZIZ();
            if (childFragmentVOLIZIZ != null && (c202375140kLIZJ5 = childFragmentVOLIZIZ.LIZJ()) != null) {
                c202375140kLIZJ5.LIZ(FollowPageState.ON_HANDLE_PAGE_RESUME, bundle, c039g);
            }
            OftenWatchDonationProvider oftenWatchDonationProvider = OftenWatchDonationProvider.LIZ;
            Task.callInBackground(new Callable() { // from class: X.0i7t
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Lazy lazy = DonationStatusRecord.LIZ;
                    ((Keva) DonationStatusRecord.LIZ.getValue()).storeLong("enter_follow_time", System.currentTimeMillis());
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (i == 203) {
            C1B2O c1b2oLJIIZILJ2 = LJIIZILJ();
            if (c1b2oLJIIZILJ2 != null && (c039g instanceof C20206313v8)) {
                C1690660tzJ c1690660tzJ = ((C20206313v8) c039g).LIZJ;
                boolean zPush = SceneContextTracker.push(c1b2oLJIIZILJ2, "handleResumeP", "fragment");
                c1b2oLJIIZILJ2.handleResumeP(c1690660tzJ);
                SceneContextTracker.pop(zPush);
            }
            C202380140p c202380140p3 = this.f;
            if (c202380140p3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            } else {
                c202380140p = c202380140p3;
            }
            ChildFragmentVO childFragmentVOLIZIZ2 = c202380140p.LIZIZ();
            if (childFragmentVOLIZIZ2 != null && (c202375140kLIZJ4 = childFragmentVOLIZIZ2.LIZJ()) != null) {
                c202375140kLIZJ4.LIZ(FollowPageState.ON_HANDLE_RESUME_P, bundle, c039g);
                return;
            }
            return;
        }
        if (i == 204) {
            C1B2O c1b2oLJIIZILJ3 = LJIIZILJ();
            if (c1b2oLJIIZILJ3 != null && (c039g instanceof C20206313v8)) {
                C1690660tzJ c1690660tzJ2 = ((C20206313v8) c039g).LIZJ;
                boolean zPush2 = SceneContextTracker.push(c1b2oLJIIZILJ3, "handlePauseP", "fragment");
                c1b2oLJIIZILJ3.handlePauseP(c1690660tzJ2);
                SceneContextTracker.pop(zPush2);
            }
            C202380140p c202380140p4 = this.f;
            if (c202380140p4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            } else {
                c202380140p = c202380140p4;
            }
            ChildFragmentVO childFragmentVOLIZIZ3 = c202380140p.LIZIZ();
            if (childFragmentVOLIZIZ3 != null && (c202375140kLIZJ3 = childFragmentVOLIZIZ3.LIZJ()) != null) {
                c202375140kLIZJ3.LIZ(FollowPageState.ON_HANDLE_PAUSE_P, bundle, c039g);
                return;
            }
            return;
        }
        if (i == 205) {
            C1B2O c1b2oLJIIZILJ4 = LJIIZILJ();
            if (c1b2oLJIIZILJ4 != null && (c039g instanceof C20206313v8) && (bool2 = ((C20206313v8) c039g).LIZIZ) != null) {
                c1b2oLJIIZILJ4.handlePageStop(bool2.booleanValue());
            }
            C202380140p c202380140p5 = this.f;
            if (c202380140p5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            } else {
                c202380140p = c202380140p5;
            }
            ChildFragmentVO childFragmentVOLIZIZ4 = c202380140p.LIZIZ();
            if (childFragmentVOLIZIZ4 != null && (c202375140kLIZJ2 = childFragmentVOLIZIZ4.LIZJ()) != null) {
                c202375140kLIZJ2.LIZ(FollowPageState.ON_HANDLE_PAGE_STOP, bundle, c039g);
                return;
            }
            return;
        }
        if (i == 206) {
            C1B2O c1b2oLJIIZILJ5 = LJIIZILJ();
            if (c1b2oLJIIZILJ5 != null && (c039g instanceof C20206313v8) && (bool = ((C20206313v8) c039g).LIZ) != null) {
                c1b2oLJIIZILJ5.setUserVisibleHint(bool.booleanValue());
            }
            C202380140p c202380140p6 = this.f;
            if (c202380140p6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
            } else {
                c202380140p = c202380140p6;
            }
            ChildFragmentVO childFragmentVOLIZIZ5 = c202380140p.LIZIZ();
            if (childFragmentVOLIZIZ5 != null && (c202375140kLIZJ = childFragmentVOLIZIZ5.LIZJ()) != null) {
                c202375140kLIZJ.LIZ(FollowPageState.USER_VISIBLE_HINT, bundle, c039g);
                return;
            }
            return;
        }
        if (i == 207) {
            C202380140p c202380140p7 = this.f;
            if (c202380140p7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChildFragmentManager");
                c202380140p7 = null;
            }
            Fragment fragment2 = this.b;
            c202380140p7.a = null;
            if (fragment2 != null && (childFragmentManager = fragment2.getChildFragmentManager()) != null) {
                childFragmentManager.unregisterFragmentLifecycleCallbacks(c202380140p7.f);
            }
        }
    }
}

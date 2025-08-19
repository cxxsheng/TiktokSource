package com.ss.android.ugc.aweme.profile.cardentry.service;

import X.C10PA;
import X.C10PI;
import X.C19274310Ly;
import X.C19282510Pc;
import X.C19408410pj;
import X.C19411410qD;
import X.InterfaceC19408910po;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.panda.utils.CollectBubblePosition;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CollectCardEventListener implements InterfaceC19408910po {
    public C19282510Pc a;
    public final Lazy b;

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj, CardReportEvent cardReportEvent) {
        return null;
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJ(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJI(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z) {
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView) {
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        C10PA c10pa = (C10PA) this.b.getValue();
        profileDotManager.getClass();
        ProfileDotManager.LLIIIZ("collect_tab_node", c10pa);
    }

    public CollectCardEventListener(WeakReference<IProfileCardEntryView> cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, (CollectCardEventListener) cardView, (WeakReference<IProfileCardEntryView>) 69));
        this.b = lazy;
        ProfileDotManager.a.LJJIJIIJIL("collect_tab_node", ProfileDotBusiness.COLLECT_TAB, (C10PA) lazy.getValue());
    }

    @Override // X.InterfaceC19408910po
    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        iProfileCardEntryView.LIZJ(c19408410pj);
    }

    @Override // X.InterfaceC19408910po
    public final void LIZ(IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2) {
        boolean z3;
        C10PI c10pi = C10PI.LIZ;
        if (z && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        CollectBubblePosition collectBubblePosition = CollectBubblePosition.PROFILE_COLLECT;
        c10pi.getClass();
        C10PI.LIZJ(z3, iProfileCardEntryView, collectBubblePosition);
    }

    @Override // X.InterfaceC19408910po
    public final boolean LJFF(C19408410pj c19408410pj, final IProfileCardEntryView iProfileCardEntryView, final FragmentActivity fragmentActivity) {
        String str;
        AmeSSActivity ameSSActivity;
        long jCurrentTimeMillis;
        String str2;
        IProfileCardEntryView.CardAppearance showingAreaAndStyle;
        int i;
        CardEntry cardEntry;
        IProfileCardEntryView.CardAppearance.CurrentPage currentPage = null;
        if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
            str = cardEntry.gotoUrl;
        } else {
            str = null;
        }
        int i2 = 0;
        if (str == null || str.length() == 0 || fragmentActivity == null) {
            return false;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, str);
        smartRouteBuildRoute.withParam("use_pager_style", true);
        if (iProfileCardEntryView != null && iProfileCardEntryView.getPointVisible()) {
            C19282510Pc c19282510Pc = this.a;
            int i3 = -1;
            if (c19282510Pc != null) {
                i = c19282510Pc.LIZ;
            } else {
                i = -1;
            }
            smartRouteBuildRoute.withParam("collection_sub_tab_id", i);
            C19282510Pc c19282510Pc2 = this.a;
            if (c19282510Pc2 != null) {
                i3 = c19282510Pc2.LIZ;
            }
            smartRouteBuildRoute.withParam("collect_dot_landing_tab", i3);
        }
        smartRouteBuildRoute.withParam("enter_from", "personal_homepage");
        if (fragmentActivity instanceof AmeSSActivity) {
            ameSSActivity = (AmeSSActivity) fragmentActivity;
        } else {
            ameSSActivity = null;
        }
        if (ameSSActivity != null) {
            ameSSActivity.setOnActivityResultListener(1000, new AmeSSActivity.IOnActivityResultListener() { // from class: X.10PB
                @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
                public final void onActivityResult(int i4, int i5, Intent intent) {
                    IProfileCardEntryView.CardAppearance.CurrentPage currentPage2;
                    IProfileCardEntryView.CardAppearance showingAreaAndStyle2;
                    IProfileCardEntryView iProfileCardEntryView2 = iProfileCardEntryView;
                    if (iProfileCardEntryView2 != null && (showingAreaAndStyle2 = iProfileCardEntryView2.getShowingAreaAndStyle()) != null) {
                        currentPage2 = showingAreaAndStyle2.LIZLLL;
                    } else {
                        currentPage2 = null;
                    }
                    if (currentPage2 == IProfileCardEntryView.CardAppearance.CurrentPage.ALL_FUNCTION && i5 == 2000 && ProfileTabDismissManager.LIZ(16) && ProfileTabDismissManager.LJIIIIZZ(16)) {
                        C10PI c10pi = C10PI.LIZ;
                        final IProfileCardEntryView iProfileCardEntryView3 = iProfileCardEntryView;
                        final FragmentActivity activity = fragmentActivity;
                        c10pi.getClass();
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        if (curUserId != null && C10PI.LJ.contains(curUserId)) {
                            if (iProfileCardEntryView3 != null) {
                                iProfileCardEntryView3.postDelayed(new Runnable() { // from class: X.10PD
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (activity.isFinishing()) {
                                            return;
                                        }
                                        iProfileCardEntryView3.LJIIIIZZ();
                                    }
                                }, 300L);
                            }
                            Set<String> set = C10PI.LJ;
                            String curUserId2 = AccountProxyService.userService().getCurUserId();
                            if (curUserId2 == null) {
                                curUserId2 = "";
                            }
                            set.remove(curUserId2);
                        }
                    }
                }
            });
        }
        if (iProfileCardEntryView != null && (showingAreaAndStyle = iProfileCardEntryView.getShowingAreaAndStyle()) != null) {
            currentPage = showingAreaAndStyle.LIZLLL;
        }
        if (currentPage == IProfileCardEntryView.CardAppearance.CurrentPage.ALL_FUNCTION && C19274310Ly.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(fragmentActivity, smartRouteBuildRoute.buildIntent(), 1000);
        } else {
            smartRouteBuildRoute.open();
        }
        Long lLJ = ProfileTabDismissManager.LJ(16);
        if (lLJ != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - lLJ.longValue();
        } else {
            jCurrentTimeMillis = -1;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (0 <= jCurrentTimeMillis && jCurrentTimeMillis < 10001) {
            str2 = "guide";
        } else {
            str2 = "function_entrance";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("guide_duration", jCurrentTimeMillis);
        if (jCurrentTimeMillis > -1) {
            i2 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("is_click_guide", i2);
        eventMapBuilderNewBuilder.appendParam("is_old_tab", ProfileTabDismissManager.LIZ(16) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_collection_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.service.CollectCardEventListener", "com.ss.android.ugc.aweme.profile.cardentry.service.CollectCardEventListener", "mobEnterCollectionPage", "()V", "0");
        ProfileTabDismissManager.LIZJ(16);
        ProfileTabDismissManager.LJIIJ(16, ProfileManager.VERSION);
        return true;
    }

    @Override // X.InterfaceC19408910po
    public final void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2, int i) {
        IProfileCardEntryView.CardAppearance.CurrentPage currentPage;
        boolean z3;
        IProfileCardEntryView.CardAppearance showingAreaAndStyle;
        if (iProfileCardEntryView != null && (showingAreaAndStyle = iProfileCardEntryView.getShowingAreaAndStyle()) != null) {
            currentPage = showingAreaAndStyle.LIZLLL;
        } else {
            currentPage = null;
        }
        if (currentPage == IProfileCardEntryView.CardAppearance.CurrentPage.ALL_FUNCTION) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2) {
            if (z3) {
                C10PI c10pi = C10PI.LIZ;
                CollectBubblePosition collectBubblePosition = CollectBubblePosition.ALL_FUNCTION_COLLECT;
                c10pi.getClass();
                C10PI.LIZJ(z2, iProfileCardEntryView, collectBubblePosition);
                return;
            }
            return;
        }
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LJIILLIIL(false);
        }
        this.a = null;
        ProfileDotManager.a.LIZLLL(null, "collect_tab_node", true);
    }
}

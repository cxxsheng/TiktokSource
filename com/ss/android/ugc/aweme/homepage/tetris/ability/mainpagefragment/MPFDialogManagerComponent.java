package com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C1232540i4P;
import X.C194932118d;
import X.C847103Co;
import X.InterfaceC19821612aB;
import Y.AObjectS318S0100000_27;
import Y.AObjectS506S0100000_27;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.PrivacyDialogBusinessService;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.main.guidemanager.TeenagerDialogAppForegroundRegistry;
import com.ss.android.ugc.aweme.main.guidemanager.TeenagerDialogColdBootRegistry;
import com.ss.android.ugc.aweme.main.guidemanager.TopRightLuckyBagGuideTask;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.main.manager.NetChangedTrigger;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MPFDialogManagerComponent extends BaseComponent<C847103Co> {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 152));

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_SUPER_ON_DESTROY_VIEW, false, "onBeforeSuperDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFDialogManagerComponent";
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1232540i4P c1232540i4P = (C1232540i4P) this.a.getValue();
            c1232540i4P.getClass();
            EventBusWrapper.register(c1232540i4P);
            HomepageComplexServiceImpl.LIZ().LJIILJJIL(c1232540i4P.LIZLLL);
            AccountProxyService.get().addLoginOrLogoutListener(c1232540i4P.LIZJ);
            if (!NetworkUtils.isNetworkAvailable(c1232540i4P.LIZ())) {
                c1232540i4P.LIZIZ = true;
            }
            FragmentActivity fragmentActivityLIZ = c1232540i4P.LIZ();
            if (fragmentActivityLIZ != null) {
                final WeakReference weakReference = new WeakReference(fragmentActivityLIZ);
                if (PrivacyDialogBusinessService.LIZJ().enable()) {
                    PopViewManager.LJIIJ(new InterfaceC19821612aB(weakReference) { // from class: X.11EN
                        public final WeakReference<Activity> LIZ;

                        @Override // X.InterfaceC19821612aB
                        public final String getId() {
                            return "PrivacyDialogColdBootRegistry";
                        }

                        @Override // X.InterfaceC19821612aB
                        public final int getPriority() {
                            return 100;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final C11EK getBarrierCondition() {
                            return Avoid.INSTANCE;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC19823412aT getCondition() {
                            return C11ED.LIZJ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final Trigger getTrigger() {
                            return EnterHomeTrigger.LIZ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC856610XcG getTask() {
                            return new C2251571Cxk(this.LIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(weakReference, "activityReference");
                            this.LIZ = weakReference;
                        }
                    });
                } else {
                    PopViewManager.LJIIJ(new InterfaceC19821612aB(weakReference) { // from class: X.11EN
                        public final WeakReference<Activity> LIZ;

                        @Override // X.InterfaceC19821612aB
                        public final String getId() {
                            return "PrivacyDialogColdBootRegistry";
                        }

                        @Override // X.InterfaceC19821612aB
                        public final int getPriority() {
                            return 100;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final C11EK getBarrierCondition() {
                            return Avoid.INSTANCE;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC19823412aT getCondition() {
                            return C11ED.LIZJ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final Trigger getTrigger() {
                            return EnterHomeTrigger.LIZ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC856610XcG getTask() {
                            return new C2251571Cxk(this.LIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(weakReference, "activityReference");
                            this.LIZ = weakReference;
                        }
                    });
                    PopViewManager.LJIIJ(new InterfaceC19821612aB(weakReference) { // from class: X.11EL
                        public final WeakReference<Activity> LIZ;

                        @Override // X.InterfaceC19821612aB
                        public final String getId() {
                            return "PrivacyDialogNetChangeRegistry";
                        }

                        @Override // X.InterfaceC19821612aB
                        public final int getPriority() {
                            return 100;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final C11EK getBarrierCondition() {
                            return Avoid.INSTANCE;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC19823412aT getCondition() {
                            return C11ED.LIZJ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final Trigger getTrigger() {
                            return NetChangedTrigger.LIZ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC856610XcG getTask() {
                            return new C2251571Cxk(this.LIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(weakReference, "activityReference");
                            this.LIZ = weakReference;
                        }
                    });
                    PopViewManager.LJIIJ(new InterfaceC19821612aB(weakReference) { // from class: X.11EM
                        public final WeakReference<Activity> LIZ;

                        @Override // X.InterfaceC19821612aB
                        public final String getId() {
                            return "PrivacyDialogAppForegroundRegistry";
                        }

                        @Override // X.InterfaceC19821612aB
                        public final int getPriority() {
                            return 100;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final C11EK getBarrierCondition() {
                            return Avoid.INSTANCE;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC19823412aT getCondition() {
                            return C11ED.LIZJ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final Trigger getTrigger() {
                            return AppForegroundTrigger.LIZ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC856610XcG getTask() {
                            return new C2251571Cxk(this.LIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(weakReference, "activityReference");
                            this.LIZ = weakReference;
                        }
                    });
                }
                HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJIJI(fragmentActivityLIZ);
                Fragment fragment = c1232540i4P.LIZ;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                final WeakReference weakReference2 = new WeakReference(fragment);
                PopViewManager.LJIIJ(new InterfaceC19821612aB(weakReference2) { // from class: X.11Bh
                    public final WeakReference<Fragment> LIZ;

                    @Override // X.InterfaceC19821612aB
                    public final String getId() {
                        return "money_lite_tab_guide_registry";
                    }

                    @Override // X.InterfaceC19821612aB
                    public final int getPriority() {
                        return 370;
                    }

                    @Override // X.InterfaceC19821612aB
                    public final C11EK getBarrierCondition() {
                        return Avoid.INSTANCE;
                    }

                    @Override // X.InterfaceC19821612aB
                    public final AbstractC19823412aT getCondition() {
                        return C11ED.LIZJ;
                    }

                    @Override // X.InterfaceC19821612aB
                    public final Trigger getTrigger() {
                        return EnterHomeTrigger.LIZ;
                    }

                    @Override // X.InterfaceC19821612aB
                    public final AbstractC856610XcG getTask() {
                        return new TopRightLuckyBagGuideTask(this.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(weakReference2, "fragmentReference");
                        this.LIZ = weakReference2;
                    }
                });
                WeakReference weakReference3 = new WeakReference(fragmentActivityLIZ);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    PopViewManager.LJIIJ(new TeenagerDialogAppForegroundRegistry(weakReference3));
                    PopViewManager.LJIIJ(new TeenagerDialogColdBootRegistry(weakReference3));
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                MuteModeServiceImpl.LJJ().LIZJ();
                PopViewManager.LJIIJ(new C194932118d());
                C1232540i4P.LJ = true;
            }
            IHomePageDiffAbility iHomePageDiffAbilityLJJIJIIJIL = HomePageDiffAbilityDefaultImpl.LJJIJIIJIL();
            c1232540i4P.LIZ();
            c1232540i4P.LIZIZ();
            iHomePageDiffAbilityLJJIJIIJIL.LJJIII(new AObjectS506S0100000_27(c1232540i4P, 10));
            AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(c1232540i4P, 17));
            return;
        }
        if (i == 102) {
            C1232540i4P c1232540i4P2 = (C1232540i4P) this.a.getValue();
            c1232540i4P2.getClass();
            EventBusWrapper.unregister(c1232540i4P2);
            HomepageComplexServiceImpl.LIZ().LJIIL(c1232540i4P2.LIZLLL);
            AccountProxyService.get().removeLoginOrLogoutListener(c1232540i4P2.LIZJ);
        }
    }
}

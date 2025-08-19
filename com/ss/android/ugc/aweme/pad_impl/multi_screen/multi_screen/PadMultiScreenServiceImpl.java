package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen;

import X.AnonymousClass1463;
import X.C0M4G;
import X.C0XZ0;
import X.C0XZ2;
import X.C109X;
import X.C1537690q0a;
import X.C1681970tlI;
import X.C21600419Yp;
import X.C21649319hI;
import X.C2249351CuA;
import X.C2265841Dff;
import X.C2265891Dfk;
import X.C2265911Dfm;
import X.C2265931Dfo;
import X.C2265941Dfp;
import X.C2396821IlR;
import X.InterfaceC2265901Dfl;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.MultiScreenContainerRefactorFragment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.PadProfileMultiScreenExperiment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.ProfileSplitFullScreenExperiment;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PadMultiScreenServiceImpl implements IPadMultiScreenService {
    public static volatile PadMultiScreenServiceImpl LIZ;

    public static PadMultiScreenServiceImpl LJJIJL() {
        if (LIZ == null) {
            synchronized (PadMultiScreenServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadMultiScreenServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJ() {
        SplitSupportMultiApps.LIZ();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIFFI() {
        return SplitSupportMultiApps.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LIZ() {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        return PadProfileMultiScreenExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final String LJIIIZ() {
        if (!SplitSupportMultiApps.LIZ()) {
            return "";
        }
        return C2265941Dfp.LIZ(true);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJIILLIIL() {
        if (!SplitSupportMultiApps.LIZ()) {
            return;
        }
        C21649319hI.LIZIZ = "click_return";
    }

    public static IPadMultiScreenService LJJIJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadMultiScreenService.class, false);
        if (serviceFromMap != null) {
            return (IPadMultiScreenService) serviceFromMap;
        }
        return LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIIJJI() {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
        if (!c2396821IlR.LJIIIZ() && !c2396821IlR.LJIIZILJ() && !c2396821IlR.LIZ() && !c2396821IlR.LJIILL() && !c2396821IlR.LJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJIILJJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!SplitSupportMultiApps.LIZ()) {
            return;
        }
        LJJIJLIJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJIJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!SplitSupportMultiApps.LIZ()) {
            return;
        }
        C2265941Dfp.LIZJ(type);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJI(Fragment fragment) {
        if (!SplitSupportMultiApps.LIZ() || fragment == null) {
            return false;
        }
        if (fragment instanceof MultiScreenContainerRefactorFragment) {
            return true;
        }
        return LJI(fragment.getParentFragment());
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final MutableLiveData<Float> LJIIIIZZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!SplitSupportMultiApps.LIZ()) {
            return null;
        }
        return C2265841Dff.LIZ(activity).getCurrentOffset();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIIJ(Context context) {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(context);
        return LIZLLL(availableWindowSizeLJII.LIZJ, availableWindowSizeLJII.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final MutableLiveData<Integer> LJIIZILJ(FragmentActivity fragmentActivity) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        if (!SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity)) == null) {
            return null;
        }
        return interfaceC2265901DflLIZ.tI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final MutableLiveData<C0XZ0> LJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!SplitSupportMultiApps.LIZ()) {
            return null;
        }
        return C2265841Dff.LIZ(activity).Zt();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJ(FragmentActivity fragmentActivity) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        if (!SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity)) == null || !interfaceC2265901DflLIZ.zL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final LiveData<C0XZ2> LJJI(FragmentActivity activity) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(activity)) == null) {
            return null;
        }
        return interfaceC2265901DflLIZ.uL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final MutableLiveData<C1681970tlI> LJJIII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!SplitSupportMultiApps.LIZ()) {
            return null;
        }
        return C2265841Dff.LIZ(activity).nT0();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIIJ(FragmentActivity fragmentActivity) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        if (!SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity)) == null || !interfaceC2265901DflLIZ.XJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIIZ(FragmentActivity fragmentActivity) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        if (!SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity)) == null || !interfaceC2265901DflLIZ.LLLLJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final String LJJIIZI(FragmentActivity fragmentActivity) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        if (!SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity)) == null) {
            return null;
        }
        return interfaceC2265901DflLIZ.pO();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJFF(String enterMethod) {
        String str;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (!SplitSupportMultiApps.LIZ()) {
            return;
        }
        if (Intrinsics.areEqual(enterMethod, "click_title")) {
            str = "click_name";
        } else if (Intrinsics.areEqual(enterMethod, "click_avatar")) {
            str = "click_head";
        } else {
            str = enterMethod;
        }
        C21649319hI.LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterMethod=");
        sb.append(enterMethod);
        C109X.LIZLLL("profile_split_screen", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        if (r3 != null) goto L8;
     */
    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJII(android.content.Context r3) {
        /*
            r2 = this;
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.SplitSupportMultiApps.LIZ()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L17
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
        Le:
            X.1Dfm r0 = X.C2265841Dff.LIZ(r3)
            java.lang.String r0 = r0.Z91()
            return r0
        L17:
            boolean r0 = r3 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L31
            android.content.ContextWrapper r3 = (android.content.ContextWrapper) r3
            android.content.Context r0 = r3.getBaseContext()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L31
            android.content.Context r3 = r3.getBaseContext()
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L31
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            if (r3 != 0) goto Le
        L31:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.PadMultiScreenServiceImpl.LJII(android.content.Context):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final Fragment LJIIL(FragmentActivity fragmentActivity) {
        Fragment fragment;
        FragmentManager childFragmentManager;
        if (!SplitSupportMultiApps.LIZ()) {
            return null;
        }
        if (fragmentActivity == null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (!(validTopActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) validTopActivity) == null) {
                return null;
            }
        }
        Object objLIZ = C21600419Yp.LIZ(fragmentActivity);
        if (!(objLIZ instanceof Fragment) || (fragment = (Fragment) objLIZ) == null || (childFragmentManager = fragment.getChildFragmentManager()) == null) {
            return null;
        }
        return childFragmentManager.findFragmentByTag("compilation_comment_split_container");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIJJ(FragmentActivity fragmentActivity) {
        Integer value;
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        FragmentActivity fragmentActivity2 = null;
        if (fragmentActivity == null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (!(validTopActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) validTopActivity) == null) {
                return false;
            }
        }
        if (!isMultiSplitScreenOpen(fragmentActivity)) {
            return false;
        }
        Activity validTopActivity2 = ActivityStack.getValidTopActivity();
        if (validTopActivity2 instanceof FragmentActivity) {
            fragmentActivity2 = (FragmentActivity) validTopActivity2;
        }
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ = LJIIZILJ(fragmentActivity2);
        if (mutableLiveDataLJIIZILJ == null || (value = mutableLiveDataLJIIZILJ.getValue()) == null || value.intValue() != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJJII(FragmentTransaction ft) {
        Intrinsics.checkNotNullParameter(ft, "ft");
        if (!SplitSupportMultiApps.LIZ()) {
            return;
        }
        try {
            ft.add(R.id.content, new MultiScreenContainerRefactorFragment(), "multi_screen_dialog");
            Intrinsics.checkNotNull(ft);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.pad10", "smulscrwft", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            C109X.LIZJ("PadMultiScreenServiceImpl", e);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIIJZLJL(FragmentActivity fragmentActivity) {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        if (fragmentActivity == null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (!(validTopActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) validTopActivity) == null) {
                return true;
            }
        }
        C2265911Dfm c2265911DfmLIZ = C2265841Dff.LIZ(fragmentActivity);
        if (c2265911DfmLIZ.state() != PadMultiScreenState.PAD_MULTI_STATE_CLOSED || Intrinsics.areEqual(c2265911DfmLIZ.Rw0(), Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIJIIJI(FragmentActivity fragmentActivity) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        if ((!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) || !SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity)) == null || !interfaceC2265901DflLIZ.Uf() || !LJIILL(fragmentActivity, null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean isMultiSplitScreenOpen(FragmentActivity fragmentActivity) {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        if (fragmentActivity == null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (!(validTopActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) validTopActivity) == null) {
                return false;
            }
        }
        if (C2265841Dff.LIZ(fragmentActivity).state() != PadMultiScreenState.PAD_MULTI_STATE_OPENED) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LIZIZ(FragmentActivity fragmentActivity) {
        boolean z;
        boolean z2;
        Integer value;
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return false;
        }
        if (fragmentActivity == null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) validTopActivity;
            } else {
                fragmentActivity = null;
            }
        }
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ = LJIIZILJ(fragmentActivity);
        if (mutableLiveDataLJIIZILJ != null && (value = mutableLiveDataLJIIZILJ.getValue()) != null && value.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC2265901Dfl interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity);
        if (interfaceC2265901DflLIZ != null) {
            interfaceC2265901DflLIZ.Rd();
            z2 = true;
        } else {
            z2 = false;
        }
        if (!LJIILL(fragmentActivity, null) || !z || !z2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJIJI(FragmentActivity fragmentActivity) {
        String strPO;
        if (!SplitSupportMultiApps.LIZ()) {
            return;
        }
        if (((Boolean) ProfileSplitFullScreenExperiment.LIZ.getValue()).booleanValue()) {
            InterfaceC2265901Dfl interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity);
            if (interfaceC2265901DflLIZ != null) {
                strPO = interfaceC2265901DflLIZ.pO();
            } else {
                strPO = null;
            }
            if (Intrinsics.areEqual(strPO, "profile_split_container")) {
                if (fragmentActivity != null) {
                    C0M4G.LIZ(fragmentActivity).o = true;
                    IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivity, C0M4G.LIZ(fragmentActivity).getEventType());
                    if (pinchViewModel != null && pinchViewModel.Eg1()) {
                        pinchViewModel.nE(Boolean.TRUE);
                    }
                    LIZJ(fragmentActivity, true, "click_full_screen", new ALambdaS875S0100000_44(fragmentActivity, 430));
                    return;
                }
                return;
            }
        }
        InterfaceC2265901Dfl interfaceC2265901DflLIZ2 = C21600419Yp.LIZ(fragmentActivity);
        if (interfaceC2265901DflLIZ2 == null) {
            return;
        }
        interfaceC2265901DflLIZ2.LJJLIIIJ();
    }

    public static InterfaceC2265901Dfl LJJIJLIJ(FragmentActivity fragmentActivity) {
        if ((!(fragmentActivity instanceof IMainActivity) && !(fragmentActivity instanceof AnonymousClass1463)) || fragmentActivity.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return null;
        }
        C2265891Dfk c2265891DfkLIZ = C2265931Dfo.LIZ(fragmentActivity);
        if (c2265891DfkLIZ != null && !c2265891DfkLIZ.d) {
            c2265891DfkLIZ.d = true;
            c2265891DfkLIZ.g = System.currentTimeMillis();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_screen_init_start", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "mobScreenInitStart", "()V", "0");
        }
        InterfaceC2265901Dfl interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity);
        if (interfaceC2265901DflLIZ != null) {
            return interfaceC2265901DflLIZ;
        }
        try {
            MultiScreenContainerRefactorFragment multiScreenContainerRefactorFragment = new MultiScreenContainerRefactorFragment();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.content, multiScreenContainerRefactorFragment, "multi_screen_dialog");
            fragmentTransactionBeginTransaction.commitNow();
            if (c2265891DfkLIZ != null && !c2265891DfkLIZ.f) {
                c2265891DfkLIZ.f = true;
                long jCurrentTimeMillis = System.currentTimeMillis() - c2265891DfkLIZ.g;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_screen_init_done", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "mobScreenInitDone", "(J)V", "0");
            }
            return multiScreenContainerRefactorFragment;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.pad10", "ensmulscrcon4", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LIZLLL(int i, int i2) {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        return C2249351CuA.LIZ(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIILIIL(FragmentActivity fragmentActivity, BasePandaFragment basePandaFragment) {
        boolean z;
        if (!SplitSupportMultiApps.LIZ()) {
            return true;
        }
        InterfaceC2265901Dfl interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity);
        if (interfaceC2265901DflLIZ != null && !interfaceC2265901DflLIZ.Sr(basePandaFragment)) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIJJLI(FragmentActivity fragmentActivity, boolean z) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        if (!SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(fragmentActivity)) == null || !interfaceC2265901DflLIZ.nE(z)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(androidx.fragment.app.FragmentActivity r6, java.lang.String r7) {
        /*
            r5 = this;
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.SplitSupportMultiApps.LIZ()
            r4 = 0
            if (r0 != 0) goto L8
            return r4
        L8:
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isPad()
            if (r0 != 0) goto L19
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isFoldDevice()
            if (r0 != 0) goto L19
            return r4
        L19:
            r2 = 0
            if (r6 != 0) goto L29
            android.app.Activity r6 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            boolean r0 = r6 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L28
            androidx.fragment.app.FragmentActivity r6 = (androidx.fragment.app.FragmentActivity) r6
            if (r6 != 0) goto L29
        L28:
            return r4
        L29:
            X.1Dfl r1 = X.C21600419Yp.LIZ(r6)
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L7a
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto L7a
            androidx.lifecycle.Lifecycle r0 = r1.getLifecycle()
            if (r0 == 0) goto L7a
            androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
            if (r1 == 0) goto L7a
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.RESUMED
            boolean r1 = r1.isAtLeast(r0)
        L47:
            if (r7 == 0) goto L78
            X.1Dfl r0 = X.C21600419Yp.LIZ(r6)
            if (r0 == 0) goto L53
            java.lang.String r2 = r0.pO()
        L53:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r0 != 0) goto L78
            r3 = 0
        L5a:
            if (r1 == 0) goto L77
            X.1Dfm r2 = X.C2265841Dff.LIZ(r6)
            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState r1 = r2.state()
            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState r0 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState.PAD_MULTI_STATE_OPENED
            if (r1 != r0) goto L77
            java.lang.Boolean r1 = r2.Rw0()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L77
            if (r3 == 0) goto L77
            r4 = 1
        L77:
            return r4
        L78:
            r3 = 1
            goto L5a
        L7a:
            r1 = 0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.PadMultiScreenServiceImpl.LJIILL(androidx.fragment.app.FragmentActivity, java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIJIIJIL(FragmentActivity fragmentActivity, String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        if (!SplitSupportMultiApps.LIZ() || fragmentActivity == null || !LJIIJ(fragmentActivity)) {
            return false;
        }
        Uri uri = Uri.parse(scheme);
        if (!Intrinsics.areEqual(uri.getHost(), "webcast_webview") && !Intrinsics.areEqual(uri.getHost(), "webview") && !Intrinsics.areEqual(uri.getHost(), "webcast_lynxview") && !Intrinsics.areEqual(uri.getHost(), "lynxview")) {
            return false;
        }
        C2265891Dfk c2265891DfkLIZ = C2265931Dfo.LIZ(fragmentActivity);
        if (c2265891DfkLIZ != null) {
            c2265891DfkLIZ.b = false;
            c2265891DfkLIZ.a = false;
            c2265891DfkLIZ.i = false;
            int i = C2249351CuA.LIZ;
            DuxWindowAdaptManager.INSTANCE.getClass();
            c2265891DfkLIZ.l = C2249351CuA.LIZ(DuxWindowAdaptManager.LJI(null).LIZJ, DuxWindowAdaptManager.LJI(null).LIZLLL);
            c2265891DfkLIZ.h = System.currentTimeMillis();
        }
        if (c2265891DfkLIZ != null) {
            c2265891DfkLIZ.r = scheme;
            c2265891DfkLIZ.Zk1("shop_member");
        }
        C1537690q0a c1537690q0a = new C1537690q0a();
        c1537690q0a.LIZ = scheme;
        String queryParameter = uri.getQueryParameter("bid");
        if (queryParameter == null) {
            queryParameter = "webcast";
        }
        c1537690q0a.LIZIZ = queryParameter;
        c1537690q0a.LIZJ = uri.getHost();
        InterfaceC2265901Dfl interfaceC2265901DflLJJIJLIJ = LJJIJLIJ(fragmentActivity);
        if (interfaceC2265901DflLJJIJLIJ == null) {
            return false;
        }
        interfaceC2265901DflLJJIJLIJ.IR(0, "shop_member", new ALambdaS862S0100000_31(c1537690q0a, 399));
        interfaceC2265901DflLJJIJLIJ.bU();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LIZJ(FragmentActivity activity, boolean z, String str, Function0<Unit> function0) {
        InterfaceC2265901Dfl interfaceC2265901DflLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!SplitSupportMultiApps.LIZ() || (interfaceC2265901DflLIZ = C21600419Yp.LIZ(activity)) == null) {
            return false;
        }
        return interfaceC2265901DflLIZ.qo(str, function0, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIJ(FragmentActivity activity, String splitScreenType, int i, Function0<? extends Fragment> getContentFragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
        Intrinsics.checkNotNullParameter(getContentFragment, "getContentFragment");
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        C2265891Dfk c2265891DfkLIZ = C2265931Dfo.LIZ(activity);
        if (c2265891DfkLIZ != null) {
            c2265891DfkLIZ.b = false;
            c2265891DfkLIZ.a = false;
            c2265891DfkLIZ.i = false;
            c2265891DfkLIZ.e = i;
            int i2 = C2249351CuA.LIZ;
            DuxWindowAdaptManager.INSTANCE.getClass();
            c2265891DfkLIZ.l = C2249351CuA.LIZ(DuxWindowAdaptManager.LJI(null).LIZJ, DuxWindowAdaptManager.LJI(null).LIZLLL);
            c2265891DfkLIZ.h = System.currentTimeMillis();
            c2265891DfkLIZ.r = "";
            c2265891DfkLIZ.Zk1(splitScreenType);
        }
        InterfaceC2265901Dfl interfaceC2265901DflLJJIJLIJ = LJJIJLIJ(activity);
        if (interfaceC2265901DflLJJIJLIJ == null) {
            return false;
        }
        interfaceC2265901DflLJJIJLIJ.IR(0, splitScreenType, getContentFragment);
        interfaceC2265901DflLJJIJLIJ.bU();
        return true;
    }
}

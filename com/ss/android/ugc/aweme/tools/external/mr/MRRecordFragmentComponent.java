package com.ss.android.ugc.aweme.tools.external.mr;

import X.C039G;
import X.C0O4K;
import X.C1345600l0l;
import X.C1BSL;
import X.C788130Up6;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IRecordFragmentAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MRRecordFragmentComponent extends BaseComponent<ViewModel> implements IRecordFragmentAbility {
    public static final /* synthetic */ Collection g;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 433));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 979));
    public View c;
    public boolean d;
    public volatile boolean e;
    public volatile boolean f;

    static {
        ArrayList arrayList = new ArrayList(3);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MRRecordFragmentComponent";
    }

    @Override // com.ss.android.ugc.aweme.ability.IRecordFragmentAbility
    public final void I01() {
        if (this.f) {
            this.f = false;
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null) {
                iMPFPageAbility.R61();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IRecordFragmentAbility
    public final void mu0() {
        ALog.i("MRRecordFragmentComponent", "dismissCornerExtension");
        ViewGroup viewGroup = (ViewGroup) this.a.getValue();
        if (viewGroup != null) {
            FamiliarTabService.INSTANCE.dismissCornerExtensionsView(viewGroup);
        }
    }

    public final View LLFZ() {
        View view = this.c;
        if (view != null) {
            return view;
        }
        View viewFindViewById = getActivity().findViewById(R.id.igb);
        if (viewFindViewById instanceof View) {
            while (viewFindViewById != null) {
                if (viewFindViewById.getId() == R.id.igb) {
                    this.c = viewFindViewById;
                    return viewFindViewById;
                }
                Object parent = viewFindViewById.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                viewFindViewById = (View) parent;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ability.IRecordFragmentAbility
    public final void JF0(boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBottomTabVisibility visible:");
        sb.append(z);
        ALog.i("MRRecordFragmentComponent", StringBuilderCache.release(sb));
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            if (z) {
                i = -1;
            } else {
                i = 8;
            }
            bottomTabAbility.J21(i, 2147483643, "MRRecordFragmentComponent", false);
        }
    }

    public final void LLI(boolean z) {
        if (!z) {
            View viewLLFZ = LLFZ();
            if (viewLLFZ != null && viewLLFZ.getVisibility() == 0) {
                viewLLFZ.setVisibility(8);
                this.d = true;
                return;
            }
            return;
        }
        if (!this.d) {
            return;
        }
        View viewLLFZ2 = LLFZ();
        if (viewLLFZ2 != null) {
            viewLLFZ2.setVisibility(0);
        }
        this.d = false;
    }

    @Override // com.ss.android.ugc.aweme.ability.IRecordFragmentAbility
    public final void updateMainRootViewPagerVisibility(boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMainRootViewPagerVisibility visible:");
        sb.append(z);
        ALog.i("MRRecordFragmentComponent", StringBuilderCache.release(sb));
        View view = (View) this.b.getValue();
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.ability.IRecordFragmentAbility
    public final void removeRecordFragment(boolean z) {
        Object objCreateFailure;
        Fragment fragmentFindFragmentByTag;
        C1BSL iMPFPageAbility;
        if (!getActivity().isFinishing() && !getActivity().isDestroyed()) {
            ALog.i("MRRecordFragmentComponent", "removeRecordFragment notResumeMain:" + z);
            this.f = z;
            if (!z && (iMPFPageAbility = EzHomePage.getIMPFPageAbility()) != null) {
                iMPFPageAbility.R61();
            }
            C1345600l0l scene = C1345600l0l.LIZ;
            Intrinsics.checkNotNullParameter(scene, "scene");
            PopViewManagerDelegate.LJIILL(scene);
            LLI(true);
            Fragment fragment = getFragment();
            if (fragment == null) {
                return;
            }
            if (!fragment.isRemoving() && !fragment.isDetached()) {
                try {
                    fragmentFindFragmentByTag = fragment.getChildFragmentManager().findFragmentByTag("PUBLISH");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mr.mrr", "remrecfr", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (fragmentFindFragmentByTag == null) {
                    return;
                }
                FragmentTransaction fragmentTransactionBeginTransaction = fragment.getChildFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                this.e = false;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                    return;
                }
                return;
            }
            ALog.i("MRRecordFragmentComponent", "removeRecordFragment MRFragment finished");
            return;
        }
        ALog.i("MRRecordFragmentComponent", "removeRecordFragment activity finished");
    }

    @Override // com.ss.android.ugc.aweme.ability.IRecordFragmentAbility
    public final void tH0(IExternalService service) {
        Fragment fragment;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        FragmentActivity activity;
        View viewFindViewById;
        Object objCreateFailure;
        Class<? extends CommonPageFragment> recordPageFragmentClass;
        Fragment fragment2;
        FragmentManager childFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService2;
        FragmentManager childFragmentManager2;
        Fragment fragmentFindFragmentByTag;
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(service, "service");
        if (!getActivity().isFinishing() && !getActivity().isDestroyed()) {
            Fragment fragment3 = getFragment();
            if ((fragment3 != null && fragment3.isRemoving()) || ((fragment = getFragment()) != null && fragment.isDetached())) {
                ALog.i("MRRecordFragmentComponent", "addRecordFragment MRFragment finished");
                return;
            }
            IABTestService iABTestServiceAbTestService = service.abTestService();
            if (iABTestServiceAbTestService != null && iABTestServiceAbTestService.enableVideoRecordFragment()) {
                if (this.e || ((iRecordPageFragmentServiceRecordPageFragmentService = service.recordPageFragmentService()) != null && iRecordPageFragmentServiceRecordPageFragmentService.isVideoRecordFragmentAdded())) {
                    ALog.i("MRRecordFragmentComponent", "addRecordFragment fragment already added");
                    return;
                }
                ALog.i("MRRecordFragmentComponent", "addRecordFragment");
                Fragment fragment4 = getFragment();
                ViewStub viewStub = null;
                if (fragment4 != null && (activity2 = fragment4.getActivity()) != null) {
                    viewStub = (ViewStub) activity2.findViewById(R.id.vn8);
                }
                if (viewStub != null && viewStub.getParent() != null) {
                    viewStub.setLayoutResource(R.layout.__res_0x7f0d1541);
                    viewStub.setInflatedId(R.id.vn7);
                    viewFindViewById = viewStub.inflate();
                    if (!(viewFindViewById instanceof FrameLayout)) {
                        return;
                    }
                } else {
                    Fragment fragment5 = getFragment();
                    if (fragment5 != null && (activity = fragment5.getActivity()) != null) {
                        viewFindViewById = activity.findViewById(R.id.vn7);
                    } else {
                        return;
                    }
                }
                if (viewFindViewById != null) {
                    C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                    if (iMPFPageAbility != null) {
                        iMPFPageAbility.Y50();
                    }
                    C1345600l0l scene = C1345600l0l.LIZ;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    PopViewManagerDelegate.LJIJI(scene);
                    MainServiceImpl.createIMainServicebyMonsterPlugin(false).setPublishDialogShowState(getActivity(), false);
                    mu0();
                    LLI(false);
                    this.f = false;
                    try {
                        recordPageFragmentClass = service.recordPageFragmentService().getRecordPageFragmentClass();
                        fragment2 = getFragment();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mr.mrr", "arecfr", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (fragment2 != null && (childFragmentManager = fragment2.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
                        Fragment fragment6 = getFragment();
                        if (fragment6 != null && (childFragmentManager2 = fragment6.getChildFragmentManager()) != null && (fragmentFindFragmentByTag = childFragmentManager2.findFragmentByTag("PUBLISH")) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("addRecordFragment remove old fragment:");
                            sb.append(fragmentFindFragmentByTag);
                            ALog.i("MRRecordFragmentComponent", StringBuilderCache.release(sb));
                            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                        }
                        fragmentTransactionBeginTransaction.add(R.id.vn7, recordPageFragmentClass, new Bundle(), "PUBLISH");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        this.e = true;
                        IABTestService iABTestServiceAbTestService2 = service.abTestService();
                        if (iABTestServiceAbTestService2 != null && iABTestServiceAbTestService2.fixCameraPerformanceStatistic() && (iRecordPageFragmentServiceRecordPageFragmentService2 = service.recordPageFragmentService()) != null) {
                            iRecordPageFragmentServiceRecordPageFragmentService2.monitorStartRecord();
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            ALog.i("MRRecordFragmentComponent", "addRecordFragment experiment not open");
            return;
        }
        ALog.i("MRRecordFragmentComponent", "addRecordFragment activity finished");
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(IRecordFragmentAbility.class, this, activity);
            return;
        }
        if (i == 102) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(IRecordFragmentAbility.class, this);
            this.d = false;
            this.e = false;
            this.c = null;
            this.f = false;
            return;
        }
        if (i == 103 && this.f) {
            this.f = false;
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null) {
                iMPFPageAbility.R61();
            }
        }
    }
}

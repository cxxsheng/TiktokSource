package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager;

import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import X.InterfaceC2276871DxS;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.FragmentRipsWrapperUI;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class FragmentRipsWrapperUI<T extends Fragment> extends RipsUI<FragmentRipsLogic, C1708080uRP> implements InterfaceC2276871DxS {
    public final Lazy fragment$delegate;
    public final Lazy mFragmentManager$delegate;

    public abstract T createFragment();

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC2276871DxS
    public String scopeName() {
        return null;
    }

    private final FragmentManager getMFragmentManager() {
        return (FragmentManager) this.mFragmentManager$delegate.getValue();
    }

    public final T getFragment() {
        return (T) this.fragment$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onPause() {
        super.onPause();
        moveToState(Lifecycle.State.STARTED);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        moveToState(Lifecycle.State.RESUMED);
    }

    private final void attachFragment() {
        scheduleViewAttach(getFragment());
        FragmentTransaction fragmentTransactionBeginTransaction = getMFragmentManager().beginTransaction();
        Fragment fragment = getFragment();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("w-");
        sb.append(getFragment().getTag());
        fragmentTransactionBeginTransaction.add(fragment, StringBuilderCache.release(sb));
        fragmentTransactionBeginTransaction.setMaxLifecycle(getFragment(), Lifecycle.State.STARTED);
        fragmentTransactionBeginTransaction.commitNow();
    }

    private final void scheduleViewAttach(final Fragment fragment) {
        getMFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1DxR
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                if (f == fragment) {
                    fm.unregisterFragmentLifecycleCallbacks(this);
                    FragmentRipsWrapperUI<T> fragmentRipsWrapperUI = this;
                    View myView = fragmentRipsWrapperUI.getMyView();
                    Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.widget.FrameLayout");
                    fragmentRipsWrapperUI.addViewToContainer(v, (FrameLayout) myView);
                }
            }
        }, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new FrameLayout(parent.getContext());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (!getMFragmentManager().isStateSaved()) {
            attachFragment();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentRipsWrapperUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.mFragmentManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, BalanceExecutionNormalLow.ID));
        this.fragment$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 159));
    }

    private final void moveToState(Lifecycle.State state) {
        boolean z;
        if (!getFragment().isAdded()) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getMFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.setMaxLifecycle(getFragment(), state);
        Fragment fragment = getFragment();
        if (state == Lifecycle.State.RESUMED) {
            z = true;
        } else {
            z = false;
        }
        fragment.setMenuVisibility(z);
        fragmentTransactionBeginTransaction.commitNow();
    }

    public final void addViewToContainer(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() <= 1) {
            if (view.getParent() == frameLayout) {
                return;
            }
            if (frameLayout.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
            frameLayout.addView(view);
            return;
        }
        "Design assumption violated.".toString();
        throw new IllegalStateException("Design assumption violated.");
    }
}

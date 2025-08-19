package com.ss.android.ugc.aweme.follow.tetris.component.notice;

import X.C1021840caZ;
import X.C1022310cbK;
import X.C1D7J;
import X.C20267914Cc;
import X.InterfaceC1021830caY;
import X.InterfaceC2254791D7a;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.uikit.base.AbsFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FollowFeedRedPointViewProxy implements InterfaceC2254791D7a {
    public static final /* synthetic */ int LJ = 0;
    public final Fragment LIZ;
    public final FragmentActivity LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC2254791D7a
    public final FragmentActivity getActivity() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2254791D7a
    public final boolean isViewValid() {
        Fragment fragment = this.LIZ;
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsFragment");
        return ((AbsFragment) fragment).isViewValid();
    }

    @Override // X.InterfaceC2254791D7a
    public final void LIZIZ(C20267914Cc modelWrapper) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        Fragment fragment = this.LIZ;
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.getCurrentState();
        }
        if (modelWrapper.LIZ == null) {
            Function1<C1D7J, Unit> function1 = modelWrapper.LIZLLL;
            if (function1 != null) {
                function1.invoke(new C1D7J(0, 0, null, false, 14));
                return;
            }
            return;
        }
        ((LiveData) this.LIZJ.getValue()).setValue(modelWrapper);
    }

    @Override // X.InterfaceC2254791D7a
    public final boolean LIZ(int i, String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (C1022310cbK.LIZ(Integer.valueOf(i))) {
            return false;
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        return C1021840caZ.LJFF(componentId);
    }

    public FollowFeedRedPointViewProxy(Fragment fragment, FragmentActivity activity, Handler handler) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = fragment;
        this.LIZIZ = activity;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(181));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 151));
    }
}

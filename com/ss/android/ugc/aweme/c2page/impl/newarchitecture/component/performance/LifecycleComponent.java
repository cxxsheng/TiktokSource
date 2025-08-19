package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.C0MEN;
import X.C1B8J;
import X.C1EDI;
import X.C2205161BCd;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.impl.experiment.DppDeleteDataRefOpt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LifecycleComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 241));
    public final C2205161BCd c = new LifecycleEventObserver() { // from class: X.1BCd
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
            Intrinsics.checkNotNullParameter(event, "event");
            this.a.LJJIIJZLJL().b.postValue(event);
        }
    };

    public final C0MEN LJJIIJZLJL() {
        return (C0MEN) this.b.getValue();
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        C1EDI.LIZ("C2ArchComponent : onCreate");
        LJJIIJZLJL().a.postValue(Lifecycle.Event.ON_CREATE);
    }

    @Override // X.C1B8J
    public final void LJJ() {
        C1EDI.LIZ("C2ArchComponent : onPause");
        LJJIIJZLJL().a.postValue(Lifecycle.Event.ON_PAUSE);
    }

    @Override // X.C1B8J
    public final void LJJIFFI() {
        C1EDI.LIZ("C2ArchComponent : onStart");
        LJJIIJZLJL().a.postValue(Lifecycle.Event.ON_START);
    }

    @Override // X.C1B8J
    public final void LJJII() {
        C1EDI.LIZ("C2ArchComponent : onStop");
        LJJIIJZLJL().a.postValue(Lifecycle.Event.ON_STOP);
    }

    @Override // X.C1B8J
    public final void onResume() {
        C1EDI.LIZ("C2ArchComponent : onResume");
        LJJIIJZLJL().a.postValue(Lifecycle.Event.ON_RESUME);
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        FragmentActivity activity;
        Lifecycle lifecycle;
        C1EDI.LIZ("C2ArchComponent : onDestroy");
        LJJIIJZLJL().a.postValue(Lifecycle.Event.ON_DESTROY);
        if (((Boolean) DppDeleteDataRefOpt.LIZ.getValue()).booleanValue() && (activity = LJIILIIL().getFragment().getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver(this.c);
        }
    }

    @Override // X.C1B8J
    public final void LJIILJJIL(C2FeedArguments arguments) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver(this.c);
        }
    }
}

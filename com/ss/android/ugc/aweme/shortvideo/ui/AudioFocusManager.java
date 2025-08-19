package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C1830270xcU;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;

@Deprecated(message = "这个类没用了")
/* loaded from: classes31.dex */
public final class AudioFocusManager implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int d = 0;
    public final FragmentActivity a;
    public final C1830270xcU b = new C1830270xcU(AFLambdaS334S0000000_36.get$arr$(796), AFLambdaS334S0000000_36.get$arr$(797));
    public final Lazy c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_START) {
            onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        Function0<Unit> function0;
        C1830270xcU c1830270xcU = this.b;
        if (c1830270xcU != null) {
            int i = C1830270xcU.LIZJ + 1;
            C1830270xcU.LIZJ = i;
            if (i == 1 && (function0 = c1830270xcU.LIZ) != null) {
                function0.invoke();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        Function0<Unit> function0;
        C1830270xcU c1830270xcU = this.b;
        if (c1830270xcU != null) {
            int i = C1830270xcU.LIZJ - 1;
            C1830270xcU.LIZJ = i;
            if (i == 0 && (function0 = c1830270xcU.LIZIZ) != null) {
                function0.invoke();
            }
        }
    }

    public AudioFocusManager(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
        Lazy lazy = SCreationConfig.LIZ;
        if (!SCreationConfig.LIZLLL()) {
            fragmentActivity.getLifecycle().addObserver(this);
        }
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 844));
    }
}

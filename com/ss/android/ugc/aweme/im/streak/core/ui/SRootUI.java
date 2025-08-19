package com.ss.android.ugc.aweme.im.streak.core.ui;

import X.C15NX;
import X.C15NY;
import X.C1748600vUl;
import X.C20552215Nl;
import X.InterfaceC1861020yQ5;
import X.InterfaceC20551115Na;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.streak.core.ui.SRootUI;
import com.ss.android.ugc.aweme.im.streak.core.vm.StreakLabelVM;
import com.ss.android.ugc.aweme.im.streak.settings.StreakFpsOpt;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class SRootUI<VM extends C15NX<State>, State extends InterfaceC20551115Na> implements InterfaceC1861020yQ5 {
    public View LIZ;
    public WeakReference<LifecycleOwner> LIZIZ;
    public StreakLabelVM LIZJ;
    public C15NY LIZLLL;
    public int LJFF;
    public MutableLiveData LJ = new MutableLiveData();
    public final C20552215Nl LJI = new ByteXGenericLifecycleObserver(this) { // from class: X.15Nl
        public final /* synthetic */ SRootUI<VM, State> a;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                start();
                return;
            }
            if (event == Lifecycle.Event.ON_RESUME) {
                resume();
                return;
            }
            if (event == Lifecycle.Event.ON_PAUSE) {
                pause();
            } else if (event == Lifecycle.Event.ON_STOP) {
                stop();
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                destroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void destroy() {
            this.a.getClass();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void pause() {
            this.a.getClass();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void resume() {
            this.a.getClass();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public final void start() {
            this.a.getClass();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public final void stop() {
            this.a.getClass();
        }

        {
            this.a = this;
        }
    };

    public abstract void LJ();

    @Override // X.InterfaceC1861020yQ5
    public final void LIZJ() {
        Lazy lazy = StreakFpsOpt.LIZ;
        if (StreakFpsOpt.LIZLLL) {
            LJ();
        }
    }

    public final void LIZLLL(C15NY c15ny, boolean z) {
        View view;
        ViewGroup viewGroup;
        this.LIZLLL = c15ny;
        WeakReference<View> weakReference = c15ny.LJIIIIZZ;
        if (weakReference != null && (view = weakReference.get()) != null && (view instanceof ViewGroup)) {
            View view2 = this.LIZ;
            if (view2 != null) {
                ViewParent parent = view2.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZ);
                }
                LJ();
                return;
            }
            if (!z) {
                return;
            }
            final ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42((SRootUI) this, 393);
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.15Nq
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    aLambdaS873S0100000_42.invoke();
                }
            });
            return;
        }
        C1748600vUl.LJI("parentView is null or not ViewGroup");
    }
}

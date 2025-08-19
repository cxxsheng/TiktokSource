package com.ss.android.ugc.aweme.arch.panel;

import X.InterfaceC1061360dcJ;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.panel.BasePanel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class BasePanel<CONTEXT extends InterfaceC1061360dcJ> {
    public final LifecycleOwner lifecycleOwner;
    public final Lazy mCmtContext$delegate;

    public abstract CONTEXT buildCmtContext();

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void destroy() {
        onDestroy();
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final void pause() {
        onPause();
    }

    public final void resume() {
        onResume();
    }

    public final void start() {
        onStart();
    }

    public final void stop() {
        onStop();
    }

    public final CONTEXT getMCmtContext() {
        return (CONTEXT) this.mCmtContext$delegate.getValue();
    }

    public BasePanel(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.lifecycleOwner = lifecycleOwner;
        this.mCmtContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 182));
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0dXb
            public final /* synthetic */ BasePanel<CONTEXT> a;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onStart();
                    return;
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                    return;
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.destroy();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.pause();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.resume();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                this.a.start();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                this.a.stop();
            }

            {
                this.a = this;
            }
        });
    }
}

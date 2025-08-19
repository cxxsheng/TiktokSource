package com.ss.android.ugc.dynamic.cklynx.befview;

import X.C620802Nn;
import X.InterfaceC687550QrG;
import Y.AObjectS286S0100000_16;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bef.effectsdk.view.BEFView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BEFViewController {
    public final FragmentActivity LIZ;
    public final InterfaceC687550QrG LIZIZ;
    public final FrameLayout LIZJ;
    public BEFView LIZLLL;

    public final void LIZIZ() {
        C620802Nn.LIZ(new ALambdaS847S0100000_16(this, 1110));
    }

    public final void LIZJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C620802Nn.LIZ(new ALambdaS541S0200000_16(this, effect, 117));
    }

    public static BEFView.FitMode LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return BEFView.FitMode.NO_CLIP;
                    }
                    return BEFView.FitMode.FIT_WIDTH_BOTTOM;
                }
                return BEFView.FitMode.FILL_SCREEN;
            }
            return BEFView.FitMode.FIT_HEIGHT;
        }
        return BEFView.FitMode.FIT_WIDTH;
    }

    public BEFViewController(DynamicVideoRecordActivity activity, InterfaceC687550QrG cameraApi, FrameLayout befContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(befContainer, "befContainer");
        this.LIZ = activity;
        this.LIZIZ = cameraApi;
        this.LIZJ = befContainer;
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0R3p
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                BEFView bEFView = this.a.LIZLLL;
                if (bEFView != null) {
                    bEFView.onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                BEFView bEFView = this.a.LIZLLL;
                if (bEFView != null) {
                    bEFView.onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                BEFView bEFView = this.a.LIZLLL;
                if (bEFView != null) {
                    bEFView.onResume();
                }
            }
        });
        cameraApi.oS0().observe(activity, new AObjectS286S0100000_16(this, 583));
    }
}

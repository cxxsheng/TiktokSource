package com.ss.android.ugc.gamora.editor.effectsticker.ui;

import X.C0R66;
import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AutoPlayLottieView extends LottieAnimationView implements ByteXGenericLifecycleObserver {
    public String a;
    public LifecycleOwner b;

    public AutoPlayLottieView() {
        throw null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onLifecycleResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onLifecyclePause();
        }
    }

    public final String getAnimationUrl() {
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onLifecyclePause() {
        if (isAnimating()) {
            pauseAnimation();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onLifecycleResume() {
        if (!isAnimating()) {
            resumeAnimation();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        Activity activity;
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        Context context = getContext();
        if (!(context instanceof Activity)) {
            while (true) {
                if (context instanceof ContextWrapper) {
                    context = ((ContextWrapper) context).getBaseContext();
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                } else {
                    activity = null;
                    break;
                }
            }
        } else {
            activity = (Activity) context;
        }
        if (activity instanceof FragmentActivity) {
            LifecycleOwner lifecycleOwnerLJI = C0R66.LJI(this, (ComponentActivity) activity);
            this.b = lifecycleOwnerLJI;
            if (lifecycleOwnerLJI != null && (lifecycle = lifecycleOwnerLJI.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Context context = getContext();
        if (!(context instanceof Activity)) {
            while (true) {
                if (context instanceof ContextWrapper) {
                    context = ((ContextWrapper) context).getBaseContext();
                    if (context instanceof Activity) {
                        break;
                    }
                } else {
                    context = null;
                    break;
                }
            }
        }
        if ((context instanceof FragmentActivity) && (lifecycleOwner = this.b) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void setAnimationFromUrl(String str) {
        super.setAnimationFromUrl(str);
        this.a = str;
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.view.View
    public final void buildDrawingCache(boolean z) {
        Object objCreateFailure;
        try {
            super.buildDrawingCache(z);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.ui.aut29", "budra3ca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "");
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ui.aut29", "com_ss_android_ugc_gamora_editor_effectsticker_ui_AutoPlayLottieView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayLottieView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        try {
            getRepeatMode();
            if (isShown()) {
                if (!isAnimating()) {
                    resumeAnimation();
                }
            } else {
                if (!isAnimating()) {
                    return;
                }
                pauseAnimation();
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ui.aut29", "ovis1cha1", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
    }
}

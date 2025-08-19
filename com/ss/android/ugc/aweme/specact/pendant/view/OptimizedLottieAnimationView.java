package com.ss.android.ugc.aweme.specact.pendant.view;

import X.C0XNL;
import X.C1149970fvE;
import X.InterfaceC1383410lzk;
import X.InterfaceC1383420lzl;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class OptimizedLottieAnimationView extends LottieAnimationView implements ByteXGenericLifecycleObserver {
    public boolean a;
    public boolean b;
    public boolean c;
    public InterfaceC1383410lzk d;
    public final List<InterfaceC1383420lzl> e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onLifecycleResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onLifecyclePause();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ComponentCallbacks2 componentCallbacks2LIZJ = LIZJ(this);
        if (componentCallbacks2LIZJ instanceof LifecycleOwner) {
            ((LifecycleOwner) componentCallbacks2LIZJ).getLifecycle().addObserver(this);
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ComponentCallbacks2 componentCallbacks2LIZJ = LIZJ(this);
        if (componentCallbacks2LIZJ instanceof LifecycleOwner) {
            ((LifecycleOwner) componentCallbacks2LIZJ).getLifecycle().removeObserver(this);
        }
        ImageStopLossLanect.clearImage(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onLifecyclePause() {
        if (!this.b) {
            this.b = true;
            boolean zIsAnimating = isAnimating();
            if (this.c) {
                this.a = zIsAnimating;
            }
            if (zIsAnimating) {
                pauseAnimation();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onLifecycleResume() {
        if (this.b) {
            this.b = false;
            if (this.a && this.c) {
                resumeAnimation();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public final void setOnConfigurationChangedListener(InterfaceC1383410lzk l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.d = l;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        InterfaceC1383410lzk interfaceC1383410lzk = this.d;
        if (interfaceC1383410lzk != null) {
            interfaceC1383410lzk.onChanged();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void setComposition(LottieComposition composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        super.setComposition(composition);
        onVisibilityChanged(this, getVisibility());
    }

    public static Activity LIZJ(View view) {
        if (view != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (context instanceof Activity) {
                return (Activity) context;
            }
            while (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
                Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
                if (context instanceof Activity) {
                    return (Activity) context;
                }
            }
            return null;
        }
        return null;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.v.opt15", "com_ss_android_ugc_aweme_specact_pendant_view_OptimizedLottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OptimizedLottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.view.View
    public final void onVisibilityChanged(final View changedView, final int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        C1149970fvE.LJI(new Runnable() { // from class: X.0lzi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC1383420lzl> list = this.a.e;
                View view = changedView;
                int i2 = i;
                Iterator<InterfaceC1383420lzl> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(i2, view);
                }
                if (i == 0) {
                    ((ArrayList) this.a.e).clear();
                }
            }
        });
        try {
            getRepeatMode();
            if (isShown()) {
                if (!this.c) {
                    this.c = true;
                    if (!this.b && this.a) {
                        resumeAnimation();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.c) {
                return;
            }
            this.c = false;
            boolean zIsAnimating = isAnimating();
            if (!this.b) {
                this.a = zIsAnimating;
            }
            if (!zIsAnimating) {
                return;
            }
            pauseAnimation();
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.v.opt15", "ovis1cha1", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizedLottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new ArrayList();
    }
}

package com.ss.android.ugc.aweme.editSticker.text;

import X.C0SZM;
import X.C0T36;
import X.C0XNL;
import X.C1360580lOv;
import X.C1363400lTT;
import X.C1773190w8Q;
import X.C410370FwG;
import X.C620802Nn;
import X.C744620T2r;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public abstract class KeyBoardLayout extends FrameLayout {
    public final InputMethodManager a;
    public C1363400lTT b;
    public boolean c;
    public boolean d;
    public ObjectAnimator e;
    public ObjectAnimator f;
    public boolean g;
    public boolean h;
    public final Lazy i;

    public void LIZ() {
    }

    public void LIZIZ() {
    }

    public void LJ(boolean z, int i, Bundle bundle) {
    }

    public boolean LJFF() {
        return false;
    }

    public void LJI(int i) {
    }

    public void LJII() {
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ(int i, Bundle bundle) {
    }

    public void LJIIJ() {
    }

    public void LJIIJJI() {
    }

    public abstract IBinder getEditTextWindowToken();

    public final ObjectAnimator getCloseAnimator() {
        return this.f;
    }

    public final boolean getHideRequestFlag() {
        return this.h;
    }

    public final ObjectAnimator getOpenAnimator() {
        return this.e;
    }

    public final boolean getShowRequestFlag() {
        return this.g;
    }

    private final C1360580lOv getKeyboardChangeListener() {
        return (C1360580lOv) this.i.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1363400lTT c1363400lTT = this.b;
        if (c1363400lTT != null) {
            c1363400lTT.LIZ();
        }
    }

    public final void LIZJ() {
        if (this.c) {
            LIZLLL(true);
            return;
        }
        if (this.d && this.f == null) {
            ObjectAnimator objectAnimator = this.e;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this.e = null;
            LIZ();
            this.f = C0SZM.LIZ(new C744620T2r(this), this);
            C620802Nn.LIZ(new ALambdaS860S0100000_29(this, 254));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0SrS] */
    public final void LJIILIIL() {
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            setVisibility(0);
            this.f = null;
        }
        if (!this.d && this.e == null) {
            this.d = true;
            LIZIZ();
            this.e = C0SZM.LIZIZ(new Animator.AnimatorListener() { // from class: X.0SrS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setOpenAnimator(null);
                    this.a.LJIIIIZZ();
                }
            }, this);
            if (C410370FwG.LIZ(C0T36.LJIIIIZZ().LJI())) {
                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                Context context = getContext();
                c1773190w8Q.getClass();
                C1773190w8Q.LIZ(R.string.__res_0x7f112220, 1, context);
            }
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lOt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJJI();
                }
            });
        }
    }

    public final void setCloseAnimator(ObjectAnimator objectAnimator) {
        this.f = objectAnimator;
    }

    public final void setHideRequestFlag(boolean z) {
        this.h = z;
    }

    public final void setKeyboardShowing(boolean z) {
        this.c = z;
    }

    public final void setOpenAnimator(ObjectAnimator objectAnimator) {
        this.e = objectAnimator;
    }

    public final void setShow(boolean z) {
        this.d = z;
    }

    public final void setShowRequestFlag(boolean z) {
        this.g = z;
    }

    private final void initKeyBoard(Context context) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C1363400lTT c1363400lTT = new C1363400lTT((Activity) context, null, null);
        c1363400lTT.LIZIZ(getKeyboardChangeListener());
        this.b = c1363400lTT;
    }

    public final void LIZLLL(final boolean z) {
        if (!this.c) {
            LJ(z, 1, null);
            return;
        }
        this.h = z;
        IBinder editTextWindowToken = getEditTextWindowToken();
        if (editTextWindowToken == null) {
            return;
        }
        this.a.hideSoftInputFromWindow(editTextWindowToken, 0, new ResultReceiver() { // from class: com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout$hideKeyBoard$1$1
            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                this.a.LJ(z, i, bundle);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }
        });
    }

    public final void LJIIL(View view) {
        if (this.c) {
            LJIIIZ(0, null);
        } else if (view == null) {
            LJIIIZ(-1, null);
        } else {
            this.g = true;
            this.a.showSoftInput(view, 2, new ResultReceiver() { // from class: com.ss.android.ugc.aweme.editSticker.text.KeyBoardLayout$showKeyboard$1
                {
                    super(null);
                }

                @Override // android.os.ResultReceiver
                public final void onReceiveResult(int i, Bundle bundle) {
                    this.a.LJIIIZ(i, bundle);
                }
            });
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.KeyBoardLayout", "com_ss_android_ugc_aweme_editSticker_text_KeyBoardLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KeyBoardLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyBoardLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.a = (InputMethodManager) systemService;
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 255));
        initKeyBoard(context);
    }
}

package com.ss.android.ugc.gamora.editor.image.ui;

import X.C0XNL;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class DotIndicatorView extends LinearLayout {
    public final int a;
    public final int b;
    public int c;
    public int d;
    public final int e;
    public int f;
    public final ArrayList<ImageView> g;

    public final void LIZ(int i) {
        this.g.get(i).setImageResource(R.drawable.__res_0x7f0806d4);
    }

    public final TransitionDrawable LIZJ(int i) {
        if (i >= 0 && i < this.f) {
            Drawable drawable = this.g.get(i).getDrawable();
            if (drawable instanceof TransitionDrawable) {
                return (TransitionDrawable) drawable;
            }
            this.g.get(i).setImageResource(R.drawable.__res_0x7f0806d4);
            Drawable drawable2 = this.g.get(i).getDrawable();
            Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
            return (TransitionDrawable) drawable2;
        }
        return null;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.ui.DotIndicatorView", "com_ss_android_ugc_gamora_editor_image_ui_DotIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        int i = this.b + this.a;
        if (z) {
            i = -i;
        }
        int i2 = this.f;
        for (int i3 = 0; i3 < i2; i3++) {
            ImageView imageView = this.g.get(i3);
            Intrinsics.checkNotNullExpressionValue(imageView, "get(...)");
            ImageView imageView2 = imageView;
            animatorSet.playTogether(ObjectAnimator.ofFloat(imageView2, "translationX", imageView2.getTranslationX(), imageView2.getTranslationX() + i));
        }
        animatorSet.setDuration(200L);
        animatorSet.start();
    }

    public final void LIZLLL(int i) {
        boolean z;
        boolean z2;
        int i2;
        if (i == this.c) {
            return;
        }
        if (i >= 0 && i < this.f) {
            int i3 = this.f;
            int i4 = this.e;
            if (i3 <= i4) {
                this.d = i;
            } else {
                int i5 = i3 - (i4 - 1);
                if (i < i3 && i5 <= i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int i6 = i3 - i4;
                    i2 = (this.a + this.b) * i6;
                    this.d = (i - i3) - i4;
                    LIZIZ(i6, 200L, true);
                    int i7 = this.f;
                    for (int i8 = i7 - (this.e - 1); i8 < i7; i8++) {
                        LIZ(i8);
                    }
                } else {
                    if (2 <= i) {
                        if (i < i5) {
                            z2 = true;
                        }
                        i2 = 0;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        this.d = 1;
                        int i9 = i - 1;
                        i2 = (this.a + this.b) * i9;
                        int i10 = i4 + i9;
                        LIZIZ(i9, 200L, true);
                        LIZIZ(i10, 0L, false);
                        for (int i11 = i; i11 < i10; i11++) {
                            LIZ(i11);
                        }
                    } else {
                        if (i >= 0 && i < 2) {
                            this.d = i;
                            int i12 = i4 - 1;
                            for (int i13 = 0; i13 < i12; i13++) {
                                LIZ(i13);
                            }
                            LIZIZ(this.e - 1, 0L, false);
                        }
                        i2 = 0;
                    }
                }
                float x = this.g.get(0).getX();
                int i14 = this.f;
                for (int i15 = 0; i15 < i14; i15++) {
                    ImageView imageView = this.g.get(i15);
                    Intrinsics.checkNotNullExpressionValue(imageView, "get(...)");
                    ImageView imageView2 = imageView;
                    imageView2.setX((imageView2.getX() - i2) - x);
                }
            }
            TransitionDrawable transitionDrawableLIZJ = LIZJ(this.c);
            if (transitionDrawableLIZJ != null) {
                transitionDrawableLIZJ.reverseTransition(CameraPositionSearchWaitTime.DEFAULT);
            }
            TransitionDrawable transitionDrawableLIZJ2 = LIZJ(i);
            if (transitionDrawableLIZJ2 != null) {
                transitionDrawableLIZJ2.startTransition(CameraPositionSearchWaitTime.DEFAULT);
            }
            this.c = i;
        }
    }

    public final void setCount(int i) {
        int i2;
        int i3;
        if (i <= 1) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.g.clear();
        this.d = 0;
        this.c = 0;
        this.f = i;
        int i4 = this.e;
        if (i >= i4) {
            i3 = this.a * i4;
            i2 = (i4 - 1) * this.b;
        } else {
            i2 = this.a * i;
            i3 = (i - 1) * this.b;
        }
        getLayoutParams().width = i3 + i2;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).gravity = 1;
        int i5 = 0;
        do {
            int i6 = this.a;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i6, i6);
            if (i5 > 0) {
                layoutParams2.setMargins(this.b, 0, 0, 0);
            }
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.__res_0x7f0806d4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
            Intrinsics.checkNotNull(imageView, "null cannot be cast to non-null type android.view.View");
            addView(imageView);
            this.g.add(imageView);
            i5++;
        } while (i5 < i);
        TransitionDrawable transitionDrawableLIZJ = LIZJ(0);
        if (transitionDrawableLIZJ != null) {
            transitionDrawableLIZJ.startTransition(0);
        }
        int i7 = this.e;
        if (i > i7) {
            LIZIZ(i7 - 1, 200L, false);
        }
    }

    public final void setSelectedIndex(int i) {
        int i2 = this.c;
        if (i != i2 && i >= 0 && i < this.f) {
            if (this.f <= this.e) {
                if (Math.abs(i - i2) == 1) {
                    if (i > this.c) {
                        TransitionDrawable transitionDrawableLIZJ = LIZJ(this.d);
                        if (transitionDrawableLIZJ != null) {
                            transitionDrawableLIZJ.reverseTransition(CameraPositionSearchWaitTime.DEFAULT);
                        }
                        TransitionDrawable transitionDrawableLIZJ2 = LIZJ(this.c + 1);
                        if (transitionDrawableLIZJ2 != null) {
                            transitionDrawableLIZJ2.startTransition(CameraPositionSearchWaitTime.DEFAULT);
                        }
                        this.c++;
                        this.d++;
                        return;
                    }
                    TransitionDrawable transitionDrawableLIZJ3 = LIZJ(this.d);
                    if (transitionDrawableLIZJ3 != null) {
                        transitionDrawableLIZJ3.reverseTransition(CameraPositionSearchWaitTime.DEFAULT);
                    }
                    TransitionDrawable transitionDrawableLIZJ4 = LIZJ(this.c - 1);
                    if (transitionDrawableLIZJ4 != null) {
                        transitionDrawableLIZJ4.startTransition(CameraPositionSearchWaitTime.DEFAULT);
                    }
                    this.c--;
                    this.d--;
                    return;
                }
                LIZLLL(i);
                return;
            }
            if (Math.abs(i - i2) == 1) {
                int i3 = this.c;
                if (i > i3) {
                    int i4 = this.e;
                    int i5 = i4 / 2;
                    int i6 = this.d;
                    if (i6 == (i4 - 1) - i5 && i3 != (this.f - 1) - i5) {
                        LJ(true);
                        int i7 = this.c;
                        if (i7 != ((this.f - 1) - i5) - 1) {
                            LIZIZ(i7 + i5 + 1, 200L, false);
                        }
                        LIZ(this.c + i5);
                        LIZIZ((this.c + 4) - (this.e - 1), 200L, true);
                    } else {
                        this.d = i6 + 1;
                    }
                    TransitionDrawable transitionDrawableLIZJ5 = LIZJ(this.c);
                    if (transitionDrawableLIZJ5 != null) {
                        transitionDrawableLIZJ5.reverseTransition(CameraPositionSearchWaitTime.DEFAULT);
                    }
                    TransitionDrawable transitionDrawableLIZJ6 = LIZJ(this.c + 1);
                    if (transitionDrawableLIZJ6 != null) {
                        transitionDrawableLIZJ6.startTransition(CameraPositionSearchWaitTime.DEFAULT);
                    }
                    this.c++;
                    return;
                }
                int i8 = this.e / 2;
                int i9 = this.d;
                if (i9 == i8 && i3 != i8) {
                    LJ(false);
                    if (this.c != i8 + 1) {
                        LIZIZ((r4 - i8) - 1, 200L, true);
                    }
                    LIZ(this.c - i8);
                    LIZIZ((this.c + i8) - 1, 200L, false);
                } else {
                    this.d = i9 - 1;
                }
                TransitionDrawable transitionDrawableLIZJ7 = LIZJ(this.c);
                if (transitionDrawableLIZJ7 != null) {
                    transitionDrawableLIZJ7.reverseTransition(CameraPositionSearchWaitTime.DEFAULT);
                }
                TransitionDrawable transitionDrawableLIZJ8 = LIZJ(this.c - 1);
                if (transitionDrawableLIZJ8 != null) {
                    transitionDrawableLIZJ8.startTransition(CameraPositionSearchWaitTime.DEFAULT);
                }
                this.c--;
                return;
            }
            LIZLLL(i);
        }
    }

    public DotIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g = new ArrayList<>();
        this.a = UnitUtils.dp2px(4.0d);
        this.b = UnitUtils.dp2px(4.0d);
        this.e = 7;
    }

    public final void LIZIZ(final int i, long j, boolean z) {
        if (z) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0BCq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g.get(i).setImageResource(R.drawable.__res_0x7f0806d8);
                }
            }, j);
        } else {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0BCr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g.get(i).setImageResource(R.drawable.__res_0x7f0806d6);
                }
            }, j);
        }
    }
}

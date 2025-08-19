package com.bytedance.locallife.poi.newdetail.widget.seekbar;

import X.C0XNL;
import X.C1HU3;
import X.C207598165h;
import X.C2362601HTr;
import X.C2362611HTs;
import X.C2362621HTt;
import X.C2362631HTu;
import X.C2362641HTv;
import X.C2362651HTw;
import X.C2362671HTy;
import X.C2362681HTz;
import X.C846590X2w;
import X.RunnableC2362661HTx;
import Y.AUListenerS175S0300000_51;
import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.locallife.poi.newdetail.widget.seekbar.SeekBarState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class PoiSeekBar extends AppCompatSeekBar {
    public boolean A;
    public final C2362631HTu B;
    public Function2<? super MotionEvent, ? super Float, Integer> C;
    public boolean D;
    public boolean E;
    public C2362621HTt F;
    public final SeekBarState G;
    public final RunnableC2362661HTx H;
    public C2362621HTt a;
    public C2362621HTt b;
    public C2362621HTt c;
    public C2362621HTt d;
    public C207598165h e;
    public final int f;
    public final int g;
    public final int h;
    public boolean i;
    public long j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8051m;
    public boolean n;
    public LayerDrawable o;
    public Drawable p;
    public Drawable q;
    public Drawable r;
    public Drawable s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f8052t;
    public boolean u;
    public float v;
    public float w;
    public float x;
    public int y;
    public final C846590X2w z;

    public final C1HU3 getOnVisibilityChangeListener() {
        return null;
    }

    public final void setOnVisibilityChangeListener(C1HU3 c1hu3) {
    }

    public final Drawable getBgDrawable() {
        return this.q;
    }

    public final long getDurationOfReset() {
        return this.j;
    }

    public final boolean getEnableTimeOut() {
        return this.D;
    }

    public final boolean getForbidAnchorUpdate() {
        return this.l;
    }

    public final C2362621HTt getMCurrentSeekbarConfig() {
        return this.F;
    }

    public final Function2<MotionEvent, Float, Integer> getMapper() {
        return this.C;
    }

    public final Drawable getProDrawable() {
        return this.r;
    }

    public final boolean getResumeByDragRelease() {
        return this.E;
    }

    public final Drawable getSecondProDrawable() {
        return this.s;
    }

    public final Drawable getThumbDrawable() {
        return this.p;
    }

    public final C207598165h getTotalSeekbarConfig() {
        return this.e;
    }

    public final SeekBarState.State getState() {
        return this.G.LIZIZ;
    }

    private final float getScale() {
        int max = getMax();
        if (max > 0) {
            return getProgress() / max;
        }
        return 0.0f;
    }

    public final C2362621HTt getActiveStyleConfig() {
        if (this.b == null) {
            this.b = PoiSeekbarConfigHolder.LIZIZ();
        }
        return this.b;
    }

    public final C2362621HTt getDefaultStyleConfig() {
        if (this.a == null) {
            Lazy lazy = PoiSeekbarConfigHolder.LIZ;
            this.a = new C2362621HTt();
        }
        return this.a;
    }

    public final C2362621HTt getDragStyleConfig() {
        if (this.c == null) {
            this.c = PoiSeekbarConfigHolder.LIZJ();
        }
        return this.c;
    }

    public final void LJIIIZ() {
        if (!this.u || !isEnabled() || getVisibility() != 0) {
            return;
        }
        this.z.onStopTrackingTouch(this);
        this.u = false;
        if (this.i) {
            LJFF(SeekBarState.Action.RELEASE);
            if (this.D) {
                TimonTransmit.android_view_View_removeCallbacks(this, this.H);
                TimonTransmit.android_view_View_postDelayed(this, this.H, this.j);
            }
        }
    }

    public final C2362621HTt getFrozenStyleConfig() {
        if (this.d == null) {
            Lazy lazy = PoiSeekbarConfigHolder.LIZ;
            C2362621HTt c2362621HTt = new C2362621HTt();
            C2362651HTw c2362651HTw = c2362621HTt.LIZIZ;
            if (c2362651HTw != null) {
                c2362651HTw.LIZ = 20;
            }
            if (c2362651HTw != null) {
                c2362651HTw.LIZIZ = -1;
            }
            C2362641HTv c2362641HTv = c2362621HTt.LJ;
            if (c2362641HTv != null) {
                c2362641HTv.LJ = 0;
                c2362641HTv.LIZ = 0;
                c2362641HTv.LIZIZ = 0;
                c2362641HTv.LIZJ = 0;
            }
            C2362671HTy c2362671HTy = c2362621HTt.LIZJ;
            if (c2362671HTy != null) {
                c2362671HTy.LIZ = 51;
                c2362671HTy.LIZIZ = -1;
            }
            c2362621HTt.LJI = PoiSeekbarConfigHolder.LIZJ;
            this.d = c2362621HTt;
        }
        return this.d;
    }

    public final void setActiveStyleConfig(C2362621HTt c2362621HTt) {
        this.b = c2362621HTt;
    }

    public final void setBgDrawable(Drawable drawable) {
        this.q = drawable;
    }

    public final void setDefaultStyleConfig(C2362621HTt c2362621HTt) {
        this.a = c2362621HTt;
    }

    public final void setDragStyleConfig(C2362621HTt c2362621HTt) {
        this.c = c2362621HTt;
    }

    public final void setDurationOfReset(long j) {
        this.j = j;
    }

    public final void setEnableTimeOut(boolean z) {
        this.D = z;
    }

    public final void setForbidAnchorUpdate(boolean z) {
        this.l = z;
    }

    public final void setFrozenStyleConfig(C2362621HTt c2362621HTt) {
        this.d = c2362621HTt;
    }

    public final void setMapper(Function2<? super MotionEvent, ? super Float, Integer> function2) {
        this.C = function2;
    }

    public final void setMultiStateStyle(boolean z) {
        this.i = z;
    }

    public final void setProDrawable(Drawable drawable) {
        this.r = drawable;
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        super.setProgress(i);
    }

    public final void setResumeByDragRelease(boolean z) {
        this.E = z;
    }

    public final void setSecondProDrawable(Drawable drawable) {
        this.s = drawable;
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
    }

    public final void setThumbDrawable(Drawable drawable) {
        this.p = drawable;
    }

    public final void setTotalSeekbarConfig(C207598165h c207598165h) {
        this.e = c207598165h;
    }

    public final void setUseAnimation(boolean z) {
        this.k = z;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        getVisibility();
        super.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    public final void LIZIZ(SeekBar.OnSeekBarChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C846590X2w c846590X2w = this.z;
        c846590X2w.getClass();
        if (!((ArrayList) c846590X2w.a).contains(listener)) {
            ((ArrayList) c846590X2w.a).add(listener);
        }
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        if (!this.A) {
            super.setOnSeekBarChangeListener(onSeekBarChangeListener);
            this.A = true;
        } else if (onSeekBarChangeListener != null) {
            LIZIZ(onSeekBarChangeListener);
        }
    }

    public final void LIZLLL(SeekBarState.State state) {
        int i = C2362611HTs.LIZIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LIZJ(getDragStyleConfig());
                        return;
                    }
                    return;
                }
                LIZJ(getActiveStyleConfig());
                return;
            }
            LIZJ(getDefaultStyleConfig());
            return;
        }
        LIZJ(getFrozenStyleConfig());
    }

    public final boolean LJII(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int measuredWidth = getMeasuredWidth() + i;
        int measuredHeight = getMeasuredHeight() + i2;
        if (rawX <= i || rawX >= measuredWidth || rawY <= i2 || rawY >= measuredHeight) {
            return false;
        }
        return true;
    }

    public final void setState(SeekBarState.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        SeekBarState seekBarState = this.G;
        SeekBarState.State state2 = seekBarState.LIZIZ;
        seekBarState.getClass();
        Intrinsics.checkNotNullParameter(state2, "<set-?>");
        seekBarState.LIZJ = state2;
        SeekBarState seekBarState2 = this.G;
        seekBarState2.getClass();
        seekBarState2.LIZIZ = state;
        LIZLLL(state);
        this.B.LIZ(this.G.LIZJ, state, null);
    }

    public final void LJI(C2362621HTt c2362621HTt) {
        if (c2362621HTt == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(c2362621HTt.LJFF.LIZ);
        TimeInterpolator timeInterpolator = c2362621HTt.LJFF.LIZIZ;
        if (timeInterpolator == null) {
            Lazy lazy = PoiSeekbarConfigHolder.LIZ;
            timeInterpolator = (SpringInterpolator) PoiSeekbarConfigHolder.LIZ.getValue();
        }
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        C2362621HTt c2362621HTt2 = this.F;
        if (c2362621HTt2 != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS175S0300000_51(c2362621HTt2.LIZ(), c2362621HTt, this, 0));
            valueAnimatorOfFloat.start();
        }
        this.f8052t = valueAnimatorOfFloat;
    }

    public final void LJFF(SeekBarState.Action action) {
        SeekBarState.State state;
        Intrinsics.checkNotNullParameter(action, "action");
        SeekBarState seekBarState = this.G;
        seekBarState.getClass();
        SeekBarState.State state2 = seekBarState.LIZIZ;
        switch (C2362601HTr.LIZIZ[action.ordinal()]) {
            case 1:
                state = SeekBarState.State.FROZEN;
                break;
            case 2:
            case 3:
                state = SeekBarState.State.DEFAULT;
                break;
            case 4:
                if (C2362601HTr.LIZ[seekBarState.LIZIZ.ordinal()] == 1) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 5:
                if (C2362601HTr.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 6:
                int i = C2362601HTr.LIZ[seekBarState.LIZIZ.ordinal()];
                if (i != 1 && i != 2) {
                    state = seekBarState.LIZIZ;
                    break;
                } else {
                    state = SeekBarState.State.DRAGGING;
                    break;
                }
            case 7:
                if (C2362601HTr.LIZ[seekBarState.LIZIZ.ordinal()] == 3) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = SeekBarState.State.ACTIVE;
                    break;
                }
            case 8:
                if (C2362601HTr.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 9:
                if (C2362601HTr.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 10:
                if (C2362601HTr.LIZ[seekBarState.LIZIZ.ordinal()] == 1) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
        seekBarState.LIZIZ = state;
        if (state2 != state || action == SeekBarState.Action.VIDEO_CHANGE || action == SeekBarState.Action.PAUSE) {
            seekBarState.LIZJ = state2;
            seekBarState.LIZ.invoke(state, action);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float r0 = r5.getX()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L5a
            float r0 = r5.getY()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L5a
            float r0 = r5.getX()
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r0 = r5.getY()
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r2 = (float) r1
            float r1 = (float) r0
            android.graphics.drawable.Drawable r0 = r4.getBackground()
            if (r0 == 0) goto L34
            r0.setHotspot(r2, r1)
        L34:
            kotlin.jvm.functions.Function2<? super android.view.MotionEvent, ? super java.lang.Float, java.lang.Integer> r1 = r4.C
            r3 = 0
            if (r1 == 0) goto L5b
            float r0 = r4.x
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r1.invoke(r5, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 < 0) goto L5b
            int r3 = r1.intValue()
        L57:
            r4.setProgress(r3)
        L5a:
            return
        L5b:
            int r2 = r4.getWidth()
            int r0 = r4.getPaddingLeft()
            int r2 = r2 - r0
            int r0 = r4.getPaddingRight()
            int r2 = r2 - r0
            float r1 = r4.x
            float r0 = (float) r2
            float r1 = r1 / r0
            int r0 = r4.getMax()
            float r0 = (float) r0
            float r1 = r1 * r0
            int r0 = r4.getProgress()
            float r0 = (float) r0
            float r1 = r1 + r0
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            float r0 = r1.floatValue()
            boolean r0 = java.lang.Float.isNaN(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L57
            float r0 = r1.floatValue()
            int r3 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.widget.seekbar.PoiSeekBar.LJIIJ(android.view.MotionEvent):void");
    }

    public final void LIZJ(C2362621HTt c2362621HTt) {
        C2362641HTv c2362641HTv;
        GradientDrawable gradientDrawable;
        Drawable drawable;
        int level;
        Drawable drawable2;
        GradientDrawable gradientDrawable2;
        int i;
        this.F = c2362621HTt;
        if (c2362621HTt != null) {
            if (getDefaultStyleConfig() != null) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                int i2 = c2362621HTt.LJI;
                int i3 = c2362621HTt.LJII;
                int i4 = c2362621HTt.LJIIIIZZ;
                layoutParams.height = i2 + i3 + i4;
                setPadding(c2362621HTt.LJIIIZ, i3, c2362621HTt.LJIIJ, i4);
            }
            if (c2362621HTt != null) {
                C2362651HTw c2362651HTw = c2362621HTt.LIZIZ;
                int level2 = 0;
                int i5 = 255;
                if (c2362651HTw != null) {
                    Drawable drawable3 = c2362651HTw.LIZLLL;
                    if (drawable3 != null) {
                        LayerDrawable layerDrawable = this.o;
                        if (layerDrawable != null) {
                            layerDrawable.setDrawableByLayerId(this.h, drawable3);
                        }
                    } else {
                        LayerDrawable layerDrawable2 = this.o;
                        if (layerDrawable2 != null) {
                            int numberOfLayers = layerDrawable2.getNumberOfLayers();
                            for (int i6 = 0; i6 < numberOfLayers; i6++) {
                                if (layerDrawable2.getId(i6) == this.h) {
                                    Drawable drawable4 = layerDrawable2.getDrawable(i6);
                                    if ((drawable4 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawable4) != null) {
                                        if (c2362651HTw.LIZJ) {
                                            i = 2;
                                        } else {
                                            i = 0;
                                        }
                                        gradientDrawable2.setStroke(i, 352321535);
                                        int i7 = c2362651HTw.LIZ;
                                        int i8 = c2362651HTw.LIZIZ;
                                        int iAlpha = Color.alpha(i8);
                                        int iRed = Color.red(i8);
                                        int iGreen = Color.green(i8);
                                        int iBlue = Color.blue(i8);
                                        if (i7 < 0) {
                                            c2362651HTw.LIZ = iAlpha;
                                            gradientDrawable2.setColor(Color.argb(iAlpha, iRed, iGreen, iBlue));
                                        } else {
                                            if (i7 > 255) {
                                                i7 = 255;
                                            }
                                            gradientDrawable2.setColor(Color.argb(i7, iRed, iGreen, iBlue));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (c2362621HTt != null) {
                    C2362671HTy c2362671HTy = c2362621HTt.LIZJ;
                    if (c2362671HTy != null) {
                        Drawable drawable5 = c2362671HTy.LIZJ;
                        if (drawable5 != null) {
                            LayerDrawable layerDrawable3 = this.o;
                            if (layerDrawable3 != null && (drawable2 = layerDrawable3.getDrawable(2)) != null) {
                                level = drawable2.getLevel();
                            } else {
                                level = 0;
                            }
                            LayerDrawable layerDrawable4 = this.o;
                            if (layerDrawable4 != null) {
                                int i9 = this.f;
                                drawable5.setLevel(level);
                                layerDrawable4.setDrawableByLayerId(i9, drawable5);
                            }
                        } else {
                            LayerDrawable layerDrawable5 = this.o;
                            if (layerDrawable5 != null) {
                                int numberOfLayers2 = layerDrawable5.getNumberOfLayers();
                                for (int i10 = 0; i10 < numberOfLayers2; i10++) {
                                    if (layerDrawable5.getId(i10) == this.f) {
                                        Drawable drawable6 = layerDrawable5.getDrawable(i10);
                                        if ((drawable6 instanceof ClipDrawable) && drawable6 != null) {
                                            int i11 = c2362671HTy.LIZ;
                                            int i12 = c2362671HTy.LIZIZ;
                                            int iAlpha2 = Color.alpha(i12);
                                            int iRed2 = Color.red(i12);
                                            int iGreen2 = Color.green(i12);
                                            int iBlue2 = Color.blue(i12);
                                            if (i11 < 0) {
                                                c2362671HTy.LIZ = iAlpha2;
                                                drawable6.setColorFilter(Color.argb(iAlpha2, iRed2, iGreen2, iBlue2), PorterDuff.Mode.SRC);
                                            } else {
                                                if (i11 > 255) {
                                                    i11 = 255;
                                                }
                                                drawable6.setColorFilter(Color.argb(i11, iRed2, iGreen2, iBlue2), PorterDuff.Mode.SRC);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (c2362621HTt != null) {
                        C2362681HTz c2362681HTz = c2362621HTt.LIZLLL;
                        if (c2362681HTz != null) {
                            Drawable drawable7 = c2362681HTz.LIZJ;
                            if (drawable7 != null) {
                                LayerDrawable layerDrawable6 = this.o;
                                if (layerDrawable6 != null && (drawable = layerDrawable6.getDrawable(1)) != null) {
                                    level2 = drawable.getLevel();
                                }
                                LayerDrawable layerDrawable7 = this.o;
                                if (layerDrawable7 != null) {
                                    int i13 = this.g;
                                    drawable7.setLevel(level2);
                                    layerDrawable7.setDrawableByLayerId(i13, drawable7);
                                }
                            } else {
                                LayerDrawable layerDrawable8 = this.o;
                                if (layerDrawable8 != null) {
                                    int numberOfLayers3 = layerDrawable8.getNumberOfLayers();
                                    while (level2 < numberOfLayers3) {
                                        if (layerDrawable8.getId(level2) == this.g) {
                                            Drawable drawable8 = layerDrawable8.getDrawable(level2);
                                            if ((drawable8 instanceof ClipDrawable) && drawable8 != null) {
                                                int i14 = c2362681HTz.LIZ;
                                                int i15 = c2362681HTz.LIZIZ;
                                                int iAlpha3 = Color.alpha(i15);
                                                int iRed3 = Color.red(i15);
                                                int iGreen3 = Color.green(i15);
                                                int iBlue3 = Color.blue(i15);
                                                if (i14 < 0) {
                                                    c2362681HTz.LIZ = iAlpha3;
                                                    drawable8.setColorFilter(Color.argb(iAlpha3, iRed3, iGreen3, iBlue3), PorterDuff.Mode.SRC);
                                                } else {
                                                    if (i14 > 255) {
                                                        i14 = 255;
                                                    }
                                                    drawable8.setColorFilter(Color.argb(i14, iRed3, iGreen3, iBlue3), PorterDuff.Mode.SRC);
                                                }
                                            }
                                        }
                                        level2++;
                                    }
                                }
                            }
                        }
                        if (c2362621HTt != null && (c2362641HTv = c2362621HTt.LJ) != null) {
                            Drawable drawable9 = c2362641HTv.LJFF;
                            if (drawable9 != null) {
                                if (drawable9 instanceof GradientDrawable) {
                                    GradientDrawable gradientDrawable3 = (GradientDrawable) drawable9;
                                    gradientDrawable3.setSize(c2362641HTv.LIZ, c2362641HTv.LIZIZ);
                                    gradientDrawable3.setCornerRadius(c2362641HTv.LIZJ);
                                }
                                this.p = drawable9;
                            } else {
                                Drawable drawable10 = this.p;
                                if ((drawable10 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable10) != null) {
                                    gradientDrawable.setSize(c2362641HTv.LIZ, c2362641HTv.LIZIZ);
                                    gradientDrawable.setCornerRadius(c2362641HTv.LIZJ);
                                    int i16 = c2362641HTv.LIZLLL;
                                    int i17 = c2362641HTv.LJ;
                                    int iAlpha4 = Color.alpha(i17);
                                    int iRed4 = Color.red(i17);
                                    int iGreen4 = Color.green(i17);
                                    int iBlue4 = Color.blue(i17);
                                    if (i16 < 0) {
                                        c2362641HTv.LIZLLL = iAlpha4;
                                        gradientDrawable.setColor(Color.argb(iAlpha4, iRed4, iGreen4, iBlue4));
                                    } else {
                                        if (i16 <= 255) {
                                            i5 = i16;
                                        }
                                        gradientDrawable.setColor(Color.argb(i5, iRed4, iGreen4, iBlue4));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        setProgressDrawable(this.o);
        setThumb(this.p);
        requestLayout();
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.n && isEnabled() && motionEvent != null) {
            this.x = motionEvent.getX() - this.w;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            this.v = -1.0f;
                            if (this.u) {
                                LJIIIZ();
                                setPressed(false);
                            }
                            invalidate();
                        }
                    } else if (this.u) {
                        LJIIJ(motionEvent);
                    } else if (Math.abs(motionEvent.getX() - this.v) > this.y && this.v != -1.0f) {
                        setPressed(true);
                        if (getThumb() != null) {
                            invalidate(getThumb().getBounds());
                        }
                        if (!this.u && isEnabled() && getVisibility() == 0) {
                            this.u = true;
                            if (this.i) {
                                TimonTransmit.android_view_View_removeCallbacks(this, this.H);
                                LJFF(SeekBarState.Action.DRAG);
                            }
                            this.z.onStartTrackingTouch(this);
                        }
                        LJIIJ(motionEvent);
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                } else {
                    this.v = -1.0f;
                    if (this.u) {
                        LJIIJ(motionEvent);
                        LJIIIZ();
                        setPressed(false);
                    } else if (!this.l && this.f8051m && LJII(motionEvent)) {
                        super.onTouchEvent(motionEvent);
                    }
                    invalidate();
                }
            } else {
                this.v = motionEvent.getX();
                this.f8051m = LJII(motionEvent);
            }
            this.w = motionEvent.getX();
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.see.PoiSeekBar", "com_bytedance_locallife_poi_newdetail_widget_seekbar_PoiSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1HTx] */
    public PoiSeekBar(Context context, AttributeSet attributeSet, int i) {
        LayerDrawable layerDrawable;
        LayerDrawable layerDrawable2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = R.id.progress;
        this.g = R.id.secondaryProgress;
        this.h = R.id.background;
        this.i = true;
        this.j = 2000L;
        this.k = true;
        this.n = true;
        this.v = -1.0f;
        C846590X2w c846590X2w = new C846590X2w();
        this.z = c846590X2w;
        this.B = new C2362631HTu();
        this.D = true;
        this.G = new SeekBarState(new PoiSeekBar$seekBarState$1(this));
        this.y = ViewConfiguration.get(context).getScaledTouchSlop();
        this.p = ContextCompat.getDrawable(context, com.ss.android.ugc.aweme.R.drawable.__res_0x7f084cfc);
        Drawable drawable = ContextCompat.getDrawable(context, com.ss.android.ugc.aweme.R.drawable.__res_0x7f084cfb);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        LayerDrawable layerDrawable3 = (LayerDrawable) drawable;
        this.o = layerDrawable3;
        Drawable drawable2 = this.q;
        if (drawable2 != null && layerDrawable3 != null) {
            layerDrawable3.setDrawableByLayerId(R.id.background, drawable2);
        }
        Drawable drawable3 = this.r;
        if (drawable3 != null && (layerDrawable2 = this.o) != null) {
            layerDrawable2.setDrawableByLayerId(R.id.progress, drawable3);
        }
        Drawable drawable4 = this.s;
        if (drawable4 != null && (layerDrawable = this.o) != null) {
            layerDrawable.setDrawableByLayerId(R.id.secondaryProgress, drawable4);
        }
        setProgressDrawable(this.o);
        setThumb(this.p);
        setOnSeekBarChangeListener(c846590X2w);
        this.H = new Runnable() { // from class: X.1HTx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF(SeekBarState.Action.TIMEOUT);
                this.a.setResumeByDragRelease(false);
            }
        };
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}

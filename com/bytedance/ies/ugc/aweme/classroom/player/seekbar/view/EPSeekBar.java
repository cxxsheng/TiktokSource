package com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view;

import X.C08M6;
import X.C843220Wvl;
import X.C843240Wvn;
import X.C843260Wvp;
import X.C843270Wvq;
import X.C843300Wvt;
import X.C843310Wvu;
import X.InterfaceC843150Wve;
import X.RunnableC843290Wvs;
import Y.AUListenerS166S0300000_20;
import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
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
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.model.EPSeekbarConfigHolder;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.SeekBarState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class EPSeekBar extends AppCompatSeekBar {
    public boolean A;
    public C843240Wvn B;
    public final SeekBarState C;
    public InterfaceC843150Wve D;
    public final RunnableC843290Wvs E;
    public C843240Wvn a;
    public C843240Wvn b;
    public C843240Wvn c;
    public C843240Wvn d;
    public Drawable e;
    public Drawable f;
    public Drawable g;
    public Animator h;
    public final int i;
    public final int j;
    public final int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f7643m;
    public final boolean n;
    public boolean o;
    public boolean p;
    public LayerDrawable q;
    public Drawable r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f7644t;
    public float u;
    public float v;
    public int w;
    public SeekBar.OnSeekBarChangeListener x;
    public Function2<? super MotionEvent, ? super Float, Integer> y;
    public Set<C08M6> z;

    public final SeekBar.OnSeekBarChangeListener getChangeListener() {
        return this.x;
    }

    public final Set<C08M6> getDrawers() {
        return this.z;
    }

    public final boolean getEnableTimeOut() {
        return this.A;
    }

    public final C843240Wvn getMCurrentSeekbarConfig() {
        return this.B;
    }

    public final Function2<MotionEvent, Float, Integer> getMapper() {
        return this.y;
    }

    public final InterfaceC843150Wve getOnVisibilityChangeListener() {
        return this.D;
    }

    public final SeekBarState.State getPreviousState() {
        return this.C.LIZJ;
    }

    public final SeekBarState.State getState() {
        return this.C.LIZIZ;
    }

    private final float getScale() {
        int max = getMax();
        if (max > 0) {
            return getProgress() / max;
        }
        return 0.0f;
    }

    public final void LJI() {
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.x;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(this);
        }
        this.s = false;
        if (this.l) {
            LIZJ(SeekBarState.Action.RELEASE);
            if (this.A) {
                TimonTransmit.android_view_View_removeCallbacks(this, this.E);
                TimonTransmit.android_view_View_postDelayed(this, this.E, this.f7643m);
            }
        }
    }

    public final void setEnableTimeOut(boolean z) {
        this.A = z;
    }

    public final void setMapper(Function2<? super MotionEvent, ? super Float, Integer> function2) {
        this.y = function2;
    }

    public final void setOnVisibilityChangeListener(InterfaceC843150Wve interfaceC843150Wve) {
        this.D = interfaceC843150Wve;
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
    }

    public final void setChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        setOnSeekBarChangeListener(onSeekBarChangeListener);
        this.x = onSeekBarChangeListener;
    }

    public final void setDrawers(Set<C08M6> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.z = set;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        InterfaceC843150Wve interfaceC843150Wve;
        if (getVisibility() != i && (interfaceC843150Wve = this.D) != null) {
            getVisibility();
            interfaceC843150Wve.LIZ(i);
        }
        super.setVisibility(i);
    }

    public final boolean LJFF(MotionEvent motionEvent) {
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

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        for (C08M6 c08m6 : this.z) {
            if (c08m6.LIZ) {
                canvas.save();
                c08m6.LIZ(canvas);
                canvas.restore();
            }
        }
    }

    public final void LIZLLL(C843240Wvn c843240Wvn) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(c843240Wvn.LJ.LIZ);
        valueAnimatorOfFloat.setInterpolator(c843240Wvn.LJ.LIZIZ);
        C843240Wvn c843240Wvn2 = this.B;
        c843240Wvn2.getClass();
        C843240Wvn c843240Wvn3 = new C843240Wvn();
        c843240Wvn3.LIZ = c843240Wvn2.LIZ;
        c843240Wvn3.LIZ = c843240Wvn2.LIZ;
        c843240Wvn3.LIZIZ = c843240Wvn2.LIZIZ;
        c843240Wvn3.LIZJ = c843240Wvn2.LIZJ;
        c843240Wvn3.LIZLLL = c843240Wvn2.LIZLLL;
        c843240Wvn3.LJ = c843240Wvn2.LJ;
        c843240Wvn3.LJFF = c843240Wvn2.LJFF;
        c843240Wvn3.LJI = c843240Wvn2.LJI;
        c843240Wvn3.LJII = c843240Wvn2.LJII;
        c843240Wvn3.LJIIIIZZ = c843240Wvn2.LJIIIIZZ;
        c843240Wvn3.LJIIIZ = c843240Wvn2.LJIIIZ;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS166S0300000_20(c843240Wvn3, c843240Wvn, this, 1));
        valueAnimatorOfFloat.start();
        this.h = valueAnimatorOfFloat;
    }

    public final void LIZJ(SeekBarState.Action action) {
        SeekBarState.State state;
        Intrinsics.checkNotNullParameter(action, "action");
        SeekBarState seekBarState = this.C;
        seekBarState.getClass();
        SeekBarState.State state2 = seekBarState.LIZIZ;
        switch (C843260Wvp.LIZIZ[action.ordinal()]) {
            case 1:
                state = SeekBarState.State.FROZEN;
                break;
            case 2:
            case 3:
                state = SeekBarState.State.DEFAULT;
                break;
            case 4:
                if (C843260Wvp.LIZ[seekBarState.LIZIZ.ordinal()] == 1) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 5:
                if (C843260Wvp.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 6:
                int i = C843260Wvp.LIZ[seekBarState.LIZIZ.ordinal()];
                if (i != 1 && i != 2) {
                    state = seekBarState.LIZIZ;
                    break;
                } else {
                    state = SeekBarState.State.DRAGGING;
                    break;
                }
            case 7:
                if (C843260Wvp.LIZ[seekBarState.LIZIZ.ordinal()] == 3) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = SeekBarState.State.ACTIVE;
                    break;
                }
            case 8:
                if (C843260Wvp.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 9:
                if (C843260Wvp.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 10:
                if (C843260Wvp.LIZ[seekBarState.LIZIZ.ordinal()] == 1) {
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
    public final void LJII(android.view.MotionEvent r5) {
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
            kotlin.jvm.functions.Function2<? super android.view.MotionEvent, ? super java.lang.Float, java.lang.Integer> r1 = r4.y
            r3 = 0
            if (r1 == 0) goto L5b
            float r0 = r4.v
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
            float r1 = r4.v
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar.LJII(android.view.MotionEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ce  */
    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZIZ(C843240Wvn c843240Wvn) {
        C843220Wvl c843220Wvl;
        GradientDrawable gradientDrawable;
        Drawable drawable;
        int level;
        Drawable drawable2;
        GradientDrawable gradientDrawable2;
        int i;
        if (c843240Wvn != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            int i2 = c843240Wvn.LJFF;
            int i3 = c843240Wvn.LJI;
            int i4 = c843240Wvn.LJII;
            layoutParams.height = i2 + i3 + i4;
            setPadding(c843240Wvn.LJIIIIZZ, i3, c843240Wvn.LJIIIZ, i4);
            if (c843240Wvn != null) {
                C843270Wvq c843270Wvq = c843240Wvn.LIZ;
                int level2 = 0;
                int i5 = 255;
                if (c843270Wvq != null) {
                    Drawable drawable3 = c843270Wvq.LIZLLL;
                    if (drawable3 != null) {
                        LayerDrawable layerDrawable = this.q;
                        if (layerDrawable != null) {
                            int i6 = this.k;
                            int i7 = c843270Wvq.LIZ;
                            if (i7 > 0) {
                                drawable3.setAlpha(i7);
                            }
                            drawable3.clearColorFilter();
                            layerDrawable.setDrawableByLayerId(i6, drawable3);
                        }
                    } else {
                        LayerDrawable layerDrawable2 = this.q;
                        if (layerDrawable2 != null) {
                            int numberOfLayers = layerDrawable2.getNumberOfLayers();
                            for (int i8 = 0; i8 < numberOfLayers; i8++) {
                                if (layerDrawable2.getId(i8) == this.k) {
                                    Drawable drawable4 = layerDrawable2.getDrawable(i8);
                                    if ((drawable4 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawable4) != null) {
                                        if (c843270Wvq.LIZJ) {
                                            i = 2;
                                        } else {
                                            i = 0;
                                        }
                                        gradientDrawable2.setStroke(i, 352321535);
                                        int i9 = c843270Wvq.LIZ;
                                        int i10 = c843270Wvq.LIZIZ;
                                        int iAlpha = Color.alpha(i10);
                                        int iRed = Color.red(i10);
                                        int iGreen = Color.green(i10);
                                        int iBlue = Color.blue(i10);
                                        if (i9 < 0) {
                                            c843270Wvq.LIZ = iAlpha;
                                            gradientDrawable2.setColor(Color.argb(iAlpha, iRed, iGreen, iBlue));
                                        } else {
                                            if (i9 > 255) {
                                                i9 = 255;
                                            }
                                            gradientDrawable2.setColor(Color.argb(i9, iRed, iGreen, iBlue));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (c843240Wvn != null) {
                    C843300Wvt c843300Wvt = c843240Wvn.LIZIZ;
                    if (c843300Wvt != null) {
                        Drawable drawable5 = c843300Wvt.LIZJ;
                        if (drawable5 != null) {
                            LayerDrawable layerDrawable3 = this.q;
                            if (layerDrawable3 != null && (drawable2 = layerDrawable3.getDrawable(2)) != null) {
                                level = drawable2.getLevel();
                            } else {
                                level = 0;
                            }
                            LayerDrawable layerDrawable4 = this.q;
                            if (layerDrawable4 != null) {
                                int i11 = this.i;
                                drawable5.setLevel(level);
                                int i12 = c843300Wvt.LIZ;
                                if (i12 > 0) {
                                    drawable5.setAlpha(i12);
                                }
                                drawable5.clearColorFilter();
                                layerDrawable4.setDrawableByLayerId(i11, drawable5);
                            }
                        } else {
                            LayerDrawable layerDrawable5 = this.q;
                            if (layerDrawable5 != null) {
                                int numberOfLayers2 = layerDrawable5.getNumberOfLayers();
                                for (int i13 = 0; i13 < numberOfLayers2; i13++) {
                                    if (layerDrawable5.getId(i13) == this.i) {
                                        Drawable drawable6 = layerDrawable5.getDrawable(i13);
                                        if ((drawable6 instanceof ClipDrawable) && drawable6 != null) {
                                            int i14 = c843300Wvt.LIZ;
                                            int i15 = c843300Wvt.LIZIZ;
                                            int iAlpha2 = Color.alpha(i15);
                                            int iRed2 = Color.red(i15);
                                            int iGreen2 = Color.green(i15);
                                            int iBlue2 = Color.blue(i15);
                                            if (i14 < 0) {
                                                c843300Wvt.LIZ = iAlpha2;
                                                drawable6.setColorFilter(Color.argb(iAlpha2, iRed2, iGreen2, iBlue2), PorterDuff.Mode.SRC);
                                            } else {
                                                if (i14 > 255) {
                                                    i14 = 255;
                                                }
                                                drawable6.setColorFilter(Color.argb(i14, iRed2, iGreen2, iBlue2), PorterDuff.Mode.SRC);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (c843240Wvn != null) {
                        C843310Wvu c843310Wvu = c843240Wvn.LIZJ;
                        if (c843310Wvu != null) {
                            Drawable drawable7 = c843310Wvu.LIZJ;
                            if (drawable7 != null) {
                                LayerDrawable layerDrawable6 = this.q;
                                if (layerDrawable6 != null && (drawable = layerDrawable6.getDrawable(1)) != null) {
                                    level2 = drawable.getLevel();
                                }
                                LayerDrawable layerDrawable7 = this.q;
                                if (layerDrawable7 != null) {
                                    int i16 = this.j;
                                    drawable7.setLevel(level2);
                                    int i17 = c843310Wvu.LIZ;
                                    if (i17 > 0) {
                                        drawable7.setAlpha(i17);
                                    }
                                    drawable7.clearColorFilter();
                                    layerDrawable7.setDrawableByLayerId(i16, drawable7);
                                }
                            } else {
                                LayerDrawable layerDrawable8 = this.q;
                                if (layerDrawable8 != null) {
                                    int numberOfLayers3 = layerDrawable8.getNumberOfLayers();
                                    while (level2 < numberOfLayers3) {
                                        if (layerDrawable8.getId(level2) == this.j) {
                                            Drawable drawable8 = layerDrawable8.getDrawable(level2);
                                            if ((drawable8 instanceof ClipDrawable) && drawable8 != null) {
                                                int i18 = c843310Wvu.LIZ;
                                                int i19 = c843310Wvu.LIZIZ;
                                                int iAlpha3 = Color.alpha(i19);
                                                int iRed3 = Color.red(i19);
                                                int iGreen3 = Color.green(i19);
                                                int iBlue3 = Color.blue(i19);
                                                if (i18 < 0) {
                                                    c843310Wvu.LIZ = iAlpha3;
                                                    drawable8.setColorFilter(Color.argb(iAlpha3, iRed3, iGreen3, iBlue3), PorterDuff.Mode.SRC);
                                                } else {
                                                    if (i18 > 255) {
                                                        i18 = 255;
                                                    }
                                                    drawable8.setColorFilter(Color.argb(i18, iRed3, iGreen3, iBlue3), PorterDuff.Mode.SRC);
                                                }
                                            }
                                        }
                                        level2++;
                                    }
                                }
                            }
                        }
                        if (c843240Wvn != null && (c843220Wvl = c843240Wvn.LIZLLL) != null) {
                            Drawable drawable9 = c843220Wvl.LJFF;
                            if (drawable9 != null) {
                                if (drawable9 instanceof GradientDrawable) {
                                    GradientDrawable gradientDrawable3 = (GradientDrawable) drawable9;
                                    gradientDrawable3.setSize(c843220Wvl.LIZ, c843220Wvl.LIZIZ);
                                    gradientDrawable3.setCornerRadius(c843220Wvl.LIZJ);
                                    int i20 = c843220Wvl.LIZLLL;
                                    if (i20 > 0) {
                                        gradientDrawable3.setAlpha(i20);
                                    }
                                    drawable9.clearColorFilter();
                                }
                                this.r = drawable9;
                            }
                            Drawable drawable10 = this.r;
                            if ((drawable10 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable10) != null) {
                                gradientDrawable.setSize(c843220Wvl.LIZ, c843220Wvl.LIZIZ);
                                gradientDrawable.setCornerRadius(c843220Wvl.LIZJ);
                                int i21 = c843220Wvl.LIZLLL;
                                int i22 = c843220Wvl.LJ;
                                int iAlpha4 = Color.alpha(i22);
                                int iRed4 = Color.red(i22);
                                int iGreen4 = Color.green(i22);
                                int iBlue4 = Color.blue(i22);
                                if (i21 < 0) {
                                    c843220Wvl.LIZLLL = iAlpha4;
                                    gradientDrawable.setColor(Color.argb(iAlpha4, iRed4, iGreen4, iBlue4));
                                } else {
                                    if (i21 <= 255) {
                                        i5 = i21;
                                    }
                                    gradientDrawable.setColor(Color.argb(i5, iRed4, iGreen4, iBlue4));
                                }
                            }
                        }
                    }
                }
            }
        }
        setProgressDrawable(this.q);
        setThumb(this.r);
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EPSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Wvs] */
    public EPSeekBar(Context context, AttributeSet attributeSet, int i) {
        LayerDrawable layerDrawable;
        LayerDrawable layerDrawable2;
        LayerDrawable layerDrawable3;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = EPSeekbarConfigHolder.LIZ;
        this.a = new C843240Wvn();
        this.b = EPSeekbarConfigHolder.LIZIZ();
        this.c = EPSeekbarConfigHolder.LIZJ();
        this.d = EPSeekbarConfigHolder.LIZLLL();
        this.i = R.id.progress;
        this.j = R.id.secondaryProgress;
        this.k = R.id.background;
        this.l = true;
        this.f7643m = 2000L;
        this.n = true;
        this.f7644t = -1.0f;
        this.z = new LinkedHashSet();
        this.A = true;
        this.B = this.a;
        this.C = new SeekBarState(new EPSeekBar$seekBarState$1(this));
        this.E = new Runnable() { // from class: X.0Wvs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ(SeekBarState.Action.TIMEOUT);
            }
        };
        this.w = ViewConfiguration.get(context).getScaledTouchSlop();
        this.r = ContextCompat.getDrawable(context, com.ss.android.ugc.aweme.R.drawable.__res_0x7f08100b);
        Drawable drawable = ContextCompat.getDrawable(context, com.ss.android.ugc.aweme.R.drawable.__res_0x7f08100a);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        this.q = (LayerDrawable) drawable;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040468, com.ss.android.ugc.aweme.R.attr.__res_0x7f040469, com.ss.android.ugc.aweme.R.attr.__res_0x7f04046a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04046b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04046c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04046d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04046e}, 0, 0);
        this.l = typedArrayObtainStyledAttributes.getInteger(2, 1) == 1;
        this.f7643m = typedArrayObtainStyledAttributes.getInt(4, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        this.e = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f = typedArrayObtainStyledAttributes.getDrawable(3);
        this.g = typedArrayObtainStyledAttributes.getDrawable(5);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(6);
        if ((drawable2 instanceof GradientDrawable) && drawable2 != null) {
            this.r = drawable2;
        }
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable3 = this.e;
        if (drawable3 != null && (layerDrawable3 = this.q) != null) {
            layerDrawable3.setDrawableByLayerId(R.id.background, drawable3);
        }
        Drawable drawable4 = this.f;
        if (drawable4 != null && (layerDrawable2 = this.q) != null) {
            layerDrawable2.setDrawableByLayerId(R.id.progress, drawable4);
        }
        Drawable drawable5 = this.g;
        if (drawable5 != null && (layerDrawable = this.q) != null) {
            layerDrawable.setDrawableByLayerId(R.id.secondaryProgress, drawable5);
        }
        setProgressDrawable(this.q);
        setThumb(this.r);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}

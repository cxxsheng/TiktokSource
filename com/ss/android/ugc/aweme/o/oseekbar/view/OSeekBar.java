package com.ss.android.ugc.aweme.o.oseekbar.view;

import X.C0XNL;
import X.C1399010mOu;
import X.C1682560tmF;
import X.C1682570tmG;
import X.C1682590tmI;
import X.C846600X2x;
import X.InterfaceC1366250lY4;
import X.RunnableC1682580tmH;
import Y.AUListenerS171S0300000_33;
import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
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
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.oseekbar.model.BackgroundConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfigHolder;
import com.ss.android.ugc.aweme.o.oseekbar.model.ProgressConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.ThumbConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.TotalSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.util.ThumbDrawableFixSettings;
import com.ss.android.ugc.aweme.o.oseekbar.view.SeekBarState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class OSeekBar extends AppCompatSeekBar {
    public float A;
    public float B;
    public float C;
    public int D;
    public final C846600X2x E;
    public boolean F;
    public final C1399010mOu G;
    public Function2<? super MotionEvent, ? super Float, Integer> H;
    public List<AbsSeekBarDrawer> I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11469J;
    public boolean K;
    public SeekbarConfig L;
    public final SeekBarState M;
    public final RunnableC1682580tmH N;

    /* renamed from: O, reason: collision with root package name */
    public InterfaceC1366250lY4 f11470O;
    public SeekbarConfig a;
    public SeekbarConfig b;
    public SeekbarConfig c;
    public SeekbarConfig d;
    public TotalSeekbarConfig e;
    public final int f;
    public final int g;
    public final int h;
    public boolean i;
    public long j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11471m;
    public boolean n;
    public boolean o;
    public LayerDrawable p;
    public Drawable q;
    public Drawable r;
    public Drawable s;

    /* renamed from: t, reason: collision with root package name */
    public Drawable f11472t;
    public Animator u;
    public boolean v;
    public float w;
    public float x;
    public float y;
    public float z;

    public final void setSegmentChapterPositions(List<Float> chapterPosition) {
        Intrinsics.checkNotNullParameter(chapterPosition, "chapterPosition");
    }

    public final void setSegmentHighLight(int i) {
    }

    public final Drawable getBgDrawable() {
        return this.r;
    }

    public final List<AbsSeekBarDrawer> getDrawers() {
        return this.I;
    }

    public final long getDurationOfReset() {
        return this.j;
    }

    public final boolean getEnableTimeOut() {
        return this.f11469J;
    }

    public final boolean getForbidAnchorUpdate() {
        return this.l;
    }

    public final SeekbarConfig getMCurrentSeekbarConfig() {
        return this.L;
    }

    public final Function2<MotionEvent, Float, Integer> getMapper() {
        return this.H;
    }

    public final InterfaceC1366250lY4 getOnVisibilityChangeListener() {
        return this.f11470O;
    }

    public final Drawable getProDrawable() {
        return this.s;
    }

    public final boolean getResumeByDragRelease() {
        return this.K;
    }

    public final Drawable getSecondProDrawable() {
        return this.f11472t;
    }

    public final Drawable getThumbDrawable() {
        return this.q;
    }

    public final TotalSeekbarConfig getTotalSeekbarConfig() {
        return this.e;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
    }

    public final SeekBarState.State getPreviousState() {
        return this.M.LIZJ;
    }

    public final SeekBarState.State getState() {
        return this.M.LIZIZ;
    }

    private final float getScale() {
        int max = getMax();
        if (max > 0) {
            return getProgress() / max;
        }
        return 0.0f;
    }

    public final SeekbarConfig getActiveStyleConfig() {
        if (this.b == null) {
            this.b = OSeekbarConfigHolder.LIZIZ();
        }
        return this.b;
    }

    public final SeekbarConfig getDefaultStyleConfig() {
        if (this.a == null) {
            Lazy lazy = OSeekbarConfigHolder.LIZ;
            this.a = new SeekbarConfig();
        }
        return this.a;
    }

    public final SeekbarConfig getDragStyleConfig() {
        if (this.c == null) {
            this.c = OSeekbarConfigHolder.LIZJ();
        }
        return this.c;
    }

    public final void LJIIJ() {
        if (this.v || !isEnabled() || getVisibility() != 0) {
            return;
        }
        this.v = true;
        if (this.i) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.N);
            LJI(SeekBarState.Action.DRAG);
        }
        this.E.onStartTrackingTouch(this);
    }

    public final void LJIIJJI() {
        if (!this.v || !isEnabled() || getVisibility() != 0) {
            return;
        }
        this.E.onStopTrackingTouch(this);
        this.v = false;
        if (this.i) {
            LJI(SeekBarState.Action.RELEASE);
            if (this.f11469J) {
                TimonTransmit.android_view_View_removeCallbacks(this, this.N);
                TimonTransmit.android_view_View_postDelayed(this, this.N, this.j);
            }
        }
    }

    public final Float[] getLastSlidePositionInfo() {
        return new Float[]{Float.valueOf(this.x), Float.valueOf(this.y), Float.valueOf(this.z), Float.valueOf(this.A)};
    }

    public final SeekbarConfig getFrozenStyleConfig() {
        if (this.d == null) {
            Lazy lazy = OSeekbarConfigHolder.LIZ;
            SeekbarConfig seekbarConfig = new SeekbarConfig();
            BackgroundConfig backgroundConfig = seekbarConfig.getBackgroundConfig();
            if (backgroundConfig != null) {
                backgroundConfig.setAlpha(20);
            }
            BackgroundConfig backgroundConfig2 = seekbarConfig.getBackgroundConfig();
            if (backgroundConfig2 != null) {
                backgroundConfig2.setColor(-1);
            }
            ThumbConfig thumbConfig = seekbarConfig.getThumbConfig();
            if (thumbConfig != null) {
                thumbConfig.setColor(0);
            }
            ThumbConfig thumbConfig2 = seekbarConfig.getThumbConfig();
            if (thumbConfig2 != null) {
                thumbConfig2.LIZ = 0;
            }
            ThumbConfig thumbConfig3 = seekbarConfig.getThumbConfig();
            if (thumbConfig3 != null) {
                thumbConfig3.LIZIZ = 0;
            }
            ThumbConfig thumbConfig4 = seekbarConfig.getThumbConfig();
            if (thumbConfig4 != null) {
                thumbConfig4.LIZJ = 0;
            }
            ProgressConfig progressConfig = seekbarConfig.getProgressConfig();
            if (progressConfig != null) {
                progressConfig.setAlpha(51);
            }
            ProgressConfig progressConfig2 = seekbarConfig.getProgressConfig();
            if (progressConfig2 != null) {
                progressConfig2.setColor(-1);
            }
            seekbarConfig.LJFF = OSeekbarConfigHolder.LIZLLL;
            this.d = seekbarConfig;
        }
        return this.d;
    }

    public final void setActiveStyleConfig(SeekbarConfig seekbarConfig) {
        this.b = seekbarConfig;
    }

    public final void setBgDrawable(Drawable drawable) {
        this.r = drawable;
    }

    public final void setDefaultStyleConfig(SeekbarConfig seekbarConfig) {
        this.a = seekbarConfig;
    }

    public final void setDragStyleConfig(SeekbarConfig seekbarConfig) {
        this.c = seekbarConfig;
    }

    public final void setDurationOfReset(long j) {
        this.j = j;
    }

    public final void setEnableTimeOut(boolean z) {
        this.f11469J = z;
    }

    public final void setForbidAnchorUpdate(boolean z) {
        this.l = z;
    }

    public final void setFrozenStyleConfig(SeekbarConfig seekbarConfig) {
        this.d = seekbarConfig;
    }

    public final void setMapper(Function2<? super MotionEvent, ? super Float, Integer> function2) {
        this.H = function2;
    }

    public final void setMultiStateStyle(boolean z) {
        this.i = z;
    }

    public final void setOnVisibilityChangeListener(InterfaceC1366250lY4 interfaceC1366250lY4) {
        this.f11470O = interfaceC1366250lY4;
    }

    public final void setProDrawable(Drawable drawable) {
        this.s = drawable;
    }

    public final void setResumeByDragRelease(boolean z) {
        this.K = z;
    }

    public final void setSecondProDrawable(Drawable drawable) {
        this.f11472t = drawable;
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
    }

    public final void setThumbDrawable(Drawable drawable) {
        this.q = drawable;
    }

    public final void setTotalSeekbarConfig(TotalSeekbarConfig totalSeekbarConfig) {
        this.e = totalSeekbarConfig;
    }

    public final void setUseAnimation(boolean z) {
        this.k = z;
    }

    public final void setDrawers(List<AbsSeekBarDrawer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.I = list;
    }

    public final void LIZIZ(SeekBar.OnSeekBarChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C846600X2x c846600X2x = this.E;
        c846600X2x.getClass();
        if (!((ArrayList) c846600X2x.a).contains(listener)) {
            ((ArrayList) c846600X2x.a).add(listener);
        }
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        if (!this.F) {
            super.setOnSeekBarChangeListener(onSeekBarChangeListener);
            this.F = true;
        } else if (onSeekBarChangeListener != null) {
            LIZIZ(onSeekBarChangeListener);
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        IntRange intRange;
        TotalSeekbarConfig totalSeekbarConfig = this.e;
        if (totalSeekbarConfig != null && (intRange = totalSeekbarConfig.LJIILIIL) != null && (i < intRange.getFirst() || i > intRange.getLast())) {
            return;
        }
        super.setProgress(i);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        InterfaceC1366250lY4 interfaceC1366250lY4;
        if (getVisibility() != i && (interfaceC1366250lY4 = this.f11470O) != null) {
            getVisibility();
            interfaceC1366250lY4.LIZ(i);
        }
        super.setVisibility(i);
    }

    public final void LJFF(SeekBarState.State state) {
        int i = C1682560tmF.LIZIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LIZLLL(getDragStyleConfig());
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                LIZLLL(getActiveStyleConfig());
                return;
            }
            LIZLLL(getDefaultStyleConfig());
            return;
        }
        LIZLLL(getFrozenStyleConfig());
    }

    public final boolean LJIIIZ(MotionEvent motionEvent) {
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
        for (AbsSeekBarDrawer absSeekBarDrawer : this.I) {
            if (absSeekBarDrawer.getEnable()) {
                canvas.save();
                absSeekBarDrawer.onDraw(canvas);
                canvas.restore();
            }
        }
    }

    public final void setState(SeekBarState.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        SeekBarState seekBarState = this.M;
        SeekBarState.State state2 = seekBarState.LIZIZ;
        seekBarState.getClass();
        Intrinsics.checkNotNullParameter(state2, "<set-?>");
        seekBarState.LIZJ = state2;
        SeekBarState seekBarState2 = this.M;
        seekBarState2.getClass();
        seekBarState2.LIZIZ = state;
        LJFF(state);
        this.G.LIZ(this.M.LIZJ, state, null);
    }

    public final void LIZJ(TotalSeekbarConfig totalSeekbarConfig) {
        if (totalSeekbarConfig == null) {
            return;
        }
        LayerDrawable layerDrawable = totalSeekbarConfig.LJIIZILJ;
        if (layerDrawable != null) {
            this.p = layerDrawable;
        }
        this.e = totalSeekbarConfig;
        this.a = totalSeekbarConfig.getDefaultSeekbarStyle();
        this.b = totalSeekbarConfig.getActiveSeekbarStyle();
        this.c = totalSeekbarConfig.getDragSeekbarStyle();
        this.d = null;
        this.l = totalSeekbarConfig.LIZJ;
        setEnabled(totalSeekbarConfig.LJI);
        this.i = totalSeekbarConfig.LIZLLL;
        this.f11469J = totalSeekbarConfig.LJ;
        this.j = totalSeekbarConfig.LJFF;
        this.n = totalSeekbarConfig.LJII;
        this.o = totalSeekbarConfig.LJIILL;
        if (!totalSeekbarConfig.LJIILJJIL) {
            setImportantForAccessibility(2);
        }
        LIZLLL(getDefaultStyleConfig());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(SeekbarConfig seekbarConfig) {
        T tLIZ;
        if (seekbarConfig == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(seekbarConfig.LJ.LIZ);
        TimeInterpolator timeInterpolator = seekbarConfig.LJ.LIZIZ;
        if (timeInterpolator == null) {
            Lazy lazy = OSeekbarConfigHolder.LIZ;
            timeInterpolator = (SpringInterpolator) OSeekbarConfigHolder.LIZ.getValue();
        }
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        SeekbarConfig seekbarConfig2 = this.L;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (seekbarConfig2 != null) {
                tLIZ = seekbarConfig2.LIZ();
            } else {
                tLIZ = 0;
            }
            callResult.value = tLIZ;
        }
        SeekbarConfig seekbarConfig3 = (SeekbarConfig) callScope.getCallResult().value;
        if (seekbarConfig3 != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS171S0300000_33(seekbarConfig3, seekbarConfig, this, 1));
            valueAnimatorOfFloat.start();
        }
        this.u = valueAnimatorOfFloat;
    }

    public final void LJI(SeekBarState.Action action) {
        SeekBarState.State state;
        Intrinsics.checkNotNullParameter(action, "action");
        SeekBarState seekBarState = this.M;
        seekBarState.getClass();
        SeekBarState.State state2 = seekBarState.LIZIZ;
        switch (C1682570tmG.LIZIZ[action.ordinal()]) {
            case 1:
                state = SeekBarState.State.FROZEN;
                break;
            case 2:
            case 3:
                state = SeekBarState.State.DEFAULT;
                break;
            case 4:
                if (C1682570tmG.LIZ[seekBarState.LIZIZ.ordinal()] == 1) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 5:
                if (C1682570tmG.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 6:
                int i = C1682570tmG.LIZ[seekBarState.LIZIZ.ordinal()];
                if (i != 1 && i != 2) {
                    state = seekBarState.LIZIZ;
                    break;
                } else {
                    state = SeekBarState.State.DRAGGING;
                    break;
                }
            case 7:
                if (C1682570tmG.LIZ[seekBarState.LIZIZ.ordinal()] == 3) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = SeekBarState.State.ACTIVE;
                    break;
                }
            case 8:
                if (C1682570tmG.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 9:
                if (C1682570tmG.LIZ[seekBarState.LIZIZ.ordinal()] == 2) {
                    state = SeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 10:
                if (C1682570tmG.LIZ[seekBarState.LIZIZ.ordinal()] == 1) {
                    state = SeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = seekBarState.LIZIZ;
                    break;
                }
            case 11:
                state = SeekBarState.State.DEFAULT;
                break;
            case 12:
                if (C1682570tmG.LIZ[seekBarState.LIZIZ.ordinal()] == 1) {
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            float r0 = r5.getX()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L5d
            float r0 = r5.getY()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L5d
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
            float r3 = r4.C
            r0 = 1065353216(0x3f800000, float:1.0)
            float r3 = r3 * r0
            kotlin.jvm.functions.Function2<? super android.view.MotionEvent, ? super java.lang.Float, java.lang.Integer> r1 = r4.H
            r2 = 0
            if (r1 == 0) goto L5e
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            java.lang.Object r0 = r1.invoke(r5, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 < 0) goto L5e
            int r2 = r1.intValue()
        L5a:
            r4.setProgress(r2)
        L5d:
            return
        L5e:
            int r1 = r4.getWidth()
            int r0 = r4.getPaddingLeft()
            int r1 = r1 - r0
            int r0 = r4.getPaddingRight()
            int r1 = r1 - r0
            float r0 = (float) r1
            float r3 = r3 / r0
            int r0 = r4.getMax()
            float r0 = (float) r0
            float r3 = r3 * r0
            int r0 = r4.getProgress()
            float r0 = (float) r0
            float r3 = r3 + r0
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
            float r0 = r1.floatValue()
            boolean r0 = java.lang.Float.isNaN(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L5a
            float r0 = r1.floatValue()
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar.LJIILIIL(android.view.MotionEvent):void");
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.o && isEnabled() && motionEvent != null) {
            this.C = motionEvent.getX() - this.B;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            this.w = -1.0f;
                            LJIIL(motionEvent, false);
                            if (this.v) {
                                LJIIJJI();
                                setPressed(false);
                            }
                            invalidate();
                        }
                    } else if (this.v) {
                        LJIILIIL(motionEvent);
                    } else if (Math.abs(motionEvent.getX() - this.w) > this.D && this.w != -1.0f) {
                        setPressed(true);
                        if (getThumb() != null) {
                            invalidate(getThumb().getBounds());
                        }
                        LJIIJ();
                        LJIILIIL(motionEvent);
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        TotalSeekbarConfig totalSeekbarConfig = this.e;
                        if (totalSeekbarConfig != null && totalSeekbarConfig.LJIIL) {
                            z = true;
                        }
                    }
                } else {
                    this.w = -1.0f;
                    LJIIL(motionEvent, false);
                    if (this.v) {
                        LJIILIIL(motionEvent);
                        LJIIJJI();
                        setPressed(false);
                    } else if (!this.l && this.f11471m && LJIIIZ(motionEvent)) {
                        super.onTouchEvent(motionEvent);
                    }
                    invalidate();
                }
            } else {
                this.w = motionEvent.getX();
                LJIIL(motionEvent, true);
                this.f11471m = LJIIIZ(motionEvent);
                TotalSeekbarConfig totalSeekbarConfig2 = this.e;
                if (totalSeekbarConfig2 != null && totalSeekbarConfig2.LJIILLIIL && getState() == SeekBarState.State.DEFAULT) {
                    LJI(SeekBarState.Action.AWAKE);
                }
            }
            this.B = motionEvent.getX();
            TotalSeekbarConfig totalSeekbarConfig3 = this.e;
            if (totalSeekbarConfig3 != null && totalSeekbarConfig3.LJIIL) {
                z = true;
            }
            z = !z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ose.v.OSeekBar", "com_ss_android_ugc_aweme_o_oseekbar_view_OSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(SeekbarConfig seekbarConfig) {
        ThumbConfig thumbConfig;
        GradientDrawable gradientDrawable;
        Drawable drawable;
        int level;
        Drawable drawable2;
        GradientDrawable gradientDrawable2;
        int i;
        this.L = seekbarConfig;
        if (seekbarConfig != null) {
            SeekbarConfig defaultStyleConfig = getDefaultStyleConfig();
            if (defaultStyleConfig != null) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                int i2 = seekbarConfig.LJFF;
                int i3 = seekbarConfig.LJI;
                int i4 = seekbarConfig.LJII;
                layoutParams.height = i2 + i3 + i4;
                if (this.n) {
                    int i5 = (getLayoutParams().height - ((defaultStyleConfig.LJFF + defaultStyleConfig.LJI) + defaultStyleConfig.LJII)) / 2;
                    setPadding(seekbarConfig.LJIIIIZZ, seekbarConfig.LJI + i5, seekbarConfig.LJIIIZ, seekbarConfig.LJII - i5);
                } else {
                    setPadding(seekbarConfig.LJIIIIZZ, i3, seekbarConfig.LJIIIZ, i4);
                }
            }
            if (seekbarConfig != null) {
                BackgroundConfig backgroundConfig = seekbarConfig.getBackgroundConfig();
                int level2 = 0;
                int i6 = 255;
                if (backgroundConfig != null) {
                    Drawable drawable3 = backgroundConfig.LIZLLL;
                    if (drawable3 != null) {
                        LayerDrawable layerDrawable = this.p;
                        if (layerDrawable != null) {
                            layerDrawable.setDrawableByLayerId(this.h, drawable3);
                        }
                    } else {
                        LayerDrawable layerDrawable2 = this.p;
                        if (layerDrawable2 != null) {
                            int numberOfLayers = layerDrawable2.getNumberOfLayers();
                            for (int i7 = 0; i7 < numberOfLayers; i7++) {
                                if (layerDrawable2.getId(i7) == this.h) {
                                    Drawable drawable4 = layerDrawable2.getDrawable(i7);
                                    if ((drawable4 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawable4) != null) {
                                        if (backgroundConfig.LIZJ) {
                                            i = 2;
                                        } else {
                                            i = 0;
                                        }
                                        gradientDrawable2.setStroke(i, 352321535);
                                        int i8 = backgroundConfig.LIZ;
                                        int i9 = backgroundConfig.LIZIZ;
                                        int iAlpha = Color.alpha(i9);
                                        int iRed = Color.red(i9);
                                        int iGreen = Color.green(i9);
                                        int iBlue = Color.blue(i9);
                                        if (i8 < 0) {
                                            backgroundConfig.setAlpha(iAlpha);
                                            gradientDrawable2.setColor(Color.argb(iAlpha, iRed, iGreen, iBlue));
                                        } else {
                                            if (i8 > 255) {
                                                i8 = 255;
                                            }
                                            gradientDrawable2.setColor(Color.argb(i8, iRed, iGreen, iBlue));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (seekbarConfig != null) {
                    ProgressConfig progressConfig = seekbarConfig.getProgressConfig();
                    if (progressConfig != null) {
                        Drawable drawable5 = progressConfig.LIZJ;
                        if (drawable5 != null) {
                            LayerDrawable layerDrawable3 = this.p;
                            if (layerDrawable3 != null && (drawable2 = layerDrawable3.getDrawable(2)) != null) {
                                level = drawable2.getLevel();
                            } else {
                                level = 0;
                            }
                            LayerDrawable layerDrawable4 = this.p;
                            if (layerDrawable4 != null) {
                                int i10 = this.f;
                                drawable5.setLevel(level);
                                layerDrawable4.setDrawableByLayerId(i10, drawable5);
                            }
                        } else {
                            LayerDrawable layerDrawable5 = this.p;
                            if (layerDrawable5 != null) {
                                int numberOfLayers2 = layerDrawable5.getNumberOfLayers();
                                for (int i11 = 0; i11 < numberOfLayers2; i11++) {
                                    if (layerDrawable5.getId(i11) == this.f) {
                                        Drawable drawable6 = layerDrawable5.getDrawable(i11);
                                        if ((drawable6 instanceof ClipDrawable) && drawable6 != null) {
                                            int i12 = progressConfig.LIZ;
                                            int i13 = progressConfig.LIZIZ;
                                            int iAlpha2 = Color.alpha(i13);
                                            int iRed2 = Color.red(i13);
                                            int iGreen2 = Color.green(i13);
                                            int iBlue2 = Color.blue(i13);
                                            if (i12 < 0) {
                                                progressConfig.setAlpha(iAlpha2);
                                                drawable6.setColorFilter(Color.argb(iAlpha2, iRed2, iGreen2, iBlue2), PorterDuff.Mode.SRC);
                                            } else {
                                                if (i12 > 255) {
                                                    i12 = 255;
                                                }
                                                drawable6.setColorFilter(Color.argb(i12, iRed2, iGreen2, iBlue2), PorterDuff.Mode.SRC);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (seekbarConfig != null) {
                        C1682590tmI c1682590tmI = seekbarConfig.LIZJ;
                        if (c1682590tmI != null) {
                            Drawable drawable7 = c1682590tmI.LIZJ;
                            if (drawable7 != null) {
                                LayerDrawable layerDrawable6 = this.p;
                                if (layerDrawable6 != null && (drawable = layerDrawable6.getDrawable(1)) != null) {
                                    level2 = drawable.getLevel();
                                }
                                LayerDrawable layerDrawable7 = this.p;
                                if (layerDrawable7 != null) {
                                    int i14 = this.g;
                                    drawable7.setLevel(level2);
                                    layerDrawable7.setDrawableByLayerId(i14, drawable7);
                                }
                            } else {
                                LayerDrawable layerDrawable8 = this.p;
                                if (layerDrawable8 != null) {
                                    int numberOfLayers3 = layerDrawable8.getNumberOfLayers();
                                    while (level2 < numberOfLayers3) {
                                        if (layerDrawable8.getId(level2) == this.g) {
                                            Drawable drawable8 = layerDrawable8.getDrawable(level2);
                                            if ((drawable8 instanceof ClipDrawable) && drawable8 != null) {
                                                int i15 = c1682590tmI.LIZ;
                                                int i16 = c1682590tmI.LIZIZ;
                                                int iAlpha3 = Color.alpha(i16);
                                                int iRed3 = Color.red(i16);
                                                int iGreen3 = Color.green(i16);
                                                int iBlue3 = Color.blue(i16);
                                                if (i15 < 0) {
                                                    c1682590tmI.LIZ = iAlpha3;
                                                    drawable8.setColorFilter(Color.argb(iAlpha3, iRed3, iGreen3, iBlue3), PorterDuff.Mode.SRC);
                                                } else {
                                                    if (i15 > 255) {
                                                        i15 = 255;
                                                    }
                                                    drawable8.setColorFilter(Color.argb(i15, iRed3, iGreen3, iBlue3), PorterDuff.Mode.SRC);
                                                }
                                            }
                                        }
                                        level2++;
                                    }
                                }
                            }
                        }
                        if (seekbarConfig != null && (thumbConfig = seekbarConfig.getThumbConfig()) != null) {
                            Drawable drawable9 = thumbConfig.LJFF;
                            if (drawable9 != null) {
                                if (drawable9 instanceof GradientDrawable) {
                                    GradientDrawable gradientDrawable3 = (GradientDrawable) drawable9;
                                    gradientDrawable3.setSize(thumbConfig.LIZ, thumbConfig.LIZIZ);
                                    gradientDrawable3.setCornerRadius(thumbConfig.LIZJ);
                                }
                                this.q = drawable9;
                            } else {
                                Drawable drawable10 = this.q;
                                if ((drawable10 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable10) != null) {
                                    gradientDrawable.setSize(thumbConfig.LIZ, thumbConfig.LIZIZ);
                                    gradientDrawable.setCornerRadius(thumbConfig.LIZJ);
                                    int i17 = thumbConfig.LIZLLL;
                                    int i18 = thumbConfig.LJ;
                                    int iAlpha4 = Color.alpha(i18);
                                    int iRed4 = Color.red(i18);
                                    int iGreen4 = Color.green(i18);
                                    int iBlue4 = Color.blue(i18);
                                    if (i17 < 0) {
                                        thumbConfig.setAlpha(iAlpha4);
                                        gradientDrawable.setColor(Color.argb(iAlpha4, iRed4, iGreen4, iBlue4));
                                    } else {
                                        if (i17 <= 255) {
                                            i6 = i17;
                                        }
                                        gradientDrawable.setColor(Color.argb(i6, iRed4, iGreen4, iBlue4));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        setProgressDrawable(this.p);
        setThumb(this.q);
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIIL(MotionEvent motionEvent, boolean z) {
        if (z) {
            this.x = motionEvent.getRawX();
            this.y = motionEvent.getRawY();
            this.z = -1.0f;
            this.A = -1.0f;
            return;
        }
        this.z = motionEvent.getRawX();
        this.A = motionEvent.getRawY();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0tmH] */
    public OSeekBar(Context context, AttributeSet attributeSet, int i) {
        LayerDrawable layerDrawable;
        LayerDrawable layerDrawable2;
        LayerDrawable layerDrawable3;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = R.id.progress;
        this.g = R.id.secondaryProgress;
        this.h = R.id.background;
        this.i = true;
        this.j = 2000L;
        this.k = true;
        this.o = true;
        this.w = -1.0f;
        this.x = -1.0f;
        this.y = -1.0f;
        this.z = -1.0f;
        this.A = -1.0f;
        C846600X2x c846600X2x = new C846600X2x();
        this.E = c846600X2x;
        this.G = new C1399010mOu();
        this.I = new ArrayList();
        this.f11469J = true;
        this.M = new SeekBarState(new OSeekBar$seekBarState$1(this));
        this.D = ViewConfiguration.get(context).getScaledTouchSlop();
        Drawable drawable = null;
        if (((Boolean) ThumbDrawableFixSettings.LIZ.getValue()).booleanValue()) {
            Drawable drawable2 = ContextCompat.getDrawable(context, com.ss.android.ugc.aweme.R.drawable.__res_0x7f084b1a);
            if (drawable2 != null) {
                drawable = drawable2.mutate();
            }
        } else {
            drawable = ContextCompat.getDrawable(context, com.ss.android.ugc.aweme.R.drawable.__res_0x7f084b1a);
        }
        this.q = drawable;
        Drawable drawable3 = ContextCompat.getDrawable(context, com.ss.android.ugc.aweme.R.drawable.__res_0x7f084b19);
        Intrinsics.checkNotNull(drawable3, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        this.p = (LayerDrawable) drawable3;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040962, com.ss.android.ugc.aweme.R.attr.__res_0x7f040963, com.ss.android.ugc.aweme.R.attr.__res_0x7f040964, com.ss.android.ugc.aweme.R.attr.__res_0x7f040965, com.ss.android.ugc.aweme.R.attr.__res_0x7f040966, com.ss.android.ugc.aweme.R.attr.__res_0x7f040967, com.ss.android.ugc.aweme.R.attr.__res_0x7f040969}, 0, 0);
        this.i = typedArrayObtainStyledAttributes.getInteger(2, 1) == 1;
        this.j = typedArrayObtainStyledAttributes.getInt(4, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        this.r = typedArrayObtainStyledAttributes.getDrawable(0);
        this.s = typedArrayObtainStyledAttributes.getDrawable(3);
        this.f11472t = typedArrayObtainStyledAttributes.getDrawable(5);
        Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(6);
        if ((drawable4 instanceof GradientDrawable) && drawable4 != null) {
            this.q = drawable4;
        }
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable5 = this.r;
        if (drawable5 != null && (layerDrawable3 = this.p) != null) {
            layerDrawable3.setDrawableByLayerId(R.id.background, drawable5);
        }
        Drawable drawable6 = this.s;
        if (drawable6 != null && (layerDrawable2 = this.p) != null) {
            layerDrawable2.setDrawableByLayerId(R.id.progress, drawable6);
        }
        Drawable drawable7 = this.f11472t;
        if (drawable7 != null && (layerDrawable = this.p) != null) {
            layerDrawable.setDrawableByLayerId(R.id.secondaryProgress, drawable7);
        }
        setProgressDrawable(this.p);
        setThumb(this.q);
        setOnSeekBarChangeListener(c846600X2x);
        this.N = new Runnable() { // from class: X.0tmH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI(SeekBarState.Action.TIMEOUT);
                this.a.setResumeByDragRelease(false);
            }
        };
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}

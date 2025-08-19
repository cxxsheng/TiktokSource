package com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar;

import X.C0BE5;
import X.C0X0G;
import X.C2362491HTg;
import X.C2362511HTi;
import X.InterfaceC2362521HTj;
import Y.AUListenerS175S0300000_51;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxSeekBarBrandColorAdaptExp;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenCustomizedUISeekBar;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenSeekBarState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class TeenCustomizedUISeekBar extends C0X0G {
    public TeenSeekBarAnimateState A;
    public final int B;
    public final int C;
    public LayerDrawable D;
    public GradientDrawable E;
    public TeenSeekBarAnimateState F;
    public Animator G;
    public final C2362511HTi H;
    public boolean I;
    public final ArrayList<C0BE5> l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<InterfaceC2362521HTj> f12935m;
    public boolean n;
    public float o;
    public float p;
    public boolean q;
    public Float r;
    public Float s;

    /* renamed from: t, reason: collision with root package name */
    public int f12936t;
    public float u;
    public boolean v;
    public final TeenSeekBarState w;
    public boolean x;
    public TeenSeekBarAnimateState y;
    public TeenSeekBarAnimateState z;

    public final TeenSeekBarAnimateState getActiveAnimateState() {
        return this.z;
    }

    public final boolean getCanModifyAlpha() {
        return this.v;
    }

    public final TeenSeekBarAnimateState getCurrentAnimateState() {
        return this.F;
    }

    public final TeenSeekBarAnimateState getDefaultAnimateState() {
        return this.y;
    }

    public final float getDownX() {
        return this.o;
    }

    public final float getDownY() {
        return this.p;
    }

    public final float getDp4() {
        return this.u;
    }

    public final TeenSeekBarAnimateState getDraggingAnimateState() {
        return this.A;
    }

    public final boolean getHasScroll() {
        return this.n;
    }

    public final boolean getPauseActive() {
        return this.x;
    }

    public final Float getPlayerProgress() {
        return this.s;
    }

    public final boolean getRestrictDyWhenDrag() {
        return this.I;
    }

    public final int getScreenWidth() {
        return this.f12936t;
    }

    public final TeenSeekBarState.State getPreviousState() {
        return this.w.LIZJ;
    }

    public final TeenSeekBarState.State getState() {
        return this.w.LIZIZ;
    }

    public final void setCanModifyAlpha(boolean z) {
        this.v = z;
    }

    public final void setDownX(float f) {
        this.o = f;
    }

    public final void setDownY(float f) {
        this.p = f;
    }

    public final void setDp4(float f) {
        this.u = f;
    }

    public final void setHasScroll(boolean z) {
        this.n = z;
    }

    public final void setPauseActive(boolean z) {
        this.x = z;
    }

    public final void setPlayerProgress(Float f) {
        this.s = f;
    }

    public final void setRestrictDyWhenDrag(boolean z) {
        this.I = z;
    }

    public final void setScreenWidth(int i) {
        this.f12936t = i;
    }

    public final void setActiveAnimateState(TeenSeekBarAnimateState teenSeekBarAnimateState) {
        Intrinsics.checkNotNullParameter(teenSeekBarAnimateState, "<set-?>");
        this.z = teenSeekBarAnimateState;
    }

    public final void setDefaultAnimateState(TeenSeekBarAnimateState teenSeekBarAnimateState) {
        Intrinsics.checkNotNullParameter(teenSeekBarAnimateState, "<set-?>");
        this.y = teenSeekBarAnimateState;
    }

    public final void setDraggingAnimateState(TeenSeekBarAnimateState teenSeekBarAnimateState) {
        Intrinsics.checkNotNullParameter(teenSeekBarAnimateState, "<set-?>");
        this.A = teenSeekBarAnimateState;
    }

    public final void setProgress(float f) {
        this.s = Float.valueOf(f);
        if (Build.VERSION.SDK_INT >= 24) {
            setProgress((int) (f * 100.0f), false);
        } else {
            setProgress((int) (f * 100.0f));
        }
        getTop();
        getBottom();
    }

    public final void LJFF(TeenSeekBarAnimateState teenSeekBarAnimateState) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(teenSeekBarAnimateState.LIZJ);
        valueAnimatorOfFloat.setInterpolator(teenSeekBarAnimateState.LJIIL);
        TeenSeekBarAnimateState teenSeekBarAnimateState2 = this.F;
        float f = teenSeekBarAnimateState2.LIZ;
        float f2 = teenSeekBarAnimateState2.LIZIZ;
        long j = teenSeekBarAnimateState2.LIZJ;
        int i = teenSeekBarAnimateState2.LIZLLL;
        int i2 = teenSeekBarAnimateState2.LJ;
        int i3 = teenSeekBarAnimateState2.LJFF;
        int i4 = teenSeekBarAnimateState2.LJI;
        int i5 = teenSeekBarAnimateState2.LJII;
        int i6 = teenSeekBarAnimateState2.LJIIIIZZ;
        int i7 = teenSeekBarAnimateState2.LJIIIZ;
        float f3 = teenSeekBarAnimateState2.LJIIJ;
        boolean z = teenSeekBarAnimateState2.LJIIJJI;
        Interpolator interpolator = teenSeekBarAnimateState2.LJIIL;
        long j2 = teenSeekBarAnimateState2.LJIILIIL;
        teenSeekBarAnimateState2.getClass();
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS175S0300000_51(new TeenSeekBarAnimateState(f, f2, j, i, i2, i3, i4, i5, i6, i7, f3, z, interpolator, j2), teenSeekBarAnimateState, this, 1));
        valueAnimatorOfFloat.start();
        this.G = valueAnimatorOfFloat;
    }

    public final void LIZJ(TeenSeekBarAnimateState teenSeekBarAnimateState) {
        GradientDrawable gradientDrawable;
        int i;
        if (this.v) {
            setAlpha(teenSeekBarAnimateState.LIZIZ);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i2 = teenSeekBarAnimateState.LIZLLL;
        marginLayoutParams.leftMargin = i2;
        marginLayoutParams.rightMargin = i2;
        marginLayoutParams.height = teenSeekBarAnimateState.LJ;
        GradientDrawable gradientDrawable2 = this.E;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setAlpha(teenSeekBarAnimateState.LJII);
        }
        GradientDrawable gradientDrawable3 = this.E;
        if (gradientDrawable3 != null) {
            gradientDrawable3.setSize(teenSeekBarAnimateState.LJIIIIZZ, teenSeekBarAnimateState.LJIIIZ);
        }
        LayerDrawable layerDrawable = this.D;
        if (layerDrawable != null) {
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i3 = 0; i3 < numberOfLayers; i3++) {
                if (layerDrawable.getId(i3) == this.B) {
                    layerDrawable.getDrawable(i3).setAlpha(teenSeekBarAnimateState.LJFF);
                    Drawable drawable = layerDrawable.getDrawable(i3);
                    Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                    long j = teenSeekBarAnimateState.LJIILIIL;
                    if (JxSeekBarBrandColorAdaptExp.LIZ()) {
                        drawable.setTint((int) j);
                    }
                } else if (layerDrawable.getId(i3) == this.C) {
                    Drawable drawable2 = layerDrawable.getDrawable(i3);
                    if ((drawable2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable2) != null) {
                        gradientDrawable.setColor(teenSeekBarAnimateState.LJI);
                        if (teenSeekBarAnimateState.LJIIJJI) {
                            i = 2;
                        } else {
                            i = 0;
                        }
                        gradientDrawable.setStroke(i, 352321535);
                    }
                }
            }
        }
        setTranslationY(teenSeekBarAnimateState.LJIIJ);
        requestLayout();
    }

    public final void LIZLLL(TeenSeekBarState.Action action) {
        TeenSeekBarState.State state;
        Intrinsics.checkNotNullParameter(action, "action");
        TeenSeekBarState teenSeekBarState = this.w;
        teenSeekBarState.getClass();
        TeenSeekBarState.State state2 = teenSeekBarState.LIZIZ;
        switch (C2362491HTg.LIZIZ[action.ordinal()]) {
            case 1:
                state = TeenSeekBarState.State.FROZEN;
                break;
            case 2:
            case 3:
                state = TeenSeekBarState.State.DEFAULT;
                break;
            case 4:
                if (C2362491HTg.LIZ[teenSeekBarState.LIZIZ.ordinal()] == 1) {
                    state = TeenSeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = teenSeekBarState.LIZIZ;
                    break;
                }
            case 5:
                if (C2362491HTg.LIZ[teenSeekBarState.LIZIZ.ordinal()] == 2) {
                    state = TeenSeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = teenSeekBarState.LIZIZ;
                    break;
                }
            case 6:
                int i = C2362491HTg.LIZ[teenSeekBarState.LIZIZ.ordinal()];
                if (i != 1 && i != 2) {
                    state = teenSeekBarState.LIZIZ;
                    break;
                } else {
                    state = TeenSeekBarState.State.DRAGGING;
                    break;
                }
            case 7:
                if (C2362491HTg.LIZ[teenSeekBarState.LIZIZ.ordinal()] == 3) {
                    state = TeenSeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = teenSeekBarState.LIZIZ;
                    break;
                }
            case 8:
                if (C2362491HTg.LIZ[teenSeekBarState.LIZIZ.ordinal()] == 2) {
                    state = TeenSeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = teenSeekBarState.LIZIZ;
                    break;
                }
            case 9:
                if (C2362491HTg.LIZ[teenSeekBarState.LIZIZ.ordinal()] == 2) {
                    state = TeenSeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = teenSeekBarState.LIZIZ;
                    break;
                }
            case 10:
                if (C2362491HTg.LIZ[teenSeekBarState.LIZIZ.ordinal()] == 1) {
                    state = TeenSeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = teenSeekBarState.LIZIZ;
                    break;
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
        teenSeekBarState.LIZIZ = state;
        if (state2 != state || action == TeenSeekBarState.Action.VIDEO_CHANGE) {
            teenSeekBarState.LIZJ = state2;
            teenSeekBarState.LIZ.invoke(state, action);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014e A[LOOP:1: B:46:0x0148->B:48:0x014e, LOOP_END] */
    @Override // X.C0X0G, androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenCustomizedUISeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public TeenCustomizedUISeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1HTi, com.ss.android.ugc.aweme.utils.ActivityStack$OnAppBackGroundListener] */
    public TeenCustomizedUISeekBar(Context context, AttributeSet attributeSet, int i) {
        TeenSeekBarAnimateState teenSeekBarAnimateState;
        TeenSeekBarAnimateState teenSeekBarAnimateState2;
        super(context, attributeSet, 0);
        this.l = new ArrayList<>();
        this.f12935m = new ArrayList<>();
        this.v = true;
        this.w = new TeenSeekBarState(new TeenCustomizedUISeekBar$seekBarState$1(this));
        this.x = true;
        this.y = TeenSeekBarAnimateState.LJIILJJIL;
        if (JxSeekBarBrandColorAdaptExp.LIZ()) {
            teenSeekBarAnimateState = TeenSeekBarAnimateState.LJIILLIIL;
        } else {
            teenSeekBarAnimateState = TeenSeekBarAnimateState.LJIILL;
        }
        this.z = teenSeekBarAnimateState;
        if (JxSeekBarBrandColorAdaptExp.LIZ()) {
            teenSeekBarAnimateState2 = TeenSeekBarAnimateState.LJIJ;
        } else {
            teenSeekBarAnimateState2 = TeenSeekBarAnimateState.LJIIZILJ;
        }
        this.A = teenSeekBarAnimateState2;
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "progress", "id", "android");
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "background", "id", "android");
        this.F = this.y;
        ?? r2 = new ActivityStack.OnAppBackGroundListener() { // from class: X.1HTi
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                final TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.a;
                TimonTransmit.android_view_View_post(teenCustomizedUISeekBar, new Runnable() { // from class: X.1HTh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TeenCustomizedUISeekBar teenCustomizedUISeekBar2 = teenCustomizedUISeekBar;
                        if (teenCustomizedUISeekBar2.w.LIZIZ == TeenSeekBarState.State.DRAGGING) {
                            teenCustomizedUISeekBar2.dispatchTouchEvent(MotionEvent.obtain(SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime(), 3, 0.0f, 0.0f, 0));
                        }
                    }
                });
            }
        };
        this.H = r2;
        this.I = true;
        try {
            this.f12936t = UIUtils.getScreenWidth(context);
            this.u = UIUtils.dip2Px(context, 4.0f);
            if (context != null) {
                Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085e01);
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                this.D = (LayerDrawable) drawable;
                Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085e02);
                Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                this.E = (GradientDrawable) drawable2;
            }
            ActivityStack.addAppBackGroundListener(r2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.com12.ui.see.tee53", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }
}

package com.ss.android.ugc.aweme.tools.seekbar;

import X.C0X0J;
import X.C2362551HTm;
import X.C2362581HTp;
import X.InterfaceC1373450ljg;
import X.InterpolatorC729390ScY;
import Y.AUListenerS175S0300000_51;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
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
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ToolsCustomizedUISeekBar extends C0X0J implements InterfaceC1373450ljg {
    public ToolsSeekBarAnimateState A;
    public Animator B;
    public Integer C;
    public boolean D;
    public Rect E;
    public final C2362581HTp F;
    public boolean G;
    public final boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f13624J;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13625m;
    public float n;
    public float o;
    public float p;
    public boolean q;
    public final ToolsSeekBarState r;
    public Function0<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public ToolsSeekBarAnimateState f13626t;
    public ToolsSeekBarAnimateState u;
    public ToolsSeekBarAnimateState v;
    public final int w;
    public final int x;
    public LayerDrawable y;
    public GradientDrawable z;

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
    }

    public final boolean getCanModifyAlpha() {
        return this.q;
    }

    public final Function0<Boolean> getCanProgressTouch() {
        return this.s;
    }

    public final ToolsSeekBarAnimateState getCurrentAnimateState() {
        return this.A;
    }

    public final ToolsSeekBarAnimateState getDefaultAnimateState() {
        return this.f13626t;
    }

    public final float getDp4() {
        return this.p;
    }

    public final ToolsSeekBarAnimateState getDraggingAnimateState() {
        return this.u;
    }

    public final Rect getExpandBounding() {
        return this.E;
    }

    public final boolean getFixTouchConflict() {
        return this.f13624J;
    }

    public final boolean getHasTouchDelegate() {
        return this.l;
    }

    public final ToolsSeekBarAnimateState getPauseAnimateState() {
        return this.v;
    }

    public final boolean getRestrictDyWhenDrag() {
        return this.G;
    }

    public final boolean getRestrictSlop() {
        return this.I;
    }

    public final Integer getVideoDuration() {
        return this.C;
    }

    public ToolsSeekBarAnimateState getDefaultAnimState() {
        Lazy<InterpolatorC729390ScY> lazy = ToolsSeekBarAnimateState.LJIIZILJ;
        return ToolsSeekBarAnimateState.LJIJI;
    }

    public ToolsSeekBarAnimateState getDraggingAnimState() {
        Lazy<InterpolatorC729390ScY> lazy = ToolsSeekBarAnimateState.LJIIZILJ;
        return ToolsSeekBarAnimateState.LJIJJLI;
    }

    public ToolsSeekBarAnimateState getPauseAnimState() {
        Lazy<InterpolatorC729390ScY> lazy = ToolsSeekBarAnimateState.LJIIZILJ;
        return ToolsSeekBarAnimateState.LJIJJ;
    }

    public final ToolsSeekBarState.State getState() {
        return this.r.LIZIZ;
    }

    @Override // X.InterfaceC1373450ljg
    public Rect getDelegateBound() {
        int i;
        int i2;
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        int i3 = 0;
        int i4 = iArr[0];
        Rect rect = this.E;
        if (rect != null) {
            i = rect.left;
        } else {
            i = 0;
        }
        int i5 = i4 + i;
        int height = iArr[1] + getHeight();
        int width = iArr[0] + getWidth();
        Rect rect2 = this.E;
        if (rect2 != null) {
            i2 = rect2.right;
        } else {
            i2 = 0;
        }
        int i6 = width + i2;
        int height2 = iArr[1] + getHeight();
        Rect rect3 = this.E;
        if (rect3 != null) {
            i3 = rect3.bottom;
        }
        return new Rect(i5, height, i6, height2 + i3 + getHeight());
    }

    public final void setCanModifyAlpha(boolean z) {
        this.q = z;
    }

    public final void setCanProgressTouch(Function0<Boolean> function0) {
        this.s = function0;
    }

    public final void setDp4(float f) {
        this.p = f;
    }

    public final void setExpandBounding(Rect rect) {
        this.E = rect;
    }

    public final void setFixTouchConflict(boolean z) {
        this.f13624J = z;
    }

    public final void setHasTouchDelegate(boolean z) {
        this.l = z;
    }

    public final void setPause(boolean z) {
        this.D = z;
    }

    public final void setRestrictDyWhenDrag(boolean z) {
        this.G = z;
    }

    public final void setRestrictSlop(boolean z) {
        this.I = z;
    }

    public final void setVideoDuration(Integer num) {
        this.C = num;
    }

    public final void setDefaultAnimateState(ToolsSeekBarAnimateState toolsSeekBarAnimateState) {
        Intrinsics.checkNotNullParameter(toolsSeekBarAnimateState, "<set-?>");
        this.f13626t = toolsSeekBarAnimateState;
    }

    public final void setDraggingAnimateState(ToolsSeekBarAnimateState toolsSeekBarAnimateState) {
        Intrinsics.checkNotNullParameter(toolsSeekBarAnimateState, "<set-?>");
        this.u = toolsSeekBarAnimateState;
    }

    public final void setPauseAnimateState(ToolsSeekBarAnimateState toolsSeekBarAnimateState) {
        Intrinsics.checkNotNullParameter(toolsSeekBarAnimateState, "<set-?>");
        this.v = toolsSeekBarAnimateState;
    }

    public final void LIZJ(ToolsSeekBarAnimateState toolsSeekBarAnimateState) {
        GradientDrawable gradientDrawable;
        int i;
        if (this.q) {
            toolsSeekBarAnimateState.getClass();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i2 = toolsSeekBarAnimateState.LIZLLL;
        marginLayoutParams.leftMargin = i2;
        marginLayoutParams.rightMargin = i2;
        marginLayoutParams.height = toolsSeekBarAnimateState.LJII;
        setPadding(toolsSeekBarAnimateState.LJ, getPaddingTop(), toolsSeekBarAnimateState.LJFF, getPaddingBottom());
        GradientDrawable gradientDrawable2 = this.z;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setAlpha(toolsSeekBarAnimateState.LJIIJ);
        }
        GradientDrawable gradientDrawable3 = this.z;
        if (gradientDrawable3 != null) {
            gradientDrawable3.setSize(toolsSeekBarAnimateState.LJIIJJI, toolsSeekBarAnimateState.LJIIL);
        }
        GradientDrawable gradientDrawable4 = this.z;
        if (gradientDrawable4 != null) {
            gradientDrawable4.setCornerRadius(toolsSeekBarAnimateState.LJIILIIL);
        }
        LayerDrawable layerDrawable = this.y;
        if (layerDrawable != null) {
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i3 = 0; i3 < numberOfLayers; i3++) {
                if (layerDrawable.getId(i3) == this.w) {
                    layerDrawable.getDrawable(i3).setAlpha(toolsSeekBarAnimateState.LJIIIIZZ);
                } else if (layerDrawable.getId(i3) == this.x) {
                    Drawable drawable = layerDrawable.getDrawable(i3);
                    if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
                        gradientDrawable.setColor(toolsSeekBarAnimateState.LJIIIZ);
                        if (toolsSeekBarAnimateState.LJIILL) {
                            i = 2;
                        } else {
                            i = 0;
                        }
                        gradientDrawable.setStroke(i, 352321535);
                    }
                }
            }
        }
        setTranslationY(toolsSeekBarAnimateState.LJIILJJIL);
        onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        requestLayout();
    }

    public final void LIZLLL(ToolsSeekBarState.Action action) {
        ToolsSeekBarState.State state;
        Intrinsics.checkNotNullParameter(action, "action");
        ToolsSeekBarState toolsSeekBarState = this.r;
        toolsSeekBarState.getClass();
        ToolsSeekBarState.State state2 = toolsSeekBarState.LIZIZ;
        switch (C2362551HTm.LIZIZ[action.ordinal()]) {
            case 1:
                state = ToolsSeekBarState.State.DEFAULT;
                break;
            case 2:
                if (C2362551HTm.LIZ[toolsSeekBarState.LIZIZ.ordinal()] == 1) {
                    state = ToolsSeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = toolsSeekBarState.LIZIZ;
                    break;
                }
            case 3:
                if (C2362551HTm.LIZ[toolsSeekBarState.LIZIZ.ordinal()] == 2) {
                    state = ToolsSeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = toolsSeekBarState.LIZIZ;
                    break;
                }
            case 4:
                int i = C2362551HTm.LIZ[toolsSeekBarState.LIZIZ.ordinal()];
                if (i != 1 && i != 2) {
                    state = toolsSeekBarState.LIZIZ;
                    break;
                } else {
                    state = ToolsSeekBarState.State.DRAGGING;
                    break;
                }
            case 5:
                if (C2362551HTm.LIZ[toolsSeekBarState.LIZIZ.ordinal()] == 3) {
                    state = ToolsSeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = toolsSeekBarState.LIZIZ;
                    break;
                }
            case 6:
                if (C2362551HTm.LIZ[toolsSeekBarState.LIZIZ.ordinal()] == 2) {
                    state = ToolsSeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = toolsSeekBarState.LIZIZ;
                    break;
                }
            case 7:
                if (C2362551HTm.LIZ[toolsSeekBarState.LIZIZ.ordinal()] == 2) {
                    state = ToolsSeekBarState.State.DEFAULT;
                    break;
                } else {
                    state = toolsSeekBarState.LIZIZ;
                    break;
                }
            case 8:
                if (C2362551HTm.LIZ[toolsSeekBarState.LIZIZ.ordinal()] == 1) {
                    state = ToolsSeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = toolsSeekBarState.LIZIZ;
                    break;
                }
            case 9:
                int i2 = C2362551HTm.LIZ[toolsSeekBarState.LIZIZ.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    state = toolsSeekBarState.LIZIZ;
                    break;
                } else {
                    state = ToolsSeekBarState.State.EXPAND;
                    break;
                }
            case 10:
                if (C2362551HTm.LIZ[toolsSeekBarState.LIZIZ.ordinal()] == 4) {
                    state = ToolsSeekBarState.State.ACTIVE;
                    break;
                } else {
                    state = toolsSeekBarState.LIZIZ;
                    break;
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
        toolsSeekBarState.LIZIZ = state;
        if (state2 != state || action == ToolsSeekBarState.Action.VIDEO_CHANGE || action == ToolsSeekBarState.Action.PAUSE) {
            toolsSeekBarState.LIZ.invoke(state, action);
        }
    }

    public final void LJFF(ToolsSeekBarAnimateState toolsSeekBarAnimateState) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(toolsSeekBarAnimateState.LIZJ);
        valueAnimatorOfFloat.setInterpolator(toolsSeekBarAnimateState.LJIILLIIL);
        ToolsSeekBarAnimateState toolsSeekBarAnimateState2 = this.A;
        float f = toolsSeekBarAnimateState2.LIZ;
        float f2 = toolsSeekBarAnimateState2.LIZIZ;
        long j = toolsSeekBarAnimateState2.LIZJ;
        int i = toolsSeekBarAnimateState2.LIZLLL;
        int i2 = toolsSeekBarAnimateState2.LJ;
        int i3 = toolsSeekBarAnimateState2.LJFF;
        int i4 = toolsSeekBarAnimateState2.LJI;
        int i5 = toolsSeekBarAnimateState2.LJII;
        int i6 = toolsSeekBarAnimateState2.LJIIIIZZ;
        int i7 = toolsSeekBarAnimateState2.LJIIIZ;
        int i8 = toolsSeekBarAnimateState2.LJIIJ;
        int i9 = toolsSeekBarAnimateState2.LJIIJJI;
        int i10 = toolsSeekBarAnimateState2.LJIIL;
        float f3 = toolsSeekBarAnimateState2.LJIILIIL;
        float f4 = toolsSeekBarAnimateState2.LJIILJJIL;
        boolean z = toolsSeekBarAnimateState2.LJIILL;
        Interpolator interpolator = toolsSeekBarAnimateState2.LJIILLIIL;
        toolsSeekBarAnimateState2.getClass();
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS175S0300000_51(new ToolsSeekBarAnimateState(f, f2, j, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, f3, f4, z, interpolator), toolsSeekBarAnimateState, this, 2));
        valueAnimatorOfFloat.start();
        this.B = valueAnimatorOfFloat;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    @Override // X.C0X0J, androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public ToolsCustomizedUISeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // X.InterfaceC1373450ljg
    public final boolean LIZ(String enterMethod, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1HTp, com.ss.android.ugc.aweme.utils.ActivityStack$OnAppBackGroundListener] */
    public ToolsCustomizedUISeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.q = true;
        this.r = new ToolsSeekBarState(new ToolsCustomizedUISeekBar$seekBarState$1(this));
        this.f13626t = getDefaultAnimState();
        this.u = getDraggingAnimState();
        this.v = getPauseAnimState();
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "progress", "id", "android");
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "background", "id", "android");
        this.A = this.f13626t;
        ?? r2 = new ActivityStack.OnAppBackGroundListener() { // from class: X.1HTp
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                final ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.a;
                TimonTransmit.android_view_View_post(toolsCustomizedUISeekBar, new Runnable() { // from class: X.1HTo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = toolsCustomizedUISeekBar;
                        if (toolsCustomizedUISeekBar2.r.LIZIZ == ToolsSeekBarState.State.DRAGGING) {
                            toolsCustomizedUISeekBar2.dispatchTouchEvent(MotionEvent.obtain(SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime(), 3, 0.0f, 0.0f, 0));
                        }
                    }
                });
            }
        };
        this.F = r2;
        this.G = true;
        this.H = true;
        this.I = true;
        try {
            this.p = UIUtils.dip2Px(context, 4.0f);
            if (context != null) {
                Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0815db);
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                this.y = (LayerDrawable) drawable;
                Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0815dd);
                Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                this.z = (GradientDrawable) drawable2;
            }
            ActivityStack.addAppBackGroundListener(r2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.see.too46", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            CrashlyticsWrapper.logException(th);
        }
    }
}

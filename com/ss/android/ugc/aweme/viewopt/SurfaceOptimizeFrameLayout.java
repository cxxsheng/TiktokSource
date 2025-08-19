package com.ss.android.ugc.aweme.viewopt;

import X.C0XNL;
import X.C1830850xdQ;
import X.C818160VwR;
import Y.AObjectS515S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Region;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.AppCompatSkipInsetList;
import com.ss.android.ugc.aweme.experiment.AppCompatSkipInsetOpt;
import com.ss.android.ugc.aweme.experiment.FoldCommentSplitIssueLog;
import com.ss.android.ugc.aweme.experiment.SkipResolveLpOpt;
import com.ss.android.ugc.aweme.experiment.SurfaceGatherTransActivityList;
import com.ss.android.ugc.aweme.experiment.SurfaceGatherTransOpt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class SurfaceOptimizeFrameLayout extends FrameLayout {
    public int a;
    public boolean b;
    public int c;
    public int d;
    public boolean e;

    @Override // android.view.ViewGroup
    public int getChildCount() {
        AObjectS515S0100000_36 aObjectS515S0100000_36 = new AObjectS515S0100000_36(this, 7);
        if (C1830850xdQ.LIZ) {
            return 0;
        }
        return ((Number) aObjectS515S0100000_36.invoke()).intValue();
    }

    public void resolveLayoutParams() {
        if (!this.b) {
            Lazy lazy = SkipResolveLpOpt.LIZ;
            if (((Number) SkipResolveLpOpt.LIZ.getValue()).intValue() == 1) {
                return;
            }
        }
        if (getLayoutParams() != null) {
            getLayoutParams().resolveLayoutDirection(getLayoutDirection());
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams() != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().resolveLayoutDirection(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutDirection());
            }
        }
    }

    public SurfaceOptimizeFrameLayout(Context context) {
        super(context);
        this.a = -1;
        this.c = -1;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.b = true;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
        } else {
            super.setLayoutParams(layoutParams);
        }
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Lazy lazy = AppCompatSkipInsetOpt.LIZ;
        if (AppCompatSkipInsetOpt.LIZJ(getContext()) && this.d > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchDraw clear flag, before set needSkipSecondMeasureState = ");
            sb.append(this.d);
            CrashlyticsWrapper.log(6, "SkipInset", StringBuilderCache.release(sb));
        }
        this.d = 0;
        if (!this.e) {
            this.e = true;
        }
        super.dispatchDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie21.SurfaceOptimizeFrameLayout", "com_ss_android_ugc_aweme_viewopt_SurfaceOptimizeFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Lazy lazy = FoldCommentSplitIssueLog.LIZ;
        if (((Boolean) FoldCommentSplitIssueLog.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fold setTranslationY: ");
            sb.append(f);
            CrashlyticsWrapper.logException(new RuntimeException(StringBuilderCache.release(sb)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        int iLIZ;
        if (this.c == -1) {
            Lazy lazy = AppCompatSkipInsetOpt.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullParameter(context, "context");
            int iLIZ2 = AppCompatSkipInsetOpt.LIZ();
            if (iLIZ2 != 0 && (iLIZ2 == 2 || iLIZ2 == 3)) {
                Lazy lazy2 = AppCompatSkipInsetList.LIZ;
                String simpleName = context.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                iLIZ = AppCompatSkipInsetList.LIZ(simpleName);
            } else {
                iLIZ = 0;
            }
            this.c = iLIZ;
        }
        if (this.c == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("quick return, currentContext = ");
            sb.append(getContext());
            CrashlyticsWrapper.log(6, "SkipInset", StringBuilderCache.release(sb));
            Lazy lazy3 = AppCompatSkipInsetOpt.LIZ;
            if (AppCompatSkipInsetOpt.LIZJ(getContext())) {
                this.d |= 2;
            }
            return windowInsets;
        }
        return super.dispatchApplyWindowInsets(windowInsets);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        int iContains;
        if (this.a == -1) {
            Lazy lazy = SurfaceGatherTransOpt.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullParameter(context, "context");
            if ((((Number) SurfaceGatherTransOpt.LIZ.getValue()).intValue() & 1) != 0 && (context instanceof Activity)) {
                Lazy lazy2 = SurfaceGatherTransActivityList.LIZ;
                String simpleName = context.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                iContains = ((List) SurfaceGatherTransActivityList.LIZIZ.getValue()).contains(simpleName);
            } else {
                iContains = 0;
            }
            this.a = iContains;
        }
        if (this.a == 1) {
            return true;
        }
        return super.gatherTransparentRegion(region);
    }

    public SurfaceOptimizeFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.c = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.e) {
            Lazy lazy = AppCompatSkipInsetOpt.LIZ;
            if (AppCompatSkipInsetOpt.LIZJ(getContext())) {
                int i3 = this.d;
                if (i3 == 3) {
                    CrashlyticsWrapper.log(6, "SkipInset", "secondMeasure skip");
                    setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                    return;
                } else {
                    this.d = i3 | 1;
                    super.onMeasure(i, i2);
                    return;
                }
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.d = 0;
        super.onLayout(z, i, i2, i3, i4);
        if (((Number) VivoTextViewOpt.LIZ.getValue()).intValue() == 1 && Intrinsics.areEqual(Build.BRAND, "vivo")) {
            C1830850xdQ.LIZ = true;
            Object parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).addOnLayoutChangeListener(C1830850xdQ.LIZIZ);
        }
    }
}

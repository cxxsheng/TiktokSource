package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C1678420tfZ;
import X.C290140BIr;
import X.C788540Upl;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.TouchFeedEventSwitch;
import com.ss.android.ugc.aweme.feed.experiment.WidgetContainerInvalidateOpt;
import com.ss.android.ugc.aweme.feed.experiment.WidgetContainerLogTrace;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PenetrateTouchRelativeLayout extends MeasureOnceRelativeLayout2 {

    /* renamed from: t, reason: collision with root package name */
    public final Context f10100t;
    public boolean u;
    public boolean v;
    public final C788540Upl w;
    public boolean x;
    public int y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PenetrateTouchRelativeLayout(Context ctx) {
        this(ctx, null, 6);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PenetrateTouchRelativeLayout(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 4);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public final Context getCtx() {
        return this.f10100t;
    }

    public final int getPosition() {
        return this.y;
    }

    public final boolean getSkipDrawChild() {
        return this.x;
    }

    @Override // X.C285500B0v, android.view.View
    public final boolean hasOverlappingRendering() {
        return this.v;
    }

    public final String getStackTraceString() {
        C1678420tfZ c1678420tfZ = WidgetContainerLogTrace.LIZ;
        if (!((Boolean) WidgetContainerLogTrace.LIZJ.getValue()).booleanValue()) {
            return "-_-";
        }
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder();
        int i = WidgetContainerLogTrace.LIZLLL;
        int iMin = Math.min(stackTrace.length - 1, WidgetContainerLogTrace.LJ);
        if (i <= iMin) {
            while (true) {
                sb.append(stackTrace[i].getClassName());
                sb.append(": ");
                sb.append(stackTrace[i].getMethodName());
                sb.append("->");
                if (i == iMin) {
                    break;
                }
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public final void setOverlappingRendering(boolean z) {
        this.v = z;
    }

    public final void setPosition(int i) {
        this.y = i;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (getId() == R.id.jm) {
            LJIILIIL(i, getStackTraceString());
        } else {
            super.setVisibility(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        C788540Upl c788540Upl;
        MutableLiveData<MotionEvent> mutableLiveData;
        Intrinsics.checkNotNullParameter(ev, "ev");
        Lazy lazy = TouchFeedEventSwitch.LIZ;
        if (((Boolean) TouchFeedEventSwitch.LIZ.getValue()).booleanValue() && (c788540Upl = this.w) != null && (mutableLiveData = c788540Upl.a) != null) {
            mutableLiveData.setValue(ev);
        }
        if (this.u) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2, X.C2234511CRa, X.C285500B0v, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.PenetrateTouchRelativeLayout", "com_ss_android_ugc_aweme_feed_ui_PenetrateTouchRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSkipAndInvalidate(boolean z) {
        if (this.x != z) {
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set skip ");
            sb.append(z);
            sb.append(", position ");
            sb.append(this.y);
            sb.append(", this ");
            sb.append(hashCode());
            feedCommonLogger.LJIIIZ(4, "enter_clean_mode_tag", StringBuilderCache.release(sb));
            this.x = z;
            invalidate();
        }
    }

    public final void LJIILIIL(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (getId() == R.id.jm) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("widget_container set visibility ");
            sb.append(i);
            sb.append(" from ");
            sb.append(from);
            CrashlyticsWrapper.log(4, "enter_clean_mode_tag", StringBuilderCache.release(sb));
        }
        super.setVisibility(i);
    }

    @Override // X.C2234511CRa, android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View child, View target) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Lazy lazy = WidgetContainerInvalidateOpt.LIZ;
        if (((Boolean) WidgetContainerInvalidateOpt.LIZ.getValue()).booleanValue() && getId() == R.id.jm) {
            boolean z = true;
            if (getVisibility() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isVisible ");
                if (getVisibility() != 0) {
                    z = false;
                }
                sb.append(z);
                sb.append(", intercept onDescendantInvalidated");
                StringBuilderCache.release(sb);
                return;
            }
        }
        super.onDescendantInvalidated(child, target);
    }

    @Override // X.C285500B0v, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        if (!this.x && C290140BIr.LIZ(child) && super.drawChild(canvas, child, j)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PenetrateTouchRelativeLayout(Context ctx, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        super(ctx, attributeSet, 0, 0);
        this.f10100t = ctx;
        this.v = true;
        this.w = ctx instanceof FragmentActivity ? (C788540Upl) ViewModelProviders.of((FragmentActivity) ctx).get(C788540Upl.class) : null;
        this.y = -1;
    }
}

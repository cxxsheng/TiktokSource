package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DrawChildOptFrameLayout extends FrameLayout {
    public final Context a;
    public boolean b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawChildOptFrameLayout(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 4);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public final Context getCtx() {
        return this.a;
    }

    public final boolean getSkipDrawChild() {
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.DrawChildOptFrameLayout", "com_ss_android_ugc_aweme_feed_ui_DrawChildOptFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSkipAndInvalidate(boolean z) {
        if (this.b != z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set skip ");
            sb.append(z);
            sb.append(", this ");
            sb.append(hashCode());
            CrashlyticsWrapper.log(4, "DrawChildOptFrameLayout", StringBuilderCache.release(sb));
            this.b = z;
            invalidate();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DrawChildOptFrameLayout(Context ctx, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        super(ctx, attributeSet, 0);
        this.a = ctx;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        if (!this.b && super.drawChild(canvas, child, j)) {
            return true;
        }
        return false;
    }
}

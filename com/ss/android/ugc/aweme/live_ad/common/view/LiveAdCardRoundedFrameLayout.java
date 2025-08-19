package com.ss.android.ugc.aweme.live_ad.common.view;

import X.AnonymousClass0484;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveAdCardRoundedFrameLayout extends FrameLayout {
    public Path a;
    public int b;
    public boolean c;

    public final boolean getUseOutlineProvider() {
        return this.c;
    }

    public final void setUseOutlineProvider(boolean z) {
        this.c = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.com.v.LiveAdCardRoundedFrameLayout", "com_ss_android_ugc_aweme_live_ad_common_view_LiveAdCardRoundedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRadius(int i) {
        this.b = i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.b > 0 && this.c) {
            setClipToOutline(true);
            setOutlineProvider(new AnonymousClass0484(this.b, measuredWidth, measuredHeight));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.b;
        if (i != 0 && !this.c) {
            if (this.a == null && i > 0) {
                int width = getWidth();
                int height = getHeight();
                if (width > 0 && height > 0) {
                    Path path = new Path();
                    this.a = path;
                    RectF rectF = new RectF(0.0f, 0.0f, width, height);
                    int i2 = this.b;
                    path.addRoundRect(rectF, new float[]{i2, i2, i2, i2, i2, i2, i2, i2}, Path.Direction.CW);
                }
            }
            Path path2 = this.a;
            if (path2 != null) {
                canvas.clipPath(path2);
            }
            super.dispatchDraw(canvas);
            return;
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAdCardRoundedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.b;
        if (i5 != 0 && this.c && i5 > 0 && this.c) {
            setClipToOutline(true);
            setOutlineProvider(new AnonymousClass0484(this.b, i, i2));
        }
    }
}

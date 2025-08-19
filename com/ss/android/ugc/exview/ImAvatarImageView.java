package com.ss.android.ugc.exview;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ImAvatarImageView extends AvatarImageView {
    public final Path r;
    public final Path s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13802t;
    public float u;
    public float v;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public ImAvatarImageView(Context context) {
        super(context);
        this.r = new Path();
        this.s = new Path();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageView, com.ss.android.ugc.aweme.base.ui.CircleImageView, com.ss.android.ugc.aweme.base.ui.AnimatedImageView, com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.exv.ImAvatarImageView", "com_ss_android_ugc_exview_ImAvatarImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f13802t) {
            this.r.reset();
            this.s.reset();
            this.r.addRect(0.0f, 0.0f, getWidth(), getHeight(), Path.Direction.CW);
            Path path = this.s;
            float width = getWidth() - this.u;
            float height = getHeight();
            float f = this.u;
            path.addCircle(width, height - f, f + this.v, Path.Direction.CW);
            this.r.op(this.s, Path.Op.DIFFERENCE);
            canvas.clipPath(this.r);
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    public ImAvatarImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new Path();
        this.s = new Path();
    }

    public final void LJIIL(float f, float f2, boolean z) {
        if (this.f13802t ^ z) {
            this.f13802t = z;
            this.u = UExKt.LIZ(f);
            this.v = UExKt.LIZ(f2);
            postInvalidate();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}

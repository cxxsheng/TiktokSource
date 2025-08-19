package com.ss.android.ugc.aweme.fund.redpacket.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CrescentImageView extends CircleImageView {
    public final Paint r;
    public final PorterDuffXfermode s;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f10309t;
    public boolean u;
    public float v;

    private final float getXOffset() {
        return this.v;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setCrescentEnable(boolean z) {
        this.u = z;
        postInvalidate();
    }

    public final void setXOffsetOfMask(float f) {
        this.v = f;
        postInvalidate();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, com.ss.android.ugc.aweme.base.ui.AnimatedImageView, com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.w.CrescentImageView", "com_ss_android_ugc_aweme_fund_redpacket_widget_CrescentImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.u) {
            if (this.f10309t == null) {
                int measuredWidth = getMeasuredWidth();
                float f = measuredWidth / 2.0f;
                this.f10309t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, getMeasuredHeight(), Bitmap.Config.ALPHA_8);
                Bitmap bitmap = this.f10309t;
                Intrinsics.checkNotNull(bitmap);
                Canvas canvas2 = new Canvas(bitmap);
                canvas2.translate(getXOffset(), 0.0f);
                canvas2.drawCircle(f, f, f, this.r);
            }
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            super.onDraw(canvas);
            this.r.setXfermode(this.s);
            Bitmap bitmap2 = this.f10309t;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, this.r);
            }
            this.r.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
            return;
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrescentImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = new Paint();
        this.s = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.u = true;
        this.v = DuxUnitExtensionKt.LIZIZ(context, -19.0f);
    }
}

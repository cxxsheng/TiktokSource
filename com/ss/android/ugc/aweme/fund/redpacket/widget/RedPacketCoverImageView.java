package com.ss.android.ugc.aweme.fund.redpacket.widget;

import X.C0XNL;
import X.C1501905na;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RedPacketCoverImageView extends RemoteImageView {
    public static final /* synthetic */ int h = 0;
    public final Path a;
    public final RectF b;
    public final RectF c;
    public Bitmap d;
    public int e;
    public boolean f;
    public final float[] g;

    public final int getCoverResId() {
        return this.e;
    }

    public final Bitmap getDisBitmap() {
        return this.d;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setCoverResId(int i) {
        this.e = i;
    }

    public final void setDisBitmap(Bitmap bitmap) {
        this.d = bitmap;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.w.RedPacketCoverImageView", "com_ss_android_ugc_aweme_fund_redpacket_widget_RedPacketCoverImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.f) {
            return;
        }
        this.b.set((getWidth() / 2.0f) - getHeight(), -getHeight(), getHeight() + (getWidth() / 2.0f), getHeight());
        this.c.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.arcTo(this.b, 65.0f, 50.0f);
        this.a.addRoundRect(0.0f, 0.0f, getWidth(), (float) (Math.sin(1.1344640137963142d) * getHeight()), this.g, Path.Direction.CW);
        canvas.clipPath(this.a);
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.c, (Paint) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RedPacketCoverImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJI(Bitmap bitmap, boolean z) {
        this.f = z;
        if (z) {
            if (bitmap != null) {
                this.d = bitmap;
                invalidate();
                return;
            }
            return;
        }
        super.setImageBitmap(bitmap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketCoverImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
        this.b = new RectF();
        this.c = new RectF();
        this.g = new float[]{C1501905na.LIZLLL(12), C1501905na.LIZLLL(12), C1501905na.LIZLLL(12), C1501905na.LIZLLL(12), 0.0f, 0.0f, 0.0f, 0.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040455});
        this.e = typedArrayObtainStyledAttributes.getResourceId(0, R.drawable.im_red_packet_card_bg);
        typedArrayObtainStyledAttributes.recycle();
        this.d = BitmapFactory.decodeResource(context.getResources(), this.e);
    }
}

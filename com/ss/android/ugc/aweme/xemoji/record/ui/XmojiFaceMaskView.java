package com.ss.android.ugc.aweme.xemoji.record.ui;

import X.C0XNL;
import X.C765500Tth;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class XmojiFaceMaskView extends View {
    public Paint a;
    public int b;
    public int c;
    public int d;
    public final Bitmap e;
    public boolean f;
    public final Lazy g;

    public final int getFaceBoxHeight() {
        return this.c;
    }

    public final int getFaceBoxMarginTop() {
        return this.d;
    }

    public final int getFaceBoxWidth() {
        return this.b;
    }

    public final Paint getPaint() {
        return this.a;
    }

    public final RectF getFaceVisibleRect() {
        return (RectF) this.g.getValue();
    }

    public final int getRectLeft() {
        int width;
        if (getWidth() <= 0) {
            width = UIUtils.getScreenWidth(C765500Tth.LIZIZ());
        } else {
            width = getWidth();
        }
        return (width - this.b) / 2;
    }

    public final void setFaceBoxHeight(int i) {
        this.c = i;
    }

    public final void setFaceBoxMarginTop(int i) {
        this.d = i;
    }

    public final void setFaceBoxWidth(int i) {
        this.b = i;
    }

    public final void setGrey(boolean z) {
        this.f = z;
    }

    public final void setPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.a = paint;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.setXfermode(null);
        Paint paint = this.a;
        if (this.f) {
            i = NitaOptAB.OPEN_ALL;
        } else {
            i = 255;
        }
        paint.setAlpha(i);
        canvas.drawBitmap(this.e, (Rect) null, getFaceVisibleRect(), this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xem.rec.ui.XmojiFaceMaskView", "com_ss_android_ugc_aweme_xemoji_record_ui_XmojiFaceMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XmojiFaceMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint();
        this.b = (int) (UIUtils.getScreenWidth(C765500Tth.LIZIZ()) * 0.7f);
        this.c = (int) (((int) (UIUtils.getScreenWidth(C765500Tth.LIZIZ()) * 0.7f)) * 1.248f);
        this.d = (int) ((ScreenUtils.getFullScreenHeight(context) - ScreenUtils.getStatusBarHeight()) * 0.18f);
        this.f = true;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 813));
        this.a.setStyle(Paint.Style.FILL);
        this.a.setAntiAlias(true);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f0874e9);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        this.e = bitmapDecodeResource;
    }
}

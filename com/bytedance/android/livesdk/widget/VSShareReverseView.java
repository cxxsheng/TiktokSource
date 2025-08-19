package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VSShareReverseView extends HSImageView {
    public final Paint a;
    public final Path b;
    public int c;

    public static /* synthetic */ void getShareType$annotations() {
    }

    @Override // android.view.View
    public final void invalidate() {
        setBackgroundColor(0);
        super.invalidate();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setShareType(int i) {
        this.c = i;
        invalidate();
    }

    @Override // com.bytedance.android.live.core.widget.HSImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.VSShareReverseView", "com_bytedance_android_livesdk_widget_VSShareReverseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int width = getWidth();
        int height = getHeight();
        float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(15) / 2.0f;
        this.b.reset();
        int i = this.c;
        if (i != 0) {
            if (i == 1) {
                float f = width;
                float f2 = 1;
                float f3 = height;
                float f4 = 2;
                this.b.addCircle((f - UtilityKotlinExtentionsKt.LJIIIZ(f2)) - fLJIIIZ, (f3 - fLJIIIZ) + UtilityKotlinExtentionsKt.LJIIIZ(f4), fLJIIIZ - (UtilityKotlinExtentionsKt.LJIIIZ(f2) / f4), Path.Direction.CCW);
                Path path = new Path();
                float f5 = 10;
                path.addCircle(UtilityKotlinExtentionsKt.LJIIIZ(f5), f3 - UtilityKotlinExtentionsKt.LJIIIZ(f5), UtilityKotlinExtentionsKt.LJIIIZ(f5) + f2, Path.Direction.CCW);
                Path path2 = new Path();
                path2.addCircle(f - UtilityKotlinExtentionsKt.LJIIIZ(f5), UtilityKotlinExtentionsKt.LJIIIZ(f5), UtilityKotlinExtentionsKt.LJIIIZ(f5) + f2, Path.Direction.CCW);
                Path path3 = new Path();
                Path path4 = new Path();
                path3.op(this.b, path, Path.Op.INTERSECT);
                path4.op(this.b, path2, Path.Op.INTERSECT);
                canvas.saveLayer(0.0f, 0.0f, f, f3, null, 31);
                super.onDraw(canvas);
                canvas.drawPath(path3, this.a);
                canvas.drawPath(path4, this.a);
                canvas.restore();
                return;
            }
            return;
        }
        float f6 = width;
        float f7 = 1;
        float f8 = height;
        this.b.addCircle((f6 - fLJIIIZ) + UtilityKotlinExtentionsKt.LJIIIZ(f7), (f8 - fLJIIIZ) + UtilityKotlinExtentionsKt.LJIIIZ(3), fLJIIIZ - (UtilityKotlinExtentionsKt.LJIIIZ(f7) / 2), Path.Direction.CCW);
        Path path5 = new Path();
        float f9 = f6 / 2.0f;
        path5.addCircle(f9, f8 / 2.0f, f9, Path.Direction.CCW);
        this.b.op(path5, Path.Op.INTERSECT);
        canvas.saveLayer(0.0f, 0.0f, f6, f8, null, 31);
        super.onDraw(canvas);
        canvas.drawPath(this.b, this.a);
        canvas.restore();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSShareReverseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSShareReverseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.a = paint;
        setLayerType(1, null);
        this.b = new Path();
    }
}

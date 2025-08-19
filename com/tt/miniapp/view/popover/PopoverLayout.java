package com.tt.miniapp.view.popover;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes7.dex */
public final class PopoverLayout extends LinearLayout {
    public int mBgColor;
    public Bitmap mBitmap;
    public float mBubbleArrowOffset;
    public Path mBubbleArrowPath;
    public int mBubbleOrientation;
    public Canvas mCanvas;
    public Paint mFillPaint;
    public float mHeight;
    public boolean mNeedArrow;
    public float mPadding;
    public Path mPath;
    public RectF mRoundRect;
    public float mWidth;
    public boolean useDefaultView;
    public static final Companion Companion = new Companion();
    public static int arrowPadding = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static float cornerRadius = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static float minArrowDistance = TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static int defaultWidth = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static int defaultHeight = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static int maxTextLength = 19;

    public boolean com_tt_miniapp_view_popover_PopoverLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_popover_PopoverLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* loaded from: classes4.dex */
    public static final class Companion {
        public final int getArrowPadding() {
            return PopoverLayout.arrowPadding;
        }

        public final float getCornerRadius() {
            return PopoverLayout.cornerRadius;
        }

        public final int getDefaultHeight() {
            return PopoverLayout.defaultHeight;
        }

        public final int getDefaultWidth() {
            return PopoverLayout.defaultWidth;
        }

        public final int getMaxTextLength() {
            return PopoverLayout.maxTextLength;
        }

        public final float getMinArrowDistance() {
            return PopoverLayout.minArrowDistance;
        }

        public final void setArrowPadding(int i) {
            PopoverLayout.arrowPadding = i;
        }

        public final void setCornerRadius(float f) {
            PopoverLayout.cornerRadius = f;
        }

        public final void setDefaultHeight(int i) {
            PopoverLayout.defaultHeight = i;
        }

        public final void setDefaultWidth(int i) {
            PopoverLayout.defaultWidth = i;
        }

        public final void setMaxTextLength(int i) {
            PopoverLayout.maxTextLength = i;
        }

        public final void setMinArrowDistance(float f) {
            PopoverLayout.minArrowDistance = f;
        }
    }

    public final int getMBgColor() {
        return this.mBgColor;
    }

    public final float getMHeight() {
        return this.mHeight;
    }

    public final boolean getMNeedArrow() {
        return this.mNeedArrow;
    }

    public final float getMPadding() {
        return this.mPadding;
    }

    public final float getMWidth() {
        return this.mWidth;
    }

    public final int getPadding() {
        return arrowPadding;
    }

    public final boolean getUseDefaultView() {
        return this.useDefaultView;
    }

    public final Path getMBubbleArrowPath() {
        Path path = this.mBubbleArrowPath;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
        return null;
    }

    public final Paint getMFillPaint() {
        Paint paint = this.mFillPaint;
        if (paint != null) {
            return paint;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
        return null;
    }

    public final Path getMPath() {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPath");
        return null;
    }

    public final RectF getMRoundRect() {
        RectF rectF = this.mRoundRect;
        if (rectF != null) {
            return rectF;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
        return null;
    }

    public final float getArrowOffset() {
        float fMax = Math.max(this.mBubbleArrowOffset, minArrowDistance + arrowPadding);
        int i = this.mBubbleOrientation;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return 0.0f;
                }
            } else {
                return Math.min(fMax, (this.mHeight - arrowPadding) - minArrowDistance);
            }
        }
        return Math.min(fMax, (this.mWidth - arrowPadding) - minArrowDistance);
    }

    private final void drawArrowPath() {
        getMBubbleArrowPath().moveTo(0.0f, 0.0f);
        float f = arrowPadding / 7.0f;
        float f2 = f * 0.0f;
        float f3 = f * 7.0f;
        getMBubbleArrowPath().cubicTo(f2, f * (-2.5f), f3, f * (-4.0f), f3, f * (-10.0f));
        getMBubbleArrowPath().lineTo(f3, 10.0f * f);
        getMBubbleArrowPath().cubicTo(f3, f * 4.0f, f2, f * 2.5f, f2, f2);
        getMBubbleArrowPath().close();
    }

    public final void setBubbleOrientation(int i) {
        this.mBubbleOrientation = i;
    }

    public final void setMBgColor(int i) {
        this.mBgColor = i;
    }

    public final void setMHeight(float f) {
        this.mHeight = f;
    }

    public final void setMNeedArrow(boolean z) {
        this.mNeedArrow = z;
    }

    public final void setMPadding(float f) {
        this.mPadding = f;
    }

    public final void setMWidth(float f) {
        this.mWidth = f;
    }

    public final void setUseDefaultView(boolean z) {
        this.useDefaultView = z;
    }

    public final void updateBubbleArrowOffset(float f) {
        this.mBubbleArrowOffset = f;
    }

    public final void setMBubbleArrowPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.mBubbleArrowPath = path;
    }

    public final void setMFillPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.mFillPaint = paint;
    }

    public final void setMPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.mPath = path;
    }

    public final void setMRoundRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.mRoundRect = rectF;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PopoverLayout(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.mBitmap == null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getContext().getResources().getDisplayMetrics(), getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            this.mBitmap = bitmapCreateBitmap;
            this.mCanvas = new Canvas(bitmapCreateBitmap);
        }
        Matrix matrixCalculateBubbleArrowMatrix = calculateBubbleArrowMatrix(this.mWidth, this.mHeight);
        getMFillPaint().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        getMFillPaint().setColor(this.mBgColor);
        getMFillPaint().setStyle(Paint.Style.FILL);
        getMPath().reset();
        Path mPath = getMPath();
        RectF mRoundRect = getMRoundRect();
        float f = cornerRadius;
        mPath.addRoundRect(mRoundRect, f, f, Path.Direction.CW);
        if (this.mNeedArrow) {
            getMPath().addPath(getMBubbleArrowPath(), matrixCalculateBubbleArrowMatrix);
        }
        Canvas canvas2 = this.mCanvas;
        if (canvas2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            canvas2 = null;
        }
        canvas2.drawPath(getMPath(), getMFillPaint());
        getMFillPaint().setXfermode(null);
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PopoverLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setBubbleParams(int i, float f) {
        this.mBubbleArrowOffset = f + arrowPadding;
        this.mBubbleOrientation = i;
    }

    public static boolean com_tt_miniapp_view_popover_PopoverLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PopoverLayout popoverLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(popoverLayout.com_tt_miniapp_view_popover_PopoverLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, popoverLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.pop.PopoverLayout", "com_tt_miniapp_view_popover_PopoverLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void init(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        setMFillPaint(new Paint());
        setMPath(new Path());
        setMBubbleArrowPath(new Path());
        getMFillPaint().setStyle(Paint.Style.FILL);
        getMFillPaint().setStrokeCap(Paint.Cap.BUTT);
        getMFillPaint().setAntiAlias(true);
        getMFillPaint().setStrokeJoin(Paint.Join.MITER);
        this.mBgColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061339);
        getMFillPaint().setColor(this.mBgColor);
        setLayerType(1, getMFillPaint());
        drawArrowPath();
        setBackgroundColor(0);
        setClipChildren(false);
    }

    private final Matrix calculateBubbleArrowMatrix(float f, float f2) {
        float fMax = Math.max(this.mBubbleArrowOffset, minArrowDistance + arrowPadding);
        Matrix matrix = new Matrix();
        int i = this.mBubbleOrientation;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        f = 0.0f;
                        f2 = 0.0f;
                    } else {
                        f = Math.min(fMax, (f - arrowPadding) - minArrowDistance);
                        matrix.postRotate(270.0f);
                    }
                } else {
                    f2 = Math.min(fMax, (f2 - arrowPadding) - minArrowDistance);
                    matrix.postRotate(180.0f);
                }
            } else {
                f2 = Math.min(fMax, (f2 - arrowPadding) - minArrowDistance);
                f = 0.0f;
            }
        } else {
            f = Math.min(fMax, (f - arrowPadding) - minArrowDistance);
            matrix.postRotate(90.0f);
            f2 = 0.0f;
        }
        setGravity(17);
        int i2 = arrowPadding;
        setMRoundRect(new RectF(i2, i2, this.mWidth - i2, this.mHeight - i2));
        matrix.postTranslate(f, f2);
        setPadding(0, 0, 0, 0);
        getMPath().reset();
        Path mPath = getMPath();
        RectF mRoundRect = getMRoundRect();
        float f3 = cornerRadius;
        mPath.addRoundRect(mRoundRect, f3, f3, Path.Direction.CW);
        if (this.mNeedArrow) {
            getMPath().addPath(getMBubbleArrowPath(), matrix);
        }
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r10, int r11) {
        /*
            r9 = this;
            super.onMeasure(r10, r11)
            r8 = 0
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r9, r8)
            boolean r0 = r0 instanceof android.widget.TextView
            if (r0 == 0) goto Lc3
            android.view.View r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r9, r8)
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.TextView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
            android.widget.TextView r7 = (android.widget.TextView) r7
        L17:
            int r4 = android.view.View.MeasureSpec.getMode(r10)
            int r5 = android.view.View.MeasureSpec.getSize(r10)
            int r3 = android.view.View.MeasureSpec.getMode(r11)
            int r6 = android.view.View.MeasureSpec.getSize(r11)
            if (r7 == 0) goto Lbe
            android.text.TextPaint r1 = r7.getPaint()
            java.lang.CharSequence r0 = r7.getText()
            java.lang.String r0 = r0.toString()
            float r0 = r1.measureText(r0)
            int r2 = (int) r0
            int r0 = r7.getPaddingLeft()
            int r2 = r2 + r0
            int r0 = r7.getPaddingRight()
            int r2 = r2 + r0
        L44:
            boolean r0 = r9.useDefaultView
            r7 = 1
            if (r0 == 0) goto L92
            float r1 = r9.mPadding
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r7, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r0 = r0 * 2
            int r2 = r2 + r0
            int r0 = com.tt.miniapp.view.popover.PopoverLayout.defaultWidth
            int r7 = java.lang.Math.max(r2, r0)
            int r1 = com.tt.miniapp.view.popover.PopoverLayout.arrowPadding
            int r0 = r1 * 2
            int r7 = r7 + r0
            int r2 = com.tt.miniapp.view.popover.PopoverLayout.defaultHeight
            int r0 = r1 * 2
            int r2 = r2 + r0
        L6e:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r0) goto L86
            if (r3 != r0) goto L8e
            r9.setMeasuredDimension(r7, r2)
        L77:
            int r0 = r9.getMeasuredWidth()
            float r0 = (float) r0
            r9.mWidth = r0
            int r0 = r9.getMeasuredHeight()
            float r0 = (float) r0
            r9.mHeight = r0
            return
        L86:
            if (r4 == r0) goto L8e
            if (r3 != r0) goto L77
            r9.setMeasuredDimension(r5, r2)
            goto L77
        L8e:
            r9.setMeasuredDimension(r7, r6)
            goto L77
        L92:
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r9, r8)
            android.widget.PopupWindow r1 = new android.widget.PopupWindow
            r0 = -2
            r1.<init>(r2, r0, r0, r7)
            android.view.View r0 = r1.getContentView()
            r0.measure(r8, r8)
            android.view.View r0 = r1.getContentView()
            int r7 = r0.getMeasuredWidth()
            int r0 = com.tt.miniapp.view.popover.PopoverLayout.arrowPadding
            int r0 = r0 * 2
            int r7 = r7 + r0
            android.view.View r0 = r1.getContentView()
            int r1 = r0.getMeasuredHeight()
            int r0 = com.tt.miniapp.view.popover.PopoverLayout.arrowPadding
            int r2 = r0 * 2
            int r2 = r2 + r1
            goto L6e
        Lbe:
            int r2 = r9.getMeasuredWidth()
            goto L44
        Lc3:
            r7 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.popover.PopoverLayout.onMeasure(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopoverLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPadding = 12.0f;
        this.mBubbleArrowOffset = 0.75f;
        this.mBubbleOrientation = 1;
        this.mNeedArrow = true;
        this.useDefaultView = true;
        init(context, attributeSet);
    }
}

package com.bytedance.ies.uikit.imageview;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class DotIndicator extends ImageView {
    public Context mContext;
    public int mCurrentPosition;
    public int mDotRadius;
    public int mMaxNumber;
    public int mSelectedColor;
    public Paint mSelectedPaint;
    public int mSelfHeight;
    public int mSelfWidth;
    public int mSpace;
    public int mUnSelectedColor;
    public Paint mUnSelectedPaint;

    public void com_bytedance_ies_uikit_imageview_DotIndicator__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_ies_uikit_imageview_DotIndicator__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_ies_uikit_imageview_DotIndicator_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_imageview_DotIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void init() {
        refreshWidthHeight();
        Paint paint = new Paint();
        this.mUnSelectedPaint = paint;
        paint.setAntiAlias(true);
        this.mUnSelectedPaint.setColor(this.mUnSelectedColor);
        Paint paint2 = new Paint();
        this.mSelectedPaint = paint2;
        paint2.setAntiAlias(true);
        this.mSelectedPaint.setColor(this.mSelectedColor);
        invalidate();
    }

    public void refreshWidthHeight() {
        int i;
        int i2 = this.mDotRadius;
        int i3 = i2 * 2;
        this.mSelfHeight = i3;
        int i4 = this.mMaxNumber;
        int i5 = i4 * 2 * i2;
        if (i4 - 1 >= 0) {
            i = i4 - 1;
        } else {
            i = 0;
        }
        this.mSelfWidth = i5 + (i * this.mSpace);
        setMaxHeight(i3);
        setMinimumHeight(this.mSelfHeight);
        setMinimumWidth(this.mSelfWidth);
    }

    public void setDotRadius(int i) {
        this.mDotRadius = i;
    }

    public void setSpace(int i) {
        this.mSpace = i;
    }

    public static void com_bytedance_ies_uikit_imageview_DotIndicator_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(DotIndicator dotIndicator) {
        dotIndicator.com_bytedance_ies_uikit_imageview_DotIndicator__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(dotIndicator);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawIndicator(canvas);
    }

    public void setSelectedColor(int i) {
        this.mSelectedColor = i;
        this.mSelectedPaint.setColor(i);
    }

    public void setUnSelectedColor(int i) {
        this.mUnSelectedColor = i;
        this.mUnSelectedPaint.setColor(i);
    }

    public DotIndicator(Context context) {
        super(context);
        this.mContext = context;
        init();
    }

    public void setCurrentPosition(int i) {
        if (i >= this.mMaxNumber) {
            return;
        }
        this.mCurrentPosition = i;
        invalidate();
    }

    public void drawIndicator(Canvas canvas) {
        int i;
        int i2 = 0;
        while (true) {
            int i3 = this.mMaxNumber;
            if (i2 < i3) {
                int i4 = this.mDotRadius;
                int i5 = i3 * 2 * i4;
                if (i3 - 1 >= 0) {
                    i = i3 - 1;
                } else {
                    i = 0;
                }
                int i6 = this.mSpace;
                int width = ((getWidth() / 2) - ((i5 + (i * i6)) / 2)) + (((i4 * 2) + i6) * i2) + i4;
                int i7 = this.mDotRadius;
                if (i2 == this.mCurrentPosition) {
                    canvas.drawCircle(width, i7, i7, this.mSelectedPaint);
                } else {
                    canvas.drawCircle(width, i7, i7, this.mUnSelectedPaint);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public DotIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void refresh(int i, int i2) {
        if (i2 >= i) {
            return;
        }
        this.mMaxNumber = i;
        this.mCurrentPosition = i2;
        refreshWidthHeight();
        invalidate();
    }

    public static boolean com_bytedance_ies_uikit_imageview_DotIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DotIndicator dotIndicator, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dotIndicator.com_bytedance_ies_uikit_imageview_DotIndicator__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dotIndicator);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.imageview.DotIndicator", "com_bytedance_ies_uikit_imageview_DotIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DotIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404ee, R.attr.__res_0x7f040511, R.attr.selected_color, R.attr.__res_0x7f040c74, R.attr.unselected_color}, i, 0);
        this.mSelectedColor = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0609ac));
        this.mUnSelectedColor = typedArrayObtainStyledAttributes.getColor(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0609ad));
        this.mSpace = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, (int) UIUtils.dip2Px(this.mContext, 4.0f));
        this.mDotRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) UIUtils.dip2Px(this.mContext, 4.0f));
        typedArrayObtainStyledAttributes.recycle();
        init();
    }
}

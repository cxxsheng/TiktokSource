package com.ss.android.ugc.aweme.shortvideo.tag;

import X.AnonymousClass0706;
import X.C0XNL;
import X.C2359141HGj;
import X.InterfaceC1643006Or;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InteractTagViewGroup extends FrameLayout {
    public final boolean a;
    public int b;
    public int c;
    public Integer d;
    public Integer e;
    public ImageView.ScaleType f;

    public final InterfaceC1643006Or getListener() {
        return null;
    }

    public final void setListener(InterfaceC1643006Or interfaceC1643006Or) {
    }

    public final Integer getImageHeight() {
        return this.e;
    }

    public final Integer getImageWidth() {
        return this.d;
    }

    public final int getLayoutHeight() {
        return this.c;
    }

    public final int getLayoutWidth() {
        return this.b;
    }

    public final ImageView.ScaleType getScaleType() {
        return this.f;
    }

    public final void setLayoutHeight(int i) {
        this.c = i;
    }

    public final void setLayoutWidth(int i) {
        this.b = i;
    }

    public final void setImageHeight(Integer num) {
        this.e = num;
        requestLayout();
    }

    public final void setImageWidth(Integer num) {
        this.d = num;
        requestLayout();
    }

    public final void setScaleType(ImageView.ScaleType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f = value;
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.tag.InteractTagViewGroup", "com_ss_android_ugc_aweme_shortvideo_tag_InteractTagViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractTagViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = -1;
        this.c = -1;
        this.f = ImageView.ScaleType.CENTER_CROP;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.b;
        if (i3 != -1) {
            size = i3;
        }
        int i4 = this.c;
        if (i4 != -1) {
            size2 = i4;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int height;
        int width;
        if (this.d != null && this.e != null) {
            int width2 = getWidth();
            int height2 = getHeight();
            Integer num = this.d;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Integer num2 = this.e;
            Intrinsics.checkNotNull(num2);
            int iIntValue2 = num2.intValue();
            int i5 = AnonymousClass0706.LIZ[this.f.ordinal()];
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        width = 0;
                        height = 0;
                    } else {
                        float f = iIntValue;
                        float f2 = iIntValue2;
                        float f3 = (f * 1.0f) / f2;
                        if (f3 > (getWidth() * 1.0f) / getHeight()) {
                            if (iIntValue > getWidth()) {
                                height2 = (int) (((f2 * 1.0f) / f) * getWidth());
                                height = (getHeight() - height2) / 2;
                                width = 0;
                            } else {
                                width = (getWidth() - iIntValue) / 2;
                                height = (getHeight() - iIntValue2) / 2;
                            }
                        } else if (iIntValue2 > getHeight()) {
                            width2 = (int) (f3 * getHeight());
                            width = (getWidth() - width2) / 2;
                            height = 0;
                        } else {
                            width = (getWidth() - iIntValue) / 2;
                            height = (getHeight() - iIntValue2) / 2;
                        }
                        width2 = iIntValue;
                        height2 = iIntValue2;
                    }
                } else {
                    float f4 = iIntValue;
                    float f5 = iIntValue2;
                    float f6 = (f4 * 1.0f) / f5;
                    if (f6 > (getWidth() * 1.0f) / getHeight()) {
                        height2 = (int) (((f5 * 1.0f) / f4) * getWidth());
                        height = (getHeight() - height2) / 2;
                        width = 0;
                    } else {
                        width2 = (int) (f6 * getHeight());
                        width = (getWidth() - width2) / 2;
                        height = 0;
                    }
                }
            } else {
                float f7 = iIntValue;
                float f8 = iIntValue2;
                float f9 = (f7 * 1.0f) / f8;
                if (f9 > (getWidth() * 1.0f) / getHeight()) {
                    width2 = (int) (f9 * getHeight());
                    width = (getWidth() - width2) / 2;
                    height = 0;
                } else {
                    height2 = (int) (((f8 * 1.0f) / f7) * getWidth());
                    height = (getHeight() - height2) / 2;
                    width = 0;
                }
            }
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i6);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C2359141HGj) {
                    if (this.a) {
                        C2359141HGj c2359141HGj = (C2359141HGj) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        c2359141HGj.layout(c2359141HGj.LIZIZ(width2) + width, c2359141HGj.LIZJ(height2) + height, c2359141HGj.LIZIZ(width2) + c2359141HGj.getMeasuredWidth() + width, c2359141HGj.LIZJ(height2) + c2359141HGj.getMeasuredHeight() + height);
                    } else {
                        ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).layout(0, 0, 0, 0);
                    }
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i7 = 0; i7 < childCount2; i7++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof C2359141HGj) {
                ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2).layout(0, 0, 0, 0);
            }
        }
    }
}

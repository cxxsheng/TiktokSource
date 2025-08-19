package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SearchFiveStarsView extends LinearLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public final int getLeftHalfStarSrc() {
        return this.f;
    }

    public final int getLightedStarColor() {
        return this.b;
    }

    public final int getRightHalfStarSrc() {
        return this.g;
    }

    public final int getStarCount() {
        return this.a;
    }

    public final int getUnlightedStarColor() {
        return this.c;
    }

    public final void LIZJ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int i = this.d / 2;
        int i2 = i * 2;
        int i3 = this.a;
        for (int i4 = 0; i4 < i3; i4++) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(AppCompatResources.getDrawable(context, this.f));
            imageView.setColorFilter(this.c);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(AppCompatResources.getDrawable(context2, this.g));
            imageView2.setColorFilter(this.c);
            addView(imageView, new LinearLayout.LayoutParams(i, i2));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
            if (i4 < this.a - 1) {
                layoutParams.rightMargin = this.e;
            }
            addView(imageView2, layoutParams);
        }
    }

    public final void setStarCount(int i) {
        this.a = i;
        LIZJ();
    }

    public final void setStarSrc(int i) {
        LIZIZ(i, this.g);
    }

    public final void setStarColor(int i) {
        int i2 = this.c;
        this.b = i;
        this.c = i2;
        LIZ(this.h);
    }

    public final void LIZ(int i) {
        ImageView imageView;
        ImageView imageView2;
        this.h = i;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (i2 < i) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ImageView) && (imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    imageView2.setColorFilter(this.b);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                    imageView.setColorFilter(this.c);
                }
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SearchFiveStarsView", "com_ss_android_ugc_aweme_widget_SearchFiveStarsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SearchFiveStarsView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, 0);
        this.a = 5;
        this.b = -65536;
        this.c = -7829368;
        this.d = 100;
        this.e = 5;
        this.f = R.drawable.__res_0x7f08553f;
        this.g = R.drawable.__res_0x7f085542;
        if (context != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040834, R.attr.__res_0x7f04085c, R.attr.__res_0x7f040b15, R.attr.__res_0x7f040ceb, R.attr.__res_0x7f040ced, R.attr.__res_0x7f040cf1, R.attr.__res_0x7f040ed3}, 0, 0)) != null) {
            this.a = typedArrayObtainStyledAttributes.getInteger(3, 5);
            this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 100);
            this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 5);
            this.b = typedArrayObtainStyledAttributes.getColor(1, -65536);
            this.c = typedArrayObtainStyledAttributes.getColor(6, -7829368);
            this.f = typedArrayObtainStyledAttributes.getResourceId(0, R.drawable.__res_0x7f08553f);
            this.g = typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.__res_0x7f085542);
            typedArrayObtainStyledAttributes.recycle();
        }
        setOrientation(0);
        setGravity(16);
        LIZJ();
    }

    public final void LIZIZ(int i, int i2) {
        ImageView imageView;
        ImageView imageView2;
        this.f = i;
        this.g = i2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (i3 % 2 == 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ImageView) && (imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    imageView2.setImageDrawable(AppCompatResources.getDrawable(getContext(), this.f));
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                    imageView.setImageDrawable(AppCompatResources.getDrawable(getContext(), i2));
                }
            }
        }
    }
}

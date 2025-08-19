package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.C1102804Cx;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchFiveStarsViewV2 extends LinearLayout {
    public int a;
    public int b;
    public int c;
    public int d;

    public final int getStarCount() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SearchFiveStarsViewV2", "com_ss_android_ugc_aweme_widget_SearchFiveStarsViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SmartImageView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                layoutParams.height = C1102804Cx.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getContext(), i);
                layoutParams.width = C1102804Cx.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getContext(), i2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
            }
        }
    }

    public SearchFiveStarsViewV2(Context context, AttributeSet attributeSet) {
        boolean z;
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, 0);
        this.a = 5;
        this.b = 30;
        this.c = 30;
        this.d = 5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (context != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040cec, R.attr.__res_0x7f040cee, R.attr.__res_0x7f040cef, R.attr.__res_0x7f040cf2}, 0, 0)) != null) {
            this.a = typedArrayObtainStyledAttributes.getInteger(0, 5);
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 30);
            this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 30);
            this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 5);
            typedArrayObtainStyledAttributes.recycle();
        }
        setOrientation(0);
        setGravity(16);
        if (context != null) {
            int i = this.a;
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = this.b;
                int i4 = this.c;
                if (i2 == this.a - 1) {
                    z = true;
                } else {
                    z = false;
                }
                int i5 = this.d;
                SmartImageView smartImageView = new SmartImageView(context);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i4);
                if (!z) {
                    layoutParams.rightMargin = i5;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                addView(smartImageView);
            }
        }
    }

    public final void LIZ(float f, String lightedStarUrl, String halfLightedStarUrl, String unlightedStarUrl) {
        SimpleDraweeView simpleDraweeView;
        SimpleDraweeView simpleDraweeView2;
        SimpleDraweeView simpleDraweeView3;
        SimpleDraweeView simpleDraweeView4;
        Intrinsics.checkNotNullParameter(lightedStarUrl, "lightedStarUrl");
        Intrinsics.checkNotNullParameter(halfLightedStarUrl, "halfLightedStarUrl");
        Intrinsics.checkNotNullParameter(unlightedStarUrl, "unlightedStarUrl");
        int i = 0;
        while (f > 1.0f) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SmartImageView) && (simpleDraweeView4 = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                simpleDraweeView4.setImageURI(lightedStarUrl);
                i++;
            }
            f--;
        }
        if (f >= 1.0f) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof SmartImageView) && (simpleDraweeView3 = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                simpleDraweeView3.setImageURI(lightedStarUrl);
                i++;
            }
        } else if (f >= 0.5d) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 instanceof SmartImageView) && (simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3) != null) {
                simpleDraweeView.setImageURI(halfLightedStarUrl);
                i++;
            }
        }
        int i2 = this.a;
        while (i < i2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 instanceof SmartImageView) && (simpleDraweeView2 = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4) != null) {
                simpleDraweeView2.setImageURI(unlightedStarUrl);
            }
            i++;
        }
    }
}

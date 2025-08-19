package com.ss.android.ugc.aweme.playable.feed.view;

import X.C0XNL;
import X.InterfaceC1067303zg;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class StarRatingBar extends LinearLayout {
    public Drawable a;
    public Drawable b;
    public Drawable c;
    public int d;
    public float e;
    public float f;
    public float g;
    public float h;

    @Override // android.view.View
    public void setClickable(boolean z) {
    }

    public void setOnStarListener(InterfaceC1067303zg interfaceC1067303zg) {
    }

    public float getCurrStars() {
        return this.e;
    }

    public void setTotalStars(int i) {
        this.d = i;
    }

    public void setCurrStars(float f) {
        int i = this.d;
        if (f > i) {
            f = i;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        this.e = f;
        LIZ(f - 1.0f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.StarRatingBar", "com_ss_android_ugc_aweme_playable_feed_view_StarRatingBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(float f) {
        boolean z;
        int iFloor = (int) Math.floor(f);
        if (f - iFloor != 0.0f) {
            z = true;
        } else {
            z = false;
        }
        for (int i = 0; i <= iFloor; i++) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i)).setImageDrawable(this.a);
        }
        if (z && (iFloor = iFloor + 1) < this.d) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, iFloor)).setImageDrawable(this.c);
        }
        for (int i2 = this.d - 1; i2 > iFloor; i2--) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2)).setImageDrawable(this.b);
        }
    }

    public StarRatingBar(Context context, AttributeSet attributeSet) {
        int i;
        boolean z;
        super(context, attributeSet, 0);
        setOrientation(0);
        setGravity(17);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040790, R.attr.__res_0x7f040793, R.attr.__res_0x7f040794, R.attr.__res_0x7f040797, R.attr.__res_0x7f04079c, R.attr.__res_0x7f04079e, R.attr.__res_0x7f0407a2, R.attr.__res_0x7f0407a3, R.attr.__res_0x7f0407a4});
            this.a = typedArrayObtainStyledAttributes.getDrawable(5);
            this.b = typedArrayObtainStyledAttributes.getDrawable(7);
            this.c = typedArrayObtainStyledAttributes.getDrawable(1);
            this.f = typedArrayObtainStyledAttributes.getDimension(8, UIUtils.dip2Px(context, 24.0f));
            this.g = typedArrayObtainStyledAttributes.getDimension(2, UIUtils.dip2Px(context, 24.0f));
            this.h = typedArrayObtainStyledAttributes.getDimension(3, 18.0f);
            typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.d = typedArrayObtainStyledAttributes.getInt(6, 5);
            this.e = typedArrayObtainStyledAttributes.getFloat(4, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        int i2 = 0;
        while (true) {
            i = this.d;
            if (i2 >= i) {
                break;
            }
            float f = this.f;
            float f2 = this.g;
            if (i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = new ImageView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, z ? new ViewGroup.LayoutParams(Math.round(f) - ((int) this.h), Math.round(f2)) : new ViewGroup.LayoutParams(Math.round(f), Math.round(f2)));
            if (!z) {
                imageView.setPadding((int) this.h, 0, 0, 0);
            }
            imageView.setImageDrawable(this.b);
            imageView.setTag(Integer.valueOf(i2));
            addView(imageView);
            i2++;
        }
        float f3 = this.e;
        if (f3 < 0.0f) {
            this.e = 0.0f;
        } else {
            float f4 = i;
            if (f3 > f4) {
                this.e = f4;
            }
        }
        float f5 = this.e;
        if (f5 > 0.0f) {
            LIZ(f5 - 1.0f);
        }
    }
}

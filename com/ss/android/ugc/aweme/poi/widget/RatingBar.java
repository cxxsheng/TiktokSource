package com.ss.android.ugc.aweme.poi.widget;

import X.C0XNL;
import X.InterfaceC1347280l3T;
import X.InterfaceC1347290l3U;
import Y.ACListenerS58S0200000_47;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.math.BigDecimal;

/* loaded from: classes43.dex */
public class RatingBar extends LinearLayout {
    public boolean a;
    public int b;
    public InterfaceC1347280l3T c;
    public InterfaceC1347290l3U d;
    public float e;
    public float f;
    public float g;
    public Drawable h;
    public Drawable i;
    public Drawable j;
    public StepSize k;

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Math.round(this.e), Math.round(this.e));
        layoutParams.setMargins(0, 0, Math.round(this.f), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageDrawable(this.h);
        imageView.setMinimumWidth(10);
        imageView.setMaxHeight(10);
        return imageView;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        for (int i = 0; i < this.b; i++) {
            ImageView starImageView = getStarImageView();
            starImageView.setImageDrawable(this.h);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(starImageView, new ACListenerS58S0200000_47(this, starImageView, 1));
            addView(starImageView);
        }
        setStar(this.g);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        this.a = z;
    }

    public void setOnRatingChangeListener(InterfaceC1347280l3T interfaceC1347280l3T) {
        this.c = interfaceC1347280l3T;
    }

    public void setStarCount(int i) {
        this.b = i;
    }

    public void setStarEmptyDrawable(Drawable drawable) {
        this.h = drawable;
    }

    public void setStarFillDrawable(Drawable drawable) {
        this.i = drawable;
    }

    public void setStarHalfDrawable(Drawable drawable) {
        this.j = drawable;
    }

    public void setStarImageSize(float f) {
        this.e = f;
    }

    public void setStarPadding(float f) {
        this.f = f;
    }

    public void setStarStep(float f) {
        this.g = f;
    }

    public void setUnClickableClickListener(InterfaceC1347290l3U interfaceC1347290l3U) {
        this.d = interfaceC1347290l3U;
    }

    public void setStepSize(int i) {
        this.k = StepSize.fromStep(i);
    }

    /* loaded from: classes39.dex */
    public enum StepSize {
        Half(0),
        Full(1);

        public int step;

        public static StepSize fromStep(int i) {
            for (StepSize stepSize : values()) {
                if (stepSize.step == i) {
                    return stepSize;
                }
            }
            throw new IllegalArgumentException();
        }

        StepSize(int i) {
            this.step = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.RatingBar", "com_ss_android_ugc_aweme_poi_widget_RatingBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setStar(float f) {
        InterfaceC1347280l3T interfaceC1347280l3T = this.c;
        if (interfaceC1347280l3T != null) {
            interfaceC1347280l3T.LIZ(f);
        }
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 5.0f) {
            f = 5.0f;
        }
        this.g = f;
        int i = (int) f;
        float fFloatValue = new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Integer.toString(i))).floatValue();
        for (int i2 = 0; i2 < i; i2++) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2)).setImageDrawable(this.i);
        }
        for (int i3 = i; i3 < this.b; i3++) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3)).setImageDrawable(this.h);
        }
        if (fFloatValue > 0.0f) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i)).setImageDrawable(this.j);
        }
    }

    public RatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0403ac, R.attr.__res_0x7f040ce1, R.attr.__res_0x7f040ce3, R.attr.__res_0x7f040ce4, R.attr.__res_0x7f040ce5, R.attr.__res_0x7f040ce6, R.attr.__res_0x7f040ce7, R.attr.__res_0x7f040ce9, R.attr.__res_0x7f040d0d});
        this.e = typedArrayObtainStyledAttributes.getDimension(5, 20.0f);
        this.f = typedArrayObtainStyledAttributes.getDimension(6, 10.0f);
        this.g = typedArrayObtainStyledAttributes.getFloat(7, 1.0f);
        this.k = StepSize.fromStep(typedArrayObtainStyledAttributes.getInt(8, 1));
        this.b = typedArrayObtainStyledAttributes.getInteger(1, 5);
        this.h = typedArrayObtainStyledAttributes.getDrawable(2);
        this.i = typedArrayObtainStyledAttributes.getDrawable(3);
        this.j = typedArrayObtainStyledAttributes.getDrawable(4);
        this.a = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}

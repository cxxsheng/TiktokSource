package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.servicerating.basic;

import X.C05AZ;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class StarRatingBar extends LinearLayout implements View.OnClickListener {
    public Drawable a;
    public Drawable b;
    public int c;
    public int d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public C05AZ i;

    public int getCurrStars() {
        return this.d;
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        this.h = z;
    }

    public void setOnStarListener(C05AZ c05az) {
        this.i = c05az;
    }

    public void setTotalStars(int i) {
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            LIZ(this, view);
        }
    }

    public void setCurrStars(int i) {
        int i2 = this.c;
        if (i > i2) {
            i = i2;
        } else if (i < 0) {
            i = 0;
        }
        this.d = i;
        LIZIZ(i - 1);
    }

    public final void LIZIZ(int i) {
        for (int i2 = 0; i2 <= i; i2++) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2)).setImageDrawable(this.a);
        }
        for (int i3 = this.c - 1; i3 > i; i3--) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3)).setImageDrawable(this.b);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.ser8.bas1.StarRatingBar", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_servicerating_basic_StarRatingBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZ(StarRatingBar starRatingBar, View view) {
        starRatingBar.getClass();
        Integer num = (Integer) view.getTag();
        starRatingBar.d = num.intValue();
        starRatingBar.LIZIZ(num.intValue());
        C05AZ c05az = starRatingBar.i;
        if (c05az != null) {
            c05az.LIZ(num.intValue() + 1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + starRatingBar.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.ser8.bas1.StarRatingBar", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_servicerating_basic_StarRatingBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
            this.e = typedArrayObtainStyledAttributes.getDimension(8, (int) ((context.getResources().getDisplayMetrics().density * 24.0f) + 0.5f));
            this.f = typedArrayObtainStyledAttributes.getDimension(2, (int) ((context.getResources().getDisplayMetrics().density * 24.0f) + 0.5f));
            this.g = typedArrayObtainStyledAttributes.getDimension(3, 18.0f);
            this.h = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.c = typedArrayObtainStyledAttributes.getInt(6, 5);
            this.d = typedArrayObtainStyledAttributes.getInt(4, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        int i2 = 0;
        while (true) {
            i = this.c;
            if (i2 >= i) {
                break;
            }
            float f = this.e;
            float f2 = this.f;
            if (i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = new ImageView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, z ? new ViewGroup.LayoutParams(Math.round(f) - ((int) this.g), Math.round(f2)) : new ViewGroup.LayoutParams(Math.round(f), Math.round(f2)));
            if (!z) {
                imageView.setPadding((int) this.g, 0, 0, 0);
            }
            imageView.setImageDrawable(this.b);
            imageView.setTag(Integer.valueOf(i2));
            addView(imageView);
            if (this.h) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
            }
            i2++;
        }
        int i3 = this.d;
        if (i3 < 0) {
            this.d = 0;
        } else if (i3 > i) {
            this.d = i;
        }
        int i4 = this.d;
        if (i4 > 0) {
            LIZIZ(i4 - 1);
        }
    }
}

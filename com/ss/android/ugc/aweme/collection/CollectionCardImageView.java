package com.ss.android.ugc.aweme.collection;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;

/* loaded from: classes12.dex */
public class CollectionCardImageView extends LinearLayout {
    public SmartImageView a;
    public DmtTextView b;
    public DmtTextView c;
    public ImageView d;
    public LinearLayout e;
    public DmtTextView f;
    public ImageView g;
    public int h;

    public void setIsSquare(boolean z) {
        float f;
        SmartImageView smartImageView = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.7077922f;
        }
        smartImageView.setAspectRatio(f);
    }

    public void setStatusTag(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
            this.f.setText(str);
        }
    }

    public void setSubTitles(String str) {
        if (TextUtils.isEmpty(str)) {
            this.c.setVisibility(8);
        } else {
            this.c.setVisibility(0);
            this.c.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.CollectionCardImageView", "com_ss_android_ugc_aweme_collection_CollectionCardImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setAwemeLikeCount(String str) {
        if (TextUtils.isEmpty(str)) {
            this.e.setVisibility(8);
            this.b.setVisibility(8);
        } else {
            this.e.setVisibility(0);
            this.b.setVisibility(0);
            this.b.setText(str);
        }
    }

    public void setAwemePrivacyStatus(int i) {
        if (i != 1) {
            if (i != 2) {
                this.g.setImageResource(R.color.transparent);
                this.g.setVisibility(8);
                this.e.setVisibility(0);
                return;
            } else {
                this.g.setImageResource(R.drawable.__res_0x7f0850ba);
                this.g.setVisibility(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.g.getLayoutParams();
                layoutParams.gravity = 85;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams);
                this.e.setVisibility(0);
                return;
            }
        }
        this.g.setImageResource(R.drawable.__res_0x7f0850bf);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.g.getLayoutParams();
        layoutParams2.gravity = 83;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams2);
        this.g.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setTagType(int i) {
        this.h = i;
        Context context = this.f.getContext();
        int i2 = this.h;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    this.f.setVisibility(8);
                    return;
                }
                this.f.setHeight((int) UIUtils.dip2Px(context, 14.0f));
                this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060095));
                this.f.setTextSize(1, 9.0f);
                this.f.setGravity(17);
                this.f.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084eb9));
                this.f.setPadding(UnitUtils.dp2px(3.0d), UnitUtils.dp2px(0.5d), UnitUtils.dp2px(3.0d), UnitUtils.dp2px(0.5d));
                return;
            }
            this.f.setHeight((int) UIUtils.dip2Px(context, 14.0f));
            this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060295));
            this.f.setTextSize(1, 9.0f);
            this.f.setGravity(17);
            this.f.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084ee1));
            this.f.setPadding(UnitUtils.dp2px(3.0d), UnitUtils.dp2px(0.5d), UnitUtils.dp2px(3.0d), UnitUtils.dp2px(0.5d));
            return;
        }
        this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0615fa));
        this.f.setTextSize(1, 9.0f);
        this.f.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084f6e));
        this.f.setPadding(UnitUtils.dp2px(4.0d), UnitUtils.dp2px(1.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(1.0d));
    }

    public CollectionCardImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        SmartImageView smartImageView = new SmartImageView(context);
        this.a = smartImageView;
        frameLayout.addView(smartImageView, new FrameLayout.LayoutParams(-1, -2));
        this.a.setScaleType(ImageView.ScaleType.FIT_XY);
        DmtTextView dmtTextView = new DmtTextView(context);
        this.f = dmtTextView;
        frameLayout.addView(dmtTextView, new FrameLayout.LayoutParams(-2, -2));
        DmtTextView dmtTextView2 = new DmtTextView(context);
        this.b = dmtTextView2;
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        this.b.setTextSize(1, 12.0f);
        this.b.setCompoundDrawablesRelativeWithIntrinsicBounds(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084ffd), (Drawable) null, (Drawable) null, (Drawable) null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.e = linearLayout;
        linearLayout.setGravity(80);
        this.e.setBackgroundResource(R.drawable.__res_0x7f084ec4);
        this.e.setPadding(UnitUtils.dp2px(4.0d), 0, UnitUtils.dp2px(4.0d), UnitUtils.dp2px(4.0d));
        this.e.addView(this.b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(50.0d));
        layoutParams.gravity = 80;
        frameLayout.addView(this.e, layoutParams);
        addView(frameLayout, new LinearLayout.LayoutParams(-1, -2));
        DmtTextView dmtTextView3 = new DmtTextView(context);
        this.c = dmtTextView3;
        dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        this.c.setTextSize(1, 13.0f);
        this.c.setPadding(0, UnitUtils.dp2px(4.0d), UnitUtils.dp2px(12.0d), 0);
        this.c.setMaxLines(2);
        this.c.setEllipsize(TextUtils.TruncateAt.END);
        addView(this.c, new LinearLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.d.setImageResource(R.drawable.__res_0x7f085149);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 53;
        layoutParams2.topMargin = UnitUtils.dp2px(12.0d);
        layoutParams2.rightMargin = UnitUtils.dp2px(12.0d);
        frameLayout.addView(this.d, layoutParams2);
        ImageView imageView2 = new ImageView(context);
        this.g = imageView2;
        imageView2.setImageResource(R.color.transparent);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 85;
        layoutParams3.bottomMargin = UnitUtils.dp2px(4.0d);
        layoutParams3.rightMargin = UnitUtils.dp2px(4.0d);
        layoutParams3.leftMargin = UnitUtils.dp2px(4.0d);
        this.g.setVisibility(8);
        frameLayout.addView(this.g, layoutParams3);
    }
}

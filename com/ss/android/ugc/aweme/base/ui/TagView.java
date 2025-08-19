package com.ss.android.ugc.aweme.base.ui;

import X.C04FD;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class TagView extends C04FD {
    public String g;
    public ImageView h;
    public AppCompatTextView i;
    public int j;

    @Override // X.C04FD, android.view.View
    public void setSelected(boolean z) {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        AppCompatTextView appCompatTextView = this.i;
        if (appCompatTextView != null) {
            if (z) {
                appCompatTextView.setTextColor(this.d);
            } else {
                appCompatTextView.setTextColor(this.j);
            }
        }
        super.setSelected(z);
    }

    @Override // X.C04FD, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.TagView", "com_ss_android_ugc_aweme_base_ui_TagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TagView(Context context, AttributeSet attributeSet) {
        ImageView imageView;
        AppCompatTextView appCompatTextView;
        super(context, attributeSet, 0);
        setOrientation(0);
        LinearLayout.inflate(getContext(), R.layout.__res_0x7f0d20eb, this);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kfk);
        this.i = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yui);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0401d0, R.attr.__res_0x7f0402a3, R.attr.__res_0x7f04068c, R.attr.__res_0x7f040c03, R.attr.__res_0x7f040d82, R.attr.__res_0x7f040da0, R.attr.__res_0x7f040ecb});
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) this.b);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) this.c);
        this.d = typedArrayObtainStyledAttributes.getColor(3, this.d);
        this.e = typedArrayObtainStyledAttributes.getColor(6, this.e);
        this.g = typedArrayObtainStyledAttributes.getString(4);
        this.j = typedArrayObtainStyledAttributes.getColor(5, this.e);
        if (!TextUtils.isEmpty(this.g) && (appCompatTextView = this.i) != null) {
            appCompatTextView.setText(this.g);
            this.i.setTextColor(this.j);
        }
        int i = this.d;
        int i2 = this.e;
        this.d = i;
        this.e = i2;
        this.f.setColor(i2);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable != null && (imageView = this.h) != null) {
            imageView.setImageDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

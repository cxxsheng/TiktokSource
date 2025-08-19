package com.bytedance.dux.divider;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tool.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class DuxDividerLine extends LinearLayout {
    public View a;
    public TextView b;
    public View c;

    public TextView getTxtLeft() {
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.b.du.divider.DuxDividerLine", "com_bytedance_dux_divider_DuxDividerLine_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DuxDividerLine(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d0c32, this);
        this.a = viewInflate;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_left_text);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.underline);
        this.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040642, R.attr.__res_0x7f040774, R.attr.__res_0x7f040cfb});
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            this.c.setVisibility(8);
        }
        this.c.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2));
        this.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
        String string = typedArrayObtainStyledAttributes.getString(2);
        if (!TextUtils.isEmpty(string)) {
            this.b.setText(string);
        } else {
            this.b.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.c.getLayoutParams()).bottomMargin = DuxUnitExtensionKt.dp2px(4);
        }
        this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            this.b.setAllCaps(true);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

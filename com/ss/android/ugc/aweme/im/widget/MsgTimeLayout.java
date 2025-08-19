package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import X.C1740710vI2;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public class MsgTimeLayout extends LinearLayout {
    public TextView a;
    public TextView b;
    public final int c;
    public boolean d;

    public final boolean getHasInflated() {
        return this.d;
    }

    public final int getTimePaddingTop() {
        return this.c;
    }

    public final void LIZIZ() {
        if (!this.d) {
            this.d = true;
            LinearLayout.inflate(getContext(), R.layout.__res_0x7f0d1b05, this);
            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3um_res_0x7f0ac19e);
            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rmw);
        }
    }

    public final void setHasInflated(boolean z) {
        this.d = z;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        LIZIZ();
        TextView textView = this.a;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    public final void setTimeTvMarginBottom(int i) {
        TextView textView = this.a;
        if (textView != null) {
            LayoutParamsExtKt.setLayoutMarginBottom(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.MsgTimeLayout", "com_ss_android_ugc_aweme_im_widget_MsgTimeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgTimeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 2.0f);
    }

    public final void LIZ(TextView textView, boolean z) {
        if (z) {
            textView.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060f4e));
        } else {
            textView.setBackgroundResource(0);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060198));
        }
        int i = this.c;
        int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
        textView.setPadding(iDip2Px, i, iDip2Px, i);
    }

    public final void LIZJ(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visibility=");
        sb.append(i);
        sb.append(", mMargin=");
        sb.append(i2);
        IMLog.i(StringBuilderCache.release(sb));
        if (i == 0) {
            LIZIZ();
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1740710vI2.LIZJ().getResources(), R.color.__res_0x7f060098));
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            Intrinsics.checkNotNull(textView2);
            int paddingLeft = textView2.getPaddingLeft();
            TextView textView3 = this.b;
            Intrinsics.checkNotNull(textView3);
            int paddingTop = textView3.getPaddingTop();
            TextView textView4 = this.b;
            Intrinsics.checkNotNull(textView4);
            textView2.setPadding(paddingLeft, paddingTop, textView4.getPaddingRight(), i2 * 2);
        }
        TextView textView5 = this.b;
        if (textView5 != null) {
            textView5.setVisibility(i);
        }
    }
}

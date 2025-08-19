package com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.widget;

import X.C047H;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ToolItemView extends FrameLayout {
    public Map<Integer, View> a;

    public final void setEnable(boolean z) {
        int i;
        TextView textView = (TextView) LIZ(R.id.uiz);
        if (z) {
            i = R.string.__res_0x7f11388d;
        } else {
            i = R.string.__res_0x7f11637f;
        }
        textView.setText(i);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.dig2.w.ToolItemView", "com_ss_android_ugc_aweme_compliance_protection_digitalwellbeing_widget_ToolItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolItemView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0a6f, this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404e2, R.attr.__res_0x7f04068a, R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040d0a});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        ((AppCompatImageView) LIZ(R.id.icon)).setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(1));
        ((TextView) LIZ(R.id.title)).setText(typedArrayObtainStyledAttributes.getString(2));
        ((TextView) LIZ(R.id.ehv)).setText(typedArrayObtainStyledAttributes.getString(0));
        ((TextView) LIZ(R.id.uiz)).setText(typedArrayObtainStyledAttributes.getString(3));
        TextView textView = (TextView) LIZ(R.id.uiz);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        textView.setCompoundDrawables(C047H.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, compoundDrawables[0]), C047H.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, compoundDrawables[1]), C047H.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, compoundDrawables[2]), C047H.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, compoundDrawables[3]));
        typedArrayObtainStyledAttributes.recycle();
    }
}

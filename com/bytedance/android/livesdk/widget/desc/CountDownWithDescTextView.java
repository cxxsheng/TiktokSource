package com.bytedance.android.livesdk.widget.desc;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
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
public final class CountDownWithDescTextView extends LinearLayout {
    public Map<Integer, View> a;

    public final void setContainerBackgroundResource(int i) {
        setBackgroundResource(i);
    }

    public final void setCountDownTextSize(float f) {
        ((TextView) LIZ(R.id.e9q)).setTextSize(f);
    }

    public final void setDescTextSize(float f) {
        ((TextView) LIZ(R.id.fns)).setTextSize(f);
    }

    public final void setCountDownViewWidth(int i) {
        ViewGroup.LayoutParams layoutParams = LIZ(R.id.e9q).getLayoutParams();
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.e9q), layoutParams);
    }

    public final void setDescText(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        ((TextView) LIZ(R.id.fns)).setText(desc);
        LIZ(R.id.e9q).setVisibility(8);
    }

    public final void setTextColor(int i) {
        ((TextView) LIZ(R.id.fns)).setTextColor(i);
        ((TextView) LIZ(R.id.e9q)).setTextColor(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.des2.CountDownWithDescTextView", "com_bytedance_android_livesdk_widget_desc_CountDownWithDescTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownWithDescTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d38f5, this);
    }

    public final void setDescTextWithCountDown(String desc, String countDown) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(countDown, "countDown");
        ((TextView) LIZ(R.id.fns)).setText(desc);
        LIZ(R.id.e9q).setVisibility(0);
        ((TextView) LIZ(R.id.e9q)).setText(countDown);
    }
}

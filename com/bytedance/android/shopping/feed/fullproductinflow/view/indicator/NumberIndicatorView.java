package com.bytedance.android.shopping.feed.fullproductinflow.view.indicator;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NumberIndicatorView extends TextView {
    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.ind1.NumberIndicatorView", "com_bytedance_android_shopping_feed_fullproductinflow_view_indicator_NumberIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i, int i2) {
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setText(companion.getString(context, R.string.__res_0x7f1127d8, Integer.valueOf(i + 1), Integer.valueOf(i2)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumberIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setTextSize(11.0f);
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        setTextColor(companion.getColor(context, R.color.__res_0x7f060afb));
        setBackground(companion.getDrawable(context, R.drawable.__res_0x7f081a06));
        setPadding(C357840Dtj.LIZIZ(10), C357840Dtj.LIZIZ(3), C357840Dtj.LIZIZ(10), C357840Dtj.LIZIZ(3));
    }
}

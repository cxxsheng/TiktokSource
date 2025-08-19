package com.bytedance.android.livesdk.livecommerce.promotion.card.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CountDownView extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    private final TextView getHoursTextView() {
        return (TextView) this.a.getValue();
    }

    private final TextView getMinsTextView() {
        return (TextView) this.b.getValue();
    }

    private final TextView getSecTextView() {
        return (TextView) this.c.getValue();
    }

    public final void LIZIZ(IPromotionUIConfig.Design design) {
        TextView hoursTextView = getHoursTextView();
        Intrinsics.checkNotNullExpressionValue(hoursTextView, "<get-hoursTextView>(...)");
        UIConfigHelper.LIZJ(hoursTextView, design);
        TextView minsTextView = getMinsTextView();
        Intrinsics.checkNotNullExpressionValue(minsTextView, "<get-minsTextView>(...)");
        UIConfigHelper.LIZJ(minsTextView, design);
        TextView secTextView = getSecTextView();
        Intrinsics.checkNotNullExpressionValue(secTextView, "<get-secTextView>(...)");
        UIConfigHelper.LIZJ(secTextView, design);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.v.CountDownView", "com_bytedance_android_livesdk_livecommerce_promotion_card_view_CountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(long j) {
        int i;
        int i2;
        int i3;
        double d = j;
        if (d > 0.0d) {
            i2 = (int) (d / 3600000);
            double d2 = d - (3600000 * i2);
            i3 = (int) (d2 / 60000);
            i = (int) ((d2 - (60000 * i3)) / 1000);
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        getHoursTextView().setText(getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i2)));
        getMinsTextView().setText(getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i3)));
        getSecTextView().setText(getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 162));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 163));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 164));
        LinearLayout.inflate(context, R.layout.__res_0x7f0d0d9a, this);
        setGravity(16);
    }
}

package com.bytedance.android.livesdk.livecommerce.promotion.card.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECNewCountDownView extends AppCompatTextView {
    public ECNewCountDownView() {
        throw null;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.v.ECNewCountDownView", "com_bytedance_android_livesdk_livecommerce_promotion_card_view_ECNewCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECNewCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void LJIJJ(ECNewCountDownView eCNewCountDownView, long j, String extraText, int i) {
        String prefix;
        int i2;
        int i3;
        int i4;
        if ((i & 2) != 0) {
            prefix = "";
        } else {
            prefix = null;
        }
        if ((i & 4) != 0) {
            extraText = "";
        }
        eCNewCountDownView.getClass();
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(extraText, "extraText");
        double d = j;
        if (d > 0.0d) {
            i3 = (int) (d / 3600000);
            double d2 = d - (3600000 * i3);
            i4 = (int) (d2 / 60000);
            i2 = (int) ((d2 - (60000 * i4)) / 1000);
        } else {
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        String string = eCNewCountDownView.getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i3));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = eCNewCountDownView.getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i4));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = eCNewCountDownView.getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix);
        sb.append(string);
        sb.append(':');
        sb.append(string2);
        sb.append(':');
        sb.append(string3);
        sb.append(extraText);
        eCNewCountDownView.setText(StringBuilderCache.release(sb));
    }
}

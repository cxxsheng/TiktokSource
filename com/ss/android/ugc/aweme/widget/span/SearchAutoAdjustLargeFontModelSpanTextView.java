package com.ss.android.ugc.aweme.widget.span;

import X.C08WU;
import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchAutoAdjustLargeFontModelSpanTextView extends SearchSpanTextView {
    @Override // com.ss.android.ugc.aweme.widget.span.SearchSpanTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.spa.SearchAutoAdjustLargeFontModelSpanTextView", "com_ss_android_ugc_aweme_widget_span_SearchAutoAdjustLargeFontModelSpanTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        Pair pairLIZLLL = C08WU.LIZLLL(f, i);
        super.setTextSize(((Number) pairLIZLLL.getFirst()).intValue(), ((Number) pairLIZLLL.getSecond()).floatValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAutoAdjustLargeFontModelSpanTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.textSize});
            try {
                TypedValue typedValue = new TypedValue();
                if (typedArrayObtainStyledAttributes.getValue(0, typedValue)) {
                    Pair pair = new Pair(Float.valueOf(TypedValue.complexToFloat(typedValue.data)), Integer.valueOf(typedValue.getComplexUnit()));
                    setTextSize(((Number) pair.getSecond()).intValue(), ((Number) pair.getFirst()).floatValue());
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}

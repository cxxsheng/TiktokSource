package com.bytedance.locallife.aweme.groupon.guesslike.view.base;

import X.C01JF;
import X.C0XNL;
import Y.AComparatorS788S0100000_1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OneRowLinearLayout extends LinearLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.ba.OneRowLinearLayout", "com_bytedance_locallife_aweme_groupon_guesslike_view_base_OneRowLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneRowLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        int i4;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            int size = View.MeasureSpec.getSize(i);
            List<View> children = ViewKt.getChildren(this);
            Collections.sort(children, new AComparatorS788S0100000_1(new Function2<View, View, Integer>() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.view.base.OneRowLinearLayout.onMeasure.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(View view, View view2) {
                    int iIntValue;
                    Object tag;
                    Integer numLIZ;
                    Object tag2;
                    Integer numLIZ2;
                    View view3 = view;
                    View view4 = view2;
                    int iIntValue2 = 0;
                    if (view3 != null && (tag2 = view3.getTag(R.id.ihz)) != null && (numLIZ2 = C01JF.LIZ(tag2)) != null) {
                        iIntValue = numLIZ2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (view4 != null && (tag = view4.getTag(R.id.ihz)) != null && (numLIZ = C01JF.LIZ(tag)) != null) {
                        iIntValue2 = numLIZ.intValue();
                    }
                    return Integer.valueOf(iIntValue2 - iIntValue);
                }
            }, 0));
            int i5 = 0;
            for (View view : children) {
                view.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                int measuredWidth = view.getMeasuredWidth();
                if (marginLayoutParams != null) {
                    i3 = marginLayoutParams.leftMargin;
                } else {
                    i3 = 0;
                }
                int i6 = measuredWidth + i3;
                if (marginLayoutParams != null) {
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    i4 = 0;
                }
                i5 += i6 + i4;
                if (i5 > size) {
                    view.setVisibility(8);
                }
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }
}

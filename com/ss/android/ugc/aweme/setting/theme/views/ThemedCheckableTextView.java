package com.ss.android.ugc.aweme.setting.theme.views;

import X.C05LB;
import X.C0XNL;
import X.InterfaceC511610JvA;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckedTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ThemedCheckableTextView extends DuxCheckedTextView implements InterfaceC511610JvA {
    public C05LB c;

    @Override // X.InterfaceC511610JvA
    public final void onThemeChanged(int i) {
        setTextColorByTheme(i);
    }

    public final void setTextColorByTheme(int i) {
        ColorStateList colorStateList;
        C05LB c05lb = this.c;
        if (c05lb != null) {
            Intrinsics.checkNotNull(c05lb);
            if (i == 0) {
                colorStateList = c05lb.LIZIZ;
            } else {
                colorStateList = c05lb.LIZ;
            }
            setTextColor(colorStateList);
        }
    }

    @Override // com.bytedance.dux.widget.DuxCheckedTextView, X.C2233131CLs, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.vie3.ThemedCheckableTextView", "com_ss_android_ugc_aweme_setting_theme_views_ThemedCheckableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedCheckableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404bb, R.attr.__res_0x7f040954});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(1);
        if (colorStateList != null && colorStateList2 != null) {
            this.c = new C05LB(colorStateList, colorStateList2);
            setTextColorByTheme(0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

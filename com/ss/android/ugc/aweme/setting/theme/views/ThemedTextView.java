package com.ss.android.ugc.aweme.setting.theme.views;

import X.C0XNL;
import X.C1112604Gr;
import X.InterfaceC511610JvA;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ThemedTextView extends DmtTextView implements InterfaceC511610JvA {
    public C1112604Gr a;

    @Override // X.InterfaceC511610JvA
    public final void onThemeChanged(int i) {
        setTextColorByTheme(i);
    }

    public final void setTextColorByTheme(int i) {
        int i2;
        C1112604Gr c1112604Gr = null;
        if (i == 0) {
            C1112604Gr c1112604Gr2 = this.a;
            if (c1112604Gr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mThemedTextColors");
            } else {
                c1112604Gr = c1112604Gr2;
            }
            i2 = c1112604Gr.LIZIZ;
        } else {
            C1112604Gr c1112604Gr3 = this.a;
            if (c1112604Gr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mThemedTextColors");
            } else {
                c1112604Gr = c1112604Gr3;
            }
            i2 = c1112604Gr.LIZ;
        }
        setTextColor(i2);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.vie3.ThemedTextView", "com_ss_android_ugc_aweme_setting_theme_views_ThemedTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404ba, R.attr.__res_0x7f040953});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = new C1112604Gr(typedArrayObtainStyledAttributes.getColor(0, getTextColors().getDefaultColor()), typedArrayObtainStyledAttributes.getColor(1, getTextColors().getDefaultColor()));
        setTextColorByTheme(0);
        typedArrayObtainStyledAttributes.recycle();
    }
}

package com.bytedance.dux.tag;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public class DuxTagNew extends MaterialButton {
    public boolean a;

    public final void LIZ() {
        float f;
        if (!this.a) {
            return;
        }
        float textSize = getTextSize();
        float f2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
        if (f2 > 1.15f) {
            textSize = (textSize / f2) * 1.15f;
        }
        setTextSize(0, textSize);
        int iconSize = getIconSize();
        float f3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
        if (f3 > 1.15f) {
            f = (iconSize / f3) * 1.15f;
        } else {
            f = iconSize;
        }
        setIconSize(MathKt__MathJVMKt.roundToInt(f));
    }

    @Override // com.google.android.material.button.MaterialButton, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.tag.DuxTagNew", "com_bytedance_dux_tag_DuxTagNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxTagNew(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(new ContextThemeWrapper(context, R.style.__res_0x7f120330), attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = false;
        Resources.Theme theme = context.getTheme();
        if (theme != null && (typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04085e}, 0, 0)) != null) {
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    this.a = typedArrayObtainStyledAttributes.getBoolean(0, this.a);
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        LIZ();
    }
}

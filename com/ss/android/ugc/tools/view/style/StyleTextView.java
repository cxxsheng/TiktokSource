package com.ss.android.ugc.tools.view.style;

import X.C0X0R;
import X.C0XNL;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class StyleTextView extends AppCompatTextView {
    public Typeface a;

    @Override // android.view.View
    public AccessibilityNodeInfo createAccessibilityNodeInfo() {
        try {
            return super.createAccessibilityNodeInfo();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.sty2", "caccnodi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean performLongClick() {
        try {
            return super.performLongClick();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.sty2", "per1loncl", "java/lang/Exception", ProfileManager.VERSION);
            getText();
            return false;
        }
    }

    @Override // android.view.View
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(", text: ");
        sb.append((Object) getText());
        return StringBuilderCache.release(sb);
    }

    public final void LJIJJ() {
        if (this.a == null) {
            this.a = StyleCentre.LIZ(FontType.MEDIUM.getFONT_NAME());
        }
        Typeface typeface = this.a;
        if (typeface != null) {
            setTypeface(typeface);
        } else {
            setTypeface(getTypeface(), 1);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleTextView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.sty2", "com_ss_android_ugc_tools_view_style_StyleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        try {
            super.onVisibilityChanged(changedView, i);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.sty2", "ovis1cha1", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = StyleCentre.LIZ(FontType.MEDIUM.getFONT_NAME());
        init(context, attributeSet);
    }

    public final void init(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0X0R.LIZ(this, attributeSet, false);
        GradientDrawable gradientDrawableLIZIZ = C0X0R.LIZIZ(context, attributeSet, false);
        if (gradientDrawableLIZIZ != null) {
            setBackground(gradientDrawableLIZIZ);
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e24, R.attr.__res_0x7f040e25, R.attr.__res_0x7f040e26, R.attr.__res_0x7f040e27, R.attr.__res_0x7f040e28, R.attr.__res_0x7f040e29, R.attr.__res_0x7f040e2a, R.attr.__res_0x7f040e2b, R.attr.__res_0x7f040e2c, R.attr.__res_0x7f040e2d, R.attr.__res_0x7f040e2e, R.attr.__res_0x7f040e2f, R.attr.__res_0x7f040e30, R.attr.__res_0x7f040e31, R.attr.__res_0x7f040e32, R.attr.__res_0x7f040e33, R.attr.__res_0x7f040e34, R.attr.__res_0x7f040e35, R.attr.__res_0x7f040e36, R.attr.__res_0x7f040e37, R.attr.__res_0x7f040e38, R.attr.__res_0x7f040e39, R.attr.__res_0x7f040e3a, R.attr.__res_0x7f040e3b, R.attr.__res_0x7f040e3c, R.attr.__res_0x7f040e3d, R.attr.__res_0x7f040e3e, R.attr.__res_0x7f040e3f});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            boolean z = typedArrayObtainStyledAttributes.getBoolean(4, true);
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(21);
            typedArrayObtainStyledAttributes.recycle();
            if (z) {
                if (colorStateList != null) {
                    setTextColor(colorStateList);
                    return;
                }
            } else {
                return;
            }
        }
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c27));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = StyleCentre.LIZ(FontType.MEDIUM.getFONT_NAME());
        init(context, attributeSet);
    }
}

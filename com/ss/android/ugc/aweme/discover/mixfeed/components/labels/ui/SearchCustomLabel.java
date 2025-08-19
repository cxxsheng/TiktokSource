package com.ss.android.ugc.aweme.discover.mixfeed.components.labels.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SearchCustomLabel extends AppCompatTextView {
    public final int a;
    public final int b;
    public final int c;

    public static /* synthetic */ void getTagSize$annotations() {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.lab5.ui.sea294", "com_ss_android_ugc_aweme_discover_mixfeed_components_labels_ui_SearchCustomLabel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setFillColor(int i) {
        Drawable drawable;
        int i2 = this.b;
        if (i2 == 0 || i2 != 1) {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0854c3);
        } else {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0854c1);
        }
        if (drawable != null) {
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(i);
            }
            setBackground(drawable);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchCustomLabel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCustomLabel(Context context, AttributeSet attributeSet, int i) {
        LabelSizeStyle labelSizeStyle;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0405cc, R.attr.__res_0x7f0405cd, R.attr.__res_0x7f0407bf, R.attr.__res_0x7f040bf2}, 0, 0);
        try {
            try {
                this.a = typedArrayObtainStyledAttributes.getInteger(3, 1);
                this.b = typedArrayObtainStyledAttributes.getInteger(1, 0);
                typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0481DB"));
                this.c = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5A6AFF1A"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.lab5.ui.sea294", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
            typedArrayObtainStyledAttributes.recycle();
            int i2 = this.a;
            if (i2 != 0) {
                if (i2 != 2) {
                    labelSizeStyle = LabelSizeStyle.MIDDLE;
                } else {
                    labelSizeStyle = LabelSizeStyle.LARGE;
                }
            } else {
                labelSizeStyle = LabelSizeStyle.SMALL;
            }
            setTextSize(labelSizeStyle.getTextSize());
            setFillColor(this.c);
            setPadding(labelSizeStyle.getHorizontalPadding(), labelSizeStyle.getVerticalPadding(), labelSizeStyle.getHorizontalPadding(), labelSizeStyle.getVerticalPadding());
            setGravity(17);
            setHeight(labelSizeStyle.getHeight());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}

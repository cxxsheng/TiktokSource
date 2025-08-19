package com.ss.android.ugc.aweme.ml.video.channel.dislike.ui;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RoundStateButton extends FrameLayout {
    public final DuxTextView a;
    public final GradientDrawable b;
    public final GradientDrawable c;
    public final GradientDrawable d;
    public float e;

    public final void setText(int i) {
        this.a.setText(i);
    }

    public final void setTextDpSize(float f) {
        this.a.setTextSize(1, f);
    }

    public final void setTextSpSize(float f) {
        this.a.setTextSize(2, f);
    }

    public final void setNormalBackgroundColor(int i) {
        this.c.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setPressedMaskColor(int i) {
        this.b.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setSelectedBackgroundColor(int i) {
        this.d.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void setTextBold(boolean z) {
        this.a.getPaint().setFakeBoldText(z);
    }

    public final void setTextColor(ColorStateList colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.a.setTextColor(colors);
    }

    public final void setRadius(float f) {
        if (this.e == f) {
            return;
        }
        this.e = f;
        this.b.setCornerRadius(f);
        this.c.setCornerRadius(this.e);
        this.d.setCornerRadius(this.e);
    }

    public final void setTextColor(int i) {
        this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.dis1.ui.RoundStateButton", "com_ss_android_ugc_aweme_ml_video_channel_dislike_ui_RoundStateButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundStateButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int[] iArr = {R.attr.state_pressed};
        int[] iArr2 = {R.attr.state_selected};
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setGravity(17);
        duxTextView.setMaxLines(1);
        duxTextView.setIncludeFontPadding(false);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.a = duxTextView;
        GradientDrawable gradientDrawable = new GradientDrawable();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.b = gradientDrawable2;
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.c = gradientDrawable3;
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        this.d = gradientDrawable4;
        this.e = 2.14748365E9f;
        addView(duxTextView, new FrameLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f04093b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040959, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a13, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c02, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d81, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d82, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d97, com.ss.android.ugc.aweme.R.attr.__res_0x7f040da4});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        duxTextView.setText(typedArrayObtainStyledAttributes.getString(5));
        duxTextView.setTextSize(0, typedArrayObtainStyledAttributes.getDimension(7, duxTextView.getTextSize()));
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(4);
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
            Intrinsics.checkNotNullExpressionValue(colorStateList, "valueOf(...)");
        }
        setTextColor(colorStateList);
        if (typedArrayObtainStyledAttributes.getBoolean(6, false)) {
            setTextBold(true);
        }
        gradientDrawable2.setColor(typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, com.ss.android.ugc.aweme.R.color.__res_0x7f060146)));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(iArr, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        setForeground(stateListDrawable);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(3, color));
        gradientDrawable3.setColor(color);
        gradientDrawable4.setColor(numValueOf != null ? numValueOf.intValue() : color);
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(iArr2, gradientDrawable4);
        stateListDrawable2.addState(StateSet.WILD_CARD, gradientDrawable3);
        setBackground(stateListDrawable2);
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, this.e);
        this.e = dimension;
        gradientDrawable2.setCornerRadius(dimension);
        gradientDrawable3.setCornerRadius(this.e);
        gradientDrawable4.setCornerRadius(this.e);
        typedArrayObtainStyledAttributes.recycle();
        setClickable(true);
    }
}

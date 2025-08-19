package com.bytedance.dux.tips;

import X.C0XNL;
import X.C1111104Gc;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class DuxTips extends ConstraintLayout {
    public final boolean a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final ColorStateList e;
    public final ColorStateList f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxTips(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Drawable getLeftIc() {
        return getLeftIcon().getDrawable();
    }

    private final Drawable getRightIc() {
        return getRightIcon().getDrawable();
    }

    public final ImageView getLeftIcon() {
        return (ImageView) this.b.getValue();
    }

    public final ImageView getRightIcon() {
        return (ImageView) this.d.getValue();
    }

    public final int getTipsLine() {
        return getTipsTv().getMaxLines();
    }

    public final TextView getTipsTv() {
        return (TextView) this.c.getValue();
    }

    public final boolean getTextRolling() {
        if (getTipsTv().isSelected() && getTipsLine() == 1) {
            return true;
        }
        return false;
    }

    public final CharSequence getTipsText() {
        CharSequence text = getTipsTv().getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public final void setTipsText(CharSequence charSequence) {
        getTipsTv().setText(charSequence);
        invalidate();
    }

    private final void setLeftIc(Drawable drawable) {
        getLeftIcon().setImageDrawable(drawable);
        ImageView leftIcon = getLeftIcon();
        Intrinsics.checkNotNullExpressionValue(leftIcon, "<get-leftIcon>(...)");
        ViewExtensionsKt.LJIIIIZZ(leftIcon);
        invalidate();
    }

    private final void setRightIc(Drawable drawable) {
        getRightIcon().setImageDrawable(drawable);
        ImageView rightIcon = getRightIcon();
        Intrinsics.checkNotNullExpressionValue(rightIcon, "<get-rightIcon>(...)");
        ViewExtensionsKt.LJIIIIZZ(rightIcon);
        invalidate();
    }

    public final void setLeftIconOnClickListener(Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        ImageView leftIcon = getLeftIcon();
        if (leftIcon != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(leftIcon, new ACListenerS40S0100000_2(clickAction, 1055));
        }
    }

    public final void setTipsLine(int i) {
        getTipsTv().setMaxLines(i);
        TextView tipsTv = getTipsTv();
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        tipsTv.setSingleLine(z);
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.tip.DuxTips", "com_bytedance_dux_tips_DuxTips_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRightIconOnClickListener(Function0<Unit> clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        ImageView rightIcon = getRightIcon();
        if (rightIcon != null) {
            ViewExtensionsKt.expandTouchArea(rightIcon, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightIcon, new ACListenerS40S0100000_2(clickAction, 1056));
        }
    }

    public final void setTextRolling(boolean z) {
        getTipsTv().setSelected(z);
        if (z) {
            getTipsTv().setMovementMethod(null);
            CharSequence tipsText = getTipsText();
            getTipsTv().setText((CharSequence) null);
            getTipsTv().setText(tipsText);
            setTipsLine(1);
            getTipsTv().setMarqueeRepeatLimit(-1);
            getTipsTv().setEllipsize(TextUtils.TruncateAt.MARQUEE);
        } else {
            getTipsTv().setEllipsize(TextUtils.TruncateAt.END);
        }
        invalidate();
    }

    public final void D1(int i, ColorStateList colorStateList) {
        Drawable drawable;
        ImageView leftIcon = getLeftIcon();
        if (leftIcon != null) {
            leftIcon.setImageResource(i);
            if (colorStateList != null) {
                Drawable drawable2 = leftIcon.getDrawable();
                if (drawable2 != null) {
                    drawable2.setTintList(colorStateList);
                }
            } else if (this.f != null && (drawable = leftIcon.getDrawable()) != null) {
                drawable.setTintList(this.f);
            }
            ViewExtensionsKt.LJIIIIZZ(leftIcon);
            leftIcon.invalidate();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxTips(Context context, AttributeSet attributeSet, int i) {
        Drawable drawable;
        Drawable drawable2;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = false;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 148));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 150));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 149));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c28, this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040436, R.attr.__res_0x7f040822, R.attr.__res_0x7f040824, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040b04, R.attr.__res_0x7f040c77, R.attr.__res_0x7f040da3, R.attr.__res_0x7f040dcc, R.attr.__res_0x7f040dcf, R.attr.__res_0x7f040dd0});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(1);
            if (drawable3 != null) {
                setLeftIc(drawable3);
            }
            Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable4 != null) {
                setRightIc(drawable4);
            }
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(2);
            if (colorStateList != null) {
                this.f = colorStateList;
                ImageView leftIcon = getLeftIcon();
                if (leftIcon != null && (drawable2 = leftIcon.getDrawable()) != null) {
                    drawable2.setTintList(colorStateList);
                }
            }
            ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(4);
            if (colorStateList2 != null) {
                this.e = colorStateList2;
                ImageView rightIcon = getRightIcon();
                if (rightIcon != null && (drawable = rightIcon.getDrawable()) != null) {
                    drawable.setTintList(colorStateList2);
                }
            }
            Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(9, -1));
            if (numValueOf.intValue() != -1) {
                int iIntValue = numValueOf.intValue();
                TextView tipsTv = getTipsTv();
                if (tipsTv != null) {
                    tipsTv.setTextColor(iIntValue);
                }
            }
            setTipsText(typedArrayObtainStyledAttributes.getString(8));
            setTipsLine(typedArrayObtainStyledAttributes.getInteger(7, 1));
            setTextRolling(typedArrayObtainStyledAttributes.getBoolean(6, false));
            typedArrayObtainStyledAttributes.getString(5);
            if (typedArrayObtainStyledAttributes.hasValue(3)) {
                this.a = typedArrayObtainStyledAttributes.getBoolean(3, false);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.a) {
            ImageView leftIcon2 = getLeftIcon();
            if (leftIcon2 != null) {
                C1111104Gc.LIZ(16, 16, leftIcon2);
            }
            ImageView rightIcon2 = getRightIcon();
            if (rightIcon2 != null) {
                C1111104Gc.LIZ(12, 12, rightIcon2);
            }
            TextView tipsTv2 = getTipsTv();
            if (tipsTv2 != null) {
                C1111104Gc.LIZJ(tipsTv2, 13.0f);
            }
        }
    }
}

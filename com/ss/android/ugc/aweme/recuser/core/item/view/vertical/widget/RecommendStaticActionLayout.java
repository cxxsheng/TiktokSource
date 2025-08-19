package com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget;

import X.C0XNL;
import X.C105U;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendStaticActionLayout extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public int c;

    public final AppCompatImageView getIvLeftReplacement() {
        return (AppCompatImageView) this.b.getValue();
    }

    public final TextView getTvRight() {
        return (TextView) this.a.getValue();
    }

    public final void LIZ() {
        Drawable drawable;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        AppCompatImageView ivLeftReplacement = getIvLeftReplacement();
        if (ivLeftReplacement != null && (drawable = ivLeftReplacement.getDrawable()) != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            int i = this.c;
            if (i != 1) {
                if (i != 2) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ivLeftReplacement.getContext(), R.color.TextPrimary);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ivLeftReplacement.getContext(), R.color.__res_0x7f060095);
                }
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ivLeftReplacement.getContext(), R.color.__res_0x7f061b49);
            }
            DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            ivLeftReplacement.setImageDrawable(drawableMutate);
        }
    }

    public final void setThemeMode(int i) {
        this.c = i;
        LIZ();
    }

    public final void setRightBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView tvRight = getTvRight();
        if (tvRight != null) {
            tvRight.setText(text);
        }
    }

    public final void setLeftBtnClick(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        AppCompatImageView ivLeftReplacement = getIvLeftReplacement();
        if (ivLeftReplacement != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, ivLeftReplacement, new ALambdaS511S0200000_38(this, (RecommendStaticActionLayout) onClick, (Function0<Unit>) 135));
        }
    }

    public final void setRightBtnClick(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        TextView tvRight = getTvRight();
        if (tvRight != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, tvRight, new ALambdaS888S0100000_4(onClick, (Function0<Unit>) 662));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.w.RecommendStaticActionLayout", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_widget_RecommendStaticActionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLeftBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() > 0) {
            AppCompatImageView ivLeftReplacement = getIvLeftReplacement();
            if (ivLeftReplacement != null) {
                ivLeftReplacement.setImageResource(R.drawable.__res_0x7f082ecd);
            }
            AppCompatImageView ivLeftReplacement2 = getIvLeftReplacement();
            if (ivLeftReplacement2 != null) {
                ivLeftReplacement2.setContentDescription(getResources().getString(R.string.__res_0x7f1175e4));
            }
        } else {
            AppCompatImageView ivLeftReplacement3 = getIvLeftReplacement();
            if (ivLeftReplacement3 != null) {
                ivLeftReplacement3.setImageResource(R.drawable.__res_0x7f082ada);
            }
            AppCompatImageView ivLeftReplacement4 = getIvLeftReplacement();
            if (ivLeftReplacement4 != null) {
                ivLeftReplacement4.setContentDescription(getResources().getString(R.string.__res_0x7f117583));
            }
        }
        LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendStaticActionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 672));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 671));
        View.inflate(context, R.layout.__res_0x7f0d2cd3, this);
        int i = new C105U().LIZ().LJII;
        if (i > 0) {
            TextView tvRight = getTvRight();
            if (tvRight != null) {
                tvRight.setMinWidth(i);
            }
            TextView tvRight2 = getTvRight();
            if (tvRight2 != null) {
                tvRight2.requestLayout();
            }
        }
        AppCompatImageView ivLeftReplacement = getIvLeftReplacement();
        if (ivLeftReplacement != null) {
            ivLeftReplacement.setVisibility(0);
        }
    }
}

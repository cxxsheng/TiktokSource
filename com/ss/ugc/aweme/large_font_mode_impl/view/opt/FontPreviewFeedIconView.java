package com.ss.ugc.aweme.large_font_mode_impl.view.opt;

import X.C041V;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class FontPreviewFeedIconView extends LinearLayout {
    public final DuxImageView a;
    public final DuxTextView b;

    public final void setIconInfo(C041V iconInfo) {
        Intrinsics.checkNotNullParameter(iconInfo, "iconInfo");
        this.a.setImageDrawable(iconInfo.LIZ);
        this.b.setText(iconInfo.LIZIZ);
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
                CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.v.op.FontPreviewFeedIconView", "com_ss_ugc_aweme_large_font_mode_impl_view_opt_FontPreviewFeedIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        if (z) {
            DuxImageView duxImageView = this.a;
            ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
            if (layoutParams != null) {
                float f = 41;
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                this.b.setTextSize(1, 15.0f);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        DuxImageView duxImageView2 = this.a;
        ViewGroup.LayoutParams layoutParams2 = duxImageView2.getLayoutParams();
        if (layoutParams2 != null) {
            float f2 = 32;
            layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, layoutParams2);
            this.b.setTextSize(1, 12.0f);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontPreviewFeedIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        this.a = duxImageView;
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setTextSize(1, 12.0f);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        this.b = duxTextView;
        setOrientation(1);
        setGravity(17);
        setTag("ignore");
        float f = 36;
        addView(duxImageView, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        addView(duxTextView, new LinearLayout.LayoutParams(-2, -2));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040a16, R.attr.__res_0x7f040a17}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        String string = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        if (drawable != null) {
            duxImageView.setImageDrawable(drawable);
        }
        if (string != null) {
            duxTextView.setText(string);
        }
    }
}

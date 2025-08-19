package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class AlienCardTemplateBottomTipsView extends LinearLayout {
    public final DuxImageView a;
    public final DuxTextView b;
    public final int c;
    public final int d;
    public final Lazy e;
    public final Lazy f;

    private final Drawable getActLightDrawable() {
        return (Drawable) this.e.getValue();
    }

    private final Drawable getActNightDrawable() {
        return (Drawable) this.f.getValue();
    }

    public final void setNightMode(boolean z) {
        int i;
        if (z) {
            i = this.d;
        } else {
            i = this.c;
        }
        setColor(i);
    }

    public final void setTextSize(float f) {
        DuxTextView duxTextView = this.b;
        if (duxTextView != null) {
            duxTextView.setTextSize(1, f);
        }
    }

    public final Drawable LIZ(int i) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082c13);
        if (drawable != null) {
            drawable.setTint(i);
        }
        return drawable;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.typ.nat16.v.AlienCardTemplateBottomTipsView", "com_ss_android_ugc_aweme_feed_alien_card_template_type_natives_view_AlienCardTemplateBottomTipsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setColor(int r3) {
        /*
            r2 = this;
            int r0 = r2.c
            if (r3 != r0) goto L1d
            android.graphics.drawable.Drawable r1 = r2.getActLightDrawable()
        L8:
            if (r1 != 0) goto Le
        La:
            android.graphics.drawable.Drawable r1 = r2.LIZ(r3)
        Le:
            com.bytedance.dux.image.DuxImageView r0 = r2.a
            if (r0 == 0) goto L15
            r0.setImageDrawable(r1)
        L15:
            com.bytedance.dux.text.DuxTextView r0 = r2.b
            if (r0 == 0) goto L1c
            r0.setTextColor(r3)
        L1c:
            return
        L1d:
            int r0 = r2.d
            if (r3 != r0) goto La
            android.graphics.drawable.Drawable r1 = r2.getActNightDrawable()
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateBottomTipsView.setColor(int):void");
    }

    public final void setIconSize(float f) {
        DuxImageView duxImageView = this.a;
        if (duxImageView != null) {
            ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlienCardTemplateBottomTipsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823");
        this.c = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 227));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 228));
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        float f = 12;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        this.a = duxImageView;
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new LinearLayout.LayoutParams(-2, -2));
        duxTextView.setTextSize(1, 12.0f);
        duxTextView.setText(duxTextView.getResources().getString(R.string.__res_0x7f1119a6));
        duxTextView.setTypeface(Typeface.create("PingFang SC", 0));
        duxTextView.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.b = duxTextView;
        addView(duxImageView);
        addView(duxTextView);
        setGravity(17);
        setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }
}

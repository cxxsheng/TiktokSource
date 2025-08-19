package com.ss.android.ugc.aweme.bigcard;

import X.C0XNL;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bigcard.exp.FamiliarFeedMateCardTextSettings;
import com.ss.android.ugc.aweme.service.RelationService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class FeedSwipeGuideView extends LinearLayout {
    public final ImageView a;
    public final TextView b;
    public AnimatorSet c;

    public final void LIZ() {
        TextView textView = this.b;
        String bottomSwipeGuideText = FamiliarFeedMateCardTextSettings.INSTANCE.get().getBottomSwipeGuideText();
        if (bottomSwipeGuideText == null) {
            bottomSwipeGuideText = "上滑继续查看更多内容";
        }
        textView.setText(bottomSwipeGuideText);
        this.b.setTextSize(2, 12.0f);
        this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF"));
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082c12);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            drawable.mutate();
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF"));
            this.a.setImageDrawable(drawable);
        }
        float f = 12;
        this.a.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.a.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.a.requestLayout();
    }

    public final void setText(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        this.b.setText(charSequence);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.FeedSwipeGuideView", "com_ss_android_ugc_aweme_bigcard_FeedSwipeGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSwipeGuideView(Context context, AttributeSet attributeSet) {
        Drawable drawableLIZIZ;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2cab, this);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mv0);
        if (imageView != null && (drawableLIZIZ = RelationService.INSTANCE.getRelationUtils().LIZIZ(R.drawable.__res_0x7f082c14, R.color.__res_0x7f060096, context)) != null) {
            imageView.setImageDrawable(drawableLIZIZ);
        }
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mv0);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3cs_res_0x7f0abec8);
    }
}

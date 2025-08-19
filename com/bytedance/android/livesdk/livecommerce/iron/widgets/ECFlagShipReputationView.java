package com.bytedance.android.livesdk.livecommerce.iron.widgets;

import X.C0OIM;
import X.C0OIQ;
import X.C0OIR;
import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.MetricAffectingSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS590S0200000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECFlagShipReputationView extends ConstraintLayout {
    public final ECDraweeView a;
    public final ECDraweeView b;
    public final TextView c;
    public final ImageView d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.ECFlagShipReputationView", "com_bytedance_android_livesdk_livecommerce_iron_widgets_ECFlagShipReputationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setReputationInfo(C0OIQ c0oiq) {
        Integer numValueOf;
        int color;
        float fLongValue;
        Typeface typeface;
        Integer numValueOf2;
        Integer numValueOf3;
        if (c0oiq == null) {
            setVisibility(8);
            return;
        }
        ECRitTag eCRitTag = c0oiq.LJ;
        Integer numValueOf4 = null;
        if (eCRitTag != null) {
            ECUrlModel iconUrlModel = eCRitTag.getIconUrlModel();
            ImageHelper.LIZIZ(this.a, iconUrlModel, null, null, null, null, null);
            if (iconUrlModel != null) {
                numValueOf2 = Integer.valueOf(iconUrlModel.getWidth());
                numValueOf3 = Integer.valueOf(iconUrlModel.getHeight());
            } else {
                numValueOf2 = null;
                numValueOf3 = null;
            }
            D1(numValueOf2, numValueOf3, new ALambdaS590S0200000_14(this, c0oiq, 3));
        } else {
            this.a.setVisibility(8);
        }
        C0OIR c0oir = c0oiq.LJFF;
        if (c0oir != null) {
            ImageHelper.LIZIZ(this.b, c0oir.LJ, null, null, null, null, null);
            ECUrlModel eCUrlModel = c0oir.LJ;
            if (eCUrlModel != null) {
                numValueOf = Integer.valueOf(eCUrlModel.getWidth());
            } else {
                numValueOf = null;
            }
            ECUrlModel eCUrlModel2 = c0oir.LJ;
            if (eCUrlModel2 != null) {
                numValueOf4 = Integer.valueOf(eCUrlModel2.getHeight());
            }
            D1(numValueOf, numValueOf4, new ALambdaS951S0100000_14(this, 9));
            TextView textView = this.c;
            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
            String str = c0oir.LIZIZ;
            eCColorUtils.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(str);
            if (numLIZIZ != null) {
                color = numLIZIZ.intValue();
            } else {
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                color = companion.getColor(context, R.color.__res_0x7f06084d);
            }
            Long lValueOf = Long.valueOf(c0oir.LIZJ);
            if (lValueOf.longValue() > 0) {
                fLongValue = lValueOf.longValue();
            } else {
                fLongValue = 10.0f;
            }
            if (c0oiq.LIZIZ > 0.0d) {
                String str2 = c0oir.LIZ;
                if (str2 == null) {
                    str2 = "";
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                final Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                MetricAffectingSpan metricAffectingSpan = new MetricAffectingSpan(context2) { // from class: X.0OJM
                    public final Typeface a;

                    @Override // android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        if (textPaint != null) {
                            textPaint.setTypeface(this.a);
                        }
                    }

                    @Override // android.text.style.MetricAffectingSpan
                    public final void updateMeasureState(TextPaint textPaint) {
                        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                        textPaint.setTypeface(this.a);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
                        Typeface typefaceLIZIZ = ECFontHelper.LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, true);
                        this.a = typefaceLIZIZ == null ? Typeface.DEFAULT : typefaceLIZIZ;
                    }
                };
                AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(fLongValue)));
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
                spannableStringBuilder.append((CharSequence) str2);
                spannableStringBuilder.setSpan(absoluteSizeSpan, 0, spannableStringBuilder.length(), 18);
                spannableStringBuilder.setSpan(metricAffectingSpan, 0, spannableStringBuilder.length(), 18);
                spannableStringBuilder.setSpan(foregroundColorSpan, 0, spannableStringBuilder.length(), 18);
                this.d.setColorFilter(color);
                textView.setText(spannableStringBuilder);
                this.d.setVisibility(0);
            } else {
                textView.setText(c0oir.LIZ);
                textView.setTextSize(fLongValue);
                textView.setTextColor(color);
                if (c0oir.LIZLLL) {
                    typeface = Typeface.DEFAULT_BOLD;
                } else {
                    typeface = Typeface.DEFAULT;
                }
                textView.setTypeface(typeface);
                this.d.setVisibility(8);
            }
            setContentDescription(c0oir.LIZ);
        }
        new C0OIM().LJII();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECFlagShipReputationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(Integer num, Integer num2, Function2<? super Integer, ? super Integer, Unit> function2) {
        int iIntValue = 0;
        if (num2 != null && num2.intValue() != 0) {
            float fIntValue = 16.0f / num2.intValue();
            if (num != null) {
                iIntValue = num.intValue();
            }
            function2.invoke(Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(fIntValue * iIntValue))), Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(16.0f))));
            return;
        }
        function2.invoke(0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECFlagShipReputationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0dbb, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kcu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ka5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x7s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jxs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}

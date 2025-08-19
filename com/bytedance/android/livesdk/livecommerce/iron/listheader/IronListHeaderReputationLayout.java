package com.bytedance.android.livesdk.livecommerce.iron.listheader;

import X.C0OIQ;
import X.C0XNL;
import X.C321390Cc2;
import X.C621410OIu;
import X.C622090OLk;
import X.C622230OLy;
import X.C624970OWm;
import X.C625010OWq;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS92S0400000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class IronListHeaderReputationLayout extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public final TextView e;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.lis7.IronListHeaderReputationLayout", "com_bytedance_android_livesdk_livecommerce_iron_listheader_IronListHeaderReputationLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IronListHeaderReputationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0e05, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1qh_res_0x7f0ab45a);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1qg_res_0x7f0ab459);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1qe_res_0x7f0ab457);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nf1);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1qf_res_0x7f0ab458);
    }

    public final void LIZ(C0OIQ c0oiq, Map<String, String> map, C622090OLk c622090OLk) {
        boolean z;
        Boolean boolLIZ;
        TextView textView;
        int i;
        Boolean boolLIZ2;
        if (c0oiq != null && map != null && !map.isEmpty()) {
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setText(c0oiq.LIZ);
            }
            TextView textView3 = this.a;
            if (textView3 != null) {
                textView3.setTypeface(Typeface.defaultFromStyle(1));
            }
            TextView textView4 = this.a;
            if (textView4 != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView4.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f060a80));
            }
            int i2 = c0oiq.LIZJ;
            if (1 <= i2 && i2 < 4) {
                z = true;
            } else {
                z = false;
            }
            int i3 = 8;
            if (z && c0oiq.LIZIZ != 0.0d) {
                TextView textView5 = this.b;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                TextView textView6 = this.c;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
                ImageView imageView = this.d;
                if (imageView != null) {
                    C625010OWq c625010OWq = C624970OWm.LIZ.LIZ;
                    if (c625010OWq != null && (boolLIZ2 = c625010OWq.LIZ()) != null && !boolLIZ2.booleanValue()) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    imageView.setVisibility(i);
                }
                TextView textView7 = this.e;
                if (textView7 != null) {
                    textView7.setVisibility(8);
                }
                TextView textView8 = this.b;
                if (textView8 != null) {
                    String str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(c0oiq.LIZIZ)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView8.setText(str);
                }
                Integer[] numArr = {Integer.valueOf(R.color.__res_0x7f060aac), Integer.valueOf(R.color.__res_0x7f060a63), Integer.valueOf(R.color.__res_0x7f060a32)};
                Integer[] numArr2 = {Integer.valueOf(R.color.__res_0x7f060aac), Integer.valueOf(R.color.__res_0x7f060a63), Integer.valueOf(R.color.__res_0x7f060a32)};
                Integer[] numArr3 = {Integer.valueOf(R.string.__res_0x7f11273e), Integer.valueOf(R.string.__res_0x7f112740), Integer.valueOf(R.string.__res_0x7f11273f)};
                int i4 = c0oiq.LIZJ - 1;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), numArr2[i4].intValue());
                TextView textView9 = this.b;
                if (textView9 != null) {
                    textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), numArr[i4].intValue()));
                }
                TextView textView10 = this.c;
                if (textView10 != null) {
                    textView10.setText(getResources().getString(numArr3[i4].intValue()));
                }
                TextView textView11 = this.c;
                if (textView11 != null) {
                    textView11.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                }
                ECFontHelper eCFontHelper = ECFontHelper.LIZ;
                Typeface typefaceLIZIZ = ECFontHelper.LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, true);
                if (typefaceLIZIZ != null && (textView = this.b) != null) {
                    textView.setTypeface(typefaceLIZIZ);
                }
                TextView textView12 = this.c;
                if (textView12 != null) {
                    textView12.setTypeface(Typeface.defaultFromStyle(1));
                }
                ImageView imageView2 = this.d;
                if (imageView2 != null) {
                    imageView2.setColorFilter(R.color.__res_0x7f060a7c);
                }
                new C622230OLy("livesdk_influence_entrance_show", BaseParamsKt.orEmpty(c622090OLk)).LJII(null);
            } else {
                TextView textView13 = this.b;
                if (textView13 != null) {
                    textView13.setVisibility(8);
                }
                TextView textView14 = this.c;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                }
                ImageView imageView3 = this.d;
                if (imageView3 != null) {
                    C625010OWq c625010OWq2 = C624970OWm.LIZ.LIZ;
                    if (c625010OWq2 == null || (boolLIZ = c625010OWq2.LIZ()) == null || boolLIZ.booleanValue()) {
                        i3 = 0;
                    }
                    imageView3.setVisibility(i3);
                }
                TextView textView15 = this.e;
                if (textView15 != null) {
                    textView15.setVisibility(0);
                }
                TextView textView16 = this.e;
                if (textView16 != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    textView16.setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f06196d));
                }
                TextView textView17 = this.e;
                if (textView17 != null) {
                    textView17.setTypeface(Typeface.defaultFromStyle(1));
                }
            }
            C321390Cc2.LIZIZ(this, null, "bind_key_live_promotion_list", new ALambdaS92S0400000_14(this, (IronListHeaderReputationLayout) map, (Map<String, String>) c0oiq, (C0OIQ) c622090OLk, (C622090OLk) 1));
            C621410OIu.LIZIZ(false, this, map, c0oiq, c622090OLk);
        }
    }
}

package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh;

import X.C0FSC;
import X.C0FSH;
import X.C394300FRh;
import X.C394310FRi;
import X.C394570FSi;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final class AIAddAIDoubleViewHolder extends C0FSC<C394570FSi> {
    public static final C394310FRi f = C394300FRh.LIZ(R.layout.__res_0x7f0d1878, AFLambdaS360S0000000_8.get$arr$(201));
    public final View a;
    public final View b;
    public final TextView c;
    public final View d;
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIAddAIDoubleViewHolder(View item) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.f_d_res_0x7f0a2cc0);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.f_0);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id._1l3_res_0x7f0ab3a5);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.pkp);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.tv_tips);
    }

    @Override // X.C0FSC
    public final void h2(C0FSH c0fsh) {
        float fRoundToInt;
        C394570FSi data = (C394570FSi) c0fsh;
        Intrinsics.checkNotNullParameter(data, "data");
        float fRoundToInt2 = 0.0f;
        if (data.LIZJ) {
            fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.a.setVisibility(8);
        } else {
            this.a.setVisibility(0);
            fRoundToInt = 0.0f;
        }
        if (data.LIZLLL) {
            fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.b.setVisibility(8);
        } else {
            this.b.setVisibility(0);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060114));
        gradientDrawable.setCornerRadii(new float[]{fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt2, fRoundToInt2, fRoundToInt2, fRoundToInt2});
        this.d.setBackground(gradientDrawable);
        this.c.setText(data.LIZIZ);
        if (data.LJ) {
            this.e.setVisibility(8);
            this.c.setTextColor(ImResUtilKt.getColor(R.color.TextPrimary));
            this.c.setCompoundDrawablesWithIntrinsicBounds(R.drawable.im_group_ai_ic_aidouble_add, 0, 0, 0);
        } else {
            this.e.setVisibility(0);
            this.e.setText(CommonExtKt.LJIIJJI(R.string.__res_0x7f114085));
            this.c.setTextColor(ImResUtilKt.getColor(R.color.__res_0x7f060187));
            this.c.setCompoundDrawablesWithIntrinsicBounds(R.drawable.im_group_ai_ic_aidouble_add_disable, 0, 0, 0);
        }
        if (data.LJ) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtensionFunctionsKt.onDebounceClick(500L, itemView, new ALambdaS481S0200000_8(data, this, 76));
        } else {
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            ViewExtensionFunctionsKt.onDebounceClick(500L, itemView2, new ALambdaS892S0100000_8(this, 218));
        }
    }
}

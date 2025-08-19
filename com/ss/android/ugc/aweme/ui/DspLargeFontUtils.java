package com.ss.android.ugc.aweme.ui;

import X.C1900440zRf;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.IDspLargeFontHelper;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import com.ss.android.ugc.aweme.experiment.DspLargeFontAdaptionExp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspLargeFontUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(558));

    public static void LIZJ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        IDspLargeFontHelper iDspLargeFontHelper = (IDspLargeFontHelper) LIZ.getValue();
        if (iDspLargeFontHelper != null) {
            iDspLargeFontHelper.LIZJ(textView, iDspLargeFontHelper.getScale());
        }
    }

    public static void LIZIZ(View view, Float f) {
        float scale;
        Intrinsics.checkNotNullParameter(view, "<this>");
        IDspLargeFontHelper iDspLargeFontHelper = (IDspLargeFontHelper) LIZ.getValue();
        if (iDspLargeFontHelper != null) {
            if (f != null) {
                scale = f.floatValue();
            } else {
                scale = iDspLargeFontHelper.getScale();
            }
            iDspLargeFontHelper.LIZIZ(scale, view);
        }
    }

    public static void LIZ(ViewGroup rootView, LunaComplianceView lunaComplianceView) {
        List<View> children;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (!DspLargeFontAdaptionExp.LIZ()) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pl0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.i12);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.i15);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pl2);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams3.height = -2;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
            layoutParams2.height = -1;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams()) != null) {
            layoutParams.height = -2;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            int iLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070757);
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = -2;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setPadding(0, iLIZLLL, 0, iLIZLLL);
        }
        if (lunaComplianceView != null) {
            float fLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070758);
            LinearLayout linearLayout = lunaComplianceView.i;
            if (linearLayout != null && (children = DitoUIUtils.INSTANCE.getChildren(linearLayout)) != null) {
                ArrayList arrayList = new ArrayList();
                for (View view : children) {
                    if ((view instanceof TextView) && view != null) {
                        arrayList.add(view);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((TextView) it.next()).setTextSize(0, fLIZLLL);
                }
            }
            DmtTextView dmtTextView = lunaComplianceView.c;
            if (dmtTextView != null) {
                dmtTextView.setTextSize(0, fLIZLLL);
            }
        }
    }
}

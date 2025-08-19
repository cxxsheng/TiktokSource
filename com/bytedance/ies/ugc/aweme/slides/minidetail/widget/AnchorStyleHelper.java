package com.bytedance.ies.ugc.aweme.slides.minidetail.widget;

import X.ViewOnLayoutChangeListenerC1071230dsE;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class AnchorStyleHelper {
    public static final ViewOnLayoutChangeListenerC1071230dsE LIZ = new ViewOnLayoutChangeListenerC1071230dsE(new ALambdaS38S0001000_24(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0));
    public static final ViewOnLayoutChangeListenerC1071230dsE LIZIZ = new ViewOnLayoutChangeListenerC1071230dsE(new ALambdaS38S0001000_24(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0));
    public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final ViewOnLayoutChangeListenerC1071230dsE LIZLLL = new ViewOnLayoutChangeListenerC1071230dsE(AFLambdaS382S0000000_24.get$arr$(15));

    public static String LIZJ(Integer num) {
        if (num != null && num.intValue() == 6) {
            return "sticker";
        }
        if (num != null && num.intValue() == 13031) {
            return "shop_store";
        }
        if (num != null && num.intValue() == 4) {
            return "poi";
        }
        return null;
    }

    public static void LIZ(View view, int i) {
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f084bb1);
        }
    }

    public static void LIZIZ(View view, List list, int i, boolean z, Number number) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ((Number) it.next()).intValue());
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            TextView textView = (TextView) it2.next();
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), i));
            if (z) {
                textView.setTypeface(Typeface.defaultFromStyle(0));
            }
            if (number != null) {
                ViewUtilsKt.LJIIIZ(textView, number);
            }
        }
    }
}

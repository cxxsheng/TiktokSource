package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar;

import X.C1072030dtW;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ResIdPreloadUIModule;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class BtmFloatBarUIModule extends ResIdPreloadUIModule {
    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27ee;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ResIdPreloadUIModule
    public final String LJIJ() {
        return "flow_page_nita_view_constraint";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BtmFloatBarUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new BtmFloatBarPresenter();
    }

    public BtmFloatBarUIModule(int i) {
        super(i, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        Context context = view.getContext();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id._2ks_res_0x7f0ab9be), Integer.valueOf(R.id._1y6_res_0x7f0ab5b5), Integer.valueOf(R.id._1yo_res_0x7f0ab5a3), Integer.valueOf(R.id._2_6_res_0x7f0abde6)});
        ArrayList arrayList = new ArrayList();
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ((Number) it.next()).intValue());
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            TextView textView = (TextView) it2.next();
            Intrinsics.checkNotNull(context);
            ViewUtilsKt.LJIIIZ(textView, Integer.valueOf(LargeFontStyleHelper.Attr.LJI(context)));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.syk);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C1072030dtW c1072030dtW = BtmFloatBarPresenter.k;
            Intrinsics.checkNotNull(context);
            ViewUtilsKt.LJIIJ(c1072030dtW.LIZ(context), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ViewExKt.LJ(c1072030dtW.LIZIZ(context), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpt);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof EditText)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (textView2 != null) {
            Intrinsics.checkNotNull(context);
            ViewUtilsKt.LJIIJ(LargeFontStyleHelper.Attr.LJII(context), textView2);
            Intrinsics.checkNotNullParameter(context, "<this>");
            ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView2);
            ViewUtilsKt.LJIIIZ(textView2, Integer.valueOf(LargeFontStyleHelper.Attr.LJIIIIZZ(context)));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tbk);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            Intrinsics.checkNotNull(context);
            Intrinsics.checkNotNullParameter(context, "<this>");
            ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setPadding(LargeFontStyleHelper.Attr.LJFF(context), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getPaddingTop(), LargeFontStyleHelper.Attr.LJFF(context), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getPaddingBottom());
        }
    }
}

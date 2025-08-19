package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment;

import X.C209000kX;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ResIdPreloadUIModule;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FastCommentModule extends ResIdPreloadUIModule {
    public static final /* synthetic */ int b = 0;

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27ef;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FastCommentModule";
    }

    public FastCommentModule() {
        super(R.id.hte, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (C209000kX.LIZ) {
            return new FastCommentPresenter2();
        }
        return new FastCommentPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        Context context = view.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hwk);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof MentionEditText)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            Intrinsics.checkNotNull(context);
            ViewUtilsKt.LJIIIZ(textView, Integer.valueOf(LargeFontStyleHelper.Attr.LJIJJ(context)));
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.iv_image), Integer.valueOf(R.id.a56), Integer.valueOf(R.id.mxm)});
        ArrayList arrayList = new ArrayList();
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ((Number) it.next()).intValue());
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view2 = (View) it2.next();
            Intrinsics.checkNotNull(context);
            int iLJIIZILJ = LargeFontStyleHelper.Attr.LJIIZILJ(context);
            Intrinsics.checkNotNullParameter(view2, "<this>");
            ViewUtilsKt.LJIIJJI(iLJIIZILJ, iLJIIZILJ, view2);
            int iLJIILLIIL = LargeFontStyleHelper.Attr.LJIILLIIL(context);
            view2.setPadding(iLJIILLIIL, iLJIILLIIL, iLJIILLIIL, iLJIILLIIL);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iac);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            Intrinsics.checkNotNull(context);
            ViewExKt.LIZ(LargeFontStyleHelper.Attr.LJIJ(context), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
    }
}

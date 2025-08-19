package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module;

import X.C21620319cc;
import X.C2172908Wm;
import X.C863260Xmz;
import X.C863560XnT;
import X.C901003Xh;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchDoubleColumnAuthorUIFixExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerCardAuthorNameModule extends SearchBaseUIModule {
    public final C863560XnT i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StaggerCardAuthorNameModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C863260Xmz(this.i));
        return qGroupPresenter;
    }

    public StaggerCardAuthorNameModule(C863560XnT c863560XnT) {
        super(null, R.id.a_9_res_0x7f0a0cbd, null, null, 13);
        this.i = c863560XnT;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        if (Build.VERSION.SDK_INT >= 28 && SearchDoubleColumnAuthorUIFixExp.LIZIZ) {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._w_res_0x7f0a0691);
            if (textView2 != null) {
                textView2.setFallbackLineSpacing(false);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12h_res_0x7f0ab63c);
            if (textView3 != null) {
                textView3.setFallbackLineSpacing(false);
            }
        }
        if (SearchLargeFontModelAB.LIZ() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12h_res_0x7f0ab63c)) != null) {
            int i = C2172908Wm.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1 && i != 2) {
                return;
            }
            textView.setTextSize(0, textView.getContext().getResources().getDimension(R.dimen.__res_0x7f07029b));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d31d6);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.gravity = 16;
        viewLJIIZILJ.setPadding((int) C901003Xh.LIZ(4.0f), 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams);
        return viewLJIIZILJ;
    }
}

package com.ss.android.ugc.aweme.base.module.selection.bottom;

import X.C21629519e6;
import X.C850710XIs;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SelectionBottomPublishTimeModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SelectionBottomPublishTimeModule";
    }

    public SelectionBottomPublishTimeModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        SearchBasePresenter searchBasePresenter = new SearchBasePresenter() { // from class: X.0XmO
            public TextView i;

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                ShortAnswer shortAnswerLIZLLL;
                TextView textView;
                Intrinsics.checkNotNullParameter(model, "model");
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.u69);
                this.i = textView2;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                Aweme aweme = model.f8617m;
                if (aweme != null && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
                    String strLIZ = C915950Zpm.LIZ(aweme.getCreateTime() * 1000);
                    TextView textView3 = this.i;
                    if (textView3 != null) {
                        textView3.setText(strLIZ);
                    }
                    TextView textView4 = this.i;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                    }
                    if (GeneralSearchVideoPlayerNative.LIZ() && (textView = this.i) != null) {
                        textView.setTypeface(Typeface.defaultFromStyle(1));
                    }
                }
            }
        };
        LJJ(searchBasePresenter);
        qGroupPresenter2.add(searchBasePresenter);
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        ShortAnswer shortAnswerLIZLLL;
        if (qModel == null) {
            return 0;
        }
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && !C21629519e6.LJJJIL(aweme) && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3114);
        ViewGroup.LayoutParams layoutParams2 = viewLJIIZILJ.getLayoutParams();
        if (!(layoutParams2 instanceof RelativeLayout.LayoutParams) || (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) == null) {
            layoutParams = new RelativeLayout.LayoutParams(viewLJIIZILJ.getLayoutParams());
        }
        layoutParams.addRule(8, R.id.oe4);
        layoutParams.addRule(2, R.id.rd1);
        layoutParams.addRule(1, R.id.b4p);
        layoutParams.bottomMargin = (int) C850710XIs.LIZIZ(10);
        layoutParams.leftMargin = (int) C850710XIs.LIZIZ(6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams);
        return viewLJIIZILJ;
    }
}

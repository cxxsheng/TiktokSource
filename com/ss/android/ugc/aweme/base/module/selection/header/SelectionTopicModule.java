package com.ss.android.ugc.aweme.base.module.selection.header;

import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class SelectionTopicModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SelectionTopicModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        SearchBasePresenter searchBasePresenter = new SearchBasePresenter() { // from class: X.0XlP
            public TextView i;

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                ShortAnswer shortAnswerLIZLLL;
                boolean z;
                String keyword;
                String contentText;
                ShortAnswer.SaPrefix saPrefix;
                Intrinsics.checkNotNullParameter(model, "model");
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xql);
                this.i = textView;
                if (textView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS58S0100000_21(this, 83));
                }
                Aweme aweme = model.f8617m;
                String str = null;
                if (aweme != null) {
                    shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme);
                } else {
                    shortAnswerLIZLLL = null;
                }
                if (shortAnswerLIZLLL == null || shortAnswerLIZLLL.getDisplayType() != 1 || ((saPrefix = shortAnswerLIZLLL.getSaPrefix()) != null && saPrefix.getIconUrl().length() == 0 && saPrefix.getText().length() == 0)) {
                    z = true;
                } else {
                    z = false;
                }
                SearchResultParam searchResultParamLJ = model.LJ();
                if (searchResultParamLJ != null) {
                    keyword = searchResultParamLJ.getKeyword();
                } else {
                    keyword = null;
                }
                if (z) {
                    TextView textView2 = this.i;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (shortAnswerLIZLLL != null && (contentText = shortAnswerLIZLLL.getContentText()) != null) {
                    str = contentText.length() == 0 ? keyword : contentText;
                }
                TextView textView3 = this.i;
                if (textView3 != null) {
                    textView3.setText(str);
                }
                TextView textView4 = this.i;
                if (textView4 == null) {
                    return;
                }
                textView4.setVisibility(0);
            }
        };
        LJJ(searchBasePresenter);
        qGroupPresenter2.add(searchBasePresenter);
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionTopicModule(View rootView) {
        super(rootView, 0, null, null, 14);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        ShortAnswer shortAnswerLIZLLL;
        ShortAnswer.SaPrefix saPrefix;
        if (qModel == null) {
            return 0;
        }
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1 && ((saPrefix = shortAnswerLIZLLL.getSaPrefix()) == null || saPrefix.getIconUrl().length() != 0 || saPrefix.getText().length() != 0)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d31c7);
        ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            float f = 16;
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return viewLJIIZILJ;
    }
}

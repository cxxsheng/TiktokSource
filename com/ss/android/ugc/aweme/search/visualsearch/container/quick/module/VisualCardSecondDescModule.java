package com.ss.android.ugc.aweme.search.visualsearch.container.quick.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchSingleImage;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VisualCardSecondDescModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VisualCardSecondDescModule";
    }

    public VisualCardSecondDescModule() {
        super(R.id.xj8);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new SearchCardBasePresenter() { // from class: X.0Xlq
            @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
            public final void Y(SearchCardStaggerModel model) {
                SearchSingleImage searchSingleImage;
                Intrinsics.checkNotNullParameter(model, "model");
                Aweme aweme = model.f8617m;
                if (aweme != null && (searchSingleImage = aweme.singleImage) != null) {
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xj7);
                    String source = searchSingleImage.getSource();
                    if (source != null) {
                        textView.setText(source);
                    }
                }
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d322b, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return new View(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

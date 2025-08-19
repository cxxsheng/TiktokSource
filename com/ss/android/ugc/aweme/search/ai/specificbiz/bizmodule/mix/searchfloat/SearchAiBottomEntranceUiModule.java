package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiBottomEntranceUiModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchAiBottomEntranceUiModule";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchAiBottomEntranceUiModule() {
        super(null, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 14);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new SearchAiBottomEntrancePresenter());
        qGroupPresenter2.add(new SearchAiBottomClickPresenter());
        qGroupPresenter2.add(new SearchAiBottomAnimatePresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d31c3);
    }
}

package com.ss.android.ugc.aweme.search.entrance.sidebar.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.bottom.SearchAiSlideBarBottomUiModule;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.input.SearchAiSlideBarInputUiModule;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.title.SearchAiSlideBarTitleUiModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAiSideBarRootModule extends QUIModule {
    public final ViewGroup a;
    public final List<QUIModule> b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchAiSideBarRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new SearchAiSlideBarTitleUiModule(), new SearchAiSlideBarInputUiModule(), new SearchAiSlideBarBottomUiModule(this.b));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiSideBarRootModule(List btnModules, ViewGroup rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(btnModules, "btnModules");
        this.a = rootView;
        this.b = btnModules;
    }
}

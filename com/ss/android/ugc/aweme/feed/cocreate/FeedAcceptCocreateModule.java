package com.ss.android.ugc.aweme.feed.cocreate;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cocreate.experiment.CoCreateHigherPriorityPageListSettings;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes13.dex */
public final class FeedAcceptCocreateModule extends FeedBottomActionClientModule {
    public final String c;
    public final FeedAcceptCocreatePresenter d;

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 16;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d087c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAcceptCocreateModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.d;
    }

    public FeedAcceptCocreateModule() {
        this(null);
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        String[] strArr = CoCreateHigherPriorityPageListSettings.LIZ;
        if (CollectionsKt___CollectionsKt.contains((List) CoCreateHigherPriorityPageListSettings.LIZIZ.getValue(), this.c)) {
            return 150000;
        }
        return 86000;
    }

    public FeedAcceptCocreateModule(String str) {
        this.c = str;
        this.d = new FeedAcceptCocreatePresenter(null);
    }
}

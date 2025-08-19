package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module;

import X.C098S;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.bottom.DPPBottomAreaPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.bottom.DPPBottomCommentPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.bottom.DPPBottomSharePresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPC2FeedBottomActionModule extends DetailPagePanelAbsModule {
    public final boolean b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPC2FeedBottomActionModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return (List) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (this.b) {
            qGroupPresenter2.add(new DPPBottomCommentPresenter());
            qGroupPresenter2.add(new DPPBottomAreaPresenter());
        }
        qGroupPresenter2.add(new DPPBottomSharePresenter(this.b));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C098S.LIZ(Boolean.valueOf(params.f9845m))) {
            return 0;
        }
        return 8;
    }

    public DPPC2FeedBottomActionModule(int i, boolean z) {
        super(i);
        this.b = z;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 272));
    }
}

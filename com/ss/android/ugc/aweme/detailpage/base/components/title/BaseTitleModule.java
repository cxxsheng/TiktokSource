package com.ss.android.ugc.aweme.detailpage.base.components.title;

import X.AbstractC2239808jJ;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule;
import com.ss.android.ugc.aweme.detailpage.base.components.collect.CollectIconModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes22.dex */
public class BaseTitleModule extends BaseDetailModule {
    @Override // com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule
    public final int LJIJJLI() {
        return R.layout.__res_0x7f0d0b03;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BaseTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule
    public final AbstractC2239808jJ LJIJ() {
        return new BaseTitlePresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new CollectIconModule(0));
    }

    public BaseTitleModule(int i) {
        super(R.id.i8h, null);
    }
}

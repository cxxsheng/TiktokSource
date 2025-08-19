package com.ss.android.ugc.aweme.search.visualsearch.module;

import X.C0ZHL;
import X.C850703Dy;
import X.C897930Z4i;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VisualDeleteEcomLoadMoreModule extends BaseModule {
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        NextLiveData<Boolean> nextLiveDataIsHistoricalRecord;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        SearchData searchDataLJII = C897930Z4i.LJII(moduleContext);
        if (searchDataLJII != null && (nextLiveDataIsHistoricalRecord = searchDataLJII.isHistoricalRecord()) != null) {
            nextLiveDataIsHistoricalRecord.observe(moduleContext.LIZIZ, new C850703Dy(new ALambdaS905S0100000_21(this, 214)));
        }
    }
}

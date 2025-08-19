package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C1349370l6q;
import X.C16ZJ;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DPPAnchorModuleV2 extends DetailPagePanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPAnchorModuleV2";
    }

    public DPPAnchorModuleV2() {
        super(R.id.gf8);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1349370l6q.LIZLLL().LJFF());
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Fragment fragment = params.fragment;
        if (fragment != null && fragment.getContext() != null && C16ZJ.LIZJ(params.getAweme())) {
            return 0;
        }
        return 8;
    }
}

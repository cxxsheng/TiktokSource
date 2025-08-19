package com.bytedance.android.shopping.visualsearch.view.module;

import X.C1E3I;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VisualSearchResultGroupModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VisualSearchResultGroupModule";
    }

    public VisualSearchResultGroupModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C1E3I(fragment);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0f37, viewGroup, false);
    }
}

package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MultiCoinFeedTabRootUIModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MultiCoinFeedTabRootUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new QFragmentPresenter(fragment) { // from class: X.0NI5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                }

                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                public final void onBind(QModel qModel) {
                    getQContext().vmOfFragment(C594740NEf.class);
                }
            };
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MultiCoinFeedFragmentUIModule());
        arrayList.add(new MultiCoinFeedMarketingModule());
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCoinFeedTabRootUIModule(View rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}

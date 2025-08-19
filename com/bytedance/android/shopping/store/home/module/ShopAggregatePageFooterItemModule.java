package com.bytedance.android.shopping.store.home.module;

import X.C0NNK;
import X.C0NNM;
import X.C0NNN;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopAggregatePageFooterItemModule extends QUIModule {
    public final View a;
    public final RecyclerView b;
    public final boolean c;
    public final boolean d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ShopAggregatePageFooterItemModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            if (this.c) {
                return new C0NNM(fragment);
            }
            if (this.d) {
                return new C0NNK(fragment);
            }
            return new C0NNN(fragment, this.b);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopAggregatePageFooterItemModule(View itemView, RecyclerView recyclerView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = itemView;
        this.b = recyclerView;
        this.c = false;
        this.d = true;
    }
}

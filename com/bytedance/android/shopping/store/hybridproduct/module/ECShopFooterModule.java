package com.bytedance.android.shopping.store.hybridproduct.module;

import X.C046P;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopFooterModule extends QUIModule {
    public final C046P a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopFooterModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final C046P c046p = this.a;
        return new QPresenter(c046p) { // from class: X.0NQH
            public final C046P a;

            {
                Intrinsics.checkNotNullParameter(c046p, "dividerView");
                this.a = c046p;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C0NQK c0nqk;
                String str = null;
                if (qModel instanceof C0NQK) {
                    c0nqk = (C0NQK) qModel;
                } else {
                    c0nqk = null;
                }
                TextView textView = this.a.getTextView();
                if (c0nqk != null) {
                    str = c0nqk.a;
                }
                textView.setText(str);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopFooterModule(C046P dividerView) {
        super(-1);
        Intrinsics.checkNotNullParameter(dividerView, "dividerView");
        this.a = dividerView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}

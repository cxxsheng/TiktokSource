package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode;

import X.C818150VwQ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CleanModeMustBindModule extends QUIModule {
    public final View a;
    public final CleanModePresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CleanModeMustBindModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final CleanModePresenter cleanModePresenter = this.b;
        return new C818150VwQ(cleanModePresenter) { // from class: X.0Vt4
            public final CleanModePresenter a;

            {
                this.a = cleanModePresenter;
            }

            @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustBind(QModel qModel, QUIManager qUIManager) {
                super.mustBind(qModel, qUIManager);
                CleanModePresenter cleanModePresenter2 = this.a;
                if (cleanModePresenter2 != null) {
                    cleanModePresenter2.mustBind(qModel, qUIManager);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanModeMustBindModule(CleanModePresenter cleanModePresenter, View root) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
        this.b = cleanModePresenter;
    }
}

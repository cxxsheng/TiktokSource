package com.bytedance.android.livesdk.livecommerce.iron.listheader;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.livesdk.livecommerce.iron.ui.top.ECPromotionListHeaderLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class IronListHeaderModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IronListHeaderModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0OXt
            public ECPromotionListHeaderLayout a;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C0OJ6 c0oj6;
                C0OJ7 c0oj7LJ;
                ECPromotionListHeaderLayout eCPromotionListHeaderLayout;
                this.a = (ECPromotionListHeaderLayout) getQuery().find(R.id.oyf).view();
                C0OJ7 c0oj7LJ2 = null;
                if (qModel instanceof C0OJ6) {
                    c0oj6 = (C0OJ6) qModel;
                } else {
                    c0oj6 = null;
                }
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null) {
                    View view = getQuery().view();
                    if (c0oj6 != null) {
                        c0oj7LJ2 = c0oj6.LJ();
                    }
                    eCLocalService.injectUIInfo(view, c0oj7LJ2);
                }
                View view2 = getQuery().view();
                Intrinsics.checkNotNullParameter(view2, "view");
                C0D23.LIZ.getClass();
                if (C0D23.LIZ().LJII()) {
                    C2346221Gm1.LIZIZ(view2);
                }
                if (c0oj6 != null && (c0oj7LJ = c0oj6.LJ()) != null && (eCPromotionListHeaderLayout = this.a) != null) {
                    eCPromotionListHeaderLayout.D1(c0oj7LJ, c0oj6);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IronListHeaderModule(View rootView) {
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

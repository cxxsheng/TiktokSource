package com.ss.android.ugc.aweme.socialnotice.quick.uimodule.header;

import X.C1364790lVi;
import X.C1387030m5a;
import X.C2241141Cgv;
import X.C2241431ChO;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.header.NoticePageHeaderCompositeTabPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NoticePageHeaderCompositeTabModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "NoticePageHeaderCompositeTabModule";
    }

    public NoticePageHeaderCompositeTabModule() {
        super(R.id.sci);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new NoticePageHeaderCompositeTabPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof C2241141Cgv) {
            return C1387030m5a.LIZ(C2241431ChO.LJFF((C2241141Cgv) qModel));
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1364790lVi c1364790lVi = new C1364790lVi(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1364790lVi, new ViewGroup.MarginLayoutParams(-2, -1));
        return c1364790lVi;
    }
}

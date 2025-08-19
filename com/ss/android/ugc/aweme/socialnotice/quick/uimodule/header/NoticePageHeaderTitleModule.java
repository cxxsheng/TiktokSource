package com.ss.android.ugc.aweme.socialnotice.quick.uimodule.header;

import X.C1387030m5a;
import X.C2241141Cgv;
import X.C2241431ChO;
import X.C2242041CiN;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NoticePageHeaderTitleModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "NoticePageHeaderTitleModule";
    }

    public NoticePageHeaderTitleModule() {
        super(R.id.sci);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C2242041CiN();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        boolean z;
        if (qModel instanceof C2241141Cgv) {
            C2241141Cgv c2241141Cgv = (C2241141Cgv) qModel;
            if (!C2241431ChO.LJII(c2241141Cgv) && !C2241431ChO.LJI(c2241141Cgv) && !C2241431ChO.LJIIIIZZ(c2241141Cgv)) {
                z = false;
            } else {
                z = true;
            }
            return C1387030m5a.LIZ(z);
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0545, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

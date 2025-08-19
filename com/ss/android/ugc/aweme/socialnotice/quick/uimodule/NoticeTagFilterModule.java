package com.ss.android.ugc.aweme.socialnotice.quick.uimodule;

import X.C1387030m5a;
import X.C2241141Cgv;
import X.C2241431ChO;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeTagFilterPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NoticeTagFilterModule extends QUIModule {
    public final int a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "NoticeTagFilterModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new NoticeTagFilterPresenter();
    }

    public NoticeTagFilterModule() {
        super(-1, null);
        this.a = R.id.zxo;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof C2241141Cgv)) {
            return 8;
        }
        C2241141Cgv c2241141Cgv = (C2241141Cgv) qModel;
        boolean z = false;
        if (C2241431ChO.LJI(c2241141Cgv) && (C2241431ChO.LIZ(c2241141Cgv) == 3 || C2241431ChO.LIZ(c2241141Cgv) == 8)) {
            z = true;
        }
        return C1387030m5a.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.a)) == null) {
            return new Space(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}

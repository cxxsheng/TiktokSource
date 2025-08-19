package com.ss.android.ugc.aweme.socialnotice.quick.uimodule;

import X.C1387030m5a;
import X.C2241141Cgv;
import X.C2241431ChO;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeUnreadBubblePresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NoticeUnreadBubbleModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "NoticeUnreadBubbleModule";
    }

    public NoticeUnreadBubbleModule() {
        super(R.id._3ua_res_0x7f0ac192);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new NoticeUnreadBubblePresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        boolean z;
        if (!(qModel instanceof C2241141Cgv)) {
            return 8;
        }
        C2241141Cgv c2241141Cgv = (C2241141Cgv) qModel;
        if (C2241431ChO.LIZ(c2241141Cgv) == 66) {
            return 8;
        }
        if (!C2241431ChO.LJII(c2241141Cgv) && !C2241431ChO.LJFF(c2241141Cgv) && !C2241431ChO.LJIIIIZZ(c2241141Cgv)) {
            z = false;
        } else {
            z = true;
        }
        return C1387030m5a.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0548, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

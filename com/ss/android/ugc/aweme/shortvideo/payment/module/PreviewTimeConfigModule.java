package com.ss.android.ugc.aweme.shortvideo.payment.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewTimeConfigPresenter;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewTimeConfigPresenterV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PreviewTimeConfigModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PreviewTimeConfigModule";
    }

    public PreviewTimeConfigModule() {
        super(R.id._0i1_res_0x7f0aacd1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (PreviewTimeConfigStyle.LIZ()) {
            Fragment fragment = getUiManager().getFragment();
            Intrinsics.checkNotNull(fragment);
            return new PreviewTimeConfigPresenterV2(fragment);
        }
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        return new PreviewTimeConfigPresenter(fragment2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (PreviewTimeConfigStyle.LIZ()) {
            i = R.layout.__res_0x7f0d2083;
        } else {
            i = R.layout.__res_0x7f0d2082;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

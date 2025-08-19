package com.ss.android.ugc.aweme.shortvideo.payment.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PlayIconPresenter;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PlayTimePresenter;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewSeekBarPresenter;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewSlideSeekBarPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class VideoPreviewControlModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VideoPreviewControlModule";
    }

    public VideoPreviewControlModule() {
        super(R.id.n_d);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        qGroupPresenter2.add(new PlayIconPresenter(fragment));
        if (PreviewTimeConfigStyle.LIZ()) {
            Fragment fragment2 = getUiManager().getFragment();
            Intrinsics.checkNotNull(fragment2);
            qGroupPresenter2.add(new PreviewSlideSeekBarPresenter(fragment2));
        } else {
            Fragment fragment3 = getUiManager().getFragment();
            Intrinsics.checkNotNull(fragment3);
            qGroupPresenter2.add(new PreviewSeekBarPresenter(fragment3));
        }
        Fragment fragment4 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment4);
        qGroupPresenter2.add(new PlayTimePresenter(fragment4));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (PreviewTimeConfigStyle.LIZ()) {
            i = R.layout.__res_0x7f0d2081;
        } else {
            i = R.layout.__res_0x7f0d2080;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

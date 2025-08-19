package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.browse;

import X.C1401260mSX;
import X.C21629519e6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentBottomBarBrowseModule extends QUIModule {
    public final QIPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MomentBottomBarBrowseModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null) {
            return 8;
        }
        C1401260mSX c1401260mSX = C1401260mSX.LIZ;
        Aweme aweme = videoItemParams.getAweme();
        c1401260mSX.getClass();
        if (C1401260mSX.LIZJ(aweme) || !C21629519e6.LJJJJLL(videoItemParams.getAweme())) {
            return 8;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentBottomBarBrowseModule(int i, MomentBottomBarBrowsePresenter mPresenter) {
        super(i);
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        this.a = mPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0ff2, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

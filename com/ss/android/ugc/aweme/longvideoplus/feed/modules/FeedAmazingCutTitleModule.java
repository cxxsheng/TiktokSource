package com.ss.android.ugc.aweme.longvideoplus.feed.modules;

import X.C1695730u7U;
import X.C2299308su;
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
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedAmazingCutTitleModule extends QUIModule {
    public final C2299308su a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAmazingCutTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public FeedAmazingCutTitleModule(int i) {
        super(i);
        this.a = new C2299308su();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        String str;
        if (qModel == null || !(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null) {
            return 8;
        }
        ILongVideoPlusService.LIZ.getClass();
        if (!ILongVideoPlusService.Companion.LIZ().LJJ(videoItemParams.getAweme()) || !C1695730u7U.LJJIII(videoItemParams.getAweme()) || (aweme = videoItemParams.getAweme()) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (lVideoHighLight = lVideoBriefStruct.highLightInfo) == null || (str = lVideoHighLight.highlightTitle) == null || !StringExtKt.isNotNullOrEmpty(str)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d22c9, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

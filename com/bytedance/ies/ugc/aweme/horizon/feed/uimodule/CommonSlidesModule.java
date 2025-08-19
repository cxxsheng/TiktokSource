package com.bytedance.ies.ugc.aweme.horizon.feed.uimodule;

import X.C1093580eSH;
import X.C1653960t27;
import X.C1656640t6R;
import X.C1656670t6U;
import X.C1656770t6e;
import X.InterfaceC1673860tYD;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.FeedPhotosIndexViewPresenter;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoColdLaunchAB;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommonSlidesModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommonSlidesModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new CommonPhotosInitPresenter(this.a));
        if (PhotoColdLaunchAB.LIZ().getPreloadBitmapBindCnt() > 0) {
            qGroupPresenter2.add(new C1656770t6e());
        }
        qGroupPresenter2.add(new FeedPhotosIndexViewPresenter());
        qGroupPresenter2.add(new C1656640t6R());
        qGroupPresenter2.add(new C1656670t6U());
        qGroupPresenter2.add(new C1653960t27());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        String eventType = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        InterfaceC1673860tYD interfaceC1673860tYDLIZIZ = C1093580eSH.LIZIZ.LIZIZ();
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
            eventType = videoItemParams.getEventType();
        } else {
            aweme = null;
        }
        if (interfaceC1673860tYDLIZIZ.LJIIIIZZ(aweme, eventType)) {
            return 8;
        }
        return super.visibility(qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSlidesModule(String eventType, View holderRootView) {
        super(R.id.yk4);
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = holderRootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d353a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.uimodule;

import X.C1671100tTl;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.presenter.FeedCastInnerUIPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerEnableExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedCastUIModule extends QUIModule {
    public final String a;
    public final View b;
    public final View c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedCastUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (CastInnerEnableExperiment.LIZ()) {
            if (Intrinsics.areEqual(this.a, "screencast_inner_list")) {
                return new FeedCastInnerUIPresenter(this.c);
            }
            return null;
        }
        return new C1671100tTl(this.b, this.c);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof VideoItemParams)) {
            qModel = null;
        }
        if (qModel == null || XrtcProxyServiceImpl.LJJIJ().LJIIJJI() || XrtcProxyServiceImpl.LJJIJ().isInAvCall()) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ifn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCastUIModule(String eventType, View rootContainerView, View containerView) {
        super(R.id.ifo);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(rootContainerView, "rootContainerView");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.a = eventType;
        this.b = rootContainerView;
        this.c = containerView;
    }
}

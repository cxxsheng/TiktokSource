package com.ss.android.ugc.aweme.feed.search_article.uimodule;

import X.C21629519e6;
import X.C818150VwQ;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedLongArticleDetailModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLongArticleDetailModule";
    }

    public FeedLongArticleDetailModule() {
        super(R.id.p12);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C818150VwQ() { // from class: X.03XE
            @Override // X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
                VideoItemParams videoItemParams;
                super.onBindSafe(qModel);
                if (qModel instanceof VideoItemParams) {
                    videoItemParams = (VideoItemParams) qModel;
                } else {
                    videoItemParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS37S0200000_24(videoItemParams, this, 39));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null || !(qModel instanceof VideoItemParams) || !C21629519e6.LJJIJL(((VideoItemParams) qModel).getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getComponent(new X2CItemFeed())).getView(context, R.layout.__res_0x7f0d092a);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}

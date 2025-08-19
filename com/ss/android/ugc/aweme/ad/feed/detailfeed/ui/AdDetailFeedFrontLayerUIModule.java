package com.ss.android.ugc.aweme.ad.feed.detailfeed.ui;

import X.C19OW;
import X.C19OY;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.ui.DrawAdV2PendantPresenter;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AdDetailFeedFrontLayerUIModule extends DetailFeedQUIModule<AdDetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AdDetailFeedFrontLayerUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        String scene;
        QIPresenter c19oy;
        AdDetailFeedRewardModel adDetailFeedRewardModel = LJIIZILJ().getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel != null && adDetailFeedRewardModel.isV2()) {
            c19oy = new DrawAdV2PendantPresenter(this.a);
        } else {
            AdDetailFeedRewardModel adDetailFeedRewardModel2 = LJIIZILJ().getAdDetailFeedRewardModel();
            if (adDetailFeedRewardModel2 != null) {
                scene = adDetailFeedRewardModel2.getScene();
            } else {
                scene = null;
            }
            if (Intrinsics.areEqual(scene, "lite_game_draw")) {
                c19oy = new C19OW(this.a);
            } else {
                c19oy = new C19OY(this.a);
            }
        }
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new AdDetailFeedGuidePresenter(this.a));
        qGroupPresenter.add(new AdDetailFeedTipsPresenter(this.a));
        qGroupPresenter.add(c19oy);
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdDetailFeedFrontLayerUIModule(int i, IDetailFeedContext<AdDetailFeedParam> detailFeedContext) {
        super(i, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setId(R.id.y2);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedFrontLayerUIModule.onCreateView()");
        return frameLayout;
    }
}

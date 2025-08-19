package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedPlayerModule extends FeedBasicModeModule {
    public final FeedPlayerPresenter a = new FeedPlayerPresenter();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPlayerModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        view.setId(R.id.ep__res_0x7f0a22f3);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule.onCreateView()");
        return view;
    }
}

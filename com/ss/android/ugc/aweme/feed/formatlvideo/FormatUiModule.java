package com.ss.android.ugc.aweme.feed.formatlvideo;

import X.C815100VrV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.formatlvideo.module.FormatFeedCoverInfoModule;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.ActivityResultPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatBackgroundPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatHighLightPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FormatUiModule extends QUIModule {
    public final View a;
    public final View b;
    public final FeedPlayerModule c;
    public final QGroupPresenter d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FormatUiModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FormatFeedCoverInfoModule());
        arrayList.add(new FeedCoverModule(this.b, R.id.x_l_res_0x7f0a9eb5));
        arrayList.add(this.c);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatUiModule(View rootView, View quickRoot, FeedPlayerModule playerModule) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(playerModule, "playerModule");
        this.a = rootView;
        this.b = quickRoot;
        this.c = playerModule;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new ViewHolderAdaptationPresenter(quickRoot));
        qGroupPresenter.add(new C815100VrV());
        qGroupPresenter.add(new FormatBackgroundPresenter(rootView));
        qGroupPresenter.add(new FormatHighLightPresenter());
        qGroupPresenter.add(new ActivityResultPresenter());
        this.d = qGroupPresenter;
    }
}

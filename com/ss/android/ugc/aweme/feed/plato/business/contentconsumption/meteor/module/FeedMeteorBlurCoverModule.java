package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.module;

import X.C2221208gJ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedMeteorBlurCoverModule extends QUIModule {
    public static final /* synthetic */ int b = 0;
    public final C2221208gJ a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedMeteorBlurCoverModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public FeedMeteorBlurCoverModule() {
        super(R.id.qth);
        this.a = new C2221208gJ();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Aweme aweme;
        if ((qModel instanceof VideoItemParams) && (aweme = ((VideoItemParams) qModel).getAweme()) != null && aweme.isMeteor()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d08ae);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}

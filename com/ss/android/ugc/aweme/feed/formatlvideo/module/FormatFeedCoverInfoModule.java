package com.ss.android.ugc.aweme.feed.formatlvideo.module;

import X.C1348700l5l;
import X.C2379009Dt;
import X.C2379309Dw;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.modules.VideoPayInfoModule;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.TopPicPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FormatFeedCoverInfoModule extends QUIModule {
    public final QGroupPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FormatFeedCoverInfoModule";
    }

    public FormatFeedCoverInfoModule() {
        super(R.id.jgx);
        this.a = new QGroupPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        this.a.add(R.id.dvi, new C2379009Dt());
        this.a.add(R.id.v_6_res_0x7f0a9224, new TopPicPresenter());
        this.a.add(R.id.v_v_res_0x7f0a9219, new C2379309Dw());
        this.a.add(R.id._1k__res_0x7f0ab386, new C1348700l5l() { // from class: X.09Du
            @Override // X.C1348700l5l
            public final void LJJIL(View view, VideoItemParams videoItemParams) {
                this.g = videoItemParams;
                getQuery().LJJ(new ALambdaS835S0100000_4(this, 247));
            }
        });
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new FormatFeedTitleModule(), new FormatFeedEntranceModule(), new VideoPayInfoModule(), new FormatFeedTipModule());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d094c);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}

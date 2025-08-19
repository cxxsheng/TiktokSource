package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.module;

import X.C1230350i0s;
import X.C819040Vxr;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewVideoPlayer;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.viewpage2.ClickDescFeedLayerViewPagerGuidePresenter;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ClickDescFeedLayerMaskSingleRootModule extends FeedEntryModule {
    public final FloatViewVideoPlayer b;

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "layer_mask_view_pager";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ClickDescFeedLayerMaskSingleRootModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 0;
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.LAYER_MASK_VIEW_PAGER;
    }

    public ClickDescFeedLayerMaskSingleRootModule() {
        this(-1, "", null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            qGroupPresenter.add(new C1230350i0s(fragment, this.b));
            qGroupPresenter.add(new ClickDescFeedLayerViewPagerGuidePresenter(fragment));
        }
        return qGroupPresenter;
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return C819040Vxr.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0810, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickDescFeedLayerMaskSingleRootModule(int i, String eventType, FloatViewVideoPlayer floatViewVideoPlayer) {
        super(i);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.b = floatViewVideoPlayer;
    }
}

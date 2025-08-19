package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.module.bottombar;

import X.AbstractC1321290kNY;
import X.C21571619Nn;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomXiGuaRelativeVideoModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.RelatedVideoStruct;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedLayerMaskBottomXiGuaRelativeVideoModule extends FeedBottomXiGuaRelativeVideoModule {
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "layer_mask_bar_group";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLayerMaskBottomXiGuaRelativeVideoModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final QUIModuleBusinessScene LJIJ() {
        return QUIModuleBusinessScene.FEED_LAYER_MASK;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomXiGuaRelativeVideoModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(super.presenter());
        qGroupPresenter.add(new AbstractC1321290kNY() { // from class: X.19NA
            @Override // X.AbstractC1321290kNY
            public final String LJJJJLL() {
                return "去西瓜视频";
            }

            @Override // X.AbstractC1321290kNY
            public final int LJJJJZ() {
                return R.drawable.__res_0x7f081581;
            }

            @Override // X.AbstractC1321290kNY
            public final String LJJJJLI() {
                return BottomBarName.RELATED_XIGUA.getNameValue();
            }

            @Override // X.AbstractC1321290kNY
            public final Integer LJJJLL() {
                return 2;
            }

            @Override // X.AbstractC1321290kNY
            public final Integer LJJLI() {
                return 14;
            }

            @Override // X.AbstractC1321290kNY
            public final boolean LJJLIIIJ() {
                RelatedVideoStruct relatedVideoStruct;
                FeedBottomXiGuaRelativeVideoPresenter.Companion companion = FeedBottomXiGuaRelativeVideoPresenter.x;
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                XiguaRelatedBarStruct xiguaRelatedBarStruct = null;
                if (awemeLJJIJLIJ != null) {
                    relatedVideoStruct = awemeLJJIJLIJ.relatedVideo;
                } else {
                    relatedVideoStruct = null;
                }
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    xiguaRelatedBarStruct = awemeLJJIJLIJ2.xiguaRelatedBar;
                }
                companion.getClass();
                return FeedBottomXiGuaRelativeVideoPresenter.Companion.LIZLLL(relatedVideoStruct, xiguaRelatedBarStruct);
            }

            @Override // X.AbstractC1321290kNY
            public final void LJJLIIIJILLIZJL(EventMapBuilder eventMapBuilder) {
                Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
                eventMapBuilder.appendParam("show_from", "title_toast");
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0912, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        C21571619Nn c21571619Nn = new C21571619Nn(context, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, BottomBarName.RELATED_XIGUA);
        c21571619Nn.LIZIZ();
        return c21571619Nn.LIZ();
    }
}

package com.ss.android.ugc.aweme.hotspot.quick.uimodule;

import X.C1319820kLB;
import Y.AObjectS151S0100000_13;
import Y.AObjectS165S0100000_28;
import Y.AObjectS83S0200000_28;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DefaultFeedBottomModuleWrapper;
import com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotCurShowSpotPresenter;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailPageTypePresenter;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailScrollListPresenter;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotSwitchWithRefreshPresenter;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderLeftAdapterExp;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotDetailPageRootModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HotSpotDetailPageRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QGroupPresenter() { // from class: X.0kL4
            {
                add(new C1319910kLK());
                add(new C1319740kL3());
                add(new C1319470kKc());
                add(new C1320340kM1());
                add(new C1320330kM0());
                add(new HotSpotDetailPageTypePresenter());
                add(new AbstractC1319510kKg() { // from class: X.0kL2
                    @Override // X.AbstractC1319510kKg
                    public final void U(C1319820kLB hotSpotDetailPageContext) {
                        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
                        hotSpotDetailPageContext.i.j.observe(hotSpotDetailPageContext.a, new AObjectS165S0100000_28(hotSpotDetailPageContext, 75));
                        hotSpotDetailPageContext.h.b.observe(hotSpotDetailPageContext.a, new AObjectS165S0100000_28(hotSpotDetailPageContext, 76));
                        CleanModeExecutor.INSTANCE.observeHolderClean(hotSpotDetailPageContext.a, hotSpotDetailPageContext.c.getEventType(), new AObjectS151S0100000_13(hotSpotDetailPageContext, 48));
                    }
                });
                add(new HotSpotSwitchWithRefreshPresenter());
                add(new C1319770kL6());
                add(new C1319760kL5());
                add(new HotSpotCurShowSpotPresenter());
                add(new HotSpotDetailScrollListPresenter());
                add(new AbstractC1319510kKg() { // from class: X.0kKo
                    @Override // X.AbstractC1319510kKg
                    public final void U(C1319820kLB hotSpotDetailPageContext) {
                        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
                        View view = getQuery().find(R.id.back_btn).view();
                        if (hotSpotDetailPageContext.c.isFromHotSearchRanking()) {
                            view.setAlpha(0.0f);
                        }
                        C1319610kKq c1319610kKq = hotSpotDetailPageContext.h;
                        c1319610kKq.b.observe(hotSpotDetailPageContext.a, new AObjectS83S0200000_28(hotSpotDetailPageContext, view, 19));
                        hotSpotDetailPageContext.h.f.observe(hotSpotDetailPageContext.a, new AObjectS83S0200000_28(c1319610kKq, hotSpotDetailPageContext, 20));
                    }
                });
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.f0v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        arrayList.add(new HotSpotDetailTopBgModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ji8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        arrayList.add(new HotSpotDetailHeaderModule((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.kvj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        arrayList.add(new HotSpotVideoNumModule((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yu2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        arrayList.add(new HotSpotDetailBottomCommentModule((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yu2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        arrayList.add(new HotSpotDetailBottomModule((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.kto);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        arrayList.add(new HotSpotDetailArticleModule((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6));
        if (JxVideoHolderLeftAdapterExp.LIZIZ()) {
            IFeedBottomModuleWrapper iFeedBottomModuleWrapperLJIIIIZZ = DefaultFeedBottomModuleWrapper.LJIIIIZZ();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yu2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            arrayList.add(iFeedBottomModuleWrapperLJIIIIZZ.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotDetailPageRootModule(View root, C1319820kLB hotSpotContext) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(hotSpotContext, "hotSpotContext");
        this.a = root;
    }
}

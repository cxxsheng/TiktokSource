package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1693090u3E;
import X.C21629519e6;
import X.C513980Jyz;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelExpandableCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPDanmakuSettingModule extends LongPressPanelAbsModule {
    public LongPressPanelViewModel g;
    public final String h = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS322S0000000_24.get$arr$(412), AFLambdaS322S0000000_24.get$arr$(413));

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPDanmakuSettingModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_DAN_MAKU_SETTING;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        String aid;
        MutableLiveData<Boolean> mutableLiveData;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelExpandableCommonItemView");
        LongPressPanelExpandableCommonItemView longPressPanelExpandableCommonItemView = (LongPressPanelExpandableCommonItemView) view;
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        View view2 = getView();
        if (view2 != null) {
            view2.getContext();
        }
        LJIL();
        String str = this.h;
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!iDanmakuServiceLIZ.J(str, aid)) {
            View view3 = getView();
            if (view3 != null) {
                view3.setVisibility(8);
            }
            longPressPanelExpandableCommonItemView.setDividerVisibility(8);
            longPressPanelExpandableCommonItemView.g2(false);
        } else {
            View view4 = getView();
            if (view4 != null) {
                view4.setVisibility(0);
            }
            longPressPanelExpandableCommonItemView.setDividerVisibility(0);
            longPressPanelExpandableCommonItemView.h2(false);
        }
        LongPressPanelViewModel longPressPanelViewModel = this.g;
        if (longPressPanelViewModel != null && (mutableLiveData = longPressPanelViewModel.j) != null) {
            mutableLiveData.observe(LJIJ().LIZJ(), new C513980Jyz(new ALambdaS908S0100000_24(this, 418)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (iDanmakuServiceLIZ.M()) {
            return 8;
        }
        ICastService companion = ICastService.LIZ.getInstance();
        Aweme aweme = params.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion.LJIIL(aid) || Intrinsics.areEqual(params.b, "search_music") || C21629519e6.LJJLIIIJLLLLLLLZ(params.getAweme())) {
            return 8;
        }
        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
        boolean zV0 = iDanmakuServiceLIZ2.v0(params.getAweme());
        if (C1693090u3E.LJIILL(params.getAweme()) || !zV0) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        LongPressPanelViewModel longPressPanelViewModelLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        LongPressPanelContext longPressPanelContextLJIJ = LJIJ();
        String aid = null;
        if (longPressPanelContextLJIJ != null) {
            longPressPanelViewModelLIZLLL = longPressPanelContextLJIJ.LIZLLL();
        } else {
            longPressPanelViewModelLIZLLL = null;
        }
        this.g = longPressPanelViewModelLIZLLL;
        int i = LongPressPanelExpandableCommonItemView.A;
        LongPressPanelParams params = LJIL();
        Intrinsics.checkNotNullParameter(params, "params");
        LongPressPanelExpandableCommonItemView longPressPanelExpandableCommonItemView = new LongPressPanelExpandableCommonItemView(context, params.LIZ(), params.H0);
        longPressPanelExpandableCommonItemView.T1(R.drawable.__res_0x7f082bd5, false);
        String string = context.getResources().getString(R.string.__res_0x7f111a30);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelExpandableCommonItemView.e2(string);
        longPressPanelExpandableCommonItemView.H1();
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        LJIJ().LIZIZ();
        LJIL();
        String str = this.h;
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (iDanmakuServiceLIZ.J(str, aid)) {
            longPressPanelExpandableCommonItemView.setState(LongPressPanelExpandableCommonItemView.State.EXPANDED);
        }
        LJJIJL(longPressPanelExpandableCommonItemView, new ALambdaS908S0100000_24(this, 419));
        return longPressPanelExpandableCommonItemView;
    }
}

package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1025120cfr;
import X.C1090710eNe;
import X.C1090720eNf;
import X.C21629419e5;
import X.C21629519e6;
import X.C781140Udp;
import X.C841600Wt9;
import X.InterfaceC1658360t9D;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.experiment.LPPEnableCleanModeAB;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPIconOptimize;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXPadCleanModeExp;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPCleanModeSettingModule extends LongPressPanelAbsModule {
    public IPinchViewModel g;
    public InterfaceC1658360t9D h;
    public final Function1<View, Unit> i = new ALambdaS908S0100000_24(this, 414);

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPCleanModeSettingModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_CLEAN_MODE;
    }

    public final boolean LJJJIL() {
        if (Intrinsics.areEqual(LJIL().e, "LongPressPlayControlModal")) {
            return false;
        }
        return CleanModeService.INSTANCE.isCleanModeOn(LJIJ().LIZJ(), LJIL().b);
    }

    public final void LJJIZ() {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedViewHolder curFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = LJIL().C;
        C1025120cfr c1025120cfr = null;
        if ((interfaceC2238708j8 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) != null && (curFeedViewHolder = baseListFragmentPanel.getCurFeedViewHolder()) != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        }
        LJIJ().LIZLLL();
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        this.g = feedPinchService.getPinchViewModel(LJIJ().LIZIZ(), LJIL().b);
        this.h = feedPinchService.getPinchItemViewModel(c1025120cfr);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ() throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            android.view.View r0 = r8.getView()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView
            if (r0 == 0) goto L89
            android.view.View r3 = r8.getView()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView r3 = (com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView) r3
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r8.LJIL()
            X.08j8<X.19e5> r1 = r0.C
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            if (r0 == 0) goto L27
            X.07gv r1 = (X.AbstractC1970207gv) r1
            if (r1 == 0) goto L27
            androidx.fragment.app.Fragment r7 = r1.getFragment()
            if (r7 != 0) goto L2f
        L27:
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext r0 = r8.LJIJ()
            androidx.fragment.app.Fragment r7 = r0.LIZJ()
        L2f:
            com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchService r2 = r0.getPinchService()
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext r0 = r8.LJIJ()
            androidx.fragment.app.FragmentActivity r1 = r0.LIZIZ()
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r8.LJIL()
            java.lang.String r0 = r0.b
            boolean r6 = r2.isPinchingOrStableView(r1, r0)
            boolean r0 = r8.LJJJIL()
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L64
            X.0Up6 r1 = X.C788130Up6.LIZ
            java.lang.Class<X.096W> r0 = X.C096W.class
            r1.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r0, r7)
            X.096W r0 = (X.C096W) r0
            if (r0 == 0) goto L8a
            boolean r0 = r0.Rj1()
            if (r0 != r4) goto L8a
        L64:
            r0 = 0
        L65:
            java.lang.String r2 = "getString(...)"
            if (r6 != 0) goto L8c
            if (r0 != 0) goto L8c
            int r1 = r8.LJJIL(r5)
            kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView.q
            r3.T1(r1, r5)
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131827447(0x7f111af7, float:1.9287807E38)
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r3.e2(r0)
        L89:
            return
        L8a:
            r0 = 1
            goto L65
        L8c:
            int r1 = r8.LJJIL(r4)
            kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView.q
            r3.T1(r1, r5)
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131827449(0x7f111af9, float:1.928781E38)
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r3.e2(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCleanModeSettingModule.LJJIIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        LJJIZ();
        boolean zLJJJIL = LJJJIL();
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        if (zLJJJIL) {
            str = "退出清屏";
        } else {
            str = "清屏";
        }
        c1090720eNfLIZ.L1(str);
        if (zLJJJIL) {
            i = R.drawable.__res_0x7f08302e;
        } else {
            i = R.drawable.__res_0x7f083033;
        }
        c1090720eNfLIZ.E1(i);
        LJJIJL(c1090720eNfLIZ, this.i);
        return c1090720eNfLIZ;
    }

    public final int LJJIL(boolean z) {
        if (!z) {
            if (LPPIconOptimize.LIZ() && !LJIL().LIZ()) {
                return R.drawable.__res_0x7f083036;
            }
            if (LPPIconOptimize.LIZ() && LJIL().LIZ()) {
                return R.drawable.__res_0x7f083037;
            }
            return R.drawable.__res_0x7f083035;
        }
        if (LPPIconOptimize.LIZ() && !LJIL().LIZ()) {
            return R.drawable.__res_0x7f083031;
        }
        if (LPPIconOptimize.LIZ() && LJIL().LIZ()) {
            return R.drawable.__res_0x7f083032;
        }
        return R.drawable.__res_0x7f083035;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        String eventType;
        FeedParam feedParamP;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = params.getAweme();
        if (aweme == null) {
            return 8;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdSourceType() == 1 && !CommonAdDataBaseUtils.LJI(aweme)) {
            return 8;
        }
        if ((AwemeAdRankUtilsKt.LIZIZ(aweme) && Intrinsics.areEqual(CommonAdUtilsKt.LJIILJJIL(aweme), Boolean.FALSE)) || aweme.getAwemeType() == 135 || aweme.isLive() || C21629519e6.LJJJJJ(aweme) || C21629519e6.LJJIJIIJIL(aweme)) {
            return 8;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL = params.LIZLLL();
        if (interfaceC1659530tB6LIZLLL != null && (currentViewHolderP = interfaceC1659530tB6LIZLLL.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.U5) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            return 8;
        }
        C781140Udp c781140Udp = JXPadCleanModeExp.LIZ;
        InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL2 = params.LIZLLL();
        if (interfaceC1659530tB6LIZLLL2 != null && (feedParamP = interfaceC1659530tB6LIZLLL2.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        } else {
            eventType = null;
        }
        if (JXPadCleanModeExp.LIZ(eventType) || !LPPEnableCleanModeAB.LIZ()) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        LJJIZ();
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.T1(LJJIL(LJJJIL()), false);
        String string = context.getResources().getString(R.string.__res_0x7f111af7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelCommonItemViewLIZ.e2(string);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, this.i);
        return longPressPanelCommonItemViewLIZ;
    }
}

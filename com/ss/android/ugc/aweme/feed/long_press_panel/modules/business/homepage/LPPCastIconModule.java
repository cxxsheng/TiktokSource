package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C094F;
import X.C1025120cfr;
import X.C1090710eNe;
import X.C1090720eNf;
import X.C1671140tTp;
import X.C1D7C;
import X.C21629419e5;
import X.C2264901De9;
import X.C841600Wt9;
import X.InterfaceC1092170eQ0;
import X.InterfaceC2238708j8;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPIconOptimize;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class LPPCastIconModule extends LongPressPanelAbsModule {
    public LongPressPanelCommonItemView g;
    public final ICastService h;
    public final C094F i;
    public int j;
    public final Function1<View, Unit> k;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPCastIconModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_CAST;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
        this.h.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        ViewTreeObserver viewTreeObserver;
        LongPressPanelCommonItemView longPressPanelCommonItemView = this.g;
        if (longPressPanelCommonItemView != null && (viewTreeObserver = longPressPanelCommonItemView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ePy
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    try {
                        Rect rect = new Rect();
                        LongPressPanelCommonItemView longPressPanelCommonItemView2 = this.a.g;
                        LongPressPanelCommonItemView longPressPanelCommonItemView3 = null;
                        if (longPressPanelCommonItemView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("castIcon");
                            longPressPanelCommonItemView2 = null;
                        }
                        if (longPressPanelCommonItemView2.getGlobalVisibleRect(rect)) {
                            this.a.j = ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) - rect.top;
                        }
                        LongPressPanelCommonItemView longPressPanelCommonItemView4 = this.a.g;
                        if (longPressPanelCommonItemView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("castIcon");
                        } else {
                            longPressPanelCommonItemView3 = longPressPanelCommonItemView4;
                        }
                        ViewTreeObserver viewTreeObserver2 = longPressPanelCommonItemView3.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.ho.LPPCastIconModule$onBind$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public LPPCastIconModule() {
        ICastService.Companion companion = ICastService.LIZ;
        this.h = companion.getInstance();
        this.i = companion.getInstance().getViewModel();
        this.j = -1;
        this.k = new ALambdaS908S0100000_24(this, 413);
    }

    public final C2264901De9 LJJIL() {
        C1025120cfr c1025120cfr;
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedViewHolder curFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = LJIL().C;
        Aweme aweme = null;
        if ((interfaceC2238708j8 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) != null && (curFeedViewHolder = baseListFragmentPanel.getCurFeedViewHolder()) != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        VideoItemParams videoItemParamsLJII = LJIL().LJII();
        if (videoItemParamsLJII != null) {
            aweme = videoItemParamsLJII.getAweme();
        }
        return C1671140tTp.LIZ(aweme, new ALambdaS520S0200000_48(c1025120cfr, this, 26));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0ePz] */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() throws JSONException {
        C1025120cfr c1025120cfr;
        Aweme aweme;
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedViewHolder curFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = LJIL().C;
        FragmentActivity fragmentActivityLIZIZ = null;
        if ((interfaceC2238708j8 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) != null && (curFeedViewHolder = baseListFragmentPanel.getCurFeedViewHolder()) != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        VideoItemParams videoItemParamsLJII = LJIL().LJII();
        if (videoItemParamsLJII != null) {
            aweme = videoItemParamsLJII.getAweme();
        } else {
            aweme = null;
        }
        C2264901De9 c2264901De9LIZ = C1671140tTp.LIZ(aweme, new ALambdaS520S0200000_48(c1025120cfr, this, 27));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_screen_bottom", this.j);
        this.h.LJIJJLI(jSONObject, c2264901De9LIZ);
        ICastService iCastService = this.h;
        LongPressPanelCommonItemView longPressPanelCommonItemView = this.g;
        if (longPressPanelCommonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castIcon");
            longPressPanelCommonItemView = null;
        }
        TextView titleTextView = longPressPanelCommonItemView.getTitleTextView();
        LongPressPanelContext longPressPanelContextLJIJ = LJIJ();
        if (longPressPanelContextLJIJ != null) {
            fragmentActivityLIZIZ = longPressPanelContextLJIJ.LIZIZ();
        }
        iCastService.LJIILIIL(titleTextView, fragmentActivityLIZIZ, new InterfaceC1092170eQ0() { // from class: X.0ePz
            @Override // X.InterfaceC1092170eQ0
            public final void onClick() {
                this.LIZ.LJJII();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) {
        String itemTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct == null || (itemTitle = lPPModuleItemStruct.getItemTitle()) == null) {
            itemTitle = "投屏";
        }
        c1090720eNfLIZ.L1(itemTitle);
        c1090720eNfLIZ.E1(R.drawable.__res_0x7f081369);
        LJJIJL(c1090720eNfLIZ, this.k);
        return c1090720eNfLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedViewHolder curViewHolder;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1D7C.LIZIZ()) {
            return 8;
        }
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = params.C;
        Aweme aweme = null;
        if ((((interfaceC2238708j8 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) != null && (curViewHolder = baseListFragmentPanel.getCurViewHolder()) != null && (videoItemParams = curViewHolder.getVideoItemParams()) != null && videoItemParams.feedItemFragment != null) || LJIJ().LIZJ() != null) && !XrtcProxyServiceImpl.LJJIJ().LJIIJJI() && !XrtcProxyServiceImpl.LJJIJ().isInAvCall()) {
            ICastService companion = ICastService.LIZ.getInstance();
            VideoItemParams videoItemParamsLJII = params.LJII();
            if (videoItemParamsLJII != null) {
                aweme = videoItemParamsLJII.getAweme();
            }
            if (companion.LJIIJ(aweme, params.b, false)) {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        int i;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(context, "context");
        LJIJ().LIZLLL();
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        if (LPPIconOptimize.LIZ() && !LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082f5a;
        } else if (LPPIconOptimize.LIZ() && LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082f5b;
        } else {
            i = R.drawable.__res_0x7f081369;
        }
        longPressPanelCommonItemViewLIZ.T1(i, false);
        ICastService companion = ICastService.LIZ.getInstance();
        VideoItemParams videoItemParamsLJII = LJIL().LJII();
        if (videoItemParamsLJII != null) {
            aweme = videoItemParamsLJII.getAweme();
        } else {
            aweme = null;
        }
        if (companion.LJIIIIZZ(aweme)) {
            longPressPanelCommonItemViewLIZ.setAlpha(1.0f);
        } else {
            longPressPanelCommonItemViewLIZ.setAlpha(0.4f);
        }
        String string = context.getResources().getString(R.string.__res_0x7f1119f1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelCommonItemViewLIZ.e2(string);
        longPressPanelCommonItemViewLIZ.f2();
        this.h.LJIJJ(LJJIL());
        LJJIJL(longPressPanelCommonItemViewLIZ, this.k);
        this.g = longPressPanelCommonItemViewLIZ;
        ICastService iCastService = this.h;
        if (iCastService != null) {
            iCastService.LIZJ();
        }
        LongPressPanelCommonItemView longPressPanelCommonItemView = this.g;
        if (longPressPanelCommonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castIcon");
            return null;
        }
        return longPressPanelCommonItemView;
    }
}

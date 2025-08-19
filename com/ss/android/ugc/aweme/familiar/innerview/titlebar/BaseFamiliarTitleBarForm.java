package com.ss.android.ugc.aweme.familiar.innerview.titlebar;

import X.C16ES;
import X.C1BXO;
import X.C205059155q;
import X.C20611815eL;
import X.C20612315eQ;
import X.C20637415iT;
import X.C21626919dg;
import X.InterfaceC20636315iI;
import X.InterfaceC20637815iX;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.manager.FamiliarLeftCornerManager;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public abstract class BaseFamiliarTitleBarForm implements InterfaceC20637815iX {
    public static final String j;
    public final C20612315eQ a;
    public final String b;
    public ViewGroup c;
    public FamiliarIMDotIcon d;
    public FrameLayout e;
    public InterfaceC20636315iI f;
    public View g;
    public final Lazy h;
    public final Keva i;

    @Override // X.InterfaceC20637815iX
    public void A0(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.InterfaceC20637815iX
    public void B0(FlippableViewPager flippableViewPager, ViewGroup container, C16ES pagerAdapter) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(pagerAdapter, "pagerAdapter");
    }

    @Override // X.InterfaceC20637815iX
    public void C0(Function2<? super Integer, ? super Boolean, Unit> function2) {
    }

    @Override // X.InterfaceC20637815iX
    public void D0() {
    }

    @Override // X.InterfaceC20637815iX
    public void E0() {
    }

    @Override // X.InterfaceC20637815iX
    public void F0(int i) {
    }

    @Override // X.InterfaceC20637815iX
    public View G0() {
        return null;
    }

    @Override // X.InterfaceC20637815iX
    public void J0() {
    }

    public abstract int LJFF();

    public abstract void LJIIIIZZ();

    @Override // X.InterfaceC20637815iX
    public void LLJL() {
    }

    @Override // X.InterfaceC20637815iX
    public void w0() {
    }

    @Override // X.InterfaceC20637815iX
    public void x0() {
    }

    @Override // X.InterfaceC20637815iX
    public void y0(ViewGroup viewGroup, int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC20637815iX
    public void z0() {
    }

    @Override // X.InterfaceC20637815iX
    public final ViewGroup getLayout() {
        return this.c;
    }

    @Override // X.InterfaceC20637815iX
    public void onDestroyView() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC20637815iX
    public final void onResume() {
        System.currentTimeMillis();
    }

    @Override // X.InterfaceC20637815iX
    public Function0<View> H0() {
        return AFLambdaS340S0000000_42.get$arr$(104);
    }

    @Override // X.InterfaceC20637815iX
    public Function0<View> I0() {
        return AFLambdaS340S0000000_42.get$arr$(105);
    }

    @Override // X.InterfaceC20637815iX
    public final View d() {
        InterfaceC20636315iI interfaceC20636315iI = this.f;
        if (interfaceC20636315iI != null) {
            return interfaceC20636315iI.getAnchorView();
        }
        return null;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_request_live_interface_time_");
        sb.append(AccountProxyService.userService().getCurUserId());
        j = StringBuilderCache.release(sb);
    }

    public final void LIZLLL() {
        String enterFrom;
        Aweme currentAweme;
        ActivityResultCaller activityResultCaller = this.a.LIZ;
        if (activityResultCaller instanceof C1BXO) {
            enterFrom = ((C1BXO) activityResultCaller).getEnterFrom();
        } else {
            enterFrom = "homepage_familiar";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a.LIZLLL, "//search");
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        ActivityResultCaller activityResultCaller2 = this.a.LIZ;
        if ((activityResultCaller2 instanceof C1BXO) && (currentAweme = ((C1BXO) activityResultCaller2).getCurrentAweme()) != null) {
            smartRouteBuildRoute.withParam("group_id", currentAweme.getAid());
        }
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    public final int LJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(this.a.LIZLLL.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705b0));
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    public void LJII() {
        FamiliarIMDotIcon familiarIMDotIcon = this.d;
        if (familiarIMDotIcon != null) {
            ViewExtKt.setMarginStart(familiarIMDotIcon, LJ());
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            ViewExtKt.setMarginStart(frameLayout, LJ());
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            Lazy lazy = ViewZoomApiKt.LIZ;
            ViewZoomApiKt.LIZIZ(viewGroup, NoZoomStrategy.NO_VIEW_ZOOM);
        }
        if (IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).isImPageSplitToFamiliar()) {
            onIMUnreadCountEvent(IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).getIMUnreadCount(), true);
        }
    }

    @Subscribe
    public final void onIMUnreadCountEvent(final C205059155q event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.15iG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseFamiliarTitleBarForm baseFamiliarTitleBarForm = this.a;
                getClass();
                String str = BaseFamiliarTitleBarForm.j;
                baseFamiliarTitleBarForm.onIMUnreadCountEvent(0, false);
            }
        });
    }

    @Override // X.InterfaceC20637815iX
    public void setUserVisibleHint(boolean z) {
        if (z) {
            ((C21626919dg) this.h.getValue()).Zk1("homepage_familiar");
        }
    }

    public BaseFamiliarTitleBarForm(C20612315eQ param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.b = "FamiliarTitleBar";
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 181));
        this.i = Keva.getRepo("keva_familiar_extensions_config");
    }

    public final void LJI(CornerExtensionsView cornerView) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(cornerView, "cornerView");
        int iDip2Px = (int) UIUtils.dip2Px(this.a.LIZLLL, 13.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(this.a.LIZLLL, 5.0f);
        UIUtils.expandClickRegion(cornerView, -iDip2Px, -iDip2Px2, iDip2Px, iDip2Px2);
        cornerView.setOnExtensionsViewClickListener(new ALambdaS515S0200000_42(this, cornerView, 47));
        cornerView.setExtensionsOperationsWindowShowListener(AFLambdaS401S0000000_42.get$arr$(37));
        cornerView.setExtensionsOperationsItemClickListener(new ALambdaS926S0100000_42(cornerView, 207));
        cornerView.setDotVisible(FamiliarLeftCornerManager.LIZ());
        Integer numLIZIZ = C20611815eL.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f081df5;
        }
        cornerView.setDrawableRes(Integer.valueOf(iIntValue));
        cornerView.setExtensionsOperationsList(FamiliarLeftCornerManager.LIZIZ());
    }

    public void onIMUnreadCountEvent(int i, boolean z) {
        C20637415iT c20637415iT = C20637415iT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message data unread = ");
        sb.append(i);
        String msg = StringBuilderCache.release(sb);
        c20637415iT.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        FamiliarIMDotIcon familiarIMDotIcon = this.d;
        if (familiarIMDotIcon != null) {
            familiarIMDotIcon.setCount(i);
        }
        C20637415iT.LJFF(i, false);
    }
}

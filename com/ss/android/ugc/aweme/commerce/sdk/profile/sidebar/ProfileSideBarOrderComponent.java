package com.ss.android.ugc.aweme.commerce.sdk.profile.sidebar;

import X.C01Z8;
import X.C01ZA;
import X.C01ZB;
import X.C028B;
import X.C0NFL;
import X.C0XF7;
import X.C0XP6;
import X.C1027390cjW;
import X.C1298770jnE;
import X.C1333960khz;
import X.C2200681Axr;
import X.C2200711Axu;
import X.C354301Ja;
import X.C357301Ke;
import X.C595320NGl;
import X.C849860XFl;
import X.C852090XOa;
import X.InterfaceC2200701Axt;
import X.InterfaceC828980WXd;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.mall.NativePrefetchHelper;
import com.ss.android.ugc.aweme.commerce.sdk.profile.OrderMessageType;
import com.ss.android.ugc.aweme.commerce.sdk.profile.OrderStatusCode;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class ProfileSideBarOrderComponent extends C852090XOa implements InterfaceC2200701Axt {
    public long q;
    public String r;
    public final Lazy s;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        C2200681Axr c2200681Axr = C2200681Axr.LIZ;
        C2200681Axr.LJ(this);
    }

    public final String LJJLI() {
        return (String) this.s.getValue();
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        try {
            Boolean enableCommerceOrder = C01Z8.LIZIZ.LIZ.getEnableCommerceOrder();
            Intrinsics.checkNotNull(enableCommerceOrder);
            return enableCommerceOrder.booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pr.si.pro173", "canlobenv1", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        C2200681Axr c2200681Axr = C2200681Axr.LIZ;
        C2200681Axr.LIZJ(this);
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1Axw
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "ProfileSideBarOrderComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                C2200681Axr c2200681Axr2 = C2200681Axr.LIZ;
                C2200681Axr.LIZJ.LIZ();
            }
        });
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        String strCurrentShowTab;
        super.LJJIJLIJ();
        if (this.a.LJFF) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
                strCurrentShowTab = "";
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") || Intrinsics.areEqual(strCurrentShowTab, "homepage_notification")) {
                C2200681Axr c2200681Axr = C2200681Axr.LIZ;
                C2200681Axr.LIZJ.LIZ();
            }
        }
    }

    public final void LJJLIIIIJ() {
        String strCurrentShowTab;
        String str;
        Uri uriLIZJ;
        String str2;
        C0NFL.LIZ.getClass();
        C0NFL.LIZIZ();
        C595320NGl.LIZIZ();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "homepage_home";
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            str = "navigation_home_panel";
        } else if (Intrinsics.areEqual(strCurrentShowTab, "homepage_notification")) {
            str = "navigation_notification_panel";
        } else {
            str = "navigation_panel";
        }
        String strLJJLI = LJJLI();
        String slideOrderTitle = null;
        if (StringsKt__StringsJVMKt.startsWith$default(strLJJLI, "sslocal://nativemall/wholepage", false, 2, null)) {
            uriLIZJ = C028B.LIZJ(Uri.parse(strLJJLI), "enter_from", str);
        } else {
            uriLIZJ = Uri.parse(strLJJLI);
        }
        Uri.Builder builderBuildUpon = C028B.LIZ(uriLIZJ, "url", C0NFL.LIZ(), false).buildUpon();
        builderBuildUpon.appendQueryParameter("real_open_time", String.valueOf(System.currentTimeMillis()));
        String strLIZIZ = NativePrefetchHelper.LIZIZ(LJJLI());
        if (C1027390cjW.LIZ(strLIZIZ)) {
            builderBuildUpon.appendQueryParameter("ec_request_id", strLIZIZ);
        }
        ECPrefetchSetting.LIZ.getClass();
        builderBuildUpon.appendQueryParameter("ec_mall_preload_loadmore_image", String.valueOf(ECPrefetchSetting.LIZ().LIZJ()));
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        builderBuildUpon.appendQueryParameter("need_personal_recommend", str2);
        C1333960khz.LJ(builderBuildUpon.build().toString(), new HashMap(), AppContextManager.INSTANCE.getApplicationContext());
        C1298770jnE c1298770jnE = new C1298770jnE();
        c1298770jnE.LJ = str;
        c1298770jnE.LJI();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        C01ZA.LIZ.getClass();
        try {
            slideOrderTitle = C01Z8.LIZIZ.LIZ.getDouyinOrder().getSlideOrderTitle();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.uti.SettingsHelper", "getSlideOrderTitle", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (slideOrderTitle == null || slideOrderTitle.length() == 0) {
            slideOrderTitle = "我的订单";
        }
        eventMapBuilderNewBuilder.appendParam("module_name", slideOrderTitle);
        eventMapBuilderNewBuilder.appendParam("enter_method", "navigation");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_order_homepage_module_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.profile.sidebar.ProfileSideBarOrderComponent", "com.ss.android.ugc.aweme.commerce.sdk.profile.sidebar.ProfileSideBarOrderComponent", "enterSlideOrderPage", "()V", "0");
        if (this.r.length() > 0 && Intrinsics.areEqual(LJJJJZ(), this.r)) {
            this.q = System.currentTimeMillis();
        }
        C2200681Axr c2200681Axr = C2200681Axr.LIZ;
        C2200681Axr.LIZLLL(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileSideBarOrderComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.q = -1L;
        this.r = "";
        this.s = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.profile.sidebar.ProfileSideBarOrderComponent$orderUrl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                boolean z;
                String strLIZ;
                boolean z2 = C01ZB.LIZ;
                if (C01ZB.LIZIZ) {
                    this.this$0.getClass();
                    C357301Ke c357301Ke = C354301Ja.LIZ;
                    if (c357301Ke == null || (strLIZ = c357301Ke.LIZ()) == null) {
                        return "sslocal://webcast_lynxview?type=fullscreen&hide_nav_bar=1&load_taro=0&trans_status_bar=1&status_bar_color=black&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Ffalcon%2Fhuoshan%2Fecommerce_orders_huoshan%2Fapp_new%2Ftemplate.js%3Fenter_from%3Dxtab_homepage%26tab_id%3D0";
                    }
                    return strLIZ;
                }
                C01ZA.LIZ.getClass();
                String slideOrderSchema = null;
                try {
                    slideOrderSchema = C01Z8.LIZIZ.LIZ.getDouyinOrder().getSlideOrderSchema();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.uti.SettingsHelper", "getSlideMallSchema", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (slideOrderSchema != null && slideOrderSchema.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    return slideOrderSchema;
                }
                return "sslocal://nativemall/wholepage?enter_from=navigation_panel";
            }
        });
    }

    @Override // X.InterfaceC2200701Axt
    public final void LJIILL(C2200711Axu message) {
        OrderStatusCode orderStatusCode;
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        OrderMessage orderMessage = new OrderMessage();
        String strLIZIZ = message.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        orderMessage.setToastContent(strLIZIZ);
        if (message.LIZJ()) {
            orderStatusCode = OrderStatusCode.SHOW;
        } else {
            orderStatusCode = OrderStatusCode.HIDE;
        }
        orderMessage.setStatusCode(Integer.valueOf(orderStatusCode.ordinal()));
        orderMessage.setMsgType(Integer.valueOf(OrderMessageType.LOGISTICS.ordinal()));
        orderMessage.setUpdateime(SystemClock.uptimeMillis());
        String toastContent = orderMessage.getToastContent();
        if (toastContent != null && toastContent.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (this.a.LJFF && this.r.length() > 0 && Intrinsics.areEqual(this.r, orderMessage.getToastContent()) && System.currentTimeMillis() - this.q < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                C0XP6.LIZIZ.LIZJ("ProfileWalletComponent", "same subtitle in 10s, drop");
                return;
            }
            String toastContent2 = orderMessage.getToastContent();
            if (toastContent2 == null || toastContent2.length() <= 0) {
                return;
            }
            LJJJZ(toastContent2);
            this.r = toastContent2;
            this.q = System.currentTimeMillis();
            return;
        }
        LJJJZ(null);
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        if (this.a.LJFF) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(this.a.LIZ.getContext(), (String) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(AFLambdaS344S0000000_46.get$arr$(202), AFLambdaS342S0000000_44.get$arr$(298)), "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Ay2
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle) {
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.LJJLIIIIJ();
                    }
                });
                return;
            } else {
                LJJLIIIIJ();
                return;
            }
        }
        LJJLIIIIJ();
    }
}

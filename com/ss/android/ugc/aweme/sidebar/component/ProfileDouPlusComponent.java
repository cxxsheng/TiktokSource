package com.ss.android.ugc.aweme.sidebar.component;

import X.C0XF7;
import X.C2397761Imx;
import X.C849860XFl;
import X.C852090XOa;
import X.InterfaceC828980WXd;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileDouPlusComponent extends C852090XOa {
    public final User q;

    public final void LJJLI() {
        EnterpriseServiceImpl.LJJJJLL().LJJJJIZL();
        C2397761Imx.LIZIZ.openDouPlus(this.a.LIZ.getActivity());
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        if (Intrinsics.areEqual(LJJIFFI(), SideBarConst$ModuleUiType.PROFILE_VERTICAL_LIST.getValue())) {
            return C2397761Imx.LIZIZ.shouldShowDouPlusEntry(this.q);
        }
        if (!Intrinsics.areEqual(LJJIFFI(), r2.getValue())) {
            return C2397761Imx.LIZIZ.shouldShowDouPlusHelper(this.q);
        }
        return true;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        super.LJJIIZ();
        if (!Intrinsics.areEqual(LJJIFFI(), SideBarConst$ModuleUiType.PROFILE_VERTICAL_LIST.getValue())) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("target_step", 2);
            eventMapBuilderNewBuilder.appendParam("dou_plus_medium", "more_setting_page");
            eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_type", 1);
            eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_level", 2);
            eventMapBuilderNewBuilder.appendParam("dou_plus_referer", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("dou_plus_order_type", "undefine");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_dou_plus", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileDouPlusComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileDouPlusComponent", "onComponentShow", "()V", "0");
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        if (Intrinsics.areEqual(LJJIFFI(), SideBarConst$ModuleUiType.PROFILE_VERTICAL_LIST.getValue())) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("target_step", 2);
            eventMapBuilderNewBuilder.appendParam("dou_plus_medium", "more_setting_page");
            eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_type", 1);
            eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_level", 1);
            eventMapBuilderNewBuilder.appendParam("dou_plus_referer", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("dou_plus_order_type", "undefine");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_dou_plus", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileDouPlusComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileDouPlusComponent", "onSideBarOpen", "()V", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileDouPlusComponent(C849860XFl sContext) {
        User curUser;
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUser = iAccountUserServiceUserService.getCurUser();
        } else {
            curUser = null;
        }
        this.q = curUser;
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        if (this.a.LJFF) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(this.a.LIZ.getContext(), (String) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(AFLambdaS336S0000000_38.get$arr$(669), AFLambdaS336S0000000_38.get$arr$(670)), "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.1150
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle) {
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.LJJLI();
                    }
                });
                return;
            } else {
                LJJLI();
                return;
            }
        }
        LJJLI();
    }
}

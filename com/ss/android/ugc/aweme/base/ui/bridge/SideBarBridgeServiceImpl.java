package com.ss.android.ugc.aweme.base.ui.bridge;

import X.AbstractC829770Wa4;
import X.C0XON;
import X.C0XOO;
import X.C849890XFo;
import X.InterfaceC21628319du;
import X.InterfaceC829820Wa9;
import android.os.SystemClock;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarDataReqInterval;
import com.ss.android.ugc.aweme.sidebar.setting.NotificationSideBarScrollHotAreaExp;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarAfterAnimShowBubbleTimeIntervalExp;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarRectangleAnimSizeExp;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarSquareAnimSizeExp;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class SideBarBridgeServiceImpl implements ISideBarCommonBridgeService {
    public static volatile SideBarBridgeServiceImpl LIZ;

    public static SideBarBridgeServiceImpl LJJ() {
        if (LIZ == null) {
            synchronized (SideBarBridgeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SideBarBridgeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final int LJIIJ() {
        return R.id.a3__res_0x7f0a0b53;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final int LJIIJJI() {
        return R.id.rht;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final int LJIJI() {
        return R.id.aj3;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final int LJIL(boolean z) {
        return z ? R.layout.__res_0x7f0d15bb : R.layout.__res_0x7f0d15ba;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJIIIIZZ() {
        C0XOO.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJIIZILJ() {
        C0XOO.LIZ = SystemClock.elapsedRealtime();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final int LIZIZ() {
        return ((C0XON) SideBarRectangleAnimSizeExp.LIZIZ.getValue()).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final int LJFF() {
        Lazy lazy = SideBarAfterAnimShowBubbleTimeIntervalExp.LIZ;
        return ((Number) SideBarAfterAnimShowBubbleTimeIntervalExp.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final int LJIIIZ() {
        Lazy lazy = SideBarSquareAnimSizeExp.LIZ;
        return ((Number) SideBarSquareAnimSizeExp.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final int LJIILJJIL() {
        Lazy lazy = HomeSideBarDataReqInterval.LIZ;
        return ((Number) HomeSideBarDataReqInterval.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final int LJIJJ() {
        return ((C0XON) SideBarRectangleAnimSizeExp.LIZIZ.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final boolean LJIJJLI() {
        if (((Number) NotificationSideBarScrollHotAreaExp.LIZ.getValue()).floatValue() > 0.0f) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LIZ() {
        if (C0XOO.LIZ > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("status", 0);
            eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - C0XOO.LIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("down_to_sidebar_data_res_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarPreFetchMobUtils", "com.ss.android.ugc.aweme.sidebar.SideBarPreFetchMobUtils", "onSuccessMob", "()V", "0");
            C0XOO.LIZ = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJII(String schema) {
        String mpType;
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        String aid;
        String strLJI;
        String strLJIIL;
        Aweme selectedAwemeInCurTab;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!StringsKt__StringsKt.isBlank(schema)) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            InterfaceC829820Wa9 homeSideBarAbility = ezHomePage.getHomeSideBarAbility();
            SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String appId = null;
            if (schemaInfo != null) {
                mpType = schemaInfo.getMpType();
            } else {
                mpType = null;
            }
            eventMapBuilderNewBuilder.appendParam("_param_for_special", mpType);
            if (schemaInfo != null) {
                appId = schemaInfo.getAppId();
            }
            eventMapBuilderNewBuilder.appendParam("mp_id", appId);
            eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", SideBarMobHelper.LIZLLL());
            eventMapBuilderNewBuilder.appendParam("enter_position", "sidebar");
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.HOMEPAGE);
            eventMapBuilderNewBuilder.appendParam("launch_from", SideBarMobHelper.LIZLLL());
            eventMapBuilderNewBuilder.appendParam("location", "sidebar");
            String str = "";
            if (homeSideBarAbility == null || (enterFrom = homeSideBarAbility.getEnterFrom()) == null) {
                enterFrom = "";
            }
            eventMapBuilderNewBuilder.appendParam("homepage_enter_from", enterFrom);
            if (homeSideBarAbility == null || (enterMethod = homeSideBarAbility.getEnterMethod()) == null) {
                enterMethod = "";
            }
            eventMapBuilderNewBuilder.appendParam("homepage_enter_method", enterMethod);
            if (homeSideBarAbility == null || (strLJJIIJZLJL = homeSideBarAbility.LJJIIJZLJL()) == null) {
                strLJJIIJZLJL = "";
            }
            eventMapBuilderNewBuilder.appendParam("homepage_entrance_status", strLJJIIJZLJL);
            InterfaceC21628319du mainPageAbility = ezHomePage.getMainPageAbility();
            if (mainPageAbility == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("homepage_group_id", aid);
            if (homeSideBarAbility == null || (strLJI = homeSideBarAbility.LJI()) == null) {
                strLJI = "";
            }
            eventMapBuilderNewBuilder.appendParam("homepage_biz_id", strLJI);
            if (homeSideBarAbility != null && (strLJIIL = homeSideBarAbility.LJIIL()) != null) {
                str = strLJIIL;
            }
            eventMapBuilderNewBuilder.appendParam("homepage_component_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mpShow", "(Ljava/lang/String;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJI(int i, String errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        SideBarMobHelper.LJIIJJI(i, "homepage_notification", errorType);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LIZJ(int i, String businessId, String exitReason, String reportType) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        SideBarMobHelper.LJIL(i, businessId, exitReason, reportType);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJIIL(String enterFrom, String enterMethod, String entranceStatus, String businessId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        SideBarMobHelper.LJIILL(enterFrom, enterMethod, entranceStatus, businessId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJIILL(String enterFrom, String enterMethod, String entranceStatus, String businessId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        SideBarMobHelper.LJIILL(enterFrom, enterMethod, entranceStatus, businessId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LIZLLL(int i, String enterMethod, String barTitle, String barId) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(barTitle, "barTitle");
        Intrinsics.checkNotNullParameter(barId, "barId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("bar_title", barTitle);
        eventMapBuilderNewBuilder.appendParam("bar_id", barId);
        eventMapBuilderNewBuilder.appendParam("page_rank", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_navigation_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobProfileSideBarBusinessShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJIILIIL(String showPage, String enterFrom, String dotType, String componentId, String bizId) {
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        SideBarMobHelper.LJIIJ(showPage, enterFrom, dotType, componentId, bizId);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJ(int i, String enterFrom, String enterMethod, String entranceStatus, String businessId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        String strLIZIZ = SideBarMobHelper.LIZIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_page", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("card_id", businessId);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("entrance_status", entranceStatus);
        eventMapBuilderNewBuilder.appendParam("rotation_number", i);
        eventMapBuilderNewBuilder.appendParam("show_page", SideBarMobHelper.LIZIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_navigation_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarCardShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
        C849890XFo.LIZLLL(businessId, entranceStatus, strLIZIZ, enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJIJ(int i, String enterFrom, String enterMethod, String entranceStatus, String businessId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_page", SideBarMobHelper.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("card_id", businessId);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("entrance_status", entranceStatus);
        eventMapBuilderNewBuilder.appendParam("rotation_number", i);
        eventMapBuilderNewBuilder.appendParam("show_page", SideBarMobHelper.LIZIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_navigation_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarCardClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.bridge.ISideBarCommonBridgeService
    public final void LJIILLIIL(String str, String str2, String enterMethod, String entranceStatus, AbstractC829770Wa4 abstractC829770Wa4, String str3, String str4, int i) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        SideBarMobHelper.LJIJ(str, str2, enterMethod, entranceStatus, abstractC829770Wa4, str3, str4, i);
    }
}

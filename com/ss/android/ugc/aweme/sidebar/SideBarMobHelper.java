package com.ss.android.ugc.aweme.sidebar;

import X.AbstractC829770Wa4;
import X.C829780Wa5;
import X.C829790Wa6;
import X.C829800Wa7;
import X.C829810Wa8;
import X.C849890XFo;
import X.C853200XSh;
import X.InterfaceC21628319du;
import X.InterfaceC829820Wa9;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarScrollHotAreaExper;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class SideBarMobHelper {
    public static String LIZ = "";
    public static int LIZIZ = 1;
    public static long LIZJ = -1;
    public static long LIZLLL = -1;

    public static String LIZIZ() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            return "homepage_home";
        }
        return strCurrentShowTab;
    }

    public static String LIZJ() {
        String strLIZIZ = LIZIZ();
        int iHashCode = strLIZIZ.hashCode();
        if (iHashCode != -376425896) {
            if (iHashCode != 910467728) {
                if (iHashCode == 1491203484 && strLIZIZ.equals("homepage_notification")) {
                    return "5";
                }
                return "3";
            }
            strLIZIZ.equals("homepage_home");
            return "3";
        }
        if (strLIZIZ.equals("homepage_profile")) {
            return "2";
        }
        return "3";
    }

    public static String LIZLLL() {
        String strLIZIZ = LIZIZ();
        int iHashCode = strLIZIZ.hashCode();
        if (iHashCode != -376425896) {
            if (iHashCode != 910467728) {
                if (iHashCode == 1491203484 && strLIZIZ.equals("homepage_notification")) {
                    return "notice_function";
                }
                return "homepage";
            }
            strLIZIZ.equals("homepage_home");
            return "homepage";
        }
        if (strLIZIZ.equals("homepage_profile")) {
            return "sidebar_function";
        }
        return "homepage";
    }

    public static void LJIIL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation");
        eventMapBuilderNewBuilder.appendParam("enter_method", "icon");
        eventMapBuilderNewBuilder.appendParam("frontend_typecode_l1", "000000");
        eventMapBuilderNewBuilder.appendParam("to_filter_text", "全部");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("life_mall_channel_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobLifeMallEntranceShow", "()V", "0");
    }

    public static String LIZ(AbstractC829770Wa4 abstractC829770Wa4) {
        if (Intrinsics.areEqual(abstractC829770Wa4, C829810Wa8.LIZ)) {
            return "badage_text";
        }
        if (Intrinsics.areEqual(abstractC829770Wa4, C829800Wa7.LIZ)) {
            return "badage_dot_default";
        }
        if (Intrinsics.areEqual(abstractC829770Wa4, C829790Wa6.LIZ)) {
            return "badage_number";
        }
        if (Intrinsics.areEqual(abstractC829770Wa4, C829780Wa5.LIZ)) {
            return "default";
        }
        return "unknown";
    }

    public static void LJJIFFI(String schema) {
        String mpType;
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        String aid;
        String strLJI;
        String strLJIIL;
        Aweme selectedAwemeInCurTab;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (StringsKt__StringsKt.isBlank(schema)) {
            return;
        }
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
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", LIZLLL());
        eventMapBuilderNewBuilder.appendParam("enter_position", "sidebar");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.HOMEPAGE);
        eventMapBuilderNewBuilder.appendParam("launch_from", LIZLLL());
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mpClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LJI(String businessId, String str) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("biz_id", businessId);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("biz_sub_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobBubbleAfterAnimShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJII(String text, String businessId) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_pannel");
        eventMapBuilderNewBuilder.appendParam("bubble_title", text);
        eventMapBuilderNewBuilder.appendParam("bar_id", businessId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_navigation_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobCellBubbleShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIJI(int i, int i2, String dataHash) {
        Intrinsics.checkNotNullParameter(dataHash, "dataHash");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("data_hash", dataHash);
        eventMapBuilderNewBuilder.appendParam("result", i);
        eventMapBuilderNewBuilder.appendParam("cause", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("home_sidebar_data_hot_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarDataHotSwitch", "(Ljava/lang/String;II)V", "0");
    }

    public static void LJ(String businessId, String subTitle, String businessTitle) {
        String str;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(businessTitle, "businessTitle");
        Map<Pair<List<String>, String>, Pair<String, String>> map = C849890XFo.LIZ;
        Pair pairLIZJ = C849890XFo.LIZJ(businessId, LIZIZ());
        if (pairLIZJ == null || (str = (String) pairLIZJ.getFirst()) == null) {
            str = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("label_title", subTitle);
        eventMapBuilderNewBuilder.appendParam("show_page", LIZIZ());
        eventMapBuilderNewBuilder.appendParam("module_id", str);
        eventMapBuilderNewBuilder.appendParam("bar_id", businessId);
        eventMapBuilderNewBuilder.appendParam("bar_title", businessTitle);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bar_label_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobBarLabelShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJJI(int i, String showPage, String errorType) {
        String str;
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("show_page", showPage);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, errorType);
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        String str2 = ProfileManager.VERSION;
        if (!zIsLogin) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_login", str);
        if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_pad", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("home_sidebar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobHomeSideBarShow", "(ILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILIIL(String showPage, String barTitle, String barId, String barStatus) {
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        Intrinsics.checkNotNullParameter(barTitle, "barTitle");
        Intrinsics.checkNotNullParameter(barId, "barId");
        Intrinsics.checkNotNullParameter(barStatus, "barStatus");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_page", showPage);
        eventMapBuilderNewBuilder.appendParam("bar_title", barTitle);
        eventMapBuilderNewBuilder.appendParam("bar_id", barId);
        eventMapBuilderNewBuilder.appendParam("bar_status", barStatus);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_bar_red_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobNavigationBarRedShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIJJ(int i, int i2, String entranceStatus, String businessId) {
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("entrance_status", entranceStatus);
        eventMapBuilderNewBuilder.appendParam("business_id", businessId);
        eventMapBuilderNewBuilder.appendParam("code", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sidebar_entrance_lottie_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarEntranceLottieShow", "(ILjava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJIL(int i, String businessId, String exitReason, String reportType) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hp_business_id", businessId);
        eventMapBuilderNewBuilder.appendParam("hp_exit_reason", exitReason);
        eventMapBuilderNewBuilder.appendParam("hp_show_threshold", i);
        eventMapBuilderNewBuilder.appendParam("hp_report_type", reportType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_side_bar_lynx_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarLynxExit", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LJJ(int i, int i2, String businessId, String str) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("business_id", businessId);
        eventMapBuilderNewBuilder.appendParam("item_id", str);
        eventMapBuilderNewBuilder.appendParam("code", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sidebar_navigation_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarNavigationBubbleShow", "(ILjava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJIILL(String enterFrom, String enterMethod, String entranceStatus, String businessId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_page", LIZIZ());
        eventMapBuilderNewBuilder.appendParam("card_id", businessId);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("entrance_status", entranceStatus);
        eventMapBuilderNewBuilder.appendParam("show_page", LIZIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_navigation_card_close_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarCardCloseShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIJJLI(int i, String dataHash, List businessIds, List unLoadBusinessIds) {
        Intrinsics.checkNotNullParameter(dataHash, "dataHash");
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        Intrinsics.checkNotNullParameter(unLoadBusinessIds, "unLoadBusinessIds");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("data_hash", dataHash);
        eventMapBuilderNewBuilder.appendParam("business_ids", CollectionsKt___CollectionsKt.joinToString$default(businessIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("unload_business_ids", CollectionsKt___CollectionsKt.joinToString$default(unLoadBusinessIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("data_source", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("home_sidebar_load_businesses", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarLoadBusiness", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILLIIL(X.C0XD4 r21, boolean r22, java.lang.String r23, java.util.Map r24) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.SideBarMobHelper.LJIILLIIL(X.0XD4, boolean, java.lang.String, java.util.Map):void");
    }

    public static void LJIIIZ(String enterFrom, String enterMethod, String entranceStatus, String originEnterMethod, String businessId) {
        String aid;
        Aweme selectedAwemeInCurTab;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        Intrinsics.checkNotNullParameter(originEnterMethod, "originEnterMethod");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("entrance_status", entranceStatus);
        eventMapBuilderNewBuilder.appendParam("origin_enter_method", originEnterMethod);
        eventMapBuilderNewBuilder.appendParam("swipe_hot_area", Float.valueOf(HomeSideBarScrollHotAreaExper.LIZ()));
        eventMapBuilderNewBuilder.appendParam("biz_id", businessId);
        IPadCommonServiceDelegate.INSTANCE.LJIIIIZZ(new ALambdaS851S0100000_20(eventMapBuilderNewBuilder, 710));
        InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
        if (mainPageAbility == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_home_sidebar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobEnterSideBarNew", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        LIZ = aid;
    }

    public static void LJIIJ(String showPage, String enterFrom, String dotType, String componentId, String bizId) {
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_page", showPage);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("dot_type", dotType);
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        eventMapBuilderNewBuilder.appendParam("biz_id", bizId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_red_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobHomePageRedShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILJJIL(int i, String eventType, String bizId, String bizTitle, String subTitle) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bizTitle, "bizTitle");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("bar_id", bizId);
        eventMapBuilderNewBuilder.appendParam("bar_title", bizTitle);
        eventMapBuilderNewBuilder.appendParam("subtitle", subTitle);
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        eventMapBuilderNewBuilder.appendParam("badge_type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_subtitle", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobNavigationTipsInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJJI(String tabId, String result, String errorMsg, long j, int i) {
        String str = "";
        if ((i & 4) != 0) {
            errorMsg = "";
        }
        if ((i & 8) != 0) {
            j = 0;
        }
        if ((i & 16) == 0) {
            str = "SideBarRouteManager";
        }
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("result", result);
        eventMapBuilderNewBuilder.appendParam("source", str);
        eventMapBuilderNewBuilder.appendParam("errorMsg", errorMsg);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_plugin_install_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobWalletPluginInstallResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0104 A[PHI: r8
      0x0104: PHI (r8v5 long) = (r8v4 long), (r8v8 long) binds: [B:24:0x00a3, B:26:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.SideBarMobHelper.LJIIIIZZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void LJFF(long j, String businessId, String showPage, String subTitle, String businessTitle, String moduleId) {
        String str;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(businessTitle, "businessTitle");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_page", showPage);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        if (subTitle.length() > 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_label", str);
        eventMapBuilderNewBuilder.appendParam("label_title", subTitle);
        eventMapBuilderNewBuilder.appendParam("bar_id", businessId);
        eventMapBuilderNewBuilder.appendParam("bar_title", businessTitle);
        eventMapBuilderNewBuilder.appendParam("module_id", moduleId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_side_bar_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobBarStayTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "0");
    }

    public static void LJIJ(String str, String str2, String enterMethod, String entranceStatus, AbstractC829770Wa4 abstractC829770Wa4, String str3, String str4, int i) {
        Map<String, String> mapLJIIJJI;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        String strLIZIZ = LIZIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_page", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("bar_id", str);
        eventMapBuilderNewBuilder.appendParam("bar_title", str2);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("entrance_status", entranceStatus);
        eventMapBuilderNewBuilder.appendParam("item_id", str3);
        eventMapBuilderNewBuilder.appendParam("item_title", str4);
        eventMapBuilderNewBuilder.appendParam("item_order", i + 1);
        eventMapBuilderNewBuilder.appendParam("bar_status", LIZ(abstractC829770Wa4));
        if (Intrinsics.areEqual(str, "notification_module")) {
            C853200XSh c853200XSh = IMsgReachSideBarEntranceService.LIZ;
            if (c853200XSh.Y() && (mapLJIIJJI = c853200XSh.LJIIJJI()) != null) {
                for (Map.Entry<String, String> entry : mapLJIIJJI.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_navigation_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarComponentShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView$TipType;Ljava/lang/String;Ljava/lang/String;I)V", "0");
        Map<Pair<List<String>, String>, Pair<String, String>> map = C849890XFo.LIZ;
        if (str == null) {
            str = "";
        }
        C849890XFo.LIZLLL(str, entranceStatus, strLIZIZ, enterMethod);
    }
}

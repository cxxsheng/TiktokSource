package com.bytedance.android.livesdk.livecommerce.utils;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveSettingKeys {
    public static final LiveSettingKeys INSTANCE = new LiveSettingKeys();

    @JvmStatic
    public static /* synthetic */ void getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_CHANNELS_LIST$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_ENABLE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_ENABLE_TYPE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_CARD_STYLE_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_CARD_USE_NEW_PRICE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_EVENT_BUS_REGISTER_OPT$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_FIX_INSURANCE_ORDER_SCHEMA$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_LAYOUT_CONFIG$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_PLAYBACK_DETAIL_CLOSE_PAGE$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEC_LIVE_SKIN_CONFIG$annotations() {
    }

    @SettingPanel("电商场景Gecko激活-channels")
    public static final List<String> getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_CHANNELS_LIST() {
        Object objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_annie_access_resource_channels_list", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyList = OptSettingManager.getShopSetting("ec_annie_access_resource_channels_list", obj, objEmptyList);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_annie_access_resource_channels_list", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyList = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_CHANNELS_LIST", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (List) objEmptyList;
    }

    @SettingPanel("电商场景Gecko激活-开关")
    public static final boolean getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_ENABLE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_annie_access_resource_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_annie_access_resource_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_annie_access_resource_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_ENABLE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("电商场景Gecko激活-开关-实验组类型")
    public static final int getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_ENABLE_TYPE() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_annie_access_resource_enable_type", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_annie_access_resource_enable_type", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_annie_access_resource_enable_type", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_ANNIE_PRELOAD_ACCESS_RESOURCE_ENABLE_TYPE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("直播电商新商品卡style配置")
    public static final String getEC_LIVE_CARD_STYLE_CONFIG() {
        Object shopSetting = "";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_card_style_config", String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_card_style_config", obj, "");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_card_style_config", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_LIVE_CARD_STYLE_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("直播讲解卡营销算价链路控制")
    public static final int getEC_LIVE_CARD_USE_NEW_PRICE() {
        Object shopSetting = 1;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_card_use_new_price", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_card_use_new_price", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_card_use_new_price", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_LIVE_CARD_USE_NEW_PRICE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("电商eventbus注册优化")
    public static final boolean getEC_LIVE_EVENT_BUS_REGISTER_OPT() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_live_event_bus_register_opt_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_live_event_bus_register_opt_enable", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_live_event_bus_register_opt_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_LIVE_EVENT_BUS_REGISTER_OPT", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("保险提单参数拼接逻辑修正")
    public static final boolean getEC_LIVE_FIX_INSURANCE_ORDER_SCHEMA() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_enable_fix_insurance_order", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_enable_fix_insurance_order", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_enable_fix_insurance_order", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_LIVE_FIX_INSURANCE_ORDER_SCHEMA", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("直播电商布局配置")
    public static final String getEC_LIVE_LAYOUT_CONFIG() {
        Object shopSetting = "{\"promotion_card\":{\"side_bar_short_buy\":{\"button\":{\"height\":26,\"width\":52},\"cover\":{\"height\":96,\"left_margin\":6,\"top_margin\":8,\"width\":96},\"hot_atmosphere\":{\"left_margin\":-4},\"parent\":{\"bottom_padding\":6,\"left_margin\":6,\"right_margin\":6},\"price\":{\"right_padding\":12},\"stepper_icon\":{\"height\":22,\"width\":22},\"title\":{\"left_margin\":8,\"right_margin\":6}}}}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_layout_config_android", String.class, "{\"promotion_card\":{\"side_bar_short_buy\":{\"button\":{\"height\":26,\"width\":52},\"cover\":{\"height\":96,\"left_margin\":6,\"top_margin\":8,\"width\":96},\"hot_atmosphere\":{\"left_margin\":-4},\"parent\":{\"bottom_padding\":6,\"left_margin\":6,\"right_margin\":6},\"price\":{\"right_padding\":12},\"stepper_icon\":{\"height\":22,\"width\":22},\"title\":{\"left_margin\":8,\"right_margin\":6}}}}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_layout_config_android", obj, "{\"promotion_card\":{\"side_bar_short_buy\":{\"button\":{\"height\":26,\"width\":52},\"cover\":{\"height\":96,\"left_margin\":6,\"top_margin\":8,\"width\":96},\"hot_atmosphere\":{\"left_margin\":-4},\"parent\":{\"bottom_padding\":6,\"left_margin\":6,\"right_margin\":6},\"price\":{\"right_padding\":12},\"stepper_icon\":{\"height\":22,\"width\":22},\"title\":{\"left_margin\":8,\"right_margin\":6}}}}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_layout_config_android", String.class, "{\"promotion_card\":{\"side_bar_short_buy\":{\"button\":{\"height\":26,\"width\":52},\"cover\":{\"height\":96,\"left_margin\":6,\"top_margin\":8,\"width\":96},\"hot_atmosphere\":{\"left_margin\":-4},\"parent\":{\"bottom_padding\":6,\"left_margin\":6,\"right_margin\":6},\"price\":{\"right_padding\":12},\"stepper_icon\":{\"height\":22,\"width\":22},\"title\":{\"left_margin\":8,\"right_margin\":6}}}}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_LIVE_LAYOUT_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    @SettingPanel("商详讲解回放点击商品卡关闭自身页面")
    public static final boolean getEC_LIVE_PLAYBACK_DETAIL_CLOSE_PAGE() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_playback_detail_close_page", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_playback_detail_close_page", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_playback_detail_close_page", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_LIVE_PLAYBACK_DETAIL_CLOSE_PAGE", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    @SettingPanel("直播电商换肤配置")
    public static final String getEC_LIVE_SKIN_CONFIG() {
        Object shopSetting = "";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_live_skin_config", String.class, "", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_live_skin_config", obj, "");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_live_skin_config", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.LiveSettingKeys", "getEC_LIVE_SKIN_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }
}

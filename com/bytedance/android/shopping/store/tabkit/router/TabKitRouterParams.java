package com.bytedance.android.shopping.store.tabkit.router;

import X.C337620D5h;
import X.C603330Nei;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class TabKitRouterParams implements Serializable {
    public static final C603330Nei Companion = new Object() { // from class: X.0Nei
    };

    @SerializedName("params_map")
    public final HashMap<String, String> paramsMap = new HashMap<>();

    public final HashMap<String, String> getParamsMap() {
        return this.paramsMap;
    }

    public final String getAnchorApiParams() {
        return this.paramsMap.get("anchor_api_params");
    }

    public final String getAnchorUrlType() {
        return this.paramsMap.get("anchor_url_type");
    }

    public final String getAnchorWebBackgroundColor() {
        return this.paramsMap.get("anchor_web_background_color");
    }

    public final Map<String, Object> getApiParams() {
        return C337620D5h.LJIL(this.paramsMap.get("api_params"));
    }

    public final String getApiUrl() {
        return this.paramsMap.get("api_url");
    }

    public final String getBizCustomCategory() {
        return this.paramsMap.get("biz_custom_category");
    }

    public final String getBizTag() {
        String str = this.paramsMap.get("biz_tag");
        if (str == null) {
            return "tabkit";
        }
        return str;
    }

    public final String getBtmAB() {
        String str = this.paramsMap.get("btm_ab");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getDeeplinkBackScene() {
        return this.paramsMap.get("deeplink_back_scene");
    }

    public final String getEcPrefetchApiKey() {
        return this.paramsMap.get("ec_prefetch_api_key");
    }

    public final String getEcRequestId() {
        return this.paramsMap.get("ec_request_id");
    }

    public final String getEcomSceneId() {
        return this.paramsMap.get("ecom_scene_id");
    }

    public final String getEnterFrom() {
        return this.paramsMap.get("enter_from");
    }

    public final String getEntranceLocation() {
        return this.paramsMap.get("entrance_location");
    }

    public final String getLifecycleListenerId() {
        return this.paramsMap.get("lifecycle_listener_id");
    }

    public final String getNaPrefetchCert() {
        return this.paramsMap.get("na_prefetch_cert");
    }

    public final String getPageEnterAnim() {
        return this.paramsMap.get("page_enter_anim");
    }

    public final String getPageExitAnim() {
        return this.paramsMap.get("page_exit_anim");
    }

    public final String getPassThroughMarketingInfo() {
        return this.paramsMap.get("pass_through_marketing_info");
    }

    public final String getPreviousPage() {
        return this.paramsMap.get("previous_page");
    }

    public final String getSourceBtmToken() {
        return this.paramsMap.get("source_btm_token");
    }

    public final boolean getSsrAnchorUrlFetch() {
        return C337620D5h.LJIIJJI(this.paramsMap.get("ssr_anchor_url_fetch"), false);
    }

    public final String getSsrUrl() {
        return this.paramsMap.get("ssr_url");
    }

    public final String getTitle() {
        return this.paramsMap.get(MiPushMessage.KEY_TITLE);
    }

    public final String getAnchorBGColor() {
        String str = this.paramsMap.get("anchor_bg_color");
        if (str == null) {
            return getAnchorWebBackgroundColor();
        }
        return str;
    }

    public final Integer getAnchorHybridContainer() {
        String str = this.paramsMap.get("anchor_hybrid_container");
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public final Integer getAnchorTabId() {
        String str = this.paramsMap.get("anchor_tab_id");
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public final String getAnchorUrl() {
        String str = this.paramsMap.get("url");
        if (str == null) {
            return this.paramsMap.get("anchor_url");
        }
        return str;
    }

    public final int getBizMode() {
        if (getAnchorUrl() != null && getApiUrl() == null) {
            return 1;
        }
        if (getAnchorUrl() != null && getApiUrl() != null) {
            return 2;
        }
        return 0;
    }

    public final Integer getDisablePullDownClose() {
        String str = this.paramsMap.get("disable_pull_down_close");
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public final Integer getDisableUpFullScreen() {
        String str = this.paramsMap.get("disable_up_full_screen");
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public final boolean getEnableDebugTool() {
        String str = this.paramsMap.get("enable_debug_tool");
        if (str == null) {
            return false;
        }
        return C337620D5h.LJIIJJI(str, false);
    }

    public final boolean getEnableGrey() {
        Integer intOrNull;
        String str = this.paramsMap.get("gray_enable");
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final boolean getEnablePadAdapter() {
        String str = this.paramsMap.get("enable_pad_adapter");
        if (str == null) {
            return false;
        }
        return C337620D5h.LJIIJJI(str, false);
    }

    public final Integer getHeightMode() {
        String str = this.paramsMap.get("height_mode");
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public final Integer getInitScreenStatus() {
        String str = this.paramsMap.get("init_screen_status");
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public final Double getMaskAlpha() {
        String str = this.paramsMap.get("mask_alpha");
        if (str != null) {
            return StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str);
        }
        return null;
    }

    public final float getPadRatio() {
        Float floatOrNull;
        String str = this.paramsMap.get("pad_ratio");
        if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
            return floatOrNull.floatValue();
        }
        return 0.47368422f;
    }

    public final Integer getPageModal() {
        String str = this.paramsMap.get("page_modal");
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public final boolean getSingleTabMode() {
        Integer intOrNull;
        String str = this.paramsMap.get("single_tab_mode");
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final Integer getSplitIndicatorHidden() {
        String str = this.paramsMap.get("split_indicator_hidden");
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public final Integer getSplitRadius() {
        String str = this.paramsMap.get("split_radius");
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public final List<String> getApiParamsKeyList() {
        String strRemoveSurrounding;
        String strReplace$default;
        String str = this.paramsMap.get("api_params_key_list");
        if (str != null && (strRemoveSurrounding = StringsKt__StringsKt.removeSurrounding(str, (CharSequence) "[", (CharSequence) "]")) != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(strRemoveSurrounding, "\"", "", false, 4, (Object) null)) != null) {
            return StringsKt__StringsKt.split$default((CharSequence) strReplace$default, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        return null;
    }

    public final boolean getShowBackIcon() {
        Boolean boolValueOf;
        String str = this.paramsMap.get("show_back_icon");
        if (str != null) {
            return C337620D5h.LJIIJJI(str, false);
        }
        String str2 = this.paramsMap.get("show_back");
        if (str2 != null) {
            return C337620D5h.LJIIJJI(str2, false);
        }
        String str3 = this.paramsMap.get("show_close");
        if (str3 == null || (boolValueOf = Boolean.valueOf(C337620D5h.LJIIJJI(str3, false))) == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }
}

package com.tt.miniapphost.util;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SchemaUtil {
    public static String getIsOuter(SchemaInfo schemaInfo) {
        if (schemaInfo != null && schemaInfo.getBdpLog() != null) {
            return schemaInfo.getBdpLog().optString("is_outer");
        }
        return "";
    }

    public static Bundle getOpenBundle(String str) {
        SchemaInfo schemaInfo = SchemaInfo.parse(str);
        if (schemaInfo == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        MiniAppLaunchConfig launchConfig = getLaunchConfig(schemaInfo);
        if (launchConfig != null) {
            bundle.putString("launchConfig", launchConfig.toJsonString());
        }
        return bundle;
    }

    public static MiniAppLaunchConfig getLaunchConfig(SchemaInfo schemaInfo) {
        MiniAppLaunchConfig miniAppLaunchConfig = new MiniAppLaunchConfig();
        if (schemaInfo.getHost() == SchemaInfo.Host.MICROAPP || schemaInfo.getHost() == SchemaInfo.Host.MICROGAME) {
            try {
                String customField = schemaInfo.getCustomField("launch_config");
                if (customField != null) {
                    JSONObject jSONObject = new JSONObject(customField);
                    Object objOpt = jSONObject.opt("full_screen_scrol_dismiss");
                    if (objOpt != null && Boolean.parseBoolean(objOpt.toString())) {
                        miniAppLaunchConfig.setOutsideColor(ViewCompat.MEASURED_STATE_MASK);
                        miniAppLaunchConfig.setFullScreenScrollDismiss(true);
                        miniAppLaunchConfig.setOutsideColorInitAlpha(154);
                        miniAppLaunchConfig.setOutsideColorAlphaGradient(true);
                    }
                    Object objOpt2 = jSONObject.opt("show_loading");
                    if (objOpt2 != null) {
                        miniAppLaunchConfig.setShowLoading(Boolean.parseBoolean(objOpt2.toString()));
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("xscreen_config");
                    if (jSONObjectOptJSONObject != null) {
                        insertXScreenConfig(miniAppLaunchConfig, jSONObjectOptJSONObject, jSONObject);
                    } else {
                        Object objOpt3 = jSONObject.opt("normal_height_split_rate");
                        if (objOpt3 != null) {
                            miniAppLaunchConfig.setHideStatusBarWhenFloat(true);
                            miniAppLaunchConfig.setContainerViewInitHeightRate(Float.parseFloat(objOpt3.toString()));
                            miniAppLaunchConfig.setEnableContainerViewScrollInContainer(true);
                            miniAppLaunchConfig.setOutsideColor(0);
                            miniAppLaunchConfig.setOutsideColorInitAlpha(0);
                            miniAppLaunchConfig.setCloseOnTouchOutside(true);
                        }
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("view_mode_config");
                    if (jSONObjectOptJSONObject2 != null) {
                        miniAppLaunchConfig.setViewModeLaunch(true);
                        miniAppLaunchConfig.setShowLoading(jSONObjectOptJSONObject2.optBoolean("show_loading_page", true));
                        miniAppLaunchConfig.setCapsuleButtonTypeWhenViewMode(jSONObjectOptJSONObject2.optInt("capsule_button_type", 4));
                    }
                }
                if (schemaInfo.getHost() == SchemaInfo.Host.MICROGAME && !TextUtils.isEmpty(schemaInfo.getCustomField("live_info"))) {
                    miniAppLaunchConfig.setShowLiveWindow(true);
                    return miniAppLaunchConfig;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.uti.sch25", "getLaunchConfig", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("SchemaUtil", e.getMessage());
            }
        }
        return miniAppLaunchConfig;
    }

    public static void insertXScreenConfig(MiniAppLaunchConfig miniAppLaunchConfig, JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        Object objOpt;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (jSONObject == null) {
            return;
        }
        Object objOpt2 = jSONObject.opt("rate");
        boolean z6 = false;
        if (jSONObject.optInt("optimize_gesture") == 1) {
            z = true;
        } else {
            z = false;
        }
        if (objOpt2 != null) {
            miniAppLaunchConfig.setHideStatusBarWhenFloat(true);
            miniAppLaunchConfig.setContainerViewInitHeightRate(Float.parseFloat(objOpt2.toString()));
            miniAppLaunchConfig.setOptimizeGesture(z);
            miniAppLaunchConfig.setEnableContainerViewScrollInContainer(true);
            miniAppLaunchConfig.setOutsideColor(0);
            miniAppLaunchConfig.setOutsideColorInitAlpha(0);
            miniAppLaunchConfig.setCloseOnTouchOutside(true);
        } else if (jSONObject2 != null && (objOpt = jSONObject2.opt("normal_height_split_rate")) != null) {
            miniAppLaunchConfig.setHideStatusBarWhenFloat(true);
            miniAppLaunchConfig.setContainerViewInitHeightRate(Float.parseFloat(objOpt.toString()));
            miniAppLaunchConfig.setOptimizeGesture(z);
            miniAppLaunchConfig.setEnableContainerViewScrollInContainer(true);
            miniAppLaunchConfig.setOutsideColor(0);
            miniAppLaunchConfig.setOutsideColorInitAlpha(0);
            miniAppLaunchConfig.setCloseOnTouchOutside(true);
        }
        if (jSONObject.optInt("dimming", 1) != 0) {
            miniAppLaunchConfig.setOutsideColor(ViewCompat.MEASURED_STATE_MASK);
            miniAppLaunchConfig.setOutsideColorInitAlpha(154);
            miniAppLaunchConfig.setOutsideColorAlphaGradient(true);
        }
        float fOptDouble = (float) jSONObject.optDouble("top_radius", -1.0d);
        if (fOptDouble > 0.0f) {
            miniAppLaunchConfig.setTopRadiusWhenFloat(fOptDouble * 2.0f);
        }
        miniAppLaunchConfig.setCapsuleButtonTypeWhenFloat(jSONObject.optInt("capsule_button_type", 4));
        if (jSONObject.optInt("drag_up", 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        miniAppLaunchConfig.setDragUpWhenHalState(z2);
        if (jSONObject.optInt("drag_down", 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        miniAppLaunchConfig.setDragDownWhenHalfState(z3);
        if (jSONObject.optInt("second_full_screen", 0) != 0 || jSONObject.optInt("navigate_to_fullscreen", 0) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        miniAppLaunchConfig.setSecondPageJumpFullScreen(z4);
        if (jSONObject.optInt("offset_view_when_keyboard_show", 0) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        miniAppLaunchConfig.setOffsetViewWhenKeyboardShow(z5);
        if (jSONObject.optInt("close_touch_outside", 1) != 0) {
            z6 = true;
        }
        miniAppLaunchConfig.setCloseOnTouchOutside(z6);
    }
}

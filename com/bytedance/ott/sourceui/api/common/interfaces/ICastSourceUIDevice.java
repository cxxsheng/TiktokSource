package com.bytedance.ott.sourceui.api.common.interfaces;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface ICastSourceUIDevice {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    JSONObject commonParams();

    String deviceName();

    String firstProtocol();

    String getDLNAVendorName();

    Object getRawDevice();

    String getSinkOSVersion();

    String ip();

    boolean isBDLinkDevice();

    boolean isBdleSupport4K();

    boolean isBdleSupportAutoResolution();

    boolean isCloudDevice();

    boolean isHisenseDLNADevice();

    boolean isIn4KBlackList();

    boolean isSupportBdleCustomizedService();

    boolean isSupportLaunchXsgDLNADevice();

    boolean isSupportSpeed();

    boolean isSupportStretch();

    boolean isSystemDevice();

    boolean isValid();

    int port();

    String protocols();

    String showDeviceName();

    int sinkOSVersionCompareTo(String str);

    boolean support4k();

    boolean supportDanmaku();

    boolean supportListPlay();

    boolean supportLive();

    boolean supportSelfProtocol();

    JSONObject toJSONObject();

    void updateBDLink4KConfig(boolean z);

    void updateCommonParams(JSONObject jSONObject);

    void updateLiveDeviceProtocols();

    /* loaded from: classes48.dex */
    public static final class DefaultImpls {
        public static boolean isSystemDevice(ICastSourceUIDevice iCastSourceUIDevice) {
            return false;
        }

        public static String showDeviceName(ICastSourceUIDevice iCastSourceUIDevice) {
            return iCastSourceUIDevice.deviceName();
        }

        public static String firstProtocol(ICastSourceUIDevice iCastSourceUIDevice) {
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) iCastSourceUIDevice.protocols(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            if (str == null) {
                return "";
            }
            return str;
        }

        public static boolean isValid(ICastSourceUIDevice iCastSourceUIDevice) {
            if (!TextUtils.isEmpty(iCastSourceUIDevice.ip()) && iCastSourceUIDevice.port() != 0) {
                return true;
            }
            return false;
        }

        public static boolean support4k(ICastSourceUIDevice iCastSourceUIDevice) {
            JSONObject jSONObjectOptJSONObject;
            JSONObject jSONObjectCommonParams = iCastSourceUIDevice.commonParams();
            if (jSONObjectCommonParams == null || (jSONObjectOptJSONObject = jSONObjectCommonParams.optJSONObject("player_config")) == null || jSONObjectOptJSONObject.optInt("4k_30fps_enable", 0) != 1) {
                return false;
            }
            return true;
        }

        public static boolean supportListPlay(ICastSourceUIDevice iCastSourceUIDevice) {
            JSONObject jSONObjectOptJSONObject = iCastSourceUIDevice.commonParams().optJSONObject("player_config");
            if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.optBoolean("support_list_play", false)) {
                return false;
            }
            return true;
        }

        public static boolean isIn4KBlackList(ICastSourceUIDevice iCastSourceUIDevice) {
            JSONObject jSONObjectOptJSONObject;
            JSONObject jSONObjectOptJSONObject2 = iCastSourceUIDevice.commonParams().optJSONObject("player_config");
            if ((jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.optInt("4k_30fps_enable", 0) != 1) && (jSONObjectOptJSONObject = iCastSourceUIDevice.commonParams().optJSONObject("player_config")) != null && jSONObjectOptJSONObject.optInt("4k_30fps_in_black", 0) == 1) {
                return true;
            }
            return false;
        }

        public static JSONObject toJSONObject(ICastSourceUIDevice iCastSourceUIDevice) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("device_name", iCastSourceUIDevice.deviceName());
            jSONObject.put("ip", iCastSourceUIDevice.ip());
            jSONObject.put("port", iCastSourceUIDevice.port());
            jSONObject.put("common_params", iCastSourceUIDevice.commonParams());
            return jSONObject;
        }

        public static void updateCommonParams(ICastSourceUIDevice iCastSourceUIDevice, JSONObject jSONObject) throws JSONException {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "params.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                iCastSourceUIDevice.commonParams().put(next, jSONObject.opt(next));
            }
        }
    }
}

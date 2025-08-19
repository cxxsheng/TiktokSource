package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils;

import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPay3DSChallengeMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayABTestMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayAIMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayALogMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayAuthAliPayMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayBindCard;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayBioShowStateMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayBioSwitchStateMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCcmGetEntryInfoMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCcmRequestDesktopInstallMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCheckAppInstallMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCheckCJPluginMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCheckLivePlugin;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayChooseMediaMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCloseCallbackMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCopyToClipboardMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayCreateRewardedVedioMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayDDCFor3DSMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayDMDeviceFingerprintMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayDYPayMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayDecryptMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayDeviceInfoMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayDisallowCapture;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayDnsPrefetch;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayDyVerifyMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayEncryptMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayFacePPMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayFaceVerificationMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayFaceVerifyFullPage;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayFkmAuthorizeBluetoothMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayFloatingViewMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayGetPhoneInfoMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayGetSettingsMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayGetVipInfo;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayGoSettingsMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayLarkSSOAuthMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayOCRMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayOpenSchemaMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayOperateCertMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPayScoreMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPerformanceTrackerMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPreRenderMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPreconnect;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPrefetchResMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayRrpUpload;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPaySendDeviceInfoMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPaySetDeviceInfo;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPaySignAliPayMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPaySmsVerify;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPaySubscribeEvent;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayTTPayMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayUploadMediaMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.annie_cjh5.XPayHideLoading;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.annie_cjh5.XPayShowLoading;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.annie_cjh5.XPayShowToast;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.fkm.XPaySecurityLockSwitchMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.skm.XPaySkmGetPayeeCodeInfoMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.skm.XPaySkmSavePayeeCodeToAlbumMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.skm.XPaySkmVoiceBroadcastSwitchMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.skm.XPaySkmVoiceCheckMethod;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ContainerUtils {
    public static final ContainerUtils LIZ = new ContainerUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(103));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(104));

    public static Map LIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("ttcjpay.authAlipay", XPayAuthAliPayMethod.class), TuplesKt.to("ttcjpay.bioPaymentShowState", XPayBioShowStateMethod.class), TuplesKt.to("ttcjpay.switchBioPaymentState", XPayBioSwitchStateMethod.class), TuplesKt.to("ttcjpay.encrypt", XPayEncryptMethod.class), TuplesKt.to("ttcjpay.decrypt", XPayDecryptMethod.class), TuplesKt.to("ttcjpay.ocr", XPayOCRMethod.class), TuplesKt.to("ttcjpay.openAppByScheme", XPayOpenSchemaMethod.class), TuplesKt.to("ttcjpay.facepp", XPayFacePPMethod.class), TuplesKt.to("ttcjpay.faceVerification", XPayFaceVerificationMethod.class), TuplesKt.to("ttcjpay.ttpay", XPayTTPayMethod.class), TuplesKt.to("ttcjpay.isAppInstalled", XPayCheckAppInstallMethod.class), TuplesKt.to("ttcjpay.deviceInfo", XPayDeviceInfoMethod.class), TuplesKt.to("ttcjpay.closeCallback", XPayCloseCallbackMethod.class), TuplesKt.to("ttcjpay.goSettings", XPayGoSettingsMethod.class), TuplesKt.to("ttcjpay.abTest", XPayABTestMethod.class), TuplesKt.to("ttcjpay.sendDeviceInfo", XPaySendDeviceInfoMethod.class), TuplesKt.to("ttcjpay.signAlipay", XPaySignAliPayMethod.class), TuplesKt.to("ttcjpay.getPhoneInfo", XPayGetPhoneInfoMethod.class), TuplesKt.to("ttcjpay.chooseMedia", XPayChooseMediaMethod.class), TuplesKt.to("ttcjpay.uploadMedia", XPayUploadMediaMethod.class), TuplesKt.to("ttcjpay.alog", XPayALogMethod.class), TuplesKt.to("ttcjpay.getSettings", XPayGetSettingsMethod.class), TuplesKt.to("ttcjpay.vipInfo", XPayGetVipInfo.class), TuplesKt.to("ttcjpay.smsVerify", XPaySmsVerify.class), TuplesKt.to("ttcjpay.bindCard", XPayBindCard.class), TuplesKt.to("ttcjpay.subscribeEvent", XPaySubscribeEvent.class), TuplesKt.to("ttcjpay.bdpay", XPayDYPayMethod.class), TuplesKt.to("ttcjpay.setDeviceInfo", XPaySetDeviceInfo.class), TuplesKt.to("ttcjpay.copyToClipboard", XPayCopyToClipboardMethod.class), TuplesKt.to("ttcjpay.createRewardedVideo", XPayCreateRewardedVedioMethod.class), TuplesKt.to("ttcjpay.preconnect", XPayPreconnect.class), TuplesKt.to("ttcjpay.payscore", XPayPayScoreMethod.class), TuplesKt.to("ttcjpay.larkAuth", XPayLarkSSOAuthMethod.class), TuplesKt.to("ttcjpay.dsChallenge", XPay3DSChallengeMethod.class), TuplesKt.to("ttcjpay.ddcFor3DS", XPayDDCFor3DSMethod.class), TuplesKt.to("ttcjpay.dmDeviceFingerprint", XPayDMDeviceFingerprintMethod.class), TuplesKt.to("ttcjpay.dnsPrefetch", XPayDnsPrefetch.class), TuplesKt.to("ttcjpay.performanceTracker", XPayPerformanceTrackerMethod.class), TuplesKt.to("ttcjpay.dyVerify", XPayDyVerifyMethod.class), TuplesKt.to("ttcjpay.faceVerifyFullPage", XPayFaceVerifyFullPage.class), TuplesKt.to("ttcjpay.checkLivePlugin", XPayCheckLivePlugin.class), TuplesKt.to("ttcjpay.rrpUpload", XPayRrpUpload.class), TuplesKt.to("ttcjpay.ccmGetEntryInfo", XPayCcmGetEntryInfoMethod.class), TuplesKt.to("ttcjpay.disallowCapture", XPayDisallowCapture.class), TuplesKt.to("ttcjpay.showToast", XPayShowToast.class), TuplesKt.to("ttcjpay.checkCJPlugin", XPayCheckCJPluginMethod.class), TuplesKt.to("ttcjpay.showLoading", XPayShowLoading.class), TuplesKt.to("ttcjpay.hideLoading", XPayHideLoading.class), TuplesKt.to("ttcjpay.prefetchRes", XPayPrefetchResMethod.class), TuplesKt.to("ttcjpay.preRender", XPayPreRenderMethod.class), TuplesKt.to("ttcjpay.operateCert", XPayOperateCertMethod.class), TuplesKt.to("ttcjpay.ai", XPayAIMethod.class), TuplesKt.to("ttcjpay.ccmRequestDesktopInstall", XPayCcmRequestDesktopInstallMethod.class), TuplesKt.to("ttcjpay.authorizeBluetooth", XPayFkmAuthorizeBluetoothMethod.class), TuplesKt.to("ttcjpay.createCountDownWidget", XPayFloatingViewMethod.class), TuplesKt.to("ttcjpay.skmVoiceCheck", XPaySkmVoiceCheckMethod.class), TuplesKt.to("ttcjpay.skmVoiceBroadcastSwitch", XPaySkmVoiceBroadcastSwitchMethod.class), TuplesKt.to("ttcjpay.skmSavePayeeCodeToAlbum", XPaySkmSavePayeeCodeToAlbumMethod.class), TuplesKt.to("ttcjpay.skmGetPayeeCodeInfo", XPaySkmGetPayeeCodeInfoMethod.class), TuplesKt.to("ttcjpay.securityLockSwitch", XPaySecurityLockSwitchMethod.class));
    }

    public static List LIZIZ(JSONArray json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ArrayList arrayList = new ArrayList();
        int length = json.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = json.opt(i);
            if (objOpt instanceof Long) {
                arrayList.add(Long.valueOf(json.optLong(i)));
            } else if (objOpt instanceof Double) {
                arrayList.add(Double.valueOf(json.optDouble(i)));
            } else if (objOpt instanceof Integer) {
                arrayList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(json, i)));
            } else if (objOpt instanceof String) {
                arrayList.add(json.optString(i));
            } else if (objOpt instanceof JSONObject) {
                ContainerUtils containerUtils = LIZ;
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
                containerUtils.getClass();
                arrayList.add(LIZJ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                ContainerUtils containerUtils2 = LIZ;
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(i);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(...)");
                containerUtils2.getClass();
                arrayList.add(LIZIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                arrayList.add(Boolean.valueOf(json.optBoolean(i)));
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public static Map LIZJ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = json.opt(next);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Long.valueOf(json.optLong(next)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Double.valueOf(json.optDouble(next)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Integer.valueOf(json.optInt(next)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNull(next);
                String strOptString = json.optString(next);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                linkedHashMap.put(next, strOptString);
            } else if (objOpt instanceof JSONObject) {
                Intrinsics.checkNotNull(next);
                ContainerUtils containerUtils = LIZ;
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(next);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
                containerUtils.getClass();
                linkedHashMap.put(next, LIZJ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                Intrinsics.checkNotNull(next);
                ContainerUtils containerUtils2 = LIZ;
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(next);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(...)");
                containerUtils2.getClass();
                linkedHashMap.put(next, LIZIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Boolean.valueOf(json.optBoolean(next)));
            }
        }
        return linkedHashMap;
    }
}

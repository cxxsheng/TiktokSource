package com.bytedance.sdk.bridge;

import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.CJJSBModule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class BridgeIndex_null implements IBridgeIndex {
    public static Map<Class<?>, SubscriberInfo> sSubscriberInfoMap = new HashMap();
    public static Map<String, Class<?>> sClassNameMap = new HashMap();

    public void putSubscriberInfoMap(Class<?> cls) throws NoSuchMethodException, SecurityException {
        if (cls.equals(CJJSBModule.class)) {
            try {
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("preConnect", IBridgeContext.class, String.class), "ttcjpay.preconnect", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "urls", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("publishEvent", IBridgeContext.class, String.class, String.class, String.class), "ttcjpay.publishEvent", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "event_name", "", false), new BridgeParamInfo(0, String.class, "params", "", false), new BridgeParamInfo(0, String.class, "timestamp", "", false)});
                Class cls2 = Boolean.TYPE;
                Method declaredMethod = CJJSBModule.class.getDeclaredMethod("checkLivePlugin", IBridgeContext.class, cls2, cls2);
                Boolean bool = Boolean.FALSE;
                putSubscriberInfo(CJJSBModule.class, declaredMethod, "ttcjpay.checkLivePlugin", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, cls2, "is_install_background", bool, false), new BridgeParamInfo(0, cls2, "is_only_check", bool, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("piaMethod", IBridgeContext.class, String.class, JSONObject.class), "pia.rendering.execute", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "url", "", false), new BridgeParamInfo(0, JSONObject.class, "context", null, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("setShareInfo", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.setShareInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "platform", "share_native", false), new BridgeParamInfo(0, String.class, MiPushMessage.KEY_TITLE, "", false), new BridgeParamInfo(0, String.class, "desc", "", false), new BridgeParamInfo(0, String.class, "image", "", false), new BridgeParamInfo(0, String.class, "url", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getMegaObject", IBridgeContext.class, String.class), "ttcjpay.getMegaObject", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "id", "", false)});
                Class cls3 = Integer.TYPE;
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("deviceInfo", IBridgeContext.class, cls3), "ttcjpay.deviceInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, cls3, "type", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("closeWebView", IBridgeContext.class, String.class), "ttcjpay.closeWebview", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "id", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("disallowCapture", IBridgeContext.class, cls3), "ttcjpay.disallowCapture", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, cls3, "disallow", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("openModalView", IBridgeContext.class, String.class, cls3, cls3, String.class, cls3), "ttcjpay.CJModalView", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "url", "", false), new BridgeParamInfo(0, cls3, "enable_animation", 0, false), new BridgeParamInfo(0, cls3, "fullpage", 0, false), new BridgeParamInfo(0, String.class, "background_color", "", false), new BridgeParamInfo(0, cls3, "show_loading", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("openH5", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, cls3, String.class, String.class), "ttcjpay.goH5", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, MiPushMessage.KEY_TITLE, "", false), new BridgeParamInfo(0, String.class, "url", "", false), new BridgeParamInfo(0, String.class, "hide_status_bar", "", false), new BridgeParamInfo(0, String.class, "background_color", "", false), new BridgeParamInfo(0, String.class, "status_bar_text_style", "", false), new BridgeParamInfo(0, String.class, "back_button_color", "", false), new BridgeParamInfo(0, String.class, "back_button_icon", "", false), new BridgeParamInfo(0, String.class, "title_text_color", "", false), new BridgeParamInfo(0, String.class, "title_bar_bg_color", "", false), new BridgeParamInfo(0, String.class, "hide_title_bar", "", false), new BridgeParamInfo(0, String.class, "canvas_mode", "", false), new BridgeParamInfo(0, cls3, "show_loading", 0, false), new BridgeParamInfo(0, String.class, "enable_font_scale", "", false), new BridgeParamInfo(0, String.class, "is_caijing_saas", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("setWebViewInfo", IBridgeContext.class, String.class), "ttcjpay.setWebviewInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "id", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("switchDragBack", IBridgeContext.class, cls3), "ttcjpay.disableDragBack", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, cls3, "disable", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeBackBlock", IBridgeContext.class, String.class, String.class, cls3, String.class, String.class, String.class), "ttcjpay.backBlock", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, MiPushMessage.KEY_TITLE, "", false), new BridgeParamInfo(0, String.class, "context", "", false), new BridgeParamInfo(0, cls3, "policy", 0, false), new BridgeParamInfo(0, String.class, "confirm", "", false), new BridgeParamInfo(0, String.class, "cancel", "", false), new BridgeParamInfo(0, String.class, "enable_animation", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("notifyWebViewVisibility", IBridgeContext.class), "ttcjpay.setVisible", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeCloseAndCallback", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.closeCallback", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "service", "", false), new BridgeParamInfo(0, String.class, "code", "", false), new BridgeParamInfo(0, String.class, "data", "", false), new BridgeParamInfo(0, String.class, "amount", "", false), new BridgeParamInfo(0, String.class, "success_desc", "", false), new BridgeParamInfo(0, String.class, "fail_desc", "", false), new BridgeParamInfo(0, String.class, "callback_id", "", false), new BridgeParamInfo(0, String.class, "ext", "", false), new BridgeParamInfo(0, String.class, "style", "", false), new BridgeParamInfo(0, String.class, "pay_token", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executePay", IBridgeContext.class, String.class), "ttcjpay.pay", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "data", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("showLoading", IBridgeContext.class), "ttcjpay.showLoading", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("hideLoading", IBridgeContext.class), "ttcjpay.hideLoading", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("openPage", IBridgeContext.class, String.class, String.class), "ttcjpay.openPage", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "goto_type", "", false), new BridgeParamInfo(0, String.class, "url", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getAppIsInstalled", IBridgeContext.class, String.class), "ttcjpay.isAppInstalled", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "open_url", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("checkAppInstalled", IBridgeContext.class, String.class), "ttcjpay.checkAppInstalled", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "open_url", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("openAppByScheme", IBridgeContext.class, String.class), "ttcjpay.openAppByScheme", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "app_scheme", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("setDisableHistory", IBridgeContext.class), "ttcjpay.disableHistory", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeSendNotification", IBridgeContext.class, String.class, String.class), "ttcjpay.sendNotification", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "data", "", false), new BridgeParamInfo(0, String.class, "type", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("closeCurrentActivity", IBridgeContext.class, cls3), "ttcjpay.close", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, cls3, "disable_animation", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("sendLog", IBridgeContext.class, String.class, String.class), "ttcjpay.sendLog", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "event", "", false), new BridgeParamInfo(0, String.class, "params", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getABTest", IBridgeContext.class, String.class, String.class), "ttcjpay.abTest", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "ab_setting_key", "", false), new BridgeParamInfo(0, String.class, "isExposure", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("request", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.request", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "url", "", false), new BridgeParamInfo(0, String.class, "method", "", false), new BridgeParamInfo(0, String.class, "dataType", "", false), new BridgeParamInfo(0, String.class, "params", "", false), new BridgeParamInfo(0, String.class, "header", "", false), new BridgeParamInfo(0, String.class, "need_cj_jsb_timestamp", "", false), new BridgeParamInfo(0, String.class, "cj_jsb_fe_invoke_timestamp", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("callHostApp", IBridgeContext.class, String.class, String.class), "ttcjpay.callHostApp", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "method", "", false), new BridgeParamInfo(0, String.class, "data", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("notifyOrderResult", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.notifyOrderResult", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "service", "", false), new BridgeParamInfo(0, String.class, "data", "", false), new BridgeParamInfo(0, String.class, "response", "", false), new BridgeParamInfo(0, String.class, "sign", "", false), new BridgeParamInfo(0, String.class, "sign_type", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeEncrypt", IBridgeContext.class, String.class, String.class, String.class), "ttcjpay.encrypt", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "data", "", false), new BridgeParamInfo(0, String.class, "public_key", "", false), new BridgeParamInfo(0, String.class, "isec_key", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeDecrypt", IBridgeContext.class, String.class), "ttcjpay.decrypt", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "data", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("loginFailure", IBridgeContext.class), "ttcjpay.login", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("goSettings", IBridgeContext.class), "ttcjpay.goSettings", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("payInfo", IBridgeContext.class), "ttcjpay.payInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("updatePayTypeInfo", IBridgeContext.class, String.class, String.class, String.class, String.class), "ttcjpay.updatePayTypeInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "default_pay_channel", "", false), new BridgeParamInfo(0, String.class, "pay_channels", "", false), new BridgeParamInfo(0, String.class, Constants.APP_ID, "", false), new BridgeParamInfo(0, String.class, "merchant_id", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("requestWXH5Payment", IBridgeContext.class, String.class, String.class), "ttcjpay.requestWXH5Payment", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "url", "", false), new BridgeParamInfo(0, String.class, "referer", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("supportFile", IBridgeContext.class), "ttcjpay.supportFile", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("setWebViewText", IBridgeContext.class, String.class, String.class), "ttcjpay.setTitle", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, MiPushMessage.KEY_TITLE, "", false), new BridgeParamInfo(0, String.class, "subTitle", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("authAlipay", IBridgeContext.class, String.class), "ttcjpay.authAlipay", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "infoStr", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("showToast", IBridgeContext.class, String.class), "ttcjpay.showToast", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "message", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("goRecharge", IBridgeContext.class, String.class), "ttcjpay.goRecharge", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "params", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("goMyBankCard", IBridgeContext.class, String.class), "ttcjpay.goMyBankCard", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "params", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("switchBioPaymentState", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.switchBioPaymentState", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "appId", "", false), new BridgeParamInfo(0, String.class, "signType", "", false), new BridgeParamInfo(0, String.class, "sign", "", false), new BridgeParamInfo(0, String.class, "uid", "", false), new BridgeParamInfo(0, String.class, "merchantId", "", false), new BridgeParamInfo(0, String.class, "did", "", false), new BridgeParamInfo(0, String.class, "timestamp", "", false), new BridgeParamInfo(0, String.class, "open", "", false), new BridgeParamInfo(0, String.class, "member_biz_order_no", "", false), new BridgeParamInfo(0, String.class, "verify_type", "", false), new BridgeParamInfo(0, String.class, "verify_info", "", false), new BridgeParamInfo(0, String.class, "is_caijing_saas", "", false), new BridgeParamInfo(0, String.class, "source", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("bioPaymentShowState", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, cls2), "ttcjpay.bioPaymentShowState", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "appId", "", false), new BridgeParamInfo(0, String.class, "signType", "", false), new BridgeParamInfo(0, String.class, "sign", "", false), new BridgeParamInfo(0, String.class, "uid", "", false), new BridgeParamInfo(0, String.class, "merchantId", "", false), new BridgeParamInfo(0, String.class, "did", "", false), new BridgeParamInfo(0, String.class, "timestamp", "", false), new BridgeParamInfo(0, String.class, "is_caijing_saas", "", false), new BridgeParamInfo(0, cls2, "onlyReturnDeviceType", bool, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("prefetchData", IBridgeContext.class, String.class), "ttcjpay.prefetchData", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("doOCR", IBridgeContext.class, String.class, String.class, String.class, String.class, cls3, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.ocr", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "type", "", false), new BridgeParamInfo(0, String.class, "merchant_id", "", false), new BridgeParamInfo(0, String.class, Constants.APP_ID, "", false), new BridgeParamInfo(0, String.class, "rule", "", false), new BridgeParamInfo(0, cls3, "compress_size", 0, false), new BridgeParamInfo(0, String.class, "track_base_param", "", false), new BridgeParamInfo(0, String.class, "frontUploadInteface", "", false), new BridgeParamInfo(0, String.class, "backUploadInteface", "", false), new BridgeParamInfo(0, String.class, "publicKey", "", false), new BridgeParamInfo(0, String.class, "is_caijing_saas", "", false), new BridgeParamInfo(0, String.class, "params", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("sendMonitor", IBridgeContext.class, String.class, String.class, String.class, String.class), "ttcjpay.sendMonitor", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "event", "", false), new BridgeParamInfo(0, String.class, "params", "", false), new BridgeParamInfo(0, String.class, "category", "", false), new BridgeParamInfo(0, String.class, "metric", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("faceVerification", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.faceVerification", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, Scene.SCENE_SERVICE, "", false), new BridgeParamInfo(0, String.class, "ticket", "", false), new BridgeParamInfo(0, String.class, "mode", "", false), new BridgeParamInfo(0, String.class, "cert_app_id", "", false), new BridgeParamInfo(0, String.class, "eventParams", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("loginAPI", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.loginAPI", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "merchant_id", "", false), new BridgeParamInfo(0, String.class, Constants.APP_ID, "", false), new BridgeParamInfo(0, String.class, "tagAid", "", false), new BridgeParamInfo(0, String.class, "loginMode", "", false), new BridgeParamInfo(0, String.class, "loginExt", "", false), new BridgeParamInfo(0, String.class, "track_base_params", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("authRealName", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.CJAuth", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, Constants.APP_ID, "", false), new BridgeParamInfo(0, String.class, "merchant_id", "", false), new BridgeParamInfo(0, String.class, "log_data", "", false), new BridgeParamInfo(0, String.class, "theme", "", false), new BridgeParamInfo(0, String.class, Scene.SCENE_SERVICE, "", false), new BridgeParamInfo(0, String.class, "style", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("pay", IBridgeContext.class, String.class, String.class, cls3, String.class, String.class), "ttcjpay.ttpay", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "sdk_info", "", false), new BridgeParamInfo(0, String.class, "ext", "", false), new BridgeParamInfo(0, cls3, "service", 0, false), new BridgeParamInfo(0, String.class, "sub_way", "", false), new BridgeParamInfo(0, String.class, "referer", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getPhoneInfo", IBridgeContext.class), "ttcjpay.getPhoneInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("blockNativeBack", IBridgeContext.class), "ttcjpay.blockNativeBack", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("signAliPay", IBridgeContext.class, String.class), "ttcjpay.signAlipay", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "sign_params", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("doFaceWithKS", IBridgeContext.class, String.class, String.class), "ttcjpay.facepp", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "url", "", false), new BridgeParamInfo(0, String.class, "return_url", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("sendPageStatus", IBridgeContext.class, cls3, String.class, String.class), "ttcjpay.sendPageStatus", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, cls3, "code", 0, false), new BridgeParamInfo(0, String.class, "url", "", false), new BridgeParamInfo(0, String.class, "err_msg", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("sendDeviceInfo", IBridgeContext.class, String.class), "ttcjpay.sendDeviceInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, Scene.SCENE_SERVICE, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("setDeviceInfo", IBridgeContext.class, cls3, String.class), "ttcjpay.setDeviceInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, cls3, "page", 0, false), new BridgeParamInfo(0, String.class, "action", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("downloadPdfFile", IBridgeContext.class, String.class, String.class), "ttcjpay.downloadFile", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "download_url", "", false), new BridgeParamInfo(0, String.class, "file_name", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("chooseMedia", IBridgeContext.class, String.class, String.class, cls3, String.class, cls3), "ttcjpay.chooseMedia", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "camera_type", "", false), new BridgeParamInfo(0, String.class, "source_type", "", false), new BridgeParamInfo(0, cls3, "compress_size", 0, false), new BridgeParamInfo(0, String.class, "save_to_dcim", "", false), new BridgeParamInfo(0, cls3, "maxCount", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("uploadMedia", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, cls3, String.class, String.class), "ttcjpay.uploadMedia", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "file_path", "", false), new BridgeParamInfo(0, String.class, "header", "", false), new BridgeParamInfo(0, String.class, "params", "", false), new BridgeParamInfo(0, String.class, "public_key", "", false), new BridgeParamInfo(0, String.class, "isec_key", "", false), new BridgeParamInfo(0, cls3, "compress_limit", 0, false), new BridgeParamInfo(0, String.class, "url", "", false), new BridgeParamInfo(0, String.class, "is_caijing_saas", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("alog", IBridgeContext.class, String.class, String.class, String.class), "ttcjpay.alog", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "level", "", false), new BridgeParamInfo(0, String.class, "tag", "", false), new BridgeParamInfo(0, String.class, "log", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getH5InitTime", IBridgeContext.class), "ttcjpay.getH5InitTime", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getVipInfo", IBridgeContext.class), "ttcjpay.vipInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getAppInfo", IBridgeContext.class), "ttcjpay.getAppInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("dypay", IBridgeContext.class, String.class), "ttcjpay.dypay", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "sdk_info", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("saveImgToAlbum", IBridgeContext.class, String.class, String.class), "ttcjpay.saveImgToAlbum", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "dataURL", "", false), new BridgeParamInfo(0, String.class, "extension", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("copyToClipboard", IBridgeContext.class, String.class), "ttcjpay.copyToClipboard", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "text", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("copyToClipboard", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.faceVerifyFullPage", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, Constants.APP_ID, "", false), new BridgeParamInfo(0, String.class, "merchant_id", "", false), new BridgeParamInfo(0, String.class, "order_id", "", false), new BridgeParamInfo(0, String.class, "server_source", "", false), new BridgeParamInfo(0, String.class, "risk_source", "", false), new BridgeParamInfo(0, String.class, "live_route", "", false), new BridgeParamInfo(0, String.class, "is_signed", "", false), new BridgeParamInfo(0, String.class, "configuration_params", "", false), new BridgeParamInfo(0, String.class, "ext_params", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("cjAi", IBridgeContext.class, String.class, JSONObject.class), "ttcjpay.ai", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "biz", "", false), new BridgeParamInfo(0, JSONObject.class, "params", null, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("dnsPrefetch", IBridgeContext.class, String.class), "ttcjpay.dnsPrefetch", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "host", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("performanceTracker", IBridgeContext.class, String.class), "ttcjpay.performanceTracker", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "event_list", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("ccmGetEntryInfo", IBridgeContext.class), "ttcjpay.ccmGetEntryInfo", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("dyVerify", IBridgeContext.class, String.class, String.class), "ttcjpay.dyVerify", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "verify_id", "", false), new BridgeParamInfo(0, String.class, "verify_token", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("createBtmChain", IBridgeContext.class, String.class, cls2), "createBtmChain", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "btm", "", false), new BridgeParamInfo(0, cls2, "enter_new_page", bool, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("registerBtmPage", IBridgeContext.class, String.class), "registerBtmPage", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "btm", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("operateCert", IBridgeContext.class, String.class, JSONObject.class), "ttcjpay.operateCert", "protected", "ASYNC", new BridgeParamInfo[]{new BridgeParamInfo(1), new BridgeParamInfo(0, String.class, "action_type", "", false), new BridgeParamInfo(0, JSONObject.class, "action_params", null, false)});
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.br.bri5", "pusub6ima", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                sSubscriberInfoMap.remove(CJJSBModule.class);
            }
        }
    }

    private void getSubscriberClassMap() {
        try {
            sClassNameMap.put("ttcjpay.preconnect", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.publishEvent", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.checkLivePlugin", CJJSBModule.class);
            sClassNameMap.put("pia.rendering.execute", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.setShareInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.getMegaObject", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.deviceInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.closeWebview", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.disallowCapture", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.CJModalView", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goH5", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.setWebviewInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.disableDragBack", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.backBlock", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.setVisible", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.closeCallback", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.pay", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.showLoading", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.hideLoading", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.openPage", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.isAppInstalled", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.checkAppInstalled", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.openAppByScheme", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.disableHistory", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendNotification", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.close", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendLog", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.abTest", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.request", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.callHostApp", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.notifyOrderResult", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.encrypt", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.decrypt", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.login", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goSettings", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.payInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.updatePayTypeInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.requestWXH5Payment", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.supportFile", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.setTitle", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.authAlipay", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.showToast", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goRecharge", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goMyBankCard", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.switchBioPaymentState", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.bioPaymentShowState", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.prefetchData", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.ocr", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendMonitor", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.faceVerification", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.loginAPI", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.CJAuth", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.ttpay", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.getPhoneInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.blockNativeBack", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.signAlipay", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.facepp", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendPageStatus", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendDeviceInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.setDeviceInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.downloadFile", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.chooseMedia", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.uploadMedia", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.alog", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.getH5InitTime", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.vipInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.getAppInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.dypay", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.saveImgToAlbum", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.copyToClipboard", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.faceVerifyFullPage", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.ai", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.dnsPrefetch", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.performanceTracker", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.ccmGetEntryInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.dyVerify", CJJSBModule.class);
            sClassNameMap.put("createBtmChain", CJJSBModule.class);
            sClassNameMap.put("registerBtmPage", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.operateCert", CJJSBModule.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.bri5", "gsub6clama", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.sdk.bridge.IBridgeIndex
    public void getSubscriberClassMap(Map<String, Class<?>> map) {
        getSubscriberClassMap();
        map.putAll(sClassNameMap);
    }

    @Override // com.bytedance.sdk.bridge.IBridgeIndex
    public void getSubscriberInfoMap(Map<Class<?>, SubscriberInfo> map, String str) throws NoSuchMethodException, SecurityException {
        if (sClassNameMap.isEmpty()) {
            getSubscriberClassMap();
        }
        if (sClassNameMap.containsKey(str)) {
            putSubscriberInfoMap(sClassNameMap.get(str));
        }
        map.putAll(sSubscriberInfoMap);
    }

    public static void putSubscriberInfo(Class<?> cls, Method method, String str, String str2, String str3, BridgeParamInfo[] bridgeParamInfoArr) throws SecurityException {
        SubscriberInfo subscriberInfo;
        method.setAccessible(true);
        if (sSubscriberInfoMap.containsKey(cls)) {
            subscriberInfo = sSubscriberInfoMap.get(cls);
        } else {
            subscriberInfo = new SubscriberInfo();
            sSubscriberInfoMap.put(cls, subscriberInfo);
        }
        subscriberInfo.putMethodInfo(str, new BridgeMethodInfo(method, str, str2, str3, bridgeParamInfoArr));
    }
}

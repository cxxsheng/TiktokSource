package com.ss.android.ugc.aweme.cert;

import X.C0UM7;
import X.C2014807o7;
import X.C2219141BmX;
import X.C2219181Bmb;
import X.C393501Yc;
import X.C491001ov;
import X.C775800UOp;
import X.C959220axZ;
import X.InterfaceC807610VfQ;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cert.manager.BytedCertSdk;
import com.ss.android.cert.manager.BytedCertSdkInitParam;
import com.ss.android.cert.manager.CertManager;
import com.ss.android.cert.manager.ablity.ICertDialogDepend;
import com.ss.android.cert.manager.ablity.ICertLoadingDialog;
import com.ss.android.cert.manager.ablity.ICertMonitorConfig;
import com.ss.android.cert.manager.constants.ErrorConstant;
import com.ss.android.cert.manager.utils.net.BCNetworkUtils;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aliyun_verify_api.AliYunVerifyProxy;
import com.ss.android.ugc.aweme.aliyun_verify_api.IAliYunFacade;
import com.ss.android.ugc.aweme.cert.preload.CertPreloadServiceImpl;
import com.ss.android.ugc.aweme.cert.settings.CertFaceCycleUiSettings;
import com.ss.android.ugc.aweme.cert.settings.CertFaceWbFrameBuffSettings;
import com.ss.android.ugc.aweme.cert.settings.CertMergeRequestSettings;
import com.ss.android.ugc.aweme.cert.settings.CertUploadFailVideoSettings;
import com.ss.android.ugc.aweme.cert_api.AwemeCertProxy;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import com.ss.android.ugc.aweme.cert_api.model.FaceLiveResult;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS164S0400000_47;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class CertServiceImpl implements CertService {
    public static volatile CertServiceImpl LIZJ;
    public final String LIZ = "falcon/webcast_douyin/page/certification/index.html";
    public boolean LIZIZ;

    public static CertServiceImpl LJIIIIZZ() {
        if (LIZJ == null) {
            synchronized (CertServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new CertServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public static CertService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CertService.class, false);
        if (serviceFromMap != null) {
            return (CertService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final String getBytedCertVersionCode() {
        String bytedCertVersionCode;
        AwemeCertProxy awemeCertProxy = AwemeCertProxy.INSTANCE;
        awemeCertProxy.tryLoadCertPlugin();
        IAwemeCert cert = awemeCertProxy.getCert();
        if (cert == null || (bytedCertVersionCode = cert.getBytedCertVersionCode()) == null) {
            return "";
        }
        return bytedCertVersionCode;
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final void tryInit() throws IllegalAccessException, InstantiationException {
        boolean booleanValue;
        if (this.LIZIZ) {
            return;
        }
        CertManager.getInstance().setMonitor(new ICertMonitorConfig() { // from class: X.19Oy
            @Override // com.ss.android.cert.manager.ablity.ICertMonitorConfig
            public final int getAppId() {
                return AppContextManager.INSTANCE.getAppId();
            }

            @Override // com.ss.android.cert.manager.ablity.ICertMonitorConfig
            public void onEvent(String str, JSONObject jSONObject) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.cert.impl.AwemeCertMonitorConfig", "com.ss.android.ugc.aweme.cert.impl.AwemeCertMonitorConfig", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        });
        CertManager.getInstance().injectComplianceAdapter(true);
        BytedCertSdkInitParam bytedCertSdkInitParam = new BytedCertSdkInitParam();
        bytedCertSdkInitParam.setPermissionParam(new BytedCertSdkInitParam.PermissionParam(false, MapsKt__MapsKt.hashMapOf(TuplesKt.to("android.permission-group.CAMERA", "用于拍照、录制视频、视频通话、直播、扫一扫及实名认证场景下的校验"), TuplesKt.to("android.permission-group.MICROPHONE", "用于拍摄、直播、视频或语音通话等录音或通讯场景")), MapsKt__MapsKt.hashMapOf(TuplesKt.to("en", MapsKt__MapsKt.hashMapOf(TuplesKt.to("android.permission-group.CAMERA", "It is used for verification in scenarios such as taking photos, recording videos, video calls, live streaming, scanning, and identity verification."), TuplesKt.to("android.permission-group.MICROPHONE", "It is used for verification in scenarios such as taking photos, recording videos, video calls, live streaming, scanning, and identity verification."))))));
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("enable_close_duration", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cer.set1.clo87", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            booleanValue = false;
        }
        bytedCertSdkInitParam.setEnableReportQualityInfo(booleanValue);
        bytedCertSdkInitParam.setUseCameraV2(true);
        bytedCertSdkInitParam.setLocalTest(false);
        bytedCertSdkInitParam.setNfcParams(new BytedCertSdkInitParam.NfcParams("01SJ2305101719506267"));
        bytedCertSdkInitParam.setCnNetAuthParams(new BytedCertSdkInitParam.CnNetAuthParams("00000044", "0007"));
        C393501Yc c393501Yc = CertUploadFailVideoSettings.LIZ;
        bytedCertSdkInitParam.setRecordUploadFailVideo(CertUploadFailVideoSettings.LIZJ);
        ArrayList arrayList = new ArrayList();
        C491001ov c491001ov = CertFaceCycleUiSettings.LIZ;
        for (C2014807o7 c2014807o7 : ((C491001ov) CertFaceCycleUiSettings.LIZIZ.getValue()).LIZ()) {
            arrayList.add(new BytedCertSdkInitParam.FaceDetectCycleConfig(c2014807o7.LIZ(), c2014807o7.LIZLLL(), c2014807o7.LIZJ()));
        }
        bytedCertSdkInitParam.setFaceDetectCycleConfig(arrayList);
        C959220axZ c959220axZ = CertMergeRequestSettings.LIZ;
        bytedCertSdkInitParam.setMergeAuthInit(CertMergeRequestSettings.LIZJ);
        bytedCertSdkInitParam.setMergeCompareResult(CertMergeRequestSettings.LIZLLL);
        C775800UOp c775800UOp = CertFaceWbFrameBuffSettings.LIZ;
        bytedCertSdkInitParam.setInfoDetectFrameBuff(CertFaceWbFrameBuffSettings.LIZJ);
        bytedCertSdkInitParam.setCertDialogDepend(new ICertDialogDepend() { // from class: X.1Bmv
            @Override // com.ss.android.cert.manager.ablity.ICertDialogDepend
            public final boolean showAlertDialog(ICertDialogDepend.AlertDialogParams alertDialogParams) {
                return false;
            }

            @Override // com.ss.android.cert.manager.ablity.ICertDialogDepend
            public final ICertLoadingDialog showLoading(Context context, String str) {
                Intrinsics.checkNotNull(context);
                final DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(context, str);
                return new ICertLoadingDialog() { // from class: X.1Bmw
                    @Override // com.ss.android.cert.manager.ablity.ICertLoadingDialog
                    public final void dismiss() {
                        dmtLoadingDialog.dismiss();
                    }

                    @Override // com.ss.android.cert.manager.ablity.ICertLoadingDialog
                    public final void show() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
                    }
                };
            }
        });
        bytedCertSdkInitParam.setPluginParams(new BytedCertSdkInitParam.PluginParams() { // from class: X.1Bmd
            @Override // com.ss.android.cert.manager.BytedCertSdkInitParam.PluginParams
            public final boolean isAliyunPluginLoaded() {
                return CertPreloadServiceImpl.LJFF().LIZJ();
            }

            @Override // com.ss.android.cert.manager.BytedCertSdkInitParam.PluginParams
            public final boolean isCertPluginLoaded() {
                return CertPreloadServiceImpl.LJFF().LIZIZ();
            }

            @Override // com.ss.android.cert.manager.BytedCertSdkInitParam.PluginParams
            public final void tryPreloadAliyunPlugin(final BytedCertSdkInitParam.PluginParams.PluginPreloadCallback pluginPreloadCallback) {
                CertPreloadServiceImpl.LJFF().LJ(AppContextManager.INSTANCE.getApplicationContext(), false, new InterfaceC2219371Bmu() { // from class: X.1Bma
                    @Override // X.InterfaceC2219371Bmu
                    public final void onFinish(boolean z, boolean z2) {
                        if (z) {
                            AliYunVerifyProxy aliYunVerifyProxy = AliYunVerifyProxy.INSTANCE;
                            aliYunVerifyProxy.tryLoadAliYunVerifyPlugin();
                            IAliYunFacade facade = aliYunVerifyProxy.getFacade();
                            if (facade != null) {
                                facade.install(AppContextManager.INSTANCE.getApplicationContext());
                            }
                        }
                        BytedCertSdkInitParam.PluginParams.PluginPreloadCallback pluginPreloadCallback2 = pluginPreloadCallback;
                        if (pluginPreloadCallback2 != null) {
                            pluginPreloadCallback2.onFinish(z, z2);
                        }
                    }
                });
            }

            @Override // com.ss.android.cert.manager.BytedCertSdkInitParam.PluginParams
            public final void tryPreloadCertPlugin(final BytedCertSdkInitParam.PluginParams.PluginPreloadCallback pluginPreloadCallback) {
                CertPreloadServiceImpl.LJFF().LIZLLL(AppContextManager.INSTANCE.getApplicationContext(), false, new InterfaceC2219371Bmu() { // from class: X.1BmZ
                    @Override // X.InterfaceC2219371Bmu
                    public final void onFinish(boolean z, boolean z2) {
                        if (z) {
                            AwemeCertProxy awemeCertProxy = AwemeCertProxy.INSTANCE;
                            awemeCertProxy.tryLoadCertPlugin();
                            IAwemeCert cert = awemeCertProxy.getCert();
                            if (cert != null) {
                                cert.setWebEventCallback(new C204923150k(null));
                            }
                        }
                        BytedCertSdkInitParam.PluginParams.PluginPreloadCallback pluginPreloadCallback2 = pluginPreloadCallback;
                        if (pluginPreloadCallback2 != null) {
                            pluginPreloadCallback2.onFinish(z, z2);
                        }
                    }
                });
            }
        });
        BytedCertSdk.init(bytedCertSdkInitParam);
        HashMap map = new HashMap();
        NetUtil.putCommonParams(map, true);
        for (Map.Entry entry : map.entrySet()) {
            BCNetworkUtils.putGeneralParam((String) entry.getKey(), (String) entry.getValue());
        }
        this.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final boolean LIZ(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        Uri uri = Uri.parse(result);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (queryParameterNames != null && (!queryParameterNames.isEmpty())) {
            for (String str : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str);
                if (Intrinsics.areEqual(str, "ignore_result")) {
                    booleanRef.element = Intrinsics.areEqual(queryParameter, "true");
                } else if (queryParameter != null && queryParameter.length() > 0) {
                    linkedHashMap.put(str, queryParameter);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle ");
        sb.append(result);
        ALog.i("CertServiceImpl", StringBuilderCache.release(sb));
        LJFF(currentActivity, new HashMap<>(linkedHashMap), new IAwemeCert.H5CallbackProxy() { // from class: X.08C0
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.H5CallbackProxy
            public final void onH5Close(final JSONObject data) {
                Intrinsics.checkNotNullParameter(data, "data");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onH5Close ");
                sb2.append(data);
                ALog.i("CertServiceImpl", StringBuilderCache.release(sb2));
                if (!booleanRef.element) {
                    try {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "AwemeCertManager_handleH5CloseCallbackData_handler");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.08C1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String string;
                                JSONObject jSONObject = data;
                                if (jSONObject != null) {
                                    string = JSONObjectProtectorUtils.getString(jSONObject, "error_msg");
                                } else {
                                    string = null;
                                }
                                if (Intrinsics.areEqual(string, "certificate_success")) {
                                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "实名认证通过").show();
                                } else {
                                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "实名认证未通过").show();
                                }
                            }
                        }, 1000L);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cer.awe99", "hh5clocal1d", "org/json/JSONException", ProfileManager.VERSION);
                        ALog.v("AwemeCertManager", "JSONException : " + e.getMessage());
                    }
                }
            }
        }, new IAwemeCert.IWebEventCallbackProxy() { // from class: X.0Vpt
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IWebEventCallbackProxy
            public void onWebEvent(String str2, JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                String strOptString;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onWebEvent ");
                sb2.append(str2);
                sb2.append(", ");
                sb2.append(jSONObject);
                ALog.i("CertServiceImpl", StringBuilderCache.release(sb2));
                if (jSONObject != null && jSONObject.has("ext_data") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_data")) != null && jSONObjectOptJSONObject.has("errror")) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("errror");
                    String strOptString2 = null;
                    if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("message")) != null && strOptString.length() != 0) {
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        if (jSONObjectOptJSONObject2 != null) {
                            strOptString2 = jSONObjectOptJSONObject2.optString("message");
                        }
                        DmtToast.makePositiveToast(applicationContext, strOptString2).show();
                    }
                }
            }
        });
        return true;
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final void startBytedCertFlow(Context context, HashMap<String, String> dict, IAwemeCert.ICertResultCallbackProxy<AwemeCertResult> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2219181Bmb.LJFF(context, "startBytedCertFlow", new ALambdaS320S0300000_47(context, (Context) dict, (HashMap<String, String>) callback, (IAwemeCert.ICertResultCallbackProxy<AwemeCertResult>) 20));
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final void LJI(Context context, String str, final InterfaceC807610VfQ<Boolean> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            if (SettingsManager.getInstance().getBooleanValue("enable_webcast_cert_interceptor", false) && str != null) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = str.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) this.LIZ, false, 2, (Object) null)) {
                    Uri uri = Uri.parse(str);
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("decision_strategy", "live_upgrade_auth_v3"), TuplesKt.to("auth_decision", "true"));
                    for (String str2 : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str2);
                        if (queryParameter != null) {
                            mapHashMapOf.put(str2, queryParameter);
                        }
                    }
                    startBytedCertFlow(context, mapHashMapOf, new IAwemeCert.ICertResultCallbackProxy<AwemeCertResult>() { // from class: X.0Vj4
                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                        public final void onCertResult(int i, String str3, BaseResult baseResult) {
                            boolean z;
                            InterfaceC807610VfQ<Boolean> interfaceC807610VfQ = callback;
                            Integer num = (Integer) ErrorConstant.Client.ERROR_GREY_STRATEGY_BLOCK.first;
                            if (num != null && i == num.intValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            interfaceC807610VfQ.callback(Boolean.valueOf(z));
                        }
                    });
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cer.set1.liv428", "ena", "java/lang/Throwable", ProfileManager.VERSION);
        }
        callback.callback(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final void LIZLLL(Context context, IAwemeCert.FaceLivenessParams params, IAwemeCert.FaceLiveProxyCallback callback, C0UM7 c0um7) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2219181Bmb.LJFF(context, "startFaceLiveness", new ALambdaS164S0400000_47(context, params, callback, c0um7, 10));
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final void LJFF(Activity activity, HashMap<String, String> userInfo, IAwemeCert.H5CallbackProxy h5Callback, IAwemeCert.IWebEventCallbackProxy webEventCallback) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(h5Callback, "h5Callback");
        Intrinsics.checkNotNullParameter(webEventCallback, "webEventCallback");
        LIZJ(activity, userInfo, h5Callback, webEventCallback, false);
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final void LIZJ(final Activity activity, final HashMap<String, String> userInfo, final IAwemeCert.H5CallbackProxy h5Callback, final IAwemeCert.IWebEventCallbackProxy webEventCallback, final boolean z) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(h5Callback, "h5Callback");
        Intrinsics.checkNotNullParameter(webEventCallback, "webEventCallback");
        C2219181Bmb.LJFF(activity, "startBytedCert", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.cert.AwemeCertManager$startBytedCert$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                final Activity activity2 = activity;
                final HashMap<String, String> map = userInfo;
                final IAwemeCert.H5CallbackProxy h5CallbackProxy = h5Callback;
                final IAwemeCert.IWebEventCallbackProxy iWebEventCallbackProxy = webEventCallback;
                boolean z2 = z;
                AwemeCertProxy awemeCertProxy = AwemeCertProxy.INSTANCE;
                awemeCertProxy.tryLoadCertPlugin();
                AliYunVerifyProxy aliYunVerifyProxy = AliYunVerifyProxy.INSTANCE;
                aliYunVerifyProxy.tryLoadAliYunVerifyPlugin();
                final IAwemeCert cert = awemeCertProxy.getCert();
                if (cert != null && activity2 != null) {
                    IAliYunFacade facade = aliYunVerifyProxy.getFacade();
                    if (facade != null) {
                        facade.install(activity2);
                    }
                    if (!map.containsKey("use_new_api")) {
                        map.put("use_new_api", "true");
                    }
                    cert.setTheme(C2219181Bmb.LIZIZ(activity2, z2));
                    TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.1BmY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            cert.startBytedCert(activity2, map, new C204923150k(iWebEventCallbackProxy), null, h5CallbackProxy);
                        }
                    });
                    C2219141BmX.LIZ(0, "start_byted_cert");
                } else {
                    C2219141BmX.LIZ(-10000, "start_byted_cert");
                    ALog.e("AwemeCertManager", "startBytedCert without plugin installed");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error_code", -10000);
                    h5CallbackProxy.onH5Close(jSONObject);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final void LIZIZ(Context context, String identityName, String identityCode, HashMap dict, final IAwemeCert.ICertResultCallbackProxy callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityName, "identityName");
        Intrinsics.checkNotNullParameter(identityCode, "identityCode");
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2219181Bmb.LJFF(context, "startFaceLiveness", new ALambdaS320S0300000_47(context, new IAwemeCert.FaceLivenessParams(dict, null, null, null, identityName, identityCode, true), new IAwemeCert.FaceLiveProxyCallback() { // from class: X.0mxY
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
            public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject) {
                Integer numValueOf;
                if (jSONObject != null) {
                    numValueOf = Integer.valueOf(jSONObject.optInt("remained_times"));
                } else {
                    numValueOf = null;
                }
                callback.onCertResult(i, str, new FaceLiveResult(str2, numValueOf, null, jSONObject));
            }
        }, 21));
    }

    @Override // com.ss.android.ugc.aweme.cert_api.CertService
    public final void LJ(Context context, String identityName, String identityCode, HashMap<String, String> dict, boolean z, IAwemeCert.FaceLiveProxyCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityName, "identityName");
        Intrinsics.checkNotNullParameter(identityCode, "identityCode");
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2219181Bmb.LIZLLL(context, identityName, identityCode, dict, z, callback);
    }
}

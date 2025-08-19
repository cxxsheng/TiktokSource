package com.ss.android.cert.manager.jsb;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.ss.android.cert.manager.BytedCertSdkInitParam;
import com.ss.android.cert.manager.BytedCertSdkManager;
import com.ss.android.cert.manager.CertManager;
import com.ss.android.cert.manager.api.ICertInitTask;
import com.ss.android.cert.manager.callback.CertResultCallback;
import com.ss.android.cert.manager.jsb.idl.AbsCertOpenByteCertMethodIDL;
import com.ss.android.cert.manager.model.CertResult;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class CertOpenByteCertMethod extends AbsCertOpenByteCertMethodIDL {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public final AbsCertOpenByteCertMethodIDL.CertOpenByteCertResultModel parseCertResult(CertResult certResult, boolean z) throws JSONException {
        AbsCertOpenByteCertMethodIDL.CertOpenByteCertResultModel certOpenByteCertResultModel = (AbsCertOpenByteCertMethodIDL.CertOpenByteCertResultModel) XBridgeResultModelArguments.INSTANCE.createModel(AbsCertOpenByteCertMethodIDL.CertOpenByteCertResultModel.class);
        certOpenByteCertResultModel.setErrorCode(Integer.valueOf(certResult.getCode()));
        certOpenByteCertResultModel.setErrorMsg(certResult.getMessage());
        certOpenByteCertResultModel.setTicket(certResult.getTicket());
        certOpenByteCertResultModel.setCertStatus(Integer.valueOf(certResult.getCertStatus()));
        certOpenByteCertResultModel.setManualStatus(Integer.valueOf(certResult.getManualStatus()));
        certOpenByteCertResultModel.setAgeRange(Integer.valueOf(certResult.getAgeRange()));
        if (z) {
            if (!TextUtils.isEmpty(certResult.getSdkData())) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sdk_data", certResult.getSdkData());
                    Map<String, Object> mapJsonToMap = ConvertUtils.INSTANCE.jsonToMap(jSONObject);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, Object> entry : mapJsonToMap.entrySet()) {
                        if (entry.getValue() != null) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    certOpenByteCertResultModel.setExtData(linkedHashMap);
                    return certOpenByteCertResultModel;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.cer.man.js.cer3", "pacerres", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return certOpenByteCertResultModel;
        }
        try {
            ConvertUtils convertUtils = ConvertUtils.INSTANCE;
            JSONObject extra = certResult.getExtra();
            Intrinsics.checkExpressionValueIsNotNull(extra, "certResult.extra");
            Map<String, Object> mapJsonToMap2 = convertUtils.jsonToMap(extra);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, Object> entry2 : mapJsonToMap2.entrySet()) {
                if (entry2.getValue() != null) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            certOpenByteCertResultModel.setExtData(linkedHashMap2);
            return certOpenByteCertResultModel;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.cer.man.js.cer3", "pacerres", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return certOpenByteCertResultModel;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public /* bridge */ /* synthetic */ void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) {
        handle(iBDXBridgeContext, (AbsCertOpenByteCertMethodIDL.CertOpenByteCertParamModel) xBaseParamModel, (CompletionBlock<AbsCertOpenByteCertMethodIDL.CertOpenByteCertResultModel>) completionBlock);
    }

    public void handle(final IBDXBridgeContext iBDXBridgeContext, final AbsCertOpenByteCertMethodIDL.CertOpenByteCertParamModel certOpenByteCertParamModel, final CompletionBlock<AbsCertOpenByteCertMethodIDL.CertOpenByteCertResultModel> completionBlock) {
        Object objNewInstance;
        BytedCertSdkManager bytedCertSdkManager = BytedCertSdkManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(bytedCertSdkManager, "BytedCertSdkManager.getInstance()");
        BytedCertSdkInitParam.PluginParams pluginParams = bytedCertSdkManager.getPluginParams();
        if (pluginParams != null) {
            CertOpenByteCertMethod$handle$certLoadCallback$1 certOpenByteCertMethod$handle$certLoadCallback$1 = new CertOpenByteCertMethod$handle$certLoadCallback$1(this, pluginParams, iBDXBridgeContext, certOpenByteCertParamModel, completionBlock);
            if (pluginParams.isCertPluginLoaded()) {
                certOpenByteCertMethod$handle$certLoadCallback$1.onFinish(true, false);
                return;
            } else {
                pluginParams.tryPreloadCertPlugin(certOpenByteCertMethod$handle$certLoadCallback$1);
                return;
            }
        }
        CertManager certManager = CertManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(certManager, "CertManager.getInstance()");
        if (certManager.isBytedCertReady()) {
            openByteCert(iBDXBridgeContext, certOpenByteCertParamModel, completionBlock);
            return;
        }
        try {
            objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.bytedcert.adapter.CertInitTaskAdapter").newInstance();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.cer.man.js.cer3", "h", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (objNewInstance != null) {
            ((ICertInitTask) objNewInstance).init();
            new PthreadTimer("CertOpenByteCertMethod").schedule(new TransmitTimerTask() { // from class: com.ss.android.cert.manager.jsb.CertOpenByteCertMethod$handle$$inlined$schedule$1
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    try {
                        StackCarrier.replay(this);
                        com_ss_android_cert_manager_jsb_CertOpenByteCertMethod$handle$$inlined$schedule$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public void com_ss_android_cert_manager_jsb_CertOpenByteCertMethod$handle$$inlined$schedule$1_fork_by_async_run() {
                    this.this$0.handle(iBDXBridgeContext, certOpenByteCertParamModel, completionBlock);
                }
            }, 100L);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.ss.android.cert.manager.api.ICertInitTask");
    }

    public final void openByteCert(IBDXBridgeContext iBDXBridgeContext, final AbsCertOpenByteCertMethodIDL.CertOpenByteCertParamModel certOpenByteCertParamModel, final CompletionBlock<AbsCertOpenByteCertMethodIDL.CertOpenByteCertResultModel> completionBlock) {
        Activity ownerActivity = iBDXBridgeContext.getOwnerActivity();
        if (ownerActivity != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Scene.SCENE_SERVICE, certOpenByteCertParamModel.getScene());
            String flow = certOpenByteCertParamModel.getFlow();
            if (flow != null) {
                linkedHashMap.put("flow", flow);
            }
            String ticket = certOpenByteCertParamModel.getTicket();
            if (ticket != null) {
                linkedHashMap.put("ticket", ticket);
            }
            String certAppId = certOpenByteCertParamModel.getCertAppId();
            if (certAppId != null) {
                linkedHashMap.put("cert_app_id", certAppId);
            }
            Map<String, Object> extraParams = certOpenByteCertParamModel.getExtraParams();
            if (extraParams != null) {
                for (String str : extraParams.keySet()) {
                    if (!TextUtils.isEmpty(str) && extraParams.get(str) != null) {
                        linkedHashMap.put(str, String.valueOf(extraParams.get(str)));
                    }
                }
            }
            Map<String, Object> h5QueryParams = certOpenByteCertParamModel.getH5QueryParams();
            if (h5QueryParams != null) {
                for (String str2 : h5QueryParams.keySet()) {
                    if (!TextUtils.isEmpty(str2) && h5QueryParams.get(str2) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("h5-params-");
                        sb.append(str2);
                        linkedHashMap.put(StringBuilderCache.release(sb), String.valueOf(h5QueryParams.get(str2)));
                    }
                }
            }
            String identityName = certOpenByteCertParamModel.getIdentityName();
            if (identityName != null) {
                linkedHashMap.put("identity_name", identityName);
            }
            String identityCode = certOpenByteCertParamModel.getIdentityCode();
            if (identityCode != null) {
                linkedHashMap.put("identity_code", identityCode);
            }
            CertResultCallback certResultCallback = new CertResultCallback() { // from class: com.ss.android.cert.manager.jsb.CertOpenByteCertMethod$openByteCert$certCallback$1
                @Override // com.ss.android.cert.manager.callback.CertResultCallback
                public final void onCertResult(CertResult certResult) {
                    if (certResult == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "certResult is null", null, 4, null);
                    } else {
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, this.this$0.parseCertResult(certResult, Intrinsics.areEqual(certOpenByteCertParamModel.getFaceOnly(), Boolean.TRUE)), null, 2, null);
                    }
                }
            };
            if (Intrinsics.areEqual(certOpenByteCertParamModel.getFaceOnly(), Boolean.TRUE)) {
                CertManager.getInstance().startFaceLiveness(ownerActivity, linkedHashMap, certResultCallback);
                return;
            } else {
                CertManager.getInstance().startCertFlow(ownerActivity, linkedHashMap, certResultCallback);
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "bridgeContext.getOwnerActivity() return null", null, 4, null);
    }
}

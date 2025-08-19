package com.ss.android.cert.manager;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cert.manager.ablity.ICertCompliance;
import com.ss.android.cert.manager.ablity.ICertMonitorConfig;
import com.ss.android.cert.manager.ablity.IEventParamsInterceptor;
import com.ss.android.cert.manager.ablity.IExceptionCallback;
import com.ss.android.cert.manager.ablity.INetWork;
import com.ss.android.cert.manager.ablity.IRequestExtraInterceptor;
import com.ss.android.cert.manager.ablity.RequestPermissionListener;
import com.ss.android.cert.manager.api.IAliyunCert;
import com.ss.android.cert.manager.api.IBytedCert;
import com.ss.android.cert.manager.bpea.DefaultCertCompliance;
import com.ss.android.cert.manager.callback.CertCallback;
import com.ss.android.cert.manager.callback.CertResultCallback;
import com.ss.android.cert.manager.constants.ErrorConstant;
import com.ss.android.cert.manager.model.CertResult;
import com.ss.android.cert.manager.utils.event.EventLogUtils;
import com.ss.android.cert.manager.utils.net.CertRequestCallback;
import com.ss.android.cert.manager.utils.net.CertRequestUtils;
import com.ss.android.cert.manager.utils.net.CertResponse;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class CertManager {
    public static volatile CertManager instance;
    public IAliyunCert aliyunCert;
    public IBytedCert bytedCert;
    public ICertCompliance certCompliance;
    public ICertMonitorConfig mCertMonitorConfig;
    public IExceptionCallback mExceptionCallback;
    public INetWork mNetWork;
    public RequestPermissionListener mRequestPermissionListener;
    public final Map<Class<?>, IRequestExtraInterceptor> requestExtraInterceptors = new HashMap();
    public final Map<Class<?>, IEventParamsInterceptor> eventParamsInterceptors = new HashMap();

    public ICertCompliance getCertCompliance() {
        return this.certCompliance;
    }

    public IExceptionCallback getExceptionCallback() {
        return this.mExceptionCallback;
    }

    public ICertMonitorConfig getMonitor() {
        return this.mCertMonitorConfig;
    }

    public INetWork getNetWork() {
        return this.mNetWork;
    }

    public RequestPermissionListener getRequestPermissionListener() {
        return this.mRequestPermissionListener;
    }

    private boolean isAliyunReady() {
        if (this.aliyunCert != null) {
            return true;
        }
        return false;
    }

    public Collection<IEventParamsInterceptor> getEventParamsInterceptors() {
        return this.eventParamsInterceptors.values();
    }

    public Collection<IRequestExtraInterceptor> getRequestExtraInterceptors() {
        return this.requestExtraInterceptors.values();
    }

    public boolean isBytedCertReady() {
        if (this.bytedCert != null) {
            return true;
        }
        return false;
    }

    public CertManager() throws IllegalAccessException, InstantiationException {
        injectAdapter();
        injectComplianceAdapter(false);
    }

    public static CertManager getInstance() {
        if (instance == null) {
            synchronized (CertManager.class) {
                if (instance == null) {
                    instance = new CertManager();
                    EventLogUtils.eventSdkSessionLaunch();
                }
            }
        }
        return instance;
    }

    private void injectAdapter() throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.bytedcert.adapter.monitor.CertMonitorAdapter").newInstance();
            if (objNewInstance instanceof ICertMonitorConfig) {
                this.mCertMonitorConfig = (ICertMonitorConfig) objNewInstance;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.cer1", "injada", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            Object objNewInstance2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.bytedcert.adapter.network.NetWorkAdapter").newInstance();
            if (objNewInstance2 instanceof INetWork) {
                this.mNetWork = (INetWork) objNewInstance2;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.cer.man.cer1", "injada", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public void registerAliyunCert(IAliyunCert iAliyunCert) {
        this.aliyunCert = iAliyunCert;
    }

    public void setCompliance(ICertCompliance iCertCompliance) {
        this.certCompliance = iCertCompliance;
    }

    public void setExceptionCallback(IExceptionCallback iExceptionCallback) {
        this.mExceptionCallback = iExceptionCallback;
    }

    public void setMonitor(ICertMonitorConfig iCertMonitorConfig) {
        this.mCertMonitorConfig = iCertMonitorConfig;
    }

    public void setNetWork(INetWork iNetWork) {
        this.mNetWork = iNetWork;
    }

    public void setRequestPermissionListener(RequestPermissionListener requestPermissionListener) {
        this.mRequestPermissionListener = requestPermissionListener;
    }

    public String getAliyunMetaInfos(Context context) {
        if (isAliyunReady()) {
            return this.aliyunCert.getMetaInfos(context);
        }
        return null;
    }

    public void injectComplianceAdapter(boolean z) throws IllegalAccessException, InstantiationException {
        if (z) {
            ICertCompliance iCertCompliance = this.certCompliance;
            if (iCertCompliance == null || (iCertCompliance instanceof DefaultCertCompliance)) {
                try {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.bytedcert.adapter.bpea.CertComplianceAdapter").newInstance();
                    if (objNewInstance instanceof ICertCompliance) {
                        this.certCompliance = (ICertCompliance) objNewInstance;
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.cer.man.cer1", "injcom17ada", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            return;
        }
        if (!(this.certCompliance instanceof DefaultCertCompliance)) {
            this.certCompliance = new DefaultCertCompliance();
        }
    }

    public void registerBytedCert(IBytedCert iBytedCert) {
        this.bytedCert = iBytedCert;
        if (iBytedCert != null) {
            if (iBytedCert.getExtraInterceptor() != null) {
                this.requestExtraInterceptors.put(IBytedCert.class, iBytedCert.getExtraInterceptor());
            }
            if (iBytedCert.getEventParamsInterceptor() != null) {
                this.eventParamsInterceptors.put(IBytedCert.class, iBytedCert.getEventParamsInterceptor());
            }
        }
    }

    public void authDecision(Map<String, String> map, final CertCallback certCallback) {
        CertRequestUtils.authDecision(map, new CertRequestCallback() { // from class: X.1Bfe
            @Override // com.ss.android.cert.manager.utils.net.CertRequestCallback
            public final void onRequestFinish(CertResponse certResponse) {
                this.LIZ.lambda$authDecision$1(certCallback, certResponse);
            }
        });
    }

    public void greyStrategy(String str, final CertCallback certCallback) {
        HashMap map = new HashMap();
        map.put("enter_from", str);
        CertRequestUtils.getGreyStrategy(map, new CertRequestCallback() { // from class: X.1Bfd
            @Override // com.ss.android.cert.manager.utils.net.CertRequestCallback
            public final void onRequestFinish(CertResponse certResponse) {
                this.LIZ.lambda$greyStrategy$0(certCallback, certResponse);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$greyStrategy$0(CertCallback certCallback, CertResponse certResponse) {
        JSONObject jSONObject;
        if (certResponse.success && (jSONObject = certResponse.jsonData) != null && jSONObject.optInt("strategy") == 1 && isBytedCertReady()) {
            certCallback.callback(new CertResponse(true, certResponse.jsonData));
        } else {
            certCallback.callback(new CertResponse(ErrorConstant.Client.ERROR_GREY_STRATEGY_BLOCK));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$authDecision$1(CertCallback certCallback, CertResponse certResponse) {
        try {
            if (certResponse.success && certResponse.jsonData != null && isBytedCertReady()) {
                certCallback.callback(new CertResponse(true, new JSONObject(certResponse.jsonData.optString("decision_result"))));
            } else {
                certCallback.callback(new CertResponse(ErrorConstant.Client.ERROR_GREY_STRATEGY_BLOCK));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.cer1", "lam132dec12", "org/json/JSONException", ProfileManager.VERSION);
            certCallback.callback(new CertResponse(ErrorConstant.Client.ERROR_GREY_STRATEGY_BLOCK));
        }
    }

    public boolean openAliyunFaceLive(Context context, Map<String, String> map, CertCallback certCallback) {
        if (isAliyunReady()) {
            this.aliyunCert.doFaceLiveness(context, map, certCallback);
            return true;
        }
        certCallback.callback(new CertResponse(ErrorConstant.Client.ERROR_CERT_UNREGISTER));
        return false;
    }

    public void startCertFlow(Activity activity, Map<String, String> map, CertResultCallback certResultCallback) {
        if (isBytedCertReady()) {
            this.bytedCert.startCertFlow(activity, map, certResultCallback);
        } else {
            certResultCallback.onCertResult(new CertResult(ErrorConstant.Client.ERROR_CERT_UNREGISTER));
        }
    }

    public void startFaceLiveness(Activity activity, Map<String, String> map, CertResultCallback certResultCallback) {
        if (isBytedCertReady()) {
            this.bytedCert.startFaceLiveness(activity, map, certResultCallback);
        } else {
            certResultCallback.onCertResult(new CertResult(ErrorConstant.Client.ERROR_CERT_UNREGISTER));
        }
    }
}

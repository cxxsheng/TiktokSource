package com.tt.miniapphost.ad.support;

import O.O;
import android.app.Application;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.ad.util.TTAdUtils;
import com.tt.miniapphost.process.HostProcessBridge;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AdNetworkListener implements INetworkListener {
    public static final BdpBpeaDeviceInfoService mBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
    public String mCarrier;
    public String mCommonParams;
    public String mMCCMNC;

    public String getCarrier() {
        if (TextUtils.isEmpty(this.mCarrier)) {
            initCarrierMNC();
        }
        return this.mCarrier;
    }

    public String getMCCMNC() {
        if (TextUtils.isEmpty(this.mMCCMNC)) {
            initCarrierMNC();
        }
        return this.mMCCMNC;
    }

    public void initCarrierMNC() {
        TelephonyManager telephonyManager;
        Application application = TTAdUtils.getApplication();
        if (application != null && (telephonyManager = (TelephonyManager) application.getSystemService("phone")) != null) {
            BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = mBpeaDeviceInfoService;
            String networkOperatorName = bdpBpeaDeviceInfoService.getNetworkOperatorName(telephonyManager, "bpea-miniapp_ad_networkListener_initCarrierMNC_getNetworkOperatorName");
            if (!TextUtils.isEmpty(networkOperatorName)) {
                this.mCarrier = Uri.encode(networkOperatorName);
            }
            String networkOperator = bdpBpeaDeviceInfoService.getNetworkOperator(telephonyManager, "bpea-miniapp_ad_networkListener_initCarrierMNC_getNetworkOperator");
            if (!TextUtils.isEmpty(networkOperator)) {
                this.mMCCMNC = Uri.encode(networkOperator);
            }
        }
    }

    private void initCommonParams() {
        JSONObject netCommonParams = HostProcessBridge.getNetCommonParams();
        if (netCommonParams != null) {
            try {
                Iterator<String> itKeys = netCommonParams.keys();
                StringBuilder sb = new StringBuilder();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = netCommonParams.optString(next);
                        sb.append("&");
                        sb.append(next);
                        sb.append("=");
                        sb.append(strOptString);
                    }
                }
                this.mCommonParams = sb.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.sup.adn5", "incomp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AdNetworkListener", e);
            }
        }
        BdpLogger.d("AdNetworkListener", netCommonParams);
    }

    public void handleException(final INetworkListener.NetworkCallback networkCallback) {
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapphost.ad.support.AdNetworkListener.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                networkCallback.onFail(2, "http request is error");
            }
        });
    }

    public String doGet(String str) throws Exception {
        BdpResponse bdpResponse = ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(TTAdUtils.getApplication(), str, null, BdpRequest.FromSource.ad, null);
        if (bdpResponse != null) {
            return bdpResponse.getStringBody();
        }
        throw new Exception("null response");
    }

    public String requestGet(String str) {
        synchronized (this) {
            String str2 = this.mCommonParams;
            if (str2 == null || !str2.contains("iid")) {
                initCommonParams();
            }
        }
        return doGet(O.C(str, "&carrier=", getCarrier(), "&mcc_mnc=", getMCCMNC(), this.mCommonParams));
    }

    public void handResponse(final String str, final INetworkListener.NetworkCallback networkCallback) {
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapphost.ad.support.AdNetworkListener.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!TextUtils.isEmpty(str)) {
                    networkCallback.onSuccess(str);
                } else {
                    networkCallback.onFail(1, "response is empty");
                }
            }
        });
    }

    @Override // com.ss.android.excitingvideo.INetworkListener
    public void requestGet(final String str, final INetworkListener.NetworkCallback networkCallback) {
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapphost.ad.support.AdNetworkListener.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AdNetworkListener.this.handResponse(AdNetworkListener.this.requestGet(str), networkCallback);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.min1.ad.sup.AdNetworkListener$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AdNetworkListener.this.handleException(networkCallback);
                }
            }
        });
    }
}

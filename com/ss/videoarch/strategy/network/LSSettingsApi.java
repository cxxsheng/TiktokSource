package com.ss.videoarch.strategy.network;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.strategy.networkStrategy.SettingsManager;
import com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
public class LSSettingsApi {
    public long firstSendRequestTime;
    public boolean mFirstCheckResponse;
    public Handler mHandler;
    public boolean mIsSyncing;
    public int mRetryTimes;
    public final ThreadPoolApi mThreadPoolApi;
    public long sendRequestTime;
    public long AUTO_RETRY_SYNC_INTERVAL = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public int MAX_RETRY_TIMES = 5;
    public SettingsManager mSettingsManager = SettingsManager.getInstance();
    public final Set<Listener> listeners = new HashSet();

    public interface Listener {
        void onSettingsUpdated(String str);
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public void addListener(Listener listener) {
        this.listeners.add(listener);
    }

    public void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public void postHttpRequest(final String str, final boolean z) {
        if (this.mIsSyncing) {
            return;
        }
        this.mIsSyncing = true;
        if (z) {
            sendRequest(str, z);
        } else {
            this.mThreadPoolApi.execute(new Runnable() { // from class: com.ss.videoarch.strategy.network.LSSettingsApi.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LSSettingsApi.this.sendRequest(str, z);
                }
            });
        }
    }

    public LSSettingsApi(ThreadPoolApi threadPoolApi, HttpApi httpApi) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LSSettingsApi_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.firstSendRequestTime = -1L;
        this.sendRequestTime = -1L;
        this.mFirstCheckResponse = true;
        this.mIsSyncing = false;
        this.mRetryTimes = 0;
        this.mThreadPoolApi = threadPoolApi;
    }

    public void sendRequest(final String str, final boolean z) {
        this.AUTO_RETRY_SYNC_INTERVAL = LSSettings.inst().mAutoRetrySyncInterval;
        this.MAX_RETRY_TIMES = LSSettings.inst().mMaxRetryTimes;
        final boolean[] zArr = {false};
        this.sendRequestTime = System.currentTimeMillis();
        SettingsManager.ResponseData responseDataSendRequest = this.mSettingsManager.sendRequest(str);
        DnsOptimizer.inst().mResponseStatusCode = responseDataSendRequest.statusCode;
        DnsOptimizer.inst().mResponseCost = (int) (System.currentTimeMillis() - this.sendRequestTime);
        responseDataSendRequest.responseCost = (int) (System.currentTimeMillis() - this.sendRequestTime);
        zArr[0] = LSSettings.inst().init(responseDataSendRequest);
        if (z) {
            this.mIsSyncing = false;
            checkResponse(zArr, str, z);
        } else {
            this.mHandler.post(new Runnable() { // from class: com.ss.videoarch.strategy.network.LSSettingsApi.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LSSettingsApi lSSettingsApi = LSSettingsApi.this;
                    lSSettingsApi.mIsSyncing = false;
                    lSSettingsApi.checkResponse(zArr, str, z);
                }
            });
        }
    }

    private void scheduleAutoPostHttpRequest(long j, final String str, final boolean z) {
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        this.mHandler.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.network.LSSettingsApi.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LSSettingsApi.this.postHttpRequest(str, z);
            }
        }, j);
    }

    public void checkResponse(boolean[] zArr, String str, boolean z) {
        if (!zArr[0]) {
            int i = this.mRetryTimes + 1;
            this.mRetryTimes = i;
            if (i > this.MAX_RETRY_TIMES) {
                DnsOptimizer.inst().mRetryFailStopSchedule = true;
                return;
            } else {
                scheduleAutoPostHttpRequest(this.AUTO_RETRY_SYNC_INTERVAL, str, z);
                return;
            }
        }
        if (this.mFirstCheckResponse) {
            DnsOptimizer.inst().mFirstResponseCost = (int) (System.currentTimeMillis() - this.firstSendRequestTime);
            this.mFirstCheckResponse = false;
            if (LSSettings.inst().mGetHotDomains == 1) {
                scheduleAutoPostHttpRequest(LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mHotDomainTTL * 1000, str, z);
            }
        }
        this.mRetryTimes = 0;
        Iterator<Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onSettingsUpdated(str);
        }
    }
}

package com.ss.videoarch.strategy.utils.smartStrategy;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYDIDCallback;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PTYNormalCallback;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYSettingsCallback;
import com.bytedance.pitaya.api.PTYSetupCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PTYUIDCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYRequestConfig;
import com.bytedance.pitaya.api.bean.PTYSetupInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.feature.store.PTYFeatureProducer;
import com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.featureCenter.FeatureFactory;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseLogInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class PitayaWrapper {
    public static volatile PitayaWrapper sInstance;
    public final String TAG;
    public String mAppId;
    public String mChannel;
    public String mDeviceId;
    public int mEnableInitByStrategy;
    public Handler mHandler;
    public PitayaBridge mPitayaBridge;
    public JSONObject mStrategyInfo;
    public StreamStrategyFeatureProducer mStreamStrategyFeatureProducer;
    public long mTimeToInit;
    public String mUserId;

    public boolean getPtyInitResult() {
        return PitayaCoreFactory.getCore(this.mAppId).isReady();
    }

    public void updatePtyPacketAll() {
        PitayaCoreFactory.getCore(this.mAppId).requestUpdateAll();
    }

    public static PitayaWrapper inst() {
        if (sInstance == null) {
            synchronized (PitayaWrapper.class) {
                if (sInstance == null) {
                    sInstance = new PitayaWrapper();
                }
            }
        }
        return sInstance;
    }

    public void registerPTYFeatureProducer() {
        this.mStreamStrategyFeatureProducer = new StreamStrategyFeatureProducer();
        PTYFeatureStoreInstance.INSTANCE.getFeatureStore().registerFeatureProducer(this.mStreamStrategyFeatureProducer, new PTYNormalCallback() { // from class: com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper.6
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
            }
        });
    }

    public PitayaWrapper() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PitayaWrapper_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.TAG = "PitayaWrapper";
        this.mAppId = "330361";
        this.mStrategyInfo = null;
        this.mDeviceId = "";
        this.mUserId = "";
        this.mChannel = "";
        this.mTimeToInit = 180000L;
        this.mEnableInitByStrategy = -1;
        this.mPitayaBridge = new PitayaBridge();
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public void removeMessageFromPacket(String str) {
        PitayaCoreFactory.getCore(this.mAppId).removeMessageHandler(str);
    }

    public void setUpPty(Context context) {
        IPitayaCore core = PitayaCoreFactory.getCore(this.mAppId);
        String str = this.mAppId;
        BaseLogInfo.inst();
        core.setup(context, new PTYSetupInfo(str, "1.10.236.1", this.mChannel, new PTYDIDCallback() { // from class: com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper.2
            @Override // com.bytedance.pitaya.api.PTYDIDCallback
            public String getDid() {
                return PitayaWrapper.this.mDeviceId;
            }
        }, new PTYUIDCallback() { // from class: com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper.3
            @Override // com.bytedance.pitaya.api.PTYUIDCallback
            public String getUid() {
                return PitayaWrapper.this.mUserId;
            }
        }, null, new PTYSettingsCallback() { // from class: com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper.4
            @Override // com.bytedance.pitaya.api.PTYSettingsCallback
            public JSONObject getSettings(String str2) {
                String str3 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPitayaABSettingsParams;
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        return new JSONObject().put(MiPushMessage.KEY_CONTENT, new JSONObject(str3));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.ut.sma11.PitayaWrapper$4", "gset1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return null;
                    }
                }
                return null;
            }
        }, 2, true, null, 2, null, false, false, null), new PTYSetupCallback() { // from class: com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper.5
            @Override // com.bytedance.pitaya.api.PTYSetupCallback
            public void onResult(boolean z, PTYError pTYError) {
                Handler handler = PitayaWrapper.this.mHandler;
                if (handler != null && z) {
                    QmiHandler.removeMessages2(handler, 1028);
                    PitayaWrapper.this.mHandler.sendEmptyMessage(1028);
                }
            }
        });
    }

    /* loaded from: classes3.dex */
    public static class StreamStrategyFeatureProducer extends PTYFeatureProducer {
        public final String FEATURE_GROUP_NAME = "live_stream_strategy_feature_group";

        @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
        public String getGroupName() {
            return "live_stream_strategy_feature_group";
        }

        @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
        public float getNumericFeature(String str, JSONObject jSONObject) {
            return 0.0f;
        }

        @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
        public JSONArray getSeqFeature(String str, JSONObject jSONObject) {
            return null;
        }

        @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
        public String getStringFeature(String str, JSONObject jSONObject) {
            return null;
        }

        @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
        public JSONObject getDictFeature(String str, JSONObject jSONObject) {
            return FeatureFactory.inst().featureFetch(jSONObject, "2", "");
        }
    }

    public void downloadPtyPacket(String str, PTYPackageCallback pTYPackageCallback) {
        PitayaCoreFactory.getCore(this.mAppId).downloadPackage(str, pTYPackageCallback);
    }

    public void getMessageFromPacket(String str, PTYMessageHandler pTYMessageHandler) {
        PitayaCoreFactory.getCore(this.mAppId).registerMessageHandler(str, pTYMessageHandler);
    }

    public void queryPtyPackage(String str, PTYPackageCallback pTYPackageCallback) {
        PitayaCoreFactory.getCore(this.mAppId).queryPackage(str, pTYPackageCallback);
    }

    public void registerApplogRunEvent(String str, PTYTaskResultCallback pTYTaskResultCallback) {
        PitayaCoreFactory.getCore(this.mAppId).registerApplogRunEventCallback(str, pTYTaskResultCallback);
    }

    public void removeApplogRunEvent(String str, PTYTaskResultCallback pTYTaskResultCallback) {
        PitayaCoreFactory.getCore(this.mAppId).removeApplogRunEventCallback(str);
    }

    public void updatePtyPacket(String str, PTYRequestConfig pTYRequestConfig, PTYPackageCallback pTYPackageCallback) {
        PitayaCoreFactory.getCore(this.mAppId).requestUpdate(str, pTYRequestConfig, pTYPackageCallback);
    }

    public boolean runPtyPacket(String str, JSONObject jSONObject, PTYTaskResultCallback pTYTaskResultCallback) {
        if (getPtyInitResult()) {
            PitayaCoreFactory.getCore(this.mAppId).runTask(str, new PTYTaskData(jSONObject), new PTYTaskConfig(true, null, (float) LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mRunPtyPackageWaitTime), pTYTaskResultCallback);
            return true;
        }
        return false;
    }

    public void init(final Context context, JSONObject jSONObject, String str) {
        Handler handler;
        this.mStrategyInfo = jSONObject;
        this.mAppId = str;
        if (jSONObject != null) {
            if (jSONObject.has("device_id")) {
                this.mDeviceId = this.mStrategyInfo.optString("device_id");
            }
            if (this.mStrategyInfo.has("user_id")) {
                this.mUserId = this.mStrategyInfo.optString("user_id");
            }
            if (this.mStrategyInfo.has("channel")) {
                this.mChannel = this.mStrategyInfo.optString("channel");
            }
        }
        HostSetupWatcher hostSetupWatcher = HostSetupWatcher.INSTANCE;
        if (hostSetupWatcher.isHostSetup()) {
            setUpPty(context);
            return;
        }
        hostSetupWatcher.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper.1
            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
            public void onHostSetup(boolean z) {
                Handler handler2;
                PitayaWrapper pitayaWrapper = PitayaWrapper.this;
                if (pitayaWrapper.mEnableInitByStrategy == 1 && (handler2 = pitayaWrapper.mHandler) != null) {
                    QmiHandler.removeMessages2(handler2, 1026);
                }
                if (z) {
                    PitayaWrapper.this.setUpPty(context);
                }
            }
        });
        if (this.mEnableInitByStrategy != 1 || (handler = this.mHandler) == null) {
            return;
        }
        handler.sendEmptyMessageDelayed(1026, this.mTimeToInit);
    }
}

package com.bytedance.vcloud.networkpredictor;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Map;
import java.util.Timer;

/* loaded from: classes42.dex */
public class AwemeSpeedPredictor implements ISpeedPredictor, ISpeedPredictorAwemeListener {
    public ISpeedPredictorAwemePredictor mAwemeRealPredictor;
    public ISpeedPredictorListener mSpeedPredictorListener;
    public Timer timer;

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public void close() {
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public float getAverageDownloadSpeed(int i, int i2, boolean z) {
        return -1.0f;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public Map<String, String> getDownloadSpeed(int i) {
        return null;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public float getLastPredictConfidence() {
        return -1.0f;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public String getMultidimensionalDownloadSpeeds() {
        return null;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public SpeedPredictorResultCollection getMultidimensionalDownloadSpeedsObj() {
        return null;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public String getMultidimensionalPredictSpeeds() {
        return null;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public SpeedPredictorResultCollection getMultidimensionalPredictSpeedsObj() {
        return null;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public String getVersion() {
        return "A1.8.0";
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public void prepare() {
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public void release() {
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public void setConfigInfo(Map map) {
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public void setSpeedQueueSize(int i) {
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public void start() {
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public void update(ISpeedRecordOld iSpeedRecordOld, Map<String, Integer> map) {
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public void update(String str, Map<String, Integer> map) {
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemeListener
    public String getCountry() {
        return this.mSpeedPredictorListener.getCountry();
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemeListener
    public String getFilesCachePath() {
        return this.mSpeedPredictorListener.getFilesCachePath();
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemeListener
    public Object getIOExecutor() {
        return this.mSpeedPredictorListener.getIOExecutor();
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemeListener
    public String getNetworkType() {
        return this.mSpeedPredictorListener.getNetworkType();
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemeListener
    public int getPhoneSignal() {
        return this.mSpeedPredictorListener.getPhoneSignal();
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public float getPredictSpeed() {
        return getPredictSpeed(0);
    }

    public void stopCalculate() {
        this.timer.cancel();
    }

    public void startCalculate() {
        PthreadTimer pthreadTimer = new PthreadTimer("awemeSpeedPredictor");
        this.timer = pthreadTimer;
        pthreadTimer.schedule(new TransmitTimerTask() { // from class: com.bytedance.vcloud.networkpredictor.AwemeSpeedPredictor.1
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay(this);
                    com_bytedance_vcloud_networkpredictor_AwemeSpeedPredictor$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public void com_bytedance_vcloud_networkpredictor_AwemeSpeedPredictor$1_fork_by_async_run() {
                AwemeSpeedPredictor.this.mAwemeRealPredictor.calculateSpeed();
            }
        }, 500L, 500L);
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public float getPredictSpeed(int i) {
        return (float) this.mAwemeRealPredictor.getSpeed();
    }

    public AwemeSpeedPredictor(ISpeedPredictorListener iSpeedPredictorListener) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        this.mSpeedPredictorListener = iSpeedPredictorListener;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.vcloud.iesnetworkpredictnative.NetworkSpeedManager");
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.networkpredictor.AwemeSpeedPredictor", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        this.mAwemeRealPredictor = (ISpeedPredictorAwemePredictor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", new Class[0]), null, new Object[0]);
        this.mSpeedPredictorListener = iSpeedPredictorListener;
    }

    public void setupAlgorithmTypeAndConfig(int i, ISpeedPredictorMLConfig iSpeedPredictorMLConfig) {
        if (i == 4) {
            Timer timer = this.timer;
            if (timer != null) {
                timer.cancel();
            }
            this.mAwemeRealPredictor.setSpeedAlgorithmType(4);
            return;
        }
        if (i != 5) {
            return;
        }
        this.mAwemeRealPredictor.setPredictorListener(this);
        this.mAwemeRealPredictor.configMlModel(iSpeedPredictorMLConfig);
        this.mAwemeRealPredictor.setSpeedAlgorithmType(5);
        startCalculate();
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorAwemeListener
    public boolean getDownFileState(String str, String str2, String str3) {
        return this.mSpeedPredictorListener.getDownFileState(str, str2, str3);
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictor
    public void update(long j, long j2, long j3) {
        if (j2 <= 0) {
            return;
        }
        double d = j;
        this.mAwemeRealPredictor.monitorVideoSpeed((8.0d * d) / (j2 / 1000.0d), d, j2);
    }
}

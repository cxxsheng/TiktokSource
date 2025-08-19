package com.bytedance.ug.sdk.luckydog.base.keep;

import android.text.TextUtils;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes37.dex */
public class ConfigUpdateManager {
    public ICallback mConfigUpdateCallback;
    public Timer mTimer;
    public TimerTask mTimerTask;

    public interface ICallback {
        void onConfigUpdate(String str);
    }

    public static class Singleton {
        public static ConfigUpdateManager sInstance = new ConfigUpdateManager();
    }

    public ConfigUpdateManager() {
    }

    public static ConfigUpdateManager getInstance() {
        return Singleton.sInstance;
    }

    public void destroy() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer = null;
        }
        TimerTask timerTask = this.mTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.mTimerTask = null;
        }
    }

    public void init(ICallback iCallback) {
        this.mTimer = new PthreadTimer("ConfigUpdateManager");
        this.mConfigUpdateCallback = iCallback;
        TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: com.bytedance.ug.sdk.luckydog.base.keep.ConfigUpdateManager.1
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay(this);
                    com_bytedance_ug_sdk_luckydog_base_keep_ConfigUpdateManager$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public void com_bytedance_ug_sdk_luckydog_base_keep_ConfigUpdateManager$1_fork_by_async_run() {
                String deviceId = LuckyDogApiConfigManager.INSTANCE.getDeviceId();
                if (TextUtils.isEmpty(deviceId)) {
                    return;
                }
                LuckyDogLogger.d("ConfigUpdateManager", "ConfigUpdateManager onConfigUpdate");
                ICallback iCallback2 = ConfigUpdateManager.this.mConfigUpdateCallback;
                if (iCallback2 != null) {
                    iCallback2.onConfigUpdate(deviceId);
                }
                ConfigUpdateManager.this.destroy();
            }
        };
        this.mTimerTask = transmitTimerTask;
        this.mTimer.schedule(transmitTimerTask, 0L, 100L);
    }
}

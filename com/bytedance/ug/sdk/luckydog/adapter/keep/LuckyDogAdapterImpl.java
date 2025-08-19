package com.bytedance.ug.sdk.luckydog.adapter.keep;

import X.C0JY9;
import X.C1146870fqE;
import android.app.Activity;
import android.hardware.SensorManager;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ug.sdk.lucky.service.motion.IMotionListener;
import com.bytedance.ug.sdk.lucky.service.motion.IMotionListenerConfig;
import com.bytedance.ug.sdk.lucky.service.motion.IMotionService;
import com.bytedance.ug.sdk.lucky.service.motion.MotionLevel;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerTaskService;
import com.bytedance.ug.sdk.luckydog.adapter.manager.LuckyDogTabOperator;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* loaded from: classes19.dex */
public class LuckyDogAdapterImpl extends EmptyLifecycleCallback implements ILuckyDogAdapterApi {
    public volatile SensorManager mSensorManager;
    public volatile String mShakeBusinessId;

    public LuckyDogAdapterImpl() {
        LifecycleSDK.registerAppLifecycleCallback(this);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi
    public void dismissTabIcon() {
        IOperator iOperator = LuckyDogTabOperator.LIZ;
        IOperator iOperator2 = LuckyDogTabOperator.LIZ;
        if (iOperator2 != null) {
            iOperator2.recoverDefault(EntranceComponents.Icon);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi
    public void dismissTabLottie() {
        IOperator iOperator = LuckyDogTabOperator.LIZ;
        IOperator iOperator2 = LuckyDogTabOperator.LIZ;
        if (iOperator2 != null) {
            iOperator2.recoverDefault(EntranceComponents.Lottie);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi
    public void dismissTabTips() {
        IOperator iOperator = LuckyDogTabOperator.LIZ;
        IOperator iOperator2 = LuckyDogTabOperator.LIZ;
        if (iOperator2 != null) {
            iOperator2.recoverDefault(EntranceComponents.Tips);
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public void onEnterActivityForeground(Activity activity) {
        super.onEnterActivityForeground(activity);
        if (!TextUtils.isEmpty(this.mShakeBusinessId) && LuckyDogApiConfigManager.INSTANCE.getAppId() == 2329 && "com.ss.android.ugc.aweme.main.MainActivity".equals(activity.getClass().getName())) {
            removeShakeListener(this.mShakeBusinessId);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi
    public void removeShakeListener(String str) {
        LuckyDogLogger.i("LuckyDogAdapterImpl", "removeShakeListener() on call");
        IMotionService iMotionService = (IMotionService) ServiceManager.get().getService(IMotionService.class);
        if (iMotionService != null && !TextUtils.isEmpty(str)) {
            iMotionService.unRegisterMotionListener(str);
            iMotionService.stopShakeSensor();
            this.mShakeBusinessId = null;
            return;
        }
        LuckyDogLogger.i("LuckyDogAdapterImpl", "removeShakeListener() service为空，或者businessId为空，返回");
    }

    public void handleSceneTimeUpdate(HashMap<String, Long> map, C0JY9 c0jy9) {
        HashMap map2 = new HashMap();
        map2.putAll(map);
        if (c0jy9 != null && map2.size() > 0) {
            HashMap map3 = new HashMap();
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (Object obj : map2.keySet()) {
                Long l = (Long) map2.get(obj);
                if (l != null && l.longValue() != 0) {
                    int iIntValue = l.intValue() / 1000;
                    if ("scene_app_lifecycle".equals(obj)) {
                        i = iIntValue;
                    } else {
                        i2 += iIntValue;
                        map3.put(obj, Integer.valueOf(iIntValue));
                    }
                    z = true;
                }
            }
            if (z) {
                c0jy9.onTimeUpdate(i, i2, map3);
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi
    public void registerTimeTask(final String str, final int i, final C0JY9 c0jy9) {
        ITimerTaskService iTimerTaskService = (ITimerTaskService) ServiceManager.get().getService(ITimerTaskService.class);
        if (iTimerTaskService == null) {
            LuckyDogLogger.i("LuckyDogAdapterImpl", "registerTimeTask() taskService is null; return ");
        } else {
            LuckyDogLogger.i("LuckyDogAdapterImpl", "registerTimeTask() 开始执行计时任务");
            iTimerTaskService.executeTask(new ITimerTask() { // from class: com.bytedance.ug.sdk.luckydog.adapter.keep.LuckyDogAdapterImpl.1
                @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask
                public String getTaskId() {
                    return str;
                }

                @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask
                public long timeInterval() {
                    return i * 1000;
                }

                @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask
                public String[] getTimerScenes() {
                    return new String[]{"scene_app_lifecycle", "scene_video", "scene_album_feed", "scene_album_detail", "scene_feed_live"};
                }

                @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask
                public void onSceneTimeUpdate(final HashMap<String, Long> map) {
                    LuckyDogLogger.i("LuckyDogAdapterImpl", "onSceneTimeUpdate() 时长更新了");
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                        Runnable runnable = new Runnable() { // from class: com.bytedance.ug.sdk.luckydog.adapter.keep.LuckyDogAdapterImpl.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                LuckyDogAdapterImpl.this.handleSceneTimeUpdate(map, c0jy9);
                            }
                        };
                        luckyDogSDKConfigManager.getClass();
                        LuckyDogSDKConfigManager.LIZ(runnable);
                        return;
                    }
                    LuckyDogAdapterImpl.this.handleSceneTimeUpdate(map, c0jy9);
                }
            });
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi
    public boolean addShakeListener(String str, int i, final IShakeListener iShakeListener) {
        float f;
        IMotionService iMotionService = (IMotionService) ServiceManager.get().getService(IMotionService.class);
        if (iMotionService == null) {
            LuckyDogLogger.i("LuckyDogAdapterImpl", "addShakeListener on call; service 为空，返回");
            return false;
        }
        IMotionListener iMotionListener = new IMotionListener() { // from class: com.bytedance.ug.sdk.luckydog.adapter.keep.LuckyDogAdapterImpl.2
            @Override // com.bytedance.ug.sdk.lucky.service.motion.IMotionListener
            public void onShake() {
                LuckyDogLogger.i("LuckyDogAdapterImpl", "addShakeListener() onShake()执行");
                if (iShakeListener != null) {
                    LuckyDogLogger.i("LuckyDogAdapterImpl", "addShakeListener() onShake()执行，listener不为空，执行回调");
                    iShakeListener.hearShake();
                }
            }
        };
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 13.0f;
        }
        if (this.mSensorManager == null) {
            C1146870fqE.LIZ.getClass();
            this.mSensorManager = (SensorManager) LuckyDogApiConfigManager.INSTANCE.getApplication().getSystemService("sensor");
        }
        iMotionService.startShakeSensor(this.mSensorManager);
        this.mShakeBusinessId = str;
        return iMotionService.registerMotionListener(new IMotionListenerConfig(1500L, MotionLevel.MOTION_LEVEL_HIGH, f, 3, iMotionListener), str);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi
    public void showTabTips(String str, long j, boolean z, boolean z2) {
        LuckyDogTabOperator.LIZJ(str, j, z, z2);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi
    public void showTabIcon(String str, int i, int i2, View.OnClickListener onClickListener) {
        LuckyDogTabOperator.LIZ(str, i, i2, onClickListener);
    }

    @Override // com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi
    public void showTabLottie(String str, int i, int i2, boolean z, boolean z2) {
        LuckyDogTabOperator.LIZIZ(str, i, i2, z, z2);
    }
}

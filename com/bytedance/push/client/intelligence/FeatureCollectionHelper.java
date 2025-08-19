package com.bytedance.push.client.intelligence;

import X.C0HZ3;
import X.C0HZA;
import X.C448020Han;
import X.C448040Hap;
import X.C448070Has;
import X.InterfaceC448830Hc6;
import X.InterfaceC448840Hc7;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.client.intelligence.IClientFeatureService;
import com.bytedance.android.service.manager.push.client.intelligence.IFeatureCallBack;
import com.bytedance.common.interfaze.SensorAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.client.intelligence.FeatureCollectionHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class FeatureCollectionHelper extends BaseJson implements SensorEventListener, IClientFeatureService {
    public static volatile FeatureCollectionHelper mInstance;
    public boolean mAccelerometerCollectSuccess;
    public JSONObject mAccelerometerInfo;
    public Sensor mAccelerometerSensor;
    public ActivityManager mActivityManager;
    public boolean mAllowCollectClientFeature;
    public List<String> mAllowCollectClientFeatureScene;
    public AudioManager mAudioManager;
    public CountDownLatch mAudioManagerInitCountDownLatch;
    public BatteryManager mBatteryManager;
    public Context mContext;
    public float mDistance;
    public boolean mDistanceCollectSuccess;
    public Sensor mGyroScopeSensor;
    public boolean mGyroscopeCollectSuccess;
    public JSONObject mGyroscopeInfo;
    public Handler mHandler;
    public KeyguardManager mKeyguardManager;
    public long mLastBrightScreenTime;
    public long mLastRestScreenTime;
    public float mLight;
    public boolean mLightCollectSuccess;
    public Sensor mLightSensor;
    public PowerManager mPowerManager;
    public Sensor mProximitySensor;
    public CountDownLatch mPushShowCountDownLatch;
    public CountDownLatch mReportFeatureCountDownLatch;
    public SensorAbility mSensorAbility;
    public SensorManager mSensorManager;
    public final String TAG = "CLIENT_INTELLIGENCE-FeatureCollectionHelper";
    public final int VALUE_UNKNOWN = -1;
    public final float F_VALUE_UNKNOWN = -1.0f;
    public float xAc = -1.0f;
    public float yAc = -1.0f;
    public float zAc = -1.0f;

    public static int com_bytedance_push_client_intelligence_FeatureCollectionHelper_758623307_android_content_Context_checkSelfPermission(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(758623307));
        extraInfo.setHashTokenValue(758623307);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    private boolean isLockScreen() {
        return this.mKeyguardManager.inKeyguardRestrictedInputMode();
    }

    private boolean isScreenOn() {
        return this.mPowerManager.isScreenOn();
    }

    private int getBatteryCapacity() {
        BatteryManager batteryManager = this.mBatteryManager;
        if (batteryManager != null) {
            return batteryManager.getIntProperty(4);
        }
        return -1;
    }

    public boolean isMusicActive() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null && audioManager.isMusicActive()) {
            return true;
        }
        return false;
    }

    private int getBatteryStatus() {
        BatteryManager batteryManager = this.mBatteryManager;
        if (batteryManager != null && Build.VERSION.SDK_INT >= 26) {
            return batteryManager.getIntProperty(6);
        }
        return -1;
    }

    private int getNetWorkType() {
        NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(this.mContext);
        if (!networkType.isAvailable()) {
            return 0;
        }
        if (networkType.is4GOrHigher()) {
            return 4;
        }
        if (networkType.is3GOrHigher()) {
            return 3;
        }
        if (networkType.is2G()) {
            return 2;
        }
        if (networkType.isWifi()) {
            return 1;
        }
        return -1;
    }

    private void initSensor() {
        this.mGyroscopeCollectSuccess = false;
        this.mGyroscopeInfo = new JSONObject();
        Sensor defaultSensor = this.mSensorAbility.getDefaultSensor(this.mSensorManager, 4);
        this.mGyroScopeSensor = defaultSensor;
        this.mSensorAbility.registerListener(this.mSensorManager, this, defaultSensor, 0);
        this.mLightCollectSuccess = false;
        this.mLight = -1.0f;
        Sensor defaultSensor2 = this.mSensorAbility.getDefaultSensor(this.mSensorManager, 5);
        this.mLightSensor = defaultSensor2;
        this.mSensorAbility.registerListener(this.mSensorManager, this, defaultSensor2, 0);
        initPushShowFeatureSensor();
    }

    public void initPushShowFeatureSensor() {
        this.mAccelerometerCollectSuccess = false;
        this.mAccelerometerInfo = new JSONObject();
        this.xAc = -1.0f;
        this.yAc = -1.0f;
        this.zAc = -1.0f;
        Sensor defaultSensor = this.mSensorAbility.getDefaultSensor(this.mSensorManager, 1);
        this.mAccelerometerSensor = defaultSensor;
        this.mSensorAbility.registerListener(this.mSensorManager, this, defaultSensor, 0);
        this.mDistanceCollectSuccess = false;
        this.mDistance = -1.0f;
        Sensor defaultSensor2 = this.mSensorAbility.getDefaultSensor(this.mSensorManager, 8);
        this.mProximitySensor = defaultSensor2;
        this.mSensorAbility.registerListener(this.mSensorManager, this, defaultSensor2, 0);
    }

    private JSONObject getAudioFeature() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.mAudioManager == null) {
            return jSONObject;
        }
        add(jSONObject, "cur_call_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(r0, 0));
        add(jSONObject, "max_call_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.mAudioManager, 0));
        add(jSONObject, "cur_system_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.mAudioManager, 1));
        add(jSONObject, "max_system_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.mAudioManager, 1));
        add(jSONObject, "cur_ring_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.mAudioManager, 2));
        add(jSONObject, "max_ring_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.mAudioManager, 2));
        add(jSONObject, "cur_music_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.mAudioManager, 3));
        add(jSONObject, "max_music_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.mAudioManager, 3));
        add(jSONObject, "cur_alarm_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.mAudioManager, 4));
        add(jSONObject, "max_alarm_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.mAudioManager, 4));
        return jSONObject;
    }

    public void setAllowCollectClientFeature(boolean z) {
        this.mAllowCollectClientFeature = z;
    }

    public static FeatureCollectionHelper getInstance(Context context) {
        if (mInstance == null) {
            synchronized (FeatureCollectionHelper.class) {
                if (mInstance == null) {
                    mInstance = new FeatureCollectionHelper(context);
                }
            }
        }
        return mInstance;
    }

    private boolean isUsingEarPhone(AudioManager audioManager) {
        if (audioManager.isWiredHeadsetOn()) {
            return true;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 34 || com_bytedance_push_client_intelligence_FeatureCollectionHelper_758623307_android_content_Context_checkSelfPermission(this.mContext, "android.permission.BLUETOOTH_CONNECT") == 0) {
            int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 2);
            int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 1);
            int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 3);
            if (iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState == 2 || iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState2 == 2 || iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState3 == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public synchronized void getFeatureForPushShow(final InterfaceC448840Hc7 interfaceC448840Hc7) {
        boolean z = C0HZ3.LJIJJLI.LIZ().getClientIntelligenceSettings().LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getFeatureForPushShow] allowCollectClientFeature is ");
        sb.append(this.mAllowCollectClientFeature);
        sb.append(" enableClientIntelligencePushShow is ");
        sb.append(z);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb));
        if (this.mAllowCollectClientFeature && z) {
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Hat
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    try {
                        boolean z2 = true;
                        this.b.mPushShowCountDownLatch = new CountDownLatch(1);
                        this.b.initPushShowFeatureSensor();
                        boolean zAwait = this.b.mPushShowCountDownLatch.await(C0HZ3.LJIJJLI.LIZ().getClientIntelligenceSettings().LIZLLL, TimeUnit.MILLISECONDS);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("finish getFeatureForPushShow, awaitTimeout is ");
                        if (zAwait) {
                            z2 = false;
                        }
                        sb2.append(z2);
                        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb2));
                        InterfaceC448840Hc7 interfaceC448840Hc72 = interfaceC448840Hc7;
                        boolean zIsMusicActive = this.b.isMusicActive();
                        FeatureCollectionHelper featureCollectionHelper = this.b;
                        ((C448020Han) interfaceC448840Hc72).LIZ(zIsMusicActive, featureCollectionHelper.mDistanceCollectSuccess, featureCollectionHelper.mDistance, featureCollectionHelper.mAccelerometerCollectSuccess, featureCollectionHelper.xAc, featureCollectionHelper.yAc, featureCollectionHelper.zAc);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.cli.intelligence.FeatureCollectionHelper$2", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C0HZA.LJFF("CLIENT_INTELLIGENCE-FeatureCollectionHelper", "getFeatureForPushShow callback null because InterruptedException: ", e);
                        C448020Han c448020Han = (C448020Han) interfaceC448840Hc7;
                        c448020Han.getClass();
                        C0HZA.LJ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "cur is not low Ctr because onNullFeatureCallback");
                        c448020Han.LIZIZ.mCurIsLowCtr = false;
                        c448020Han.LIZ.countDown();
                    }
                }
            });
            return;
        }
        C0HZA.LJIIIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", "getFeatureForPushShow callback null because settings is not enable");
        C448020Han c448020Han = (C448020Han) interfaceC448840Hc7;
        c448020Han.getClass();
        C0HZA.LJ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "cur is not low Ctr because onNullFeatureCallback");
        c448020Han.LIZIZ.mCurIsLowCtr = false;
        c448020Han.LIZ.countDown();
    }

    public FeatureCollectionHelper(Context context) {
        this.mContext = context;
        C448040Hap clientIntelligenceSettings = C0HZ3.LJIJJLI.LIZ().getClientIntelligenceSettings();
        boolean z = clientIntelligenceSettings.LIZIZ;
        this.mAllowCollectClientFeature = z;
        if (!z) {
            return;
        }
        List<String> list = clientIntelligenceSettings.LJIILIIL;
        this.mAllowCollectClientFeatureScene = list;
        if (((ArrayList) list).isEmpty()) {
            return;
        }
        this.mSensorAbility = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getSensorAbility();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeatureCollectionHelper_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mGyroscopeInfo = new JSONObject();
        this.mAccelerometerInfo = new JSONObject();
        this.mSensorManager = (SensorManager) this.mContext.getSystemService("sensor");
        this.mBatteryManager = (BatteryManager) this.mContext.getSystemService("batterymanager");
        this.mAudioManagerInitCountDownLatch = new CountDownLatch(1);
        this.mHandler.post(new Runnable() { // from class: X.0Hav
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeatureCollectionHelper featureCollectionHelper = this.a;
                featureCollectionHelper.mAudioManager = (AudioManager) featureCollectionHelper.mContext.getSystemService("audio");
                this.a.mAudioManagerInitCountDownLatch.countDown();
            }
        });
        this.mPowerManager = (PowerManager) this.mContext.getSystemService("power");
        this.mKeyguardManager = (KeyguardManager) this.mContext.getSystemService("keyguard");
        this.mActivityManager = (ActivityManager) this.mContext.getSystemService("activity");
        if (isScreenOn()) {
            this.mLastBrightScreenTime = System.currentTimeMillis();
        } else {
            this.mLastRestScreenTime = System.currentTimeMillis();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(this.mContext, new BroadcastReceiver() { // from class: X.0H1n
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                String action = intent.getAction();
                if (TextUtils.equals("android.intent.action.SCREEN_ON", action)) {
                    C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", "监听到亮屏");
                    this.LIZ.mLastBrightScreenTime = System.currentTimeMillis();
                } else {
                    if (!TextUtils.equals("android.intent.action.SCREEN_OFF", action)) {
                        return;
                    }
                    C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", "监听到息屏");
                    this.LIZ.mLastRestScreenTime = System.currentTimeMillis();
                }
            }
        }, intentFilter);
    }

    public synchronized void getFeatureForLocalPush(InterfaceC448830Hc6 interfaceC448830Hc6) {
        boolean z = C0HZ3.LJIJJLI.LIZ().getClientIntelligenceSettings().LJIILJJIL.a;
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", "[getFeatureForLocalPush] allowCollectClientFeature is " + this.mAllowCollectClientFeature + " enableClientIntelligenceLocalPush is " + z);
        if (this.mAllowCollectClientFeature && z) {
            if (this.mAudioManagerInitCountDownLatch.getCount() > 0) {
                try {
                    this.mAudioManagerInitCountDownLatch.await();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.cli.intelligence.FeatureCollectionHelper", "getFeatureForLocalPush", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            ((C448070Has) interfaceC448830Hc6).LIZ(isUsingEarPhone(this.mAudioManager), isScreenOn(), isMusicActive());
            return;
        }
        C0HZA.LJIIIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", "getFeatureForLocalPush callback null because settings is not enable");
        C448070Has c448070Has = (C448070Has) interfaceC448830Hc6;
        c448070Has.getClass();
        C0HZA.LJ("CLIENT_INTELLIGENCE-ClientIntelligenceServiceImpl", "cur is not low Ctr because onNullFeatureCallback");
        c448070Has.LIZIZ.mCurIsHighCtr = false;
        c448070Has.LIZ.countDown();
    }

    @Override // com.bytedance.android.service.manager.push.client.intelligence.IClientFeatureService
    public JSONObject getClientFeatureSync(String str) throws JSONException, InterruptedException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getClientFeatureSync] allowCollectClientFeature is ");
        sb.append(this.mAllowCollectClientFeature);
        sb.append(" invokeScene is ");
        sb.append(str);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb));
        if (!this.mAllowCollectClientFeature) {
            return null;
        }
        if (!this.mAllowCollectClientFeatureScene.contains(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[getClientFeatureSync] return null because mAllowCollectClientFeatureScene not contains ");
            sb2.append(str);
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb2));
            return null;
        }
        boolean z = true;
        this.mReportFeatureCountDownLatch = new CountDownLatch(1);
        initSensor();
        try {
            boolean zAwait = this.mReportFeatureCountDownLatch.await(C0HZ3.LJIJJLI.LIZ().getClientIntelligenceSettings().LIZLLL, TimeUnit.MILLISECONDS);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("finish getClientFeatureSync, awaitTimeout is ");
            if (zAwait) {
                z = false;
            }
            sb3.append(z);
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb3));
            JSONObject jSONObject = new JSONObject();
            add(jSONObject, "client_time", System.currentTimeMillis());
            add(jSONObject, "voice", getAudioFeature());
            add(jSONObject, "is_using_ear_phone", isUsingEarPhone(this.mAudioManager));
            add(jSONObject, "is_music_active", isMusicActive());
            add(jSONObject, "cur_battery_capacity", getBatteryCapacity());
            add(jSONObject, "cur_battery_status", getBatteryStatus());
            add(jSONObject, "is_screen_on", isScreenOn());
            add(jSONObject, "last_screen_on_time", this.mLastBrightScreenTime);
            add(jSONObject, "last_screen_off_time", this.mLastRestScreenTime);
            add(jSONObject, "is_lock_screen", isLockScreen());
            add(jSONObject, "network_type", getNetWorkType());
            add(jSONObject, "gyroscope_info", this.mGyroscopeInfo);
            add(jSONObject, "accelerometer_info", this.mAccelerometerInfo);
            add(jSONObject, "lignt", this.mLight);
            add(jSONObject, "distance", this.mDistance);
            return jSONObject;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.cli.intelligence.FeatureCollectionHelper", "getClientFeatureSync", "java/lang/InterruptedException", ProfileManager.VERSION);
            C0HZA.LJFF("CLIENT_INTELLIGENCE-FeatureCollectionHelper", "error when await mReportFeatureCountDownLatch:", e);
            return null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) throws JSONException {
        if (!this.mGyroscopeCollectSuccess && sensorEvent.sensor.getType() == 4) {
            add(this.mGyroscopeInfo, "xGy", sensorEvent.values[0]);
            add(this.mGyroscopeInfo, "yGy", sensorEvent.values[1]);
            add(this.mGyroscopeInfo, "zGy", sensorEvent.values[2]);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("陀螺仪传感器更新：");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mGyroscopeInfo));
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb));
            ThreadPlus.runOnChildThread(new Runnable() { // from class: X.0Haw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeatureCollectionHelper featureCollectionHelper = this.a;
                    featureCollectionHelper.mSensorAbility.unregisterListener(featureCollectionHelper.mSensorManager, featureCollectionHelper, featureCollectionHelper.mGyroScopeSensor);
                }
            });
            this.mGyroscopeCollectSuccess = true;
        } else if (!this.mAccelerometerCollectSuccess && sensorEvent.sensor.getType() == 1) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            this.xAc = f;
            this.yAc = fArr[1];
            this.zAc = fArr[2];
            add(this.mAccelerometerInfo, "xAc", f);
            add(this.mAccelerometerInfo, "yAc", this.yAc);
            add(this.mAccelerometerInfo, "zAc", this.zAc);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("加速度传感器更新：");
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mAccelerometerInfo));
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb2));
            ThreadPlus.runOnChildThread(new Runnable() { // from class: X.0Hax
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeatureCollectionHelper featureCollectionHelper = this.a;
                    featureCollectionHelper.mSensorAbility.unregisterListener(featureCollectionHelper.mSensorManager, featureCollectionHelper, featureCollectionHelper.mAccelerometerSensor);
                }
            });
            this.mAccelerometerCollectSuccess = true;
        } else if (!this.mLightCollectSuccess && sensorEvent.sensor.getType() == 5) {
            this.mLight = sensorEvent.values[0];
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("光线传感器更新：");
            sb3.append(this.mLight);
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb3));
            ThreadPlus.runOnChildThread(new Runnable() { // from class: X.0Hay
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeatureCollectionHelper featureCollectionHelper = this.a;
                    featureCollectionHelper.mSensorAbility.unregisterListener(featureCollectionHelper.mSensorManager, featureCollectionHelper, featureCollectionHelper.mLightSensor);
                }
            });
            this.mLightCollectSuccess = true;
        } else if (!this.mDistanceCollectSuccess && sensorEvent.sensor.getType() == 8) {
            this.mDistance = sensorEvent.values[0];
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("距离传感器更新：");
            sb4.append(this.mDistance);
            C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb4));
            ThreadPlus.runOnChildThread(new Runnable() { // from class: X.0Haz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeatureCollectionHelper featureCollectionHelper = this.a;
                    featureCollectionHelper.mSensorAbility.unregisterListener(featureCollectionHelper.mSensorManager, featureCollectionHelper, featureCollectionHelper.mProximitySensor);
                }
            });
            this.mDistanceCollectSuccess = true;
        }
        if (this.mAccelerometerCollectSuccess && this.mDistanceCollectSuccess) {
            if (this.mPushShowCountDownLatch != null) {
                C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", "finish get push show feature,invoke mPushShowCountDownLatch.countDown()");
                this.mPushShowCountDownLatch.countDown();
            }
            if (this.mGyroscopeCollectSuccess && this.mLightCollectSuccess && this.mReportFeatureCountDownLatch != null) {
                C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", "finish get report feature,invoke mReportFeatureCountDownLatch.countDown()");
                this.mReportFeatureCountDownLatch.countDown();
            }
        }
    }

    @Override // com.bytedance.android.service.manager.push.client.intelligence.IClientFeatureService
    public void getClientFeatureAsync(final IFeatureCallBack iFeatureCallBack, final String str) {
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Hb5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException, InterruptedException {
                iFeatureCallBack.onFeatureCallBack(this.c.getClientFeatureSync(str));
            }
        });
    }

    public synchronized void getFeatureForEventReport(IFeatureCallBack iFeatureCallBack, String str) {
        boolean z = C0HZ3.LJIJJLI.LIZ().getClientIntelligenceSettings().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getFeatureForEventReport] enableClientFeatureReport is ");
        sb.append(z);
        C0HZA.LIZIZ("CLIENT_INTELLIGENCE-FeatureCollectionHelper", StringBuilderCache.release(sb));
        if (!z) {
            iFeatureCallBack.onFeatureCallBack(null);
        } else {
            getClientFeatureAsync(iFeatureCallBack, str);
        }
    }
}

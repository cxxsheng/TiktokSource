package com.bytedance.sdk.openadsdk.playable;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class PlayableJsBridge {
    public Context mContext;
    public WeakReference<PlayablePlugin> mPlayablePluginRef;
    public Map<String, Function> mFunctions = new HashMap();
    public SensorEventListener mAccelerometerListener = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            PlayablePlugin playablePlugin;
            if (sensorEvent.sensor.getType() != 1 || (playablePlugin = PlayableJsBridge.this.getPlayablePlugin()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put("z", f3);
                playablePlugin.sendJsEvent("accelerometer_callback", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$1", "osen1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    };
    public SensorEventListener mGyroscopeListener = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.2
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            PlayablePlugin playablePlugin;
            if (sensorEvent.sensor.getType() != 4 || (playablePlugin = PlayableJsBridge.this.getPlayablePlugin()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", degrees);
                jSONObject.put("y", degrees2);
                jSONObject.put("z", degrees3);
                playablePlugin.sendJsEvent("gyro_callback", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$2", "osen1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    };
    public SensorEventListener mLinearAccelerationListener = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.3
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            PlayablePlugin playablePlugin;
            if (sensorEvent.sensor.getType() != 10 || (playablePlugin = PlayableJsBridge.this.getPlayablePlugin()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put("z", f3);
                playablePlugin.sendJsEvent("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$3", "osen1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    };
    public SensorEventListener mRotationVectorListener = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.4
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = SensorHub.accelerometerReading;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = SensorHub.magnetometerReading;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = SensorHub.rotationMatrix;
            SensorManager.getRotationMatrix(fArr5, null, SensorHub.accelerometerReading, SensorHub.magnetometerReading);
            float[] fArr6 = SensorHub.orientationAngles;
            SensorManager.getOrientation(fArr5, fArr6);
            PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
            if (playablePlugin == null) {
                return;
            }
            float f = fArr6[0];
            float f2 = fArr6[1];
            float f3 = fArr6[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alpha", f);
                jSONObject.put("beta", f2);
                jSONObject.put("gamma", f3);
                playablePlugin.sendJsEvent("rotation_vector_callback", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$4", "osen1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    };

    public interface Function {
        JSONObject invoke(JSONObject jSONObject);
    }

    public Set<String> getFunctions() {
        return this.mFunctions.keySet();
    }

    public ActionProxy getPlayableActionProxy() {
        PlayablePlugin playablePlugin = getPlayablePlugin();
        if (playablePlugin == null) {
            return null;
        }
        return playablePlugin.getActionProxy();
    }

    public PlayablePlugin getPlayablePlugin() {
        WeakReference<PlayablePlugin> weakReference = this.mPlayablePluginRef;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void onDestroy() {
        SensorHub.stopListen(this.mContext, this.mAccelerometerListener);
        SensorHub.stopListen(this.mContext, this.mGyroscopeListener);
        SensorHub.stopListen(this.mContext, this.mLinearAccelerationListener);
        SensorHub.stopListen(this.mContext, this.mRotationVectorListener);
    }

    private void initJsbFunctions() {
        this.mFunctions.put("adInfo", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.5
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                if (playablePlugin != null) {
                    JSONObject adInfo = playablePlugin.getAdInfo();
                    if (adInfo != null) {
                        adInfo.put("code", 1);
                        return adInfo;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", -1);
                return jSONObject3;
            }
        });
        this.mFunctions.put("appInfo", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.6
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = PlayableJsBridge.this.getFunctions().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("supportList", jSONArray);
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                if (playablePlugin != null) {
                    jSONObject2.put("deviceId", playablePlugin.getDeviceId());
                    jSONObject2.put("netType", playablePlugin.getNetType());
                    jSONObject2.put("innerAppName", playablePlugin.getInnerAppName());
                    jSONObject2.put("appName", playablePlugin.getAppName());
                    jSONObject2.put("appVersion", playablePlugin.getAppVersion());
                    Map<String, String> moreAppInfo = playablePlugin.getMoreAppInfo();
                    for (String str : moreAppInfo.keySet()) {
                        jSONObject2.put(str, moreAppInfo.get(str));
                    }
                }
                return jSONObject2;
            }
        });
        this.mFunctions.put("playableSDKInfo", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.7
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                jSONObject2.put("os", "android");
                return jSONObject2;
            }
        });
        this.mFunctions.put("subscribe_app_ad", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.8
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                ActionProxy playableActionProxy = PlayableJsBridge.this.getPlayableActionProxy();
                JSONObject jSONObject2 = new JSONObject();
                if (playableActionProxy == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playableActionProxy.onSubscribeApp(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("download_app_ad", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.9
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                ActionProxy playableActionProxy = PlayableJsBridge.this.getPlayableActionProxy();
                JSONObject jSONObject2 = new JSONObject();
                if (playableActionProxy == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playableActionProxy.onDownloadApp(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("isViewable", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.10
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                if (playablePlugin == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("viewStatus", playablePlugin.getViewable());
                return jSONObject3;
            }
        });
        this.mFunctions.put("getVolume", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.11
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                if (playablePlugin == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("endcard_mute", playablePlugin.getIsMute());
                return jSONObject3;
            }
        });
        this.mFunctions.put("getScreenSize", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.12
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                if (playablePlugin == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject viewSize = playablePlugin.getViewSize();
                viewSize.put("code", 1);
                return viewSize;
            }
        });
        this.mFunctions.put("start_accelerometer_observer", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.13
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$13", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        PlayableLog.e("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                PlayableJsBridge playableJsBridge = PlayableJsBridge.this;
                SensorHub.startListenAccelerometer(playableJsBridge.mContext, playableJsBridge.mAccelerometerListener, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("close_accelerometer_observer", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.14
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    PlayableJsBridge playableJsBridge = PlayableJsBridge.this;
                    SensorHub.stopListen(playableJsBridge.mContext, playableJsBridge.mAccelerometerListener);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$14", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.mFunctions.put("start_gyro_observer", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.15
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$15", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        PlayableLog.e("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                PlayableJsBridge playableJsBridge = PlayableJsBridge.this;
                SensorHub.startListenGyroscope(playableJsBridge.mContext, playableJsBridge.mGyroscopeListener, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("close_gyro_observer", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.16
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    PlayableJsBridge playableJsBridge = PlayableJsBridge.this;
                    SensorHub.stopListen(playableJsBridge.mContext, playableJsBridge.mGyroscopeListener);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$16", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.mFunctions.put("start_accelerometer_grativityless_observer", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.17
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$17", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        PlayableLog.e("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                PlayableJsBridge playableJsBridge = PlayableJsBridge.this;
                SensorHub.startListenLinearAcceleration(playableJsBridge.mContext, playableJsBridge.mLinearAccelerationListener, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("close_accelerometer_grativityless_observer", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.18
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    PlayableJsBridge playableJsBridge = PlayableJsBridge.this;
                    SensorHub.stopListen(playableJsBridge.mContext, playableJsBridge.mLinearAccelerationListener);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$18", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.mFunctions.put("start_rotation_vector_observer", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.19
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$19", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        PlayableLog.e("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                PlayableJsBridge playableJsBridge = PlayableJsBridge.this;
                SensorHub.startListenRotationVector(playableJsBridge.mContext, playableJsBridge.mRotationVectorListener, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("close_rotation_vector_observer", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.20
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    PlayableJsBridge playableJsBridge = PlayableJsBridge.this;
                    SensorHub.stopListen(playableJsBridge.mContext, playableJsBridge.mRotationVectorListener);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$20", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.mFunctions.put("device_shake", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.21
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    SensorHub.shake(PlayableJsBridge.this.mContext, 300L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$21", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.mFunctions.put("device_shake_short", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.22
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    SensorHub.shake(PlayableJsBridge.this.mContext, 150L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge$22", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    PlayableLog.e("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.mFunctions.put("playable_style", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.23
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin != null) {
                    JSONObject playableStyle = playablePlugin.getPlayableStyle();
                    playableStyle.put("code", 1);
                    return playableStyle;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("sendReward", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.24
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin != null) {
                    playablePlugin.sendReward();
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("webview_time_track", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.25
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) {
                return new JSONObject();
            }
        });
        this.mFunctions.put("playable_event", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.26
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin != null && jSONObject != null) {
                    playablePlugin.reportPlayableEvent(jSONObject.optString("event", null), jSONObject.optJSONObject("params"));
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("reportAd", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.27
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.onUserReportAd(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("close", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.28
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.onUserClose(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("openAdLandPageLinks", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.29
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.onUserOpenAdLandPageLinks(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("get_viewport", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.30
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject viewport = playablePlugin.getViewport();
                viewport.put("code", 1);
                return viewport;
            }
        });
        this.mFunctions.put("jssdk_load_finish", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.31
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.jsLoadFinish();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_material_render_result", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.32
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.loadRenderResult(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("detect_change_playable_click", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.33
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject playableClickStatus = playablePlugin.getPlayableClickStatus();
                playableClickStatus.put("code", 1);
                return playableClickStatus;
            }
        });
        this.mFunctions.put("check_camera_permission", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.34
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject cameraPermission = playablePlugin.getCameraPermission();
                cameraPermission.put("code", 1);
                return cameraPermission;
            }
        });
        this.mFunctions.put("check_external_storage", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.35
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject externalStorage = playablePlugin.getExternalStorage();
                if (externalStorage.isNull("result")) {
                    externalStorage.put("code", -1);
                    return externalStorage;
                }
                externalStorage.put("code", 1);
                return externalStorage;
            }
        });
        this.mFunctions.put("playable_open_camera", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.36
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.onOpenCamera(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_pick_photo", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.37
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.onPickPhoto(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_download_media_in_photos", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.38
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.downloadBase64(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_preventTouchEvent", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.39
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.preventTouchEvent(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_settings_info", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.40
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectPlayableInfo = playablePlugin.playableInfo();
                jSONObjectPlayableInfo.put("code", 1);
                return jSONObjectPlayableInfo;
            }
        });
        this.mFunctions.put("playable_load_main_scene", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.41
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.loadMainScene();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_enter_section", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.42
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.enterSection(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_end", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.43
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.playFinish();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_finish_play_playable", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.44
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.enterEndScene();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_transfrom_module_show", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.45
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.transfromModuleShow();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_transfrom_module_change_color", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.46
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.transfromModuleChangeColor();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_set_scroll_rect", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.47
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.setScrollRect(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_click_area", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.48
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.clickArea(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_real_play_start", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.49
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.realPlayStart();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_material_first_frame_show", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.50
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.firstFrameShow();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_stuck_check_pong", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.51
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.updateLynJSCheck();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_material_adnormal_mask", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.52
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.casePageStuck(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_long_press_panel", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.53
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.longPressPanel();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_alpha_player_play", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.54
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.playableAlphaPlayerPlay(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_transfrom_module_highlight", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.55
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.playableTransformModuleHighlight();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_send_click_event", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.56
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playablePlugin.playableSendClickEvent(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_query_media_permission_declare", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.57
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectPlayablePermissionDeclare = playablePlugin.playablePermissionDeclare(jSONObject);
                jSONObjectPlayablePermissionDeclare.put("code", 1);
                return jSONObjectPlayablePermissionDeclare;
            }
        });
        this.mFunctions.put("playable_query_media_permission_enable", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.58
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                PlayablePlugin playablePlugin = PlayableJsBridge.this.getPlayablePlugin();
                JSONObject jSONObject2 = new JSONObject();
                if (playablePlugin == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectPlayablePermissionEnable = playablePlugin.playablePermissionEnable(jSONObject);
                jSONObjectPlayablePermissionEnable.put("code", 1);
                return jSONObjectPlayablePermissionEnable;
            }
        });
        this.mFunctions.put("playable_apply_media_permission", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.59
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                ActionProxy playableActionProxy = PlayableJsBridge.this.getPlayableActionProxy();
                JSONObject jSONObject2 = new JSONObject();
                if (playableActionProxy == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playableActionProxy.playableApplyPermission(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_start_kws", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.60
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                ActionProxy playableActionProxy = PlayableJsBridge.this.getPlayableActionProxy();
                JSONObject jSONObject2 = new JSONObject();
                if (playableActionProxy == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playableActionProxy.playableStartKws(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_close_kws", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.61
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                ActionProxy playableActionProxy = PlayableJsBridge.this.getPlayableActionProxy();
                JSONObject jSONObject2 = new JSONObject();
                if (playableActionProxy == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playableActionProxy.playableCloseKws();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_video_preload_task_add", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.62
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                ActionProxy playableActionProxy = PlayableJsBridge.this.getPlayableActionProxy();
                JSONObject jSONObject2 = new JSONObject();
                if (playableActionProxy == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playableActionProxy.playableVideoPreloadTask(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.mFunctions.put("playable_video_preload_task_cancel", new Function() { // from class: com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.63
            @Override // com.bytedance.sdk.openadsdk.playable.PlayableJsBridge.Function
            public JSONObject invoke(JSONObject jSONObject) throws JSONException {
                ActionProxy playableActionProxy = PlayableJsBridge.this.getPlayableActionProxy();
                JSONObject jSONObject2 = new JSONObject();
                if (playableActionProxy == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                playableActionProxy.playableVideoPreloadTaskCancel(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    public PlayableJsBridge(PlayablePlugin playablePlugin) {
        this.mContext = playablePlugin.getContext();
        this.mPlayablePluginRef = new WeakReference<>(playablePlugin);
        initJsbFunctions();
    }

    public JSONObject invoke(String str, JSONObject jSONObject) {
        try {
            Function function = this.mFunctions.get(str);
            if (function == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            return function.invoke(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PlayableJsBridge", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            PlayableLog.e("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }
}

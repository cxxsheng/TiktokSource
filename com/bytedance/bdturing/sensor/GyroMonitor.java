package com.bytedance.bdturing.sensor;

import android.app.Activity;
import android.hardware.SensorEvent;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class GyroMonitor extends AbstractSensorMonitor {
    public long mTimestamp;

    @Override // com.bytedance.bdturing.sensor.AbstractSensorMonitor
    public int sensorType() {
        return 4;
    }

    @Override // com.bytedance.bdturing.sensor.AbstractSensorMonitor
    public JSONObject handleSensorEvent(SensorEvent sensorEvent) throws JSONException {
        if (this.mTimestamp == 0) {
            this.mTimestamp = sensorEvent.timestamp;
            return null;
        }
        float f = (sensorEvent.timestamp - r3) * 1.0E-9f;
        float degrees = (float) Math.toDegrees(sensorEvent.values[0] * f);
        float degrees2 = (float) Math.toDegrees(sensorEvent.values[1] * f);
        float degrees3 = (float) Math.toDegrees(sensorEvent.values[2] * f);
        this.mTimestamp = sensorEvent.timestamp;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", degrees);
            jSONObject.put("y", degrees2);
            jSONObject.put("z", degrees3);
            jSONObject.put("m", System.currentTimeMillis());
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.sen16.GyroMonitor", "handleSensorEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public GyroMonitor(Activity activity, Handler handler, long j, long j2) {
        super(activity, handler, j, j2);
    }
}

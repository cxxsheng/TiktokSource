package com.hihonor.mcs.system.diagnosis.core.powerthermal;

import com.GlobalProxyLancet;
import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class PowerThermalMetric implements Serializable {
    public static final long serialVersionUID = 5643728476404994202L;
    public String diagInfo;
    public long happenTime;
    public int pid;
    public PowerType powerType;

    public enum PowerType {
        CPU,
        WAKELOCK,
        GNSS,
        ALARM,
        BT_SCAN,
        WIFI_SCAN,
        NETWORK,
        NETLOCATION,
        AUTOSTART
    }

    public String getDiagInfo() {
        return this.diagInfo;
    }

    public long getHappenTime() {
        return this.happenTime;
    }

    public int getPid() {
        return this.pid;
    }

    public PowerType getPowerType() {
        return this.powerType;
    }

    public void setDiagInfo(JSONObject jSONObject) {
        this.diagInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public void setHappenTime(long j) {
        this.happenTime = j;
    }

    public void setPid(int i) {
        this.pid = i;
    }

    public void setPowerType(PowerType powerType) {
        this.powerType = powerType;
    }

    public String toString() {
        String string;
        StringBuilder sbA = a.a("PowerThermalMetric{diagInfo='");
        sbA.append(this.diagInfo);
        sbA.append('\'');
        sbA.append(", happenTime=");
        sbA.append(this.happenTime);
        sbA.append(", pid=");
        sbA.append(this.pid);
        sbA.append(", powerType=");
        PowerType powerType = this.powerType;
        if (powerType != null) {
            string = powerType.toString();
        } else {
            string = "";
        }
        sbA.append(string);
        sbA.append('}');
        return sbA.toString();
    }
}

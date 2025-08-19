package com.hihonor.mcs.system.diagnosis.core.stability;

import com.GlobalProxyLancet;
import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class KilledMetric implements Serializable {
    public static final long serialVersionUID = 5440181629610360124L;
    public String appVersion;
    public String diagInfo;
    public long happenTime;
    public int pid;
    public String processName;
    public String trustStack;
    public KilledType type;

    public enum KilledType {
        EXCESSIVE_CPU,
        LOWMEM,
        MEMORY_LEAK,
        POWER_THERMAL,
        PERMISSION,
        SYSTEM_CLEAN,
        USER_MANUAL,
        KILL_SELF
    }

    public String getAppVersion() {
        return this.appVersion;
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

    public String getProcessName() {
        return this.processName;
    }

    public String getTrustStack() {
        return this.trustStack;
    }

    public KilledType getType() {
        return this.type;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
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

    public void setProcessName(String str) {
        this.processName = str;
    }

    public void setReason(KilledType killedType) {
        this.type = killedType;
    }

    public void setTrustStack(String str) {
        this.trustStack = str;
    }

    public String toString() {
        String string;
        StringBuilder sbA = a.a("KilledMetric{appVersion='");
        sbA.append(this.appVersion);
        sbA.append('\'');
        sbA.append(", diagInfo='");
        sbA.append(this.diagInfo);
        sbA.append('\'');
        sbA.append(", happenTime=");
        sbA.append(this.happenTime);
        sbA.append(", pid=");
        sbA.append(this.pid);
        sbA.append(", processName='");
        sbA.append(this.processName);
        sbA.append('\'');
        sbA.append(", type=");
        KilledType killedType = this.type;
        if (killedType != null) {
            string = killedType.toString();
        } else {
            string = "";
        }
        sbA.append(string);
        sbA.append(", trustStack='");
        sbA.append(this.trustStack);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}

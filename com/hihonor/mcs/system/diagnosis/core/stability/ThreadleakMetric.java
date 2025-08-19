package com.hihonor.mcs.system.diagnosis.core.stability;

import com.GlobalProxyLancet;
import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ThreadleakMetric implements Serializable {
    public static final long serialVersionUID = 6034821980080623122L;
    public String appVersion;
    public String diagInfo;
    public long happenTime;
    public int pid;
    public String processName;
    public int threadNum;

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

    public int getThreadNum() {
        return this.threadNum;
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

    public void setThreadNum(int i) {
        this.threadNum = i;
    }

    public String toString() {
        StringBuilder sbA = a.a("ThreadleakMetric{appVersion='");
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
        sbA.append(", threadNum=");
        sbA.append(this.threadNum);
        sbA.append('}');
        return sbA.toString();
    }
}

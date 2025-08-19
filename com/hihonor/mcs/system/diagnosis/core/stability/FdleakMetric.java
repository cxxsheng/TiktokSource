package com.hihonor.mcs.system.diagnosis.core.stability;

import com.GlobalProxyLancet;
import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class FdleakMetric implements Serializable {
    public static final long serialVersionUID = 4456583426696246670L;
    public String appVersion;
    public String diagInfo;
    public int fileNum;
    public long happenTime;
    public int pid;
    public String processName;

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getDiagInfo() {
        return this.diagInfo;
    }

    public int getFileNum() {
        return this.fileNum;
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

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setDiagInfo(JSONObject jSONObject) {
        this.diagInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public void setFileNum(int i) {
        this.fileNum = i;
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

    public String toString() {
        StringBuilder sbA = a.a("FdleakMetric{appVersion='");
        sbA.append(this.appVersion);
        sbA.append('\'');
        sbA.append(", diagInfo='");
        sbA.append(this.diagInfo);
        sbA.append('\'');
        sbA.append(", fileNum=");
        sbA.append(this.fileNum);
        sbA.append(", happenTime=");
        sbA.append(this.happenTime);
        sbA.append(", pid=");
        sbA.append(this.pid);
        sbA.append(", processName='");
        sbA.append(this.processName);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}

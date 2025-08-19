package com.hihonor.mcs.system.diagnosis.core.stability;

import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;

/* loaded from: classes36.dex */
public abstract class BaseFaultMetric implements Serializable {
    public static final long serialVersionUID = -2287875122337284846L;
    public String appVersion;
    public String fg;
    public long happenTime;
    public int pid;
    public String processName;
    public String trustStack;

    public String getAppVersion() {
        return this.appVersion;
    }

    public abstract String getDiagInfo();

    public String getFg() {
        return this.fg;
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

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setFg(String str) {
        this.fg = str;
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

    public void setTrustStack(String str) {
        this.trustStack = str;
    }

    public String toString() {
        StringBuilder sbA = a.a("BaseFaultMetric{appVersion='");
        sbA.append(this.appVersion);
        sbA.append('\'');
        sbA.append(", fg='");
        sbA.append(this.fg);
        sbA.append('\'');
        sbA.append(", happenTime=");
        sbA.append(this.happenTime);
        sbA.append(", pid=");
        sbA.append(this.pid);
        sbA.append(", processName='");
        sbA.append(this.processName);
        sbA.append('\'');
        sbA.append(", trustStack='");
        sbA.append(this.trustStack);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}

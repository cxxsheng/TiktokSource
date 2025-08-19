package com.hihonor.mcs.system.diagnosis.core.stability;

import com.GlobalProxyLancet;
import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class MemoryleakMetric implements Serializable {
    public static final long serialVersionUID = 3164385139394252514L;
    public String appVersion;
    public String diagInfo;
    public long happenTime;
    public MemoryLeakType leakType;
    public int memInc;
    public int memRatio;
    public int memTotal;
    public int pid;
    public String processName;
    public float slope;
    public int vss;

    /* loaded from: classes.dex */
    public enum MemoryLeakType {
        DMABUF_MEMORY,
        GPU_MEMORY,
        JAVA_HEAP,
        NATIVE_HEAP_DIRECT_MMAP,
        NATIVE_HEAP_MALLOC,
        RSS_MEMORY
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

    public MemoryLeakType getLeakType() {
        return this.leakType;
    }

    public int getMemInc() {
        return this.memInc;
    }

    public int getMemRatio() {
        return this.memRatio;
    }

    public int getMemTotal() {
        return this.memTotal;
    }

    public int getPid() {
        return this.pid;
    }

    public String getProcessName() {
        return this.processName;
    }

    public float getSlope() {
        return this.slope;
    }

    public int getVss() {
        return this.vss;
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

    public void setLeakType(MemoryLeakType memoryLeakType) {
        this.leakType = memoryLeakType;
    }

    public void setMemInc(int i) {
        this.memInc = i;
    }

    public void setMemRatio(int i) {
        this.memRatio = i;
    }

    public void setMemTotal(int i) {
        this.memTotal = i;
    }

    public void setPid(int i) {
        this.pid = i;
    }

    public void setProcessName(String str) {
        this.processName = str;
    }

    public void setSlope(float f) {
        this.slope = f;
    }

    public void setVss(int i) {
        this.vss = i;
    }

    public String toString() {
        StringBuilder sbA = a.a("MemoryleakMetric{appVersion='");
        sbA.append(this.appVersion);
        sbA.append('\'');
        sbA.append(", diagInfo='");
        sbA.append(this.diagInfo);
        sbA.append('\'');
        sbA.append(", happenTime=");
        sbA.append(this.happenTime);
        sbA.append(", leakType=");
        sbA.append(this.leakType);
        sbA.append(", memInc=");
        sbA.append(this.memInc);
        sbA.append(", memRatio=");
        sbA.append(this.memRatio);
        sbA.append(", memTotal=");
        sbA.append(this.memTotal);
        sbA.append(", pid=");
        sbA.append(this.pid);
        sbA.append(", processName='");
        sbA.append(this.processName);
        sbA.append('\'');
        sbA.append(", slope=");
        sbA.append(this.slope);
        sbA.append(", vss=");
        sbA.append(this.vss);
        sbA.append('}');
        return sbA.toString();
    }
}

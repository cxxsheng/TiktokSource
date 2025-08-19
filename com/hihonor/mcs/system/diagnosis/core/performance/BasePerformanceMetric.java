package com.hihonor.mcs.system.diagnosis.core.performance;

import com.hihonor.mcs.system.diagnosis.core.a;
import java.io.Serializable;

/* loaded from: classes36.dex */
public abstract class BasePerformanceMetric implements Serializable {
    public static final long serialVersionUID = 2956703571917806534L;
    public String appVersion;
    public long happenTime;
    public OperationType operationType;
    public OptSceneType optSceneType;
    public int pid;
    public String processName;

    /* loaded from: classes4.dex */
    public enum OperationType {
        JANK_OPT_TYPE_CLICK,
        JANK_OPT_TYPE_LONG_PRESS,
        JANK_OPT_TYPE_SLIDE_UP,
        JANK_OPT_TYPE_SLIDE_DOWN,
        JANK_OPT_TYPE_SLIDE_LEFT,
        JANK_OPT_TYPE_SLIDE_RIGHT,
        JANK_OPT_TYPE_DOWNING,
        JANK_OPT_TYPE_UNKNOWN
    }

    /* loaded from: classes4.dex */
    public enum OptSceneType {
        APP_LAUNCHING_IN_LAUNCHER,
        APP_LAUNCHED_IN_LAUNCHER,
        ACTIVITY_CHANGING_IN_APP,
        ACTIVITY_CHANGED_IN_APP,
        APP_LAUNCHING_IN_APP,
        APP_LAUNCHED_IN_APP,
        OPT_SCENE_TYPE_UNKNOWN
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public abstract String getDiagInfo();

    public long getHappenTime() {
        return this.happenTime;
    }

    public OperationType getOperationType() {
        return this.operationType;
    }

    public OptSceneType getOptSceneType() {
        return this.optSceneType;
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

    public void setHappenTime(long j) {
        this.happenTime = j;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }

    public void setOptSceneType(OptSceneType optSceneType) {
        this.optSceneType = optSceneType;
    }

    public void setPid(int i) {
        this.pid = i;
    }

    public void setProcessName(String str) {
        this.processName = str;
    }

    public String toString() {
        String string;
        StringBuilder sbA = a.a("BasePerformanceMetric{appVersion='");
        sbA.append(this.appVersion);
        sbA.append('\'');
        sbA.append(", happenTime=");
        sbA.append(this.happenTime);
        sbA.append(", optSceneType=");
        OptSceneType optSceneType = this.optSceneType;
        String string2 = "";
        if (optSceneType == null) {
            string = "";
        } else {
            string = optSceneType.toString();
        }
        sbA.append(string);
        sbA.append(", operationType=");
        OperationType operationType = this.operationType;
        if (operationType != null) {
            string2 = operationType.toString();
        }
        sbA.append(string2);
        sbA.append(", pid=");
        sbA.append(this.pid);
        sbA.append(", processName='");
        sbA.append(this.processName);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}

package com.bytedance.pitaya.api.bean;

import X.C21449518qA;
import Y.AObjectS522S0100000_44;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PTYPackageInfo implements ReflectionCall {
    public static final C21449518qA Companion = new Object() { // from class: X.18qA
    };
    public final String buildTime;
    public final String deployment;
    public final Lazy extra$delegate;
    public final String extraStr;
    public final int from;
    public final List<PTYModelInfo> models;
    public final String name;
    public final int taskType;
    public final String version;

    public final PTYPackageInfo copy(String name, String version, String deployment, int i, int i2, String buildTime, String str, List<PTYModelInfo> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(deployment, "deployment");
        Intrinsics.checkNotNullParameter(buildTime, "buildTime");
        return new PTYPackageInfo(name, version, deployment, i, i2, buildTime, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PTYPackageInfo)) {
            return false;
        }
        PTYPackageInfo pTYPackageInfo = (PTYPackageInfo) obj;
        return Intrinsics.areEqual(this.name, pTYPackageInfo.name) && Intrinsics.areEqual(this.version, pTYPackageInfo.version) && Intrinsics.areEqual(this.deployment, pTYPackageInfo.deployment) && this.taskType == pTYPackageInfo.taskType && this.from == pTYPackageInfo.from && Intrinsics.areEqual(this.buildTime, pTYPackageInfo.buildTime) && Intrinsics.areEqual(this.extraStr, pTYPackageInfo.extraStr) && Intrinsics.areEqual(this.models, pTYPackageInfo.models);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.name.hashCode() * 31) + this.version.hashCode()) * 31) + this.deployment.hashCode()) * 31) + this.taskType) * 31) + this.from) * 31) + this.buildTime.hashCode()) * 31;
        String str = this.extraStr;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<PTYModelInfo> list = this.models;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYPackageInfo(name=");
        sb.append(this.name);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", deployment=");
        sb.append(this.deployment);
        sb.append(", taskType=");
        sb.append(this.taskType);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(", buildTime=");
        sb.append(this.buildTime);
        sb.append(", extraStr=");
        sb.append(this.extraStr);
        sb.append(", models=");
        sb.append(this.models);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBuildTime() {
        return this.buildTime;
    }

    public final String getDeployment() {
        return this.deployment;
    }

    public final String getExtraStr() {
        return this.extraStr;
    }

    public final int getFrom() {
        return this.from;
    }

    public final List<PTYModelInfo> getModels() {
        return this.models;
    }

    public final String getName() {
        return this.name;
    }

    public final int getTaskType() {
        return this.taskType;
    }

    public final String getVersion() {
        return this.version;
    }

    public final JSONObject getExtra() {
        return (JSONObject) this.extra$delegate.getValue();
    }

    public static final JSONObject extra_delegate$lambda$1(PTYPackageInfo this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.extraStr;
        if (str != null) {
            return new JSONObject(str);
        }
        return null;
    }

    public PTYPackageInfo(String name, String version, String deployment, int i, int i2, String buildTime, String str, List<PTYModelInfo> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(deployment, "deployment");
        Intrinsics.checkNotNullParameter(buildTime, "buildTime");
        this.name = name;
        this.version = version;
        this.deployment = deployment;
        this.taskType = i;
        this.from = i2;
        this.buildTime = buildTime;
        this.extraStr = str;
        this.models = list;
        this.extra$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS522S0100000_44(this, 40));
    }
}

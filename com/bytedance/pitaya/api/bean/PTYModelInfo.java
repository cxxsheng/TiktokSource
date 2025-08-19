package com.bytedance.pitaya.api.bean;

import X.C912530ZkG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PTYModelInfo implements ReflectionCall {
    public static final C912530ZkG Companion = new Object() { // from class: X.0ZkG
    };
    public final int engineType;
    public final String extraParams;
    public final String modelGroup;
    public final String name;
    public final String originModelPath;
    public final String version;

    public final PTYModelInfo copy(String name, String version, int i, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        return new PTYModelInfo(name, version, i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PTYModelInfo)) {
            return false;
        }
        PTYModelInfo pTYModelInfo = (PTYModelInfo) obj;
        return Intrinsics.areEqual(this.name, pTYModelInfo.name) && Intrinsics.areEqual(this.version, pTYModelInfo.version) && this.engineType == pTYModelInfo.engineType && Intrinsics.areEqual(this.modelGroup, pTYModelInfo.modelGroup) && Intrinsics.areEqual(this.originModelPath, pTYModelInfo.originModelPath) && Intrinsics.areEqual(this.extraParams, pTYModelInfo.extraParams);
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.version.hashCode()) * 31) + this.engineType) * 31;
        String str = this.modelGroup;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.originModelPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extraParams;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYModelInfo(name=");
        sb.append(this.name);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", engineType=");
        sb.append(this.engineType);
        sb.append(", modelGroup=");
        sb.append(this.modelGroup);
        sb.append(", originModelPath=");
        sb.append(this.originModelPath);
        sb.append(", extraParams=");
        sb.append(this.extraParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEngineType() {
        return this.engineType;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final String getModelGroup() {
        return this.modelGroup;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOriginModelPath() {
        return this.originModelPath;
    }

    public final String getVersion() {
        return this.version;
    }

    public PTYModelInfo(String name, String version, int i, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        this.name = name;
        this.version = version;
        this.engineType = i;
        this.modelGroup = str;
        this.originModelPath = str2;
        this.extraParams = str3;
    }
}

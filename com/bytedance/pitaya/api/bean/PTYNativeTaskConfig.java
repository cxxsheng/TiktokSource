package com.bytedance.pitaya.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PTYNativeTaskConfig implements ReflectionCall {
    public final String aid;
    public final String appVersion;
    public final String pluginVersion;
    public final PTYNativeService service;

    public final PTYNativeTaskConfig copy(PTYNativeService service, String aid, String str, String str2) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(aid, "aid");
        return new PTYNativeTaskConfig(service, aid, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PTYNativeTaskConfig)) {
            return false;
        }
        PTYNativeTaskConfig pTYNativeTaskConfig = (PTYNativeTaskConfig) obj;
        return this.service == pTYNativeTaskConfig.service && Intrinsics.areEqual(this.aid, pTYNativeTaskConfig.aid) && Intrinsics.areEqual(this.appVersion, pTYNativeTaskConfig.appVersion) && Intrinsics.areEqual(this.pluginVersion, pTYNativeTaskConfig.pluginVersion);
    }

    public int hashCode() {
        int iHashCode = ((this.service.hashCode() * 31) + this.aid.hashCode()) * 31;
        String str = this.appVersion;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pluginVersion;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYNativeTaskConfig(service=");
        sb.append(this.service);
        sb.append(", aid=");
        sb.append(this.aid);
        sb.append(", appVersion=");
        sb.append(this.appVersion);
        sb.append(", pluginVersion=");
        sb.append(this.pluginVersion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAid() {
        return this.aid;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getPluginVersion() {
        return this.pluginVersion;
    }

    public final PTYNativeService getService() {
        return this.service;
    }

    public PTYNativeTaskConfig(PTYNativeService service, String aid, String str, String str2) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.service = service;
        this.aid = aid;
        this.appVersion = str;
        this.pluginVersion = str2;
    }
}

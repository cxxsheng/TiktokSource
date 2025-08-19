package com.bytedance.minigame.merge.appbase.service.protocol.external.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ExternalAppInfo {
    public final boolean isInstalled;
    public final JSONObject metaData;

    public final boolean component1() {
        return this.isInstalled;
    }

    public final JSONObject component2() {
        return this.metaData;
    }

    public final ExternalAppInfo copy(boolean z, JSONObject jSONObject) {
        return new ExternalAppInfo(z, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExternalAppInfo)) {
            return false;
        }
        ExternalAppInfo externalAppInfo = (ExternalAppInfo) obj;
        return this.isInstalled == externalAppInfo.isInstalled && Intrinsics.areEqual(this.metaData, externalAppInfo.metaData);
    }

    public int hashCode() {
        int i = (this.isInstalled ? 1231 : 1237) * 31;
        JSONObject jSONObject = this.metaData;
        return i + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalAppInfo(isInstalled=");
        sb.append(this.isInstalled);
        sb.append(", metaData=");
        sb.append(this.metaData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ExternalAppInfo() {
        this(false, null);
    }

    public ExternalAppInfo(boolean z, JSONObject jSONObject) {
        this.isInstalled = z;
        this.metaData = jSONObject;
    }
}

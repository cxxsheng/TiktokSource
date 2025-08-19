package com.bytedance.timon.network.api.model;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class BaseNetworkMatchConfig {

    @SerializedName("hosts")
    public final List<String> hosts;

    @SerializedName("match_type")
    public final PathMatchType matchType;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    public final List<String> getHosts() {
        return this.hosts;
    }

    public final PathMatchType getMatchType() {
        return this.matchType;
    }

    public final String getPath() {
        return this.path;
    }

    public BaseNetworkMatchConfig() {
        this("", CollectionsKt__CollectionsKt.emptyList(), PathMatchType.PathMatchTypeAllEqual);
    }

    public int hashCode() {
        return (((this.path.hashCode() * 31) + this.hosts.hashCode()) * 31) + this.matchType.hashCode();
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        if (obj != null) {
            BaseNetworkMatchConfig baseNetworkMatchConfig = (BaseNetworkMatchConfig) obj;
            if (!(!Intrinsics.areEqual(this.path, baseNetworkMatchConfig.path)) && !(!Intrinsics.areEqual(this.hosts, baseNetworkMatchConfig.hosts)) && this.matchType == baseNetworkMatchConfig.matchType) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon.network.api.model.BaseNetworkMatchConfig");
    }

    public BaseNetworkMatchConfig(String str, List<String> list, PathMatchType pathMatchType) {
        this.path = str;
        this.hosts = list;
        this.matchType = pathMatchType;
    }
}

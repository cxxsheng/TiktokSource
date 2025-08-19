package com.bytedance.ies.ugc.aweme.cube.experiments;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CubeErrorIgnoreConfig {

    @SerializedName("bundleList")
    public final List<String> bundleList;

    @SerializedName("channelList")
    public final List<String> channelList;

    @SerializedName("containErrorMsg")
    public final String containErrorMsg;

    @SerializedName("errorCode")
    public final Integer errorCode;

    public final CubeErrorIgnoreConfig copy(List<String> list, List<String> list2, Integer num, String str) {
        return new CubeErrorIgnoreConfig(list, list2, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CubeErrorIgnoreConfig)) {
            return false;
        }
        CubeErrorIgnoreConfig cubeErrorIgnoreConfig = (CubeErrorIgnoreConfig) obj;
        return Intrinsics.areEqual(this.channelList, cubeErrorIgnoreConfig.channelList) && Intrinsics.areEqual(this.bundleList, cubeErrorIgnoreConfig.bundleList) && Intrinsics.areEqual(this.errorCode, cubeErrorIgnoreConfig.errorCode) && Intrinsics.areEqual(this.containErrorMsg, cubeErrorIgnoreConfig.containErrorMsg);
    }

    public int hashCode() {
        List<String> list = this.channelList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.bundleList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.errorCode;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.containErrorMsg;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CubeErrorIgnoreConfig(channelList=");
        sb.append(this.channelList);
        sb.append(", bundleList=");
        sb.append(this.bundleList);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", containErrorMsg=");
        sb.append(this.containErrorMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBundleList() {
        return this.bundleList;
    }

    public final List<String> getChannelList() {
        return this.channelList;
    }

    public final String getContainErrorMsg() {
        return this.containErrorMsg;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public CubeErrorIgnoreConfig() {
        this(null, null, null, null);
    }

    public CubeErrorIgnoreConfig(List<String> list, List<String> list2, Integer num, String str) {
        this.channelList = list;
        this.bundleList = list2;
        this.errorCode = num;
        this.containErrorMsg = str;
    }
}

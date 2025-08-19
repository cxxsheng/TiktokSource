package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes37.dex */
public final class ImNetStateConfig implements Serializable {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final List<String> pathList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"v2/conversation/get_info", "v2/conversation/get_info_list"});

    @SerializedName("net_total_internal")
    public final long netTotalInternal = 60;

    @SerializedName("net_total_limit")
    public final long netTotalLimit = 50;

    @SerializedName("net_qps_internal")
    public final long netQpsInternal = 60;

    @SerializedName("net_qps_limit")
    public final long netQpsLimit = 3;

    @SerializedName("net_qps_level")
    public final long netQpsLevel = 10;

    public final long getNetQpsInternal() {
        return this.netQpsInternal;
    }

    public final long getNetQpsLevel() {
        return this.netQpsLevel;
    }

    public final long getNetQpsLimit() {
        return this.netQpsLimit;
    }

    public final long getNetTotalInternal() {
        return this.netTotalInternal;
    }

    public final long getNetTotalLimit() {
        return this.netTotalLimit;
    }

    public final List<String> getPathList() {
        return this.pathList;
    }
}

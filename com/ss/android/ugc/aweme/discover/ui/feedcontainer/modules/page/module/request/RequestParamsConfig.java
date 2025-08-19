package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RequestParamsConfig implements Serializable {

    @SerializedName("load_more_count")
    public int loadMoreCount;

    @SerializedName("refresh_count")
    public int refreshCount;

    @SerializedName("block_list")
    public List<String> blockList = new ArrayList();

    @SerializedName("replace_map")
    public final Map<String, String> replaceMap = new HashMap();

    public final List<String> getBlockList() {
        return this.blockList;
    }

    public final int getLoadMoreCount() {
        return this.loadMoreCount;
    }

    public final int getRefreshCount() {
        return this.refreshCount;
    }

    public final Map<String, String> getReplaceMap() {
        return this.replaceMap;
    }

    public final void setLoadMoreCount(int i) {
        this.loadMoreCount = i;
    }

    public final void setRefreshCount(int i) {
        this.refreshCount = i;
    }

    public final void setBlockList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.blockList = list;
    }
}

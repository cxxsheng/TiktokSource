package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes20.dex */
public final class SearchPreloadAndroidViewConfigList implements Serializable {

    @SerializedName("async")
    public int async = 1;

    @SerializedName("lynx_view")
    public List<SearchPreloadAndroidViewConfig> lynxView = CollectionsKt__CollectionsKt.emptyList();

    public final int getAsync() {
        return this.async;
    }

    public final List<SearchPreloadAndroidViewConfig> getLynxView() {
        return this.lynxView;
    }

    public final void setAsync(int i) {
        this.async = i;
    }

    public final void setLynxView(List<SearchPreloadAndroidViewConfig> list) {
        this.lynxView = list;
    }
}

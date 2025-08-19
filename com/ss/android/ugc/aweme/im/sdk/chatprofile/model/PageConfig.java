package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public final class PageConfig implements Serializable {

    @SerializedName("need_show")
    public Boolean needShow = Boolean.FALSE;

    @SerializedName("show_feature_list")
    public List<String> showFeatureList;

    public final Boolean getNeedShow() {
        return this.needShow;
    }

    public final List<String> getShowFeatureList() {
        return this.showFeatureList;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needShow=");
        sb.append(this.needShow);
        sb.append(", showFeatureList=");
        sb.append(this.showFeatureList);
        return StringBuilderCache.release(sb);
    }

    public final void setNeedShow(Boolean bool) {
        this.needShow = bool;
    }

    public final void setShowFeatureList(List<String> list) {
        this.showFeatureList = list;
    }
}

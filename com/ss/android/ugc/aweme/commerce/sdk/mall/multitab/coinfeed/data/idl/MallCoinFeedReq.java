package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.idl;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes33.dex */
public final class MallCoinFeedReq implements Serializable {

    @SerializedName("count")
    public int count = 10;

    @SerializedName("post_back")
    public String postBack = "";

    @SerializedName("impression_datas")
    public List<String> impressionDatas = new ArrayList();

    public final int getCount() {
        return this.count;
    }

    public final List<String> getImpressionDatas() {
        return this.impressionDatas;
    }

    public final String getPostBack() {
        return this.postBack;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setImpressionDatas(List<String> list) {
        this.impressionDatas = list;
    }

    public final void setPostBack(String str) {
        this.postBack = str;
    }
}

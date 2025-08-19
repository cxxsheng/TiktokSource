package com.ss.android.ugc.aweme.poi.model;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class PoiRecommendPoiList implements Serializable {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("poi_info_list")
    public List<SimplePoiInfoStruct> list;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public boolean hasMore() {
        return this.hasMore;
    }

    public void addNullItem() {
        this.list.add(new SimplePoiInfoStruct());
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.title) && !CollectionUtils.isEmpty(this.list) && this.list.size() >= 3) {
            return true;
        }
        return false;
    }
}

package com.ss.android.ugc.aweme.hotspot.yellowbar.lynx;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.lynx.bottom.BaseRawData;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;

/* loaded from: classes22.dex */
public final class HotListRawData extends BaseRawData {

    @SerializedName("hot_list")
    public HotListStruct hotList;

    public final HotListStruct getHotList() {
        return this.hotList;
    }

    public final void setHotList(HotListStruct hotListStruct) {
        this.hotList = hotListStruct;
    }

    public HotListRawData(HotListStruct hotListStruct) {
        super(null, null, null, false, null, null, null, 0);
        this.hotList = hotListStruct;
    }
}

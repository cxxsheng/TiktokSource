package com.ss.android.ugc.aweme.ml.impl.gold_house;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartGoldHouseConfig extends SmartSceneConfig {

    @SerializedName("download_cnt_list")
    public List<Integer> downloadCntList;

    public final List<Integer> getDownloadCntList() {
        return this.downloadCntList;
    }

    public final void setDownloadCntList(List<Integer> list) {
        this.downloadCntList = list;
    }
}

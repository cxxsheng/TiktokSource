package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes54.dex */
public final class MusicDetailList extends BaseResponse {

    @SerializedName("failed_list")
    public List<Long> failedList;

    @SerializedName("detail_list")
    public List<? extends SimpleMusicDetail> simpleMusicDetailList;

    public final List<Long> getFailedList() {
        return this.failedList;
    }

    public final List<SimpleMusicDetail> getSimpleMusicDetailList() {
        return this.simpleMusicDetailList;
    }

    public final void setFailedList(List<Long> list) {
        this.failedList = list;
    }

    public final void setSimpleMusicDetailList(List<? extends SimpleMusicDetail> list) {
        this.simpleMusicDetailList = list;
    }
}

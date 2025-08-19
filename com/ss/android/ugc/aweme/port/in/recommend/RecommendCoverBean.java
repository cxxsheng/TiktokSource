package com.ss.android.ugc.aweme.port.in.recommend;

import android.graphics.Rect;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import java.util.List;

/* loaded from: classes10.dex */
public final class RecommendCoverBean extends BaseNetResponse {

    @SerializedName("cover_list")
    public List<RecommendCoverElementBean> coverList;
    public String createId;
    public Boolean isMockData;
    public Rect recommendClipRect;
    public String recommendCoverPath;

    public final List<RecommendCoverElementBean> getCoverList() {
        return this.coverList;
    }

    public final String getCreateId() {
        return this.createId;
    }

    public final Rect getRecommendClipRect() {
        return this.recommendClipRect;
    }

    public final String getRecommendCoverPath() {
        return this.recommendCoverPath;
    }

    public final Boolean isMockData() {
        return this.isMockData;
    }

    public final void setCoverList(List<RecommendCoverElementBean> list) {
        this.coverList = list;
    }

    public final void setCreateId(String str) {
        this.createId = str;
    }

    public final void setMockData(Boolean bool) {
        this.isMockData = bool;
    }

    public final void setRecommendClipRect(Rect rect) {
        this.recommendClipRect = rect;
    }

    public final void setRecommendCoverPath(String str) {
        this.recommendCoverPath = str;
    }
}

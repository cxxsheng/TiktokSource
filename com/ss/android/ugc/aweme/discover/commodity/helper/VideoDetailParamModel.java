package com.ss.android.ugc.aweme.discover.commodity.helper;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public final class VideoDetailParamModel implements Serializable {

    @SerializedName("awemeIndex")
    public Integer awemeIndex;

    @SerializedName("awemeInfoList")
    public List<? extends Aweme> awemeInfoList;

    @SerializedName("bizParams")
    public Map<String, ? extends Object> bizParams;

    @SerializedName("enableLoadMore")
    public Boolean enableLoadMore;

    @SerializedName("extraParams")
    public Map<String, ? extends Object> extraParams;

    @SerializedName("loadMoreInfo")
    public Map<String, ? extends Object> loadMoreInfo;

    @SerializedName("logExtra")
    public Map<String, ? extends Object> logExtra;

    @SerializedName("rank")
    public Integer rank;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("type")
    public String type;

    public final Integer getAwemeIndex() {
        return this.awemeIndex;
    }

    public final List<Aweme> getAwemeInfoList() {
        return this.awemeInfoList;
    }

    public final Map<String, Object> getBizParams() {
        return this.bizParams;
    }

    public final Boolean getEnableLoadMore() {
        return this.enableLoadMore;
    }

    public final Map<String, Object> getExtraParams() {
        return this.extraParams;
    }

    public final Map<String, Object> getLoadMoreInfo() {
        return this.loadMoreInfo;
    }

    public final Map<String, Object> getLogExtra() {
        return this.logExtra;
    }

    public final Integer getRank() {
        return this.rank;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getType() {
        return this.type;
    }

    public final void setAwemeIndex(Integer num) {
        this.awemeIndex = num;
    }

    public final void setAwemeInfoList(List<? extends Aweme> list) {
        this.awemeInfoList = list;
    }

    public final void setBizParams(Map<String, ? extends Object> map) {
        this.bizParams = map;
    }

    public final void setEnableLoadMore(Boolean bool) {
        this.enableLoadMore = bool;
    }

    public final void setExtraParams(Map<String, ? extends Object> map) {
        this.extraParams = map;
    }

    public final void setLoadMoreInfo(Map<String, ? extends Object> map) {
        this.loadMoreInfo = map;
    }

    public final void setLogExtra(Map<String, ? extends Object> map) {
        this.logExtra = map;
    }

    public final void setRank(Integer num) {
        this.rank = num;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}

package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail;

import X.C1140004Rf;
import android.os.Bundle;
import com.bytedance.router.SmartRoute;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class OpenDetailData implements Serializable {
    public transient JSONObject a;

    @SerializedName("aweme_index")
    public Integer awemeIndex;

    @SerializedName("card_rank")
    public int cardRank;

    @SerializedName("combinate_card_feed")
    public Boolean combinate_card_feed;

    @SerializedName("extra_params")
    public Map<String, ? extends Object> extraParams;

    @SerializedName("id_list")
    public List<Integer> idList;

    @SerializedName("is_unshare_player_manager")
    public Boolean isUnSharePlayerManager;

    @SerializedName("loadmore")
    public boolean loadMore;

    @SerializedName("load_more_info")
    public Object loadMoreInfo;

    @SerializedName("load_search_result")
    public int loadSearchResult;

    @SerializedName("log_extra")
    public Map<String, ? extends Object> logExtra;

    @SerializedName("page_feed")
    public boolean pageFeed = true;

    @SerializedName("router_params")
    public Map<String, ? extends Object> routerParams;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("sessionid")
    public Integer sessionId;

    @SerializedName("transition_type")
    public String transitionType;

    @SerializedName("type")
    public String type;

    public final Integer getAwemeIndex() {
        return this.awemeIndex;
    }

    public final int getCardRank() {
        return this.cardRank;
    }

    public final Boolean getCombinate_card_feed() {
        return this.combinate_card_feed;
    }

    public final Map<String, Object> getExtraParams() {
        return this.extraParams;
    }

    public final List<Integer> getIdList() {
        return this.idList;
    }

    public final boolean getLoadMore() {
        return this.loadMore;
    }

    public final Object getLoadMoreInfo() {
        return this.loadMoreInfo;
    }

    public final int getLoadSearchResult() {
        return this.loadSearchResult;
    }

    public final Map<String, Object> getLogExtra() {
        return this.logExtra;
    }

    public final JSONObject getOriginParamsJson() {
        return this.a;
    }

    public final boolean getPageFeed() {
        return this.pageFeed;
    }

    public final Map<String, Object> getRouterParams() {
        return this.routerParams;
    }

    public final String getScene() {
        return this.scene;
    }

    public final Integer getSessionId() {
        return this.sessionId;
    }

    public final String getTransitionType() {
        return this.transitionType;
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean isUnSharePlayerManager() {
        return this.isUnSharePlayerManager;
    }

    public OpenDetailData() {
        Boolean bool = Boolean.FALSE;
        this.combinate_card_feed = bool;
        this.isUnSharePlayerManager = bool;
    }

    public final void setAwemeIndex(Integer num) {
        this.awemeIndex = num;
    }

    public final void setCardRank(int i) {
        this.cardRank = i;
    }

    public final void setCombinate_card_feed(Boolean bool) {
        this.combinate_card_feed = bool;
    }

    public final void setExtraParams(Map<String, ? extends Object> map) {
        this.extraParams = map;
    }

    public final void setIdList(List<Integer> list) {
        this.idList = list;
    }

    public final void setLoadMore(boolean z) {
        this.loadMore = z;
    }

    public final void setLoadMoreInfo(Object obj) {
        this.loadMoreInfo = obj;
    }

    public final void setLoadSearchResult(int i) {
        this.loadSearchResult = i;
    }

    public final void setLogExtra(Map<String, ? extends Object> map) {
        this.logExtra = map;
    }

    public final void setOriginParamsJson(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final void setPageFeed(boolean z) {
        this.pageFeed = z;
    }

    public final void setRouterParams(Map<String, ? extends Object> map) {
        this.routerParams = map;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setSessionId(Integer num) {
        this.sessionId = num;
    }

    public final void setTransitionType(String str) {
        this.transitionType = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUnSharePlayerManager(Boolean bool) {
        this.isUnSharePlayerManager = bool;
    }

    public final void appendRouterParamsToBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1140004Rf.LIZIZ(bundle, this.routerParams);
    }

    public final void appendRouterParamsToRouter(SmartRoute router) {
        Intrinsics.checkNotNullParameter(router, "router");
        Bundle bundle = new Bundle();
        appendRouterParamsToBundle(bundle);
        router.withParam(bundle);
    }
}

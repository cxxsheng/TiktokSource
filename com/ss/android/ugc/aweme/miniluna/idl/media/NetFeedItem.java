package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;
import com.luna.biz.playing.net.NetFeedItemEntity;
import java.util.Map;

/* loaded from: classes42.dex */
public final class NetFeedItem {

    @SerializedName("card_context")
    public Map<String, String> cardContext;

    @SerializedName("debug_info")
    public String debugInfo;

    @SerializedName("entity")
    public NetFeedItemEntity entity;

    @SerializedName("scene_name")
    public String sceneName;

    @SerializedName("sub_scene_name")
    public String subSceneName;

    @SerializedName("type")
    public String type;

    public final Map<String, String> getCardContext() {
        return this.cardContext;
    }

    public final String getDebugInfo() {
        return this.debugInfo;
    }

    public final NetFeedItemEntity getEntity() {
        return this.entity;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final String getSubSceneName() {
        return this.subSceneName;
    }

    public final String getType() {
        return this.type;
    }

    public final void setCardContext(Map<String, String> map) {
        this.cardContext = map;
    }

    public final void setDebugInfo(String str) {
        this.debugInfo = str;
    }

    public final void setEntity(NetFeedItemEntity netFeedItemEntity) {
        this.entity = netFeedItemEntity;
    }

    public final void setSceneName(String str) {
        this.sceneName = str;
    }

    public final void setSubSceneName(String str) {
        this.subSceneName = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}

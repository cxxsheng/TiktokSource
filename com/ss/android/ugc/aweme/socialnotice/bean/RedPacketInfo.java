package com.ss.android.ugc.aweme.socialnotice.bean;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class RedPacketInfo implements Serializable {

    @SerializedName("collect_to_target_info")
    public CollectToTargetInfo collectToTargetInfo;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("hint")
    public String hint;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("immediately_reward_info")
    public ImmediatelyRewardInfo immediatelyRewardInfo;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("schema")
    public String schema;

    public final CollectToTargetInfo getCollectToTargetInfo() {
        return this.collectToTargetInfo;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getHint() {
        return this.hint;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final ImmediatelyRewardInfo getImmediatelyRewardInfo() {
        return this.immediatelyRewardInfo;
    }

    public final int getScene() {
        return this.scene;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setCollectToTargetInfo(CollectToTargetInfo collectToTargetInfo) {
        this.collectToTargetInfo = collectToTargetInfo;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public final void setImmediatelyRewardInfo(ImmediatelyRewardInfo immediatelyRewardInfo) {
        this.immediatelyRewardInfo = immediatelyRewardInfo;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}

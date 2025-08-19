package com.ss.android.ugc.aweme.story.shootvideo.publish.upload.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.story.api.model.LifeStory;

/* loaded from: classes22.dex */
public final class CreateStoryApi$CreateStoryResponse extends CreateBaseAwemeResponse {

    @SerializedName("aweme")
    public LifeStory story;

    public String getMaterialId() {
        return this.materialId;
    }

    public Object getStory() {
        return this.story;
    }

    public String getStoryId() {
        return this.story.getStoryId();
    }

    public boolean isStoryActivityLegal() {
        LifeStory lifeStory = this.story;
        if (lifeStory != null && lifeStory.getLifeActivityInfo() != null && this.story.getLifeActivityInfo().getCardType() > 0) {
            return true;
        }
        return false;
    }
}

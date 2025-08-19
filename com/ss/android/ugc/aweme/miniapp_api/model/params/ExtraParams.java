package com.ss.android.ugc.aweme.miniapp_api.model.params;

import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ExtraParams {
    public static final String TAG = "ExtraParams";
    public String adParams;
    public String enterFrom;
    public String enterFromMerge;
    public String enterPosition;
    public String entranceFrom;
    public String eventTag;
    public JSONObject extra;
    public String groupId;
    public String openFrom;
    public String position;
    public String scene;
    public int startUpAnimation = -1;
    public String subScene;

    public static final class Builder {
        public String adParams;
        public String enterFrom;
        public String enterFromMerge;
        public String enterPosition;
        public String entranceFrom;
        public String eventTag;
        public JSONObject extra;
        public String groupId;
        public String openFrom;
        public String position;
        public String scene;
        public int startUpAnimation = -1;
        public String subScene;

        public String getOpenFrom() {
            return this.openFrom;
        }

        public ExtraParams build() {
            ExtraParams extraParams = new ExtraParams();
            extraParams.subScene = this.subScene;
            extraParams.position = this.position;
            extraParams.enterFrom = this.enterFrom;
            extraParams.scene = this.scene;
            extraParams.openFrom = this.openFrom;
            extraParams.groupId = this.groupId;
            extraParams.adParams = this.adParams;
            extraParams.eventTag = this.eventTag;
            extraParams.entranceFrom = this.entranceFrom;
            extraParams.enterFromMerge = this.enterFromMerge;
            extraParams.enterPosition = this.enterPosition;
            extraParams.extra = this.extra;
            extraParams.startUpAnimation = this.startUpAnimation;
            return extraParams;
        }

        public Builder enterFrom(String str) {
            this.enterFrom = str;
            return this;
        }

        public Builder enterFromMerge(String str) {
            this.enterFromMerge = str;
            return this;
        }

        public Builder enterPosition(String str) {
            this.enterPosition = str;
            return this;
        }

        public Builder entranceFrom(String str) {
            this.entranceFrom = str;
            return this;
        }

        public Builder groupId(String str) {
            this.groupId = str;
            return this;
        }

        public Builder openFrom(String str) {
            this.openFrom = str;
            return this;
        }

        public Builder position(String str) {
            this.position = str;
            return this;
        }

        public Builder scene(String str) {
            this.scene = str;
            return this;
        }

        public Builder setAdParams(String str) {
            this.adParams = str;
            return this;
        }

        public Builder setEventTag(String str) {
            this.eventTag = str;
            return this;
        }

        public Builder setExtra(JSONObject jSONObject) {
            this.extra = jSONObject;
            return this;
        }

        public Builder setStartUpAnimation(int i) {
            this.startUpAnimation = i;
            return this;
        }

        public Builder subScene(String str) {
            this.subScene = str;
            return this;
        }
    }

    public String getAdParams() {
        return this.adParams;
    }

    public String getEnterFrom() {
        return this.enterFrom;
    }

    public String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public String getEnterPosition() {
        return this.enterPosition;
    }

    public String getEntranceFrom() {
        return this.entranceFrom;
    }

    public String getEventTag() {
        return this.eventTag;
    }

    public JSONObject getExtra() {
        return this.extra;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getOpenFrom() {
        return this.openFrom;
    }

    public String getPosition() {
        return this.position;
    }

    public String getScene() {
        return this.scene;
    }

    public int getStartUpAnimation() {
        return this.startUpAnimation;
    }

    public String getSubScene() {
        return this.subScene;
    }

    public void setAdParams(String str) {
        this.adParams = str;
    }

    public void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public void setEnterFromMerge(String str) {
        this.enterFromMerge = str;
    }

    public void setEnterPosition(String str) {
        this.enterPosition = str;
    }

    public void setEntranceFrom(String str) {
        this.entranceFrom = str;
    }

    public void setEventTag(String str) {
        this.eventTag = str;
    }

    public void setExtra(JSONObject jSONObject) {
        this.extra = jSONObject;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setOpenFrom(String str) {
        this.openFrom = str;
    }

    public void setPosition(String str) {
        this.position = str;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public void setStartUpAnimation(int i) {
        this.startUpAnimation = i;
    }

    public void setSubScene(String str) {
        this.subScene = str;
    }
}

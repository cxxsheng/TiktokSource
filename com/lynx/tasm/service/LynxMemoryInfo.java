package com.lynx.tasm.service;

import android.text.TextUtils;

/* loaded from: classes32.dex */
public class LynxMemoryInfo {
    public String address;
    public long completeDuration;
    public String config;
    public long fetchDuration;
    public long finishTimeStamp;
    public long height;
    public int isFlattenAnim;
    public int isSuccess;
    public float memoryCost;
    public String parentAddress;
    public String phase;
    public String resourceURL;
    public String sessionId;
    public long startTimeStamp;
    public String templateURL;
    public String type;
    public long viewHeight;
    public long viewWidth;
    public long width;

    public String getAddress() {
        return this.address;
    }

    public long getCompleteDuration() {
        return this.completeDuration;
    }

    public String getConfig() {
        return this.config;
    }

    public long getFetchDuration() {
        return this.fetchDuration;
    }

    public long getFinishTimeStamp() {
        return this.finishTimeStamp;
    }

    public long getHeight() {
        return this.height;
    }

    public int getIsFlattenAnim() {
        return this.isFlattenAnim;
    }

    public int getIsSuccess() {
        return this.isSuccess;
    }

    public float getMemoryCost() {
        return this.memoryCost;
    }

    public String getParentAddress() {
        return this.parentAddress;
    }

    public String getPhase() {
        return this.phase;
    }

    public String getResourceURL() {
        return this.resourceURL;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public long getStartTimeStamp() {
        return this.startTimeStamp;
    }

    public String getTemplateURL() {
        return this.templateURL;
    }

    public String getType() {
        return this.type;
    }

    public long getViewHeight() {
        return this.viewHeight;
    }

    public long getViewWidth() {
        return this.viewWidth;
    }

    public long getWidth() {
        return this.width;
    }

    public static class Builder {
        public long completeDuration;
        public long fetchDuration;
        public long finishTimeStamp;
        public int isFlattenAnim;
        public float memoryCost;
        public long startTimeStamp;
        public String sessionId = "";
        public String phase = "";
        public String templateURL = "";
        public String type = "";
        public long viewWidth = -1;
        public long viewHeight = -1;
        public String address = "";
        public String parentAddress = "";
        public long width = -1;
        public long height = -1;
        public String config = "";
        public String resourceURL = "";
        public int isSuccess = 1;

        public LynxMemoryInfo build() {
            return new LynxMemoryInfo(this);
        }

        public Builder address(String str) {
            this.address = str;
            return this;
        }

        public Builder completeDuration(long j) {
            this.completeDuration = j;
            return this;
        }

        public Builder config(String str) {
            this.config = str;
            return this;
        }

        public Builder fetchDuration(long j) {
            this.fetchDuration = j;
            return this;
        }

        public Builder finishTimeStamp(long j) {
            this.finishTimeStamp = j;
            return this;
        }

        public Builder height(long j) {
            this.height = j;
            return this;
        }

        public Builder isFlattenAnim(int i) {
            this.isFlattenAnim = i;
            return this;
        }

        public Builder isSuccess(int i) {
            this.isSuccess = i;
            return this;
        }

        public Builder memoryCost(float f) {
            this.memoryCost = f;
            return this;
        }

        public Builder parentAddress(String str) {
            this.parentAddress = str;
            return this;
        }

        public Builder phase(String str) {
            this.phase = str;
            return this;
        }

        public Builder resourceURL(String str) {
            this.resourceURL = str;
            return this;
        }

        public Builder sessionId(String str) {
            this.sessionId = str;
            return this;
        }

        public Builder startTimeStamp(long j) {
            this.startTimeStamp = j;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder viewHeight(long j) {
            this.viewHeight = j;
            return this;
        }

        public Builder viewWidth(long j) {
            this.viewWidth = j;
            return this;
        }

        public Builder width(long j) {
            this.width = j;
            return this;
        }

        public Builder templateURL(String str) {
            if (TextUtils.isEmpty(str)) {
                this.templateURL = "";
                return this;
            }
            this.templateURL = str;
            return this;
        }
    }

    public LynxMemoryInfo(Builder builder) {
        this.sessionId = "";
        this.phase = "";
        this.templateURL = "";
        this.type = "";
        this.address = "";
        this.parentAddress = "";
        this.config = "";
        this.resourceURL = "";
        this.fetchDuration = builder.fetchDuration;
        this.finishTimeStamp = builder.finishTimeStamp;
        this.completeDuration = builder.completeDuration;
        this.startTimeStamp = builder.startTimeStamp;
        String str = builder.sessionId;
        if (str != null) {
            this.sessionId = str;
        }
        String str2 = builder.phase;
        if (str2 != null) {
            this.phase = str2;
        }
        String str3 = builder.templateURL;
        if (str3 != null) {
            this.templateURL = str3;
        }
        String str4 = builder.type;
        if (str4 != null) {
            this.type = str4;
        }
        this.memoryCost = builder.memoryCost;
        this.viewHeight = builder.viewHeight;
        this.viewWidth = builder.viewWidth;
        String str5 = builder.address;
        if (str5 != null) {
            this.address = str5;
        }
        String str6 = builder.parentAddress;
        if (str6 != null) {
            this.parentAddress = str6;
        }
        this.width = builder.width;
        this.height = builder.height;
        String str7 = builder.config;
        if (str7 != null) {
            this.config = str7;
        }
        String str8 = builder.resourceURL;
        if (str8 != null) {
            this.resourceURL = str8;
        }
        this.isSuccess = builder.isSuccess;
        this.isFlattenAnim = builder.isFlattenAnim;
    }
}

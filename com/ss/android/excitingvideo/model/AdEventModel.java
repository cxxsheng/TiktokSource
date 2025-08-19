package com.ss.android.excitingvideo.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes40.dex */
public class AdEventModel {
    public String mLabel;
    public String mRefer;
    public String mTag;

    public String getLabel() {
        return this.mLabel;
    }

    public String getRefer() {
        return this.mRefer;
    }

    public String getTag() {
        return this.mTag;
    }

    public static final class Builder {
        public String mLabel;
        public String mRefer;
        public String mTag;

        public AdEventModel build() {
            return new AdEventModel(this);
        }

        public Builder setLabel(String str) {
            this.mLabel = str;
            return this;
        }

        public Builder setRefer(String str) {
            this.mRefer = str;
            return this;
        }

        public Builder setTag(String str) {
            this.mTag = str;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdEventModel{mTag='");
        sb.append(this.mTag);
        sb.append('\'');
        sb.append(", mLabel='");
        sb.append(this.mLabel);
        sb.append('\'');
        sb.append(", mRefer='");
        sb.append(this.mRefer);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AdEventModel(Builder builder) {
        this.mTag = builder.mTag;
        this.mLabel = builder.mLabel;
        this.mRefer = builder.mRefer;
    }
}

package com.lynx.tasm.service;

import com.lynx.tasm.LynxView;
import java.lang.ref.WeakReference;

/* loaded from: classes26.dex */
public class LynxImageInfo {
    public final int errorCode;
    public final long finishTimeStamp;
    public final boolean hitMemoryCache;
    public final boolean isSuccess;
    public final WeakReference<LynxView> lynxView;
    public final int memoryCost;
    public final long startTimeStamp;
    public final String url;

    public int getErrorCode() {
        return this.errorCode;
    }

    public long getFinishTimeStamp() {
        return this.finishTimeStamp;
    }

    public boolean getHitMemoryCache() {
        return this.hitMemoryCache;
    }

    public boolean getIsSuccess() {
        return this.isSuccess;
    }

    public int getMemoryCost() {
        return this.memoryCost;
    }

    public long getStartTimeStamp() {
        return this.startTimeStamp;
    }

    public String getUrl() {
        return this.url;
    }

    public static class Builder {
        public int errorCode;
        public long finishTimeStamp;
        public boolean hitMemoryCache;
        public boolean isSuccess;
        public LynxView lynxView;
        public int memoryCost;
        public long startTimeStamp;
        public String url;

        public LynxImageInfo build() {
            return new LynxImageInfo(this);
        }

        public Builder errorCode(int i) {
            this.errorCode = i;
            return this;
        }

        public Builder finishTimeStamp(long j) {
            this.finishTimeStamp = j;
            return this;
        }

        public Builder hitMemoryCache(boolean z) {
            this.hitMemoryCache = z;
            return this;
        }

        public Builder isSuccess(boolean z) {
            this.isSuccess = z;
            return this;
        }

        public Builder lynxView(LynxView lynxView) {
            this.lynxView = lynxView;
            return this;
        }

        public Builder memoryCost(int i) {
            this.memoryCost = i;
            return this;
        }

        public Builder startTimeStamp(long j) {
            this.startTimeStamp = j;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }
    }

    public LynxView getLynxView() {
        return this.lynxView.get();
    }

    public LynxImageInfo(Builder builder) {
        this.startTimeStamp = builder.startTimeStamp;
        this.finishTimeStamp = builder.finishTimeStamp;
        this.isSuccess = builder.isSuccess;
        this.url = builder.url;
        this.memoryCost = builder.memoryCost;
        this.errorCode = builder.errorCode;
        this.lynxView = new WeakReference<>(builder.lynxView);
        this.hitMemoryCache = builder.hitMemoryCache;
    }
}

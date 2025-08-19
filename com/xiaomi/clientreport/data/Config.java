package com.xiaomi.clientreport.data;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.bk;

/* loaded from: classes3.dex */
public class Config {
    public static final boolean DEFAULT_EVENT_ENCRYPTED = true;
    public static final long DEFAULT_EVENT_UPLOAD_FREQUENCY = 86400;
    public static final boolean DEFAULT_EVENT_UPLOAD_SWITCH_OPEN = false;
    public static final long DEFAULT_MAX_FILE_LENGTH = 1048576;
    public static final long DEFAULT_PERF_UPLOAD_FREQUENCY = 86400;
    public static final boolean DEFAULT_PERF_UPLOAD_SWITCH_OPEN = false;
    public String mAESKey;
    public boolean mEventEncrypted;
    public long mEventUploadFrequency;
    public boolean mEventUploadSwitchOpen;
    public long mMaxFileLength;
    public long mPerfUploadFrequency;
    public boolean mPerfUploadSwitchOpen;

    public long getEventUploadFrequency() {
        return this.mEventUploadFrequency;
    }

    public long getMaxFileLength() {
        return this.mMaxFileLength;
    }

    public long getPerfUploadFrequency() {
        return this.mPerfUploadFrequency;
    }

    public boolean isEventEncrypted() {
        return this.mEventEncrypted;
    }

    public boolean isEventUploadSwitchOpen() {
        return this.mEventUploadSwitchOpen;
    }

    public boolean isPerfUploadSwitchOpen() {
        return this.mPerfUploadSwitchOpen;
    }

    public static Builder getBuilder() {
        return new Builder();
    }

    public Config() {
        this.mEventEncrypted = true;
        this.mMaxFileLength = DEFAULT_MAX_FILE_LENGTH;
        this.mEventUploadFrequency = 86400L;
        this.mPerfUploadFrequency = 86400L;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config{mEventEncrypted=");
        sb.append(this.mEventEncrypted);
        sb.append(", mAESKey='");
        sb.append(this.mAESKey);
        sb.append('\'');
        sb.append(", mMaxFileLength=");
        sb.append(this.mMaxFileLength);
        sb.append(", mEventUploadSwitchOpen=");
        sb.append(this.mEventUploadSwitchOpen);
        sb.append(", mPerfUploadSwitchOpen=");
        sb.append(this.mPerfUploadSwitchOpen);
        sb.append(", mEventUploadFrequency=");
        sb.append(this.mEventUploadFrequency);
        sb.append(", mPerfUploadFrequency=");
        sb.append(this.mPerfUploadFrequency);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static class Builder {
        public String mAESKey;
        public int mEventEncrypted = -1;
        public int mEventUploadSwitchOpen = -1;
        public int mPerfUploadSwitchOpen = -1;
        public long mMaxFileLength = -1;
        public long mEventUploadFrequency = -1;
        public long mPerfUploadFrequency = -1;

        public Builder setAESKey(String str) {
            this.mAESKey = str;
            return this;
        }

        public Builder setEventEncrypted(boolean z) {
            this.mEventEncrypted = z ? 1 : 0;
            return this;
        }

        public Builder setEventUploadFrequency(long j) {
            this.mEventUploadFrequency = j;
            return this;
        }

        public Builder setEventUploadSwitchOpen(boolean z) {
            this.mEventUploadSwitchOpen = z ? 1 : 0;
            return this;
        }

        public Builder setMaxFileLength(long j) {
            this.mMaxFileLength = j;
            return this;
        }

        public Builder setPerfUploadFrequency(long j) {
            this.mPerfUploadFrequency = j;
            return this;
        }

        public Builder setPerfUploadSwitchOpen(boolean z) {
            this.mPerfUploadSwitchOpen = z ? 1 : 0;
            return this;
        }

        public Config build(Context context) {
            return new Config(context, this);
        }
    }

    public static Config defaultConfig(Context context) {
        Builder builder = getBuilder();
        builder.setEventEncrypted(true);
        builder.setAESKey(bk.a(context));
        builder.setMaxFileLength(DEFAULT_MAX_FILE_LENGTH);
        builder.setEventUploadSwitchOpen(false);
        builder.setEventUploadFrequency(86400L);
        builder.setPerfUploadSwitchOpen(false);
        builder.setPerfUploadFrequency(86400L);
        return builder.build(context);
    }

    public Config(Context context, Builder builder) {
        this.mEventEncrypted = true;
        this.mMaxFileLength = DEFAULT_MAX_FILE_LENGTH;
        this.mEventUploadFrequency = 86400L;
        this.mPerfUploadFrequency = 86400L;
        int i = builder.mEventEncrypted;
        if (i == 0) {
            this.mEventEncrypted = false;
        } else if (i == 1) {
            this.mEventEncrypted = true;
        } else {
            this.mEventEncrypted = true;
        }
        if (!TextUtils.isEmpty(builder.mAESKey)) {
            this.mAESKey = builder.mAESKey;
        } else {
            this.mAESKey = bk.a(context);
        }
        long j = builder.mMaxFileLength;
        if (j > -1) {
            this.mMaxFileLength = j;
        } else {
            this.mMaxFileLength = DEFAULT_MAX_FILE_LENGTH;
        }
        long j2 = builder.mEventUploadFrequency;
        if (j2 > -1) {
            this.mEventUploadFrequency = j2;
        } else {
            this.mEventUploadFrequency = 86400L;
        }
        long j3 = builder.mPerfUploadFrequency;
        if (j3 > -1) {
            this.mPerfUploadFrequency = j3;
        } else {
            this.mPerfUploadFrequency = 86400L;
        }
        int i2 = builder.mEventUploadSwitchOpen;
        if (i2 != 0 && i2 == 1) {
            this.mEventUploadSwitchOpen = true;
        } else {
            this.mEventUploadSwitchOpen = false;
        }
        int i3 = builder.mPerfUploadSwitchOpen;
        if (i3 == 0) {
            this.mPerfUploadSwitchOpen = false;
        } else if (i3 == 1) {
            this.mPerfUploadSwitchOpen = true;
        } else {
            this.mPerfUploadSwitchOpen = false;
        }
    }
}

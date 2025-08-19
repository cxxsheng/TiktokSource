package com.lynx.tasm;

/* loaded from: classes7.dex */
public final class TemplateBundleOption {
    public int mContextPoolSize;
    public boolean mEnableContextAutoRefill;
    public final String mUrl;

    public int getContextPoolSize() {
        return this.mContextPoolSize;
    }

    public boolean getEnableContextAutoRefill() {
        return this.mEnableContextAutoRefill;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public static class Builder {
        public int mContextPoolSize;
        public boolean mEnableContextAutoRefill;
        public String mUrl;

        public TemplateBundleOption build() {
            return new TemplateBundleOption(this.mContextPoolSize, this.mEnableContextAutoRefill, this.mUrl);
        }

        public Builder setContextPoolSize(int i) {
            this.mContextPoolSize = i;
            return this;
        }

        public Builder setEnableContextAutoRefill(boolean z) {
            this.mEnableContextAutoRefill = z;
            return this;
        }

        public Builder setUrl(String str) {
            this.mUrl = str;
            return this;
        }
    }

    public TemplateBundleOption(int i, boolean z, String str) {
        this.mContextPoolSize = i;
        this.mEnableContextAutoRefill = z;
        this.mUrl = str;
    }
}

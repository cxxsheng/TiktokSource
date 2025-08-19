package com.ss.android.ugc.aweme.miniapp_api.model.params;

/* loaded from: classes48.dex */
public class AdParams {
    public String creativeId;
    public String from;
    public String logExtra;
    public String webTitle;
    public String webUrl;

    public String getCreativeId() {
        return this.creativeId;
    }

    public String getFrom() {
        return this.from;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public String getWebTitle() {
        return this.webTitle;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public static final class Builder {
        public String creativeId;
        public String from;
        public String logExtra;
        public String webTitle;
        public String webUrl;

        public AdParams build() {
            AdParams adParams = new AdParams();
            adParams.creativeId = this.creativeId;
            adParams.from = this.from;
            adParams.webUrl = this.webUrl;
            adParams.webTitle = this.webTitle;
            adParams.logExtra = this.logExtra;
            return adParams;
        }

        public Builder creativeId(String str) {
            this.creativeId = str;
            return this;
        }

        public Builder from(String str) {
            this.from = str;
            return this;
        }

        public Builder logExtra(String str) {
            this.logExtra = str;
            return this;
        }

        public Builder webTitle(String str) {
            this.webTitle = str;
            return this;
        }

        public Builder webUrl(String str) {
            this.webUrl = str;
            return this;
        }
    }

    public void setCreativeId(String str) {
        this.creativeId = str;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setLogExtra(String str) {
        this.logExtra = str;
    }

    public void setWebTitle(String str) {
        this.webTitle = str;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }
}

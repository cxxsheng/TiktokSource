package com.ss.android.ugc.aweme.feed.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;

/* loaded from: classes.dex */
public class FeedCompoundConfig {

    @SerializedName("is_retry")
    public int isRetry;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("replace_path")
    public String replacePath;

    @SerializedName("compound_request_domain")
    public List<String> requestDomains;

    @SerializedName("threshold")
    public int threshold;

    public int getIsRetry() {
        return this.isRetry;
    }

    public String getPath() {
        return this.path;
    }

    public String getReplacePath() {
        return this.replacePath;
    }

    public List<String> getRequestDomains() {
        return this.requestDomains;
    }

    public int getThreshold() {
        return this.threshold;
    }

    public boolean isFeedCompoundClose() {
        List<String> list;
        if (!TextUtils.isEmpty(this.path) && !TextUtils.isEmpty(this.replacePath) && this.threshold > 0 && (list = this.requestDomains) != null && list.size() != 0) {
            return false;
        }
        return true;
    }

    public void setIsRetry(int i) {
        this.isRetry = i;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setReplacePath(String str) {
        this.replacePath = str;
    }

    public void setRequestDomains(List<String> list) {
        this.requestDomains = list;
    }

    public void setThreshold(int i) {
        this.threshold = i;
    }
}

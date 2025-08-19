package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class FrescoCacheKeyHostOpt {

    @SerializedName("black_list")
    public Boolean blackList;

    @SerializedName("cache_key_use_set")
    public Boolean cacheKeyUseSet;

    @SerializedName("cache_no_host_not_allow_list")
    public String[] cacheNoHostNotAllowList;

    public final Boolean getBlackList() {
        return this.blackList;
    }

    public final Boolean getCacheKeyUseSet() {
        return this.cacheKeyUseSet;
    }

    public final String[] getCacheNoHostNotAllowList() {
        return this.cacheNoHostNotAllowList;
    }

    public FrescoCacheKeyHostOpt() {
        Boolean bool = Boolean.FALSE;
        this.blackList = bool;
        this.cacheKeyUseSet = bool;
    }

    public final void setBlackList(Boolean bool) {
        this.blackList = bool;
    }

    public final void setCacheKeyUseSet(Boolean bool) {
        this.cacheKeyUseSet = bool;
    }

    public final void setCacheNoHostNotAllowList(String[] strArr) {
        this.cacheNoHostNotAllowList = strArr;
    }
}

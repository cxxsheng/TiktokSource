package com.ss.android.ugc.aweme.share.command;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class CommandCollectionFolder implements Serializable {

    @SerializedName("collects_cover")
    public UrlModel cover;

    @SerializedName("collects_id")
    public Long id;

    @SerializedName("collects_name")
    public String name;

    @SerializedName("user_id")
    public String uid;

    @SerializedName("user_info")
    public User userInfo;

    @SerializedName("status")
    public Integer userStatus = 1;

    @SerializedName("filter_reason")
    public Integer filterReason = 0;

    public final UrlModel getCover() {
        return this.cover;
    }

    public final Integer getFilterReason() {
        return this.filterReason;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUid() {
        return this.uid;
    }

    public final User getUserInfo() {
        return this.userInfo;
    }

    public final Integer getUserStatus() {
        return this.userStatus;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setFilterReason(Integer num) {
        this.filterReason = num;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setUserInfo(User user) {
        this.userInfo = user;
    }

    public final void setUserStatus(Integer num) {
        this.userStatus = num;
    }
}

package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class GlobalTips {

    @SerializedName("at_too_more")
    public String atTooMore;

    @SerializedName("draft_publish")
    public String draftPublish;

    @SerializedName("net_weak")
    public String netWeak;

    @SerializedName("not_comment")
    public String notComment;

    @SerializedName("not_has_more")
    public String notHasMore;

    @SerializedName("not_share")
    public String notShare;

    @SerializedName("search_tips")
    public String searchTips;

    @SerializedName("self_see_not_share")
    public String selfSeeNotShare;

    @SerializedName("share_fail")
    public String shareFail;

    public String getAtTooMore() throws NullValueException {
        String str = this.atTooMore;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getDraftPublish() throws NullValueException {
        String str = this.draftPublish;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getNetWeak() throws NullValueException {
        String str = this.netWeak;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getNotComment() throws NullValueException {
        String str = this.notComment;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getNotHasMore() throws NullValueException {
        String str = this.notHasMore;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getNotShare() throws NullValueException {
        String str = this.notShare;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getSearchTips() throws NullValueException {
        String str = this.searchTips;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getSelfSeeNotShare() throws NullValueException {
        String str = this.selfSeeNotShare;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getShareFail() throws NullValueException {
        String str = this.shareFail;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}

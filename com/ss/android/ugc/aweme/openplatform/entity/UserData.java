package com.ss.android.ugc.aweme.openplatform.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes48.dex */
public final class UserData {

    @SerializedName("contains_invalid_scope")
    public final boolean hasInvalidScope;

    @SerializedName("flipchat_conceal")
    public final boolean isFlipChatConceal;

    @SerializedName("login")
    public final boolean isLogin;

    @SerializedName("qq_conceal")
    public final boolean isQQConceal;

    @SerializedName("toutiao_conceal")
    public final boolean isTouTiaoConceal;

    @SerializedName("wx_conceal")
    public final boolean isWXConceal;

    @SerializedName("weibo_conceal")
    public final boolean isWeiBoConceal;

    @SerializedName("need_bind_mobile")
    public final boolean needBindMobile;

    public final boolean getHasInvalidScope() {
        return this.hasInvalidScope;
    }

    public final boolean getNeedBindMobile() {
        return this.needBindMobile;
    }

    public final boolean isFlipChatConceal() {
        return this.isFlipChatConceal;
    }

    public final boolean isLogin() {
        return this.isLogin;
    }

    public final boolean isQQConceal() {
        return this.isQQConceal;
    }

    public final boolean isTouTiaoConceal() {
        return this.isTouTiaoConceal;
    }

    public final boolean isWXConceal() {
        return this.isWXConceal;
    }

    public final boolean isWeiBoConceal() {
        return this.isWeiBoConceal;
    }

    public final ArrayList<String> getAuthorizeBannedPlatform() {
        ArrayList<String> arrayList = new ArrayList<>();
        if (this.isQQConceal) {
            arrayList.add("qzone_sns");
        }
        if (this.isWXConceal) {
            arrayList.add("weixin");
        }
        if (this.isTouTiaoConceal) {
            arrayList.add("toutiao");
        }
        if (this.isWeiBoConceal) {
            arrayList.add("sina_weibo");
        }
        if (this.isFlipChatConceal) {
            arrayList.add("flipchat");
        }
        return arrayList;
    }
}

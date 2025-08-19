package com.ss.android.ugc.aweme.follow.presenter;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FeedCommentStruct {
    public final String cid;

    @SerializedName("digg_count")
    public final int diggCount;
    public final String text;

    @SerializedName("avatar_thumb")
    public final UrlModel userAvatar;
    public final String username;

    public final FeedCommentStruct copy(String str, String str2, String str3, UrlModel urlModel, int i) {
        return new FeedCommentStruct(str, str2, str3, urlModel, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedCommentStruct)) {
            return false;
        }
        FeedCommentStruct feedCommentStruct = (FeedCommentStruct) obj;
        return Intrinsics.areEqual(this.cid, feedCommentStruct.cid) && Intrinsics.areEqual(this.text, feedCommentStruct.text) && Intrinsics.areEqual(this.username, feedCommentStruct.username) && Intrinsics.areEqual(this.userAvatar, feedCommentStruct.userAvatar) && this.diggCount == feedCommentStruct.diggCount;
    }

    public int hashCode() {
        String str = this.cid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.username;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.userAvatar;
        return ((iHashCode3 + (urlModel != null ? urlModel.hashCode() : 0)) * 31) + this.diggCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCommentStruct(cid=");
        sb.append(this.cid);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", username=");
        sb.append(this.username);
        sb.append(", userAvatar=");
        sb.append(this.userAvatar);
        sb.append(", diggCount=");
        sb.append(this.diggCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCid() {
        return this.cid;
    }

    public final int getDiggCount() {
        return this.diggCount;
    }

    public final String getText() {
        return this.text;
    }

    public final UrlModel getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUsername() {
        return this.username;
    }

    public FeedCommentStruct(String str, String str2, String str3, UrlModel urlModel, int i) {
        this.cid = str;
        this.text = str2;
        this.username = str3;
        this.userAvatar = urlModel;
        this.diggCount = i;
    }
}

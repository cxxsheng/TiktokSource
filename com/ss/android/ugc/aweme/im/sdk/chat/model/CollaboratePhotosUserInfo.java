package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CollaboratePhotosUserInfo implements Serializable {
    public String createTime;

    @SerializedName("uid")
    public Long uid;

    @SerializedName("resource_url")
    public EncryptUrlModel url;

    public final CollaboratePhotosUserInfo copy(Long l, EncryptUrlModel encryptUrlModel) {
        return new CollaboratePhotosUserInfo(l, encryptUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollaboratePhotosUserInfo)) {
            return false;
        }
        CollaboratePhotosUserInfo collaboratePhotosUserInfo = (CollaboratePhotosUserInfo) obj;
        return Intrinsics.areEqual(this.uid, collaboratePhotosUserInfo.uid) && Intrinsics.areEqual(this.url, collaboratePhotosUserInfo.url);
    }

    public int hashCode() {
        Long l = this.uid;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        EncryptUrlModel encryptUrlModel = this.url;
        return iHashCode + (encryptUrlModel != null ? encryptUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollaboratePhotosUserInfo(uid=");
        sb.append(this.uid);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final Long getUid() {
        return this.uid;
    }

    public final EncryptUrlModel getUrl() {
        return this.url;
    }

    public CollaboratePhotosUserInfo() {
        this(0L, null);
    }

    public final void setCreateTime(String str) {
        this.createTime = str;
    }

    public final void setUid(Long l) {
        this.uid = l;
    }

    public final void setUrl(EncryptUrlModel encryptUrlModel) {
        this.url = encryptUrlModel;
    }

    public CollaboratePhotosUserInfo(Long l, EncryptUrlModel encryptUrlModel) {
        this.uid = l;
        this.url = encryptUrlModel;
    }
}

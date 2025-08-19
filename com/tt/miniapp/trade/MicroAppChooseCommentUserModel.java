package com.tt.miniapp.trade;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MicroAppChooseCommentUserModel {

    @SerializedName("avatar_url")
    public String avatarUrl;

    public final MicroAppChooseCommentUserModel copy(String str) {
        return new MicroAppChooseCommentUserModel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MicroAppChooseCommentUserModel) && Intrinsics.areEqual(this.avatarUrl, ((MicroAppChooseCommentUserModel) obj).avatarUrl);
    }

    public int hashCode() {
        String str = this.avatarUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicroAppChooseCommentUserModel(avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public MicroAppChooseCommentUserModel() {
        this(null);
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public MicroAppChooseCommentUserModel(String str) {
        this.avatarUrl = str;
    }
}

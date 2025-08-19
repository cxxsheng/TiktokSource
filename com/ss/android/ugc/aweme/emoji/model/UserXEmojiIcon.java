package com.ss.android.ugc.aweme.emoji.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UserXEmojiIcon implements Serializable {

    @SerializedName("icon_url")
    public final UrlModel iconUrl;

    @SerializedName("id")
    public final String id;

    public final UserXEmojiIcon copy(String str, UrlModel urlModel) {
        return new UserXEmojiIcon(str, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserXEmojiIcon)) {
            return false;
        }
        UserXEmojiIcon userXEmojiIcon = (UserXEmojiIcon) obj;
        return Intrinsics.areEqual(this.id, userXEmojiIcon.id) && Intrinsics.areEqual(this.iconUrl, userXEmojiIcon.iconUrl);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.iconUrl;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserXEmojiIcon(id=");
        sb.append(this.id);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getId() {
        return this.id;
    }

    public UserXEmojiIcon(String str, UrlModel urlModel) {
        this.id = str;
        this.iconUrl = urlModel;
    }
}

package com.ss.android.ugc.aweme.interaction.api.browserecord.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BrowseItem implements Serializable {

    @SerializedName("source_label")
    public final String sourceLabel;

    @SerializedName("source_type")
    public final Integer sourceType;

    @SerializedName("user")
    public final User user;

    public final BrowseItem copy(User user, Integer num, String str) {
        return new BrowseItem(user, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrowseItem)) {
            return false;
        }
        BrowseItem browseItem = (BrowseItem) obj;
        return Intrinsics.areEqual(this.user, browseItem.user) && Intrinsics.areEqual(this.sourceType, browseItem.sourceType) && Intrinsics.areEqual(this.sourceLabel, browseItem.sourceLabel);
    }

    public int hashCode() {
        User user = this.user;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        Integer num = this.sourceType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.sourceLabel;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrowseItem(user=");
        sb.append(this.user);
        sb.append(", sourceType=");
        sb.append(this.sourceType);
        sb.append(", sourceLabel=");
        sb.append(this.sourceLabel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSourceLabel() {
        return this.sourceLabel;
    }

    public final Integer getSourceType() {
        return this.sourceType;
    }

    public final User getUser() {
        return this.user;
    }

    public BrowseItem() {
        this(null, null, null);
    }

    public BrowseItem(User user, Integer num, String str) {
        this.user = user;
        this.sourceType = num;
        this.sourceLabel = str;
    }
}

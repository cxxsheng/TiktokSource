package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GroupChainsItem {

    @SerializedName("e_i")
    public final String id;

    @SerializedName("e_t")
    public final String text;

    @SerializedName("e_c_u")
    public final String uid;

    public final GroupChainsItem copy(String str, String str2, String str3) {
        return new GroupChainsItem(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupChainsItem)) {
            return false;
        }
        GroupChainsItem groupChainsItem = (GroupChainsItem) obj;
        return Intrinsics.areEqual(this.id, groupChainsItem.id) && Intrinsics.areEqual(this.uid, groupChainsItem.uid) && Intrinsics.areEqual(this.text, groupChainsItem.text);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.uid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupChainsItem(id=");
        sb.append(this.id);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUid() {
        return this.uid;
    }

    public GroupChainsItem() {
        this(null, null, null);
    }

    public GroupChainsItem(String str, String str2, String str3) {
        this.id = str;
        this.uid = str2;
        this.text = str3;
    }
}

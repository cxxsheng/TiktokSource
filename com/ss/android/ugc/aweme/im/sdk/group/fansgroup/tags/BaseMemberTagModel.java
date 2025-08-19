package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public abstract class BaseMemberTagModel implements Serializable {
    public transient Long a = 0L;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("tag_id")
    public String tagId;

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getTagId() {
        return this.tagId;
    }

    public final Long getUpdateTime() {
        return this.a;
    }

    public final long getSecUidLong() {
        String str = this.secUid;
        if (str != null) {
            return Long.parseLong(str);
        }
        return -1L;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.secUid;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Long l = this.a;
        if (l != null) {
            iHashCode2 = l.hashCode();
        }
        return i + iHashCode2;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setTagId(String str) {
        this.tagId = str;
    }

    public final void setUpdateTime(Long l) {
        this.a = l;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof BaseMemberTagModel) && Intrinsics.areEqual(this.secUid, ((BaseMemberTagModel) obj).secUid)) {
            return true;
        }
        return false;
    }
}

package com.bytedance.android.shopping.anchorv4.voavhs.comment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AnchorV4CommentTagStruct implements Serializable {

    @SerializedName("is_impressing_tag")
    public final boolean isImpressionTag;

    @SerializedName("state_id")
    public final long stateId;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.stateId), Boolean.valueOf(this.isImpressionTag)};
    }

    public final AnchorV4CommentTagStruct copy(long j, boolean z) {
        return new AnchorV4CommentTagStruct(j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnchorV4CommentTagStruct) {
            return CheckNpe.checkEqual(((AnchorV4CommentTagStruct) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AnchorV4CommentTagStruct:%s,%s", LIZ());
    }

    public final long getStateId() {
        return this.stateId;
    }

    public final boolean isImpressionTag() {
        return this.isImpressionTag;
    }

    public AnchorV4CommentTagStruct() {
        this(0L, false);
    }

    public AnchorV4CommentTagStruct(long j, boolean z) {
        this.stateId = j;
        this.isImpressionTag = z;
    }
}

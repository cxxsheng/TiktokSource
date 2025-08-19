package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PostReachPatchStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PostReachPatchStruct> CREATOR = new C445510HSg(PostReachPatchStruct.class);
    public final Set<Long> replaceBottomIds;
    public final Set<Long> replaceCornerIds;

    public final Object[] LIZ() {
        return new Object[]{this.replaceCornerIds, this.replaceBottomIds};
    }

    public final PostReachPatchStruct copy(Set<Long> replaceCornerIds, Set<Long> replaceBottomIds) {
        Intrinsics.checkNotNullParameter(replaceCornerIds, "replaceCornerIds");
        Intrinsics.checkNotNullParameter(replaceBottomIds, "replaceBottomIds");
        return new PostReachPatchStruct(replaceCornerIds, replaceBottomIds);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PostReachPatchStruct) {
            return CheckNpe.checkEqual(((PostReachPatchStruct) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PostReachPatchStruct:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public final Set<Long> getReplaceBottomIds() {
        return this.replaceBottomIds;
    }

    public final Set<Long> getReplaceCornerIds() {
        return this.replaceCornerIds;
    }

    public PostReachPatchStruct() {
        this(new LinkedHashSet(), new LinkedHashSet());
    }

    public PostReachPatchStruct(Parcel parcel) {
        this(new LinkedHashSet(), new LinkedHashSet());
    }

    public PostReachPatchStruct(Set<Long> replaceCornerIds, Set<Long> replaceBottomIds) {
        Intrinsics.checkNotNullParameter(replaceCornerIds, "replaceCornerIds");
        Intrinsics.checkNotNullParameter(replaceBottomIds, "replaceBottomIds");
        this.replaceCornerIds = replaceCornerIds;
        this.replaceBottomIds = replaceBottomIds;
    }
}

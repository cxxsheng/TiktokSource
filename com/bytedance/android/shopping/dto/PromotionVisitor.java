package com.bytedance.android.shopping.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PromotionVisitor implements Serializable {

    @SerializedName("avatar")
    public List<? extends ECUrlModel> avatars;

    @SerializedName("count")
    public long count;

    private Object[] getObjects() {
        return new Object[]{this.avatars, Long.valueOf(this.count)};
    }

    public final PromotionVisitor copy(List<? extends ECUrlModel> avatars, long j) {
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        return new PromotionVisitor(avatars, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromotionVisitor) {
            return CheckNpe.checkEqual(((PromotionVisitor) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PromotionVisitor:%s,%s", getObjects());
    }

    public final List<ECUrlModel> getAvatars() {
        return this.avatars;
    }

    public final long getCount() {
        return this.count;
    }

    public PromotionVisitor() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0L);
    }

    public final void setCount(long j) {
        this.count = j;
    }

    public final void setAvatars(List<? extends ECUrlModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.avatars = list;
    }

    public PromotionVisitor(List<? extends ECUrlModel> avatars, long j) {
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        this.avatars = avatars;
        this.count = j;
    }
}

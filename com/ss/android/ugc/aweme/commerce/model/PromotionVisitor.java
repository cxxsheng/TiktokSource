package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PromotionVisitor implements Serializable, Parcelable {
    public static final Parcelable.Creator<PromotionVisitor> CREATOR = new C445510HSg(PromotionVisitor.class);

    @SerializedName("avatar")
    public List<? extends UrlModel> avatars;

    @SerializedName("count")
    public long count;

    public final PromotionVisitor copy(List<? extends UrlModel> list, long j) {
        return new PromotionVisitor(list, j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionVisitor)) {
            return false;
        }
        PromotionVisitor promotionVisitor = (PromotionVisitor) obj;
        return Intrinsics.areEqual(this.avatars, promotionVisitor.avatars) && this.count == promotionVisitor.count;
    }

    public int hashCode() {
        List<? extends UrlModel> list = this.avatars;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.count;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionVisitor(avatars=");
        sb.append(this.avatars);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.avatars);
        parcel.writeLong(this.count);
    }

    public final List<UrlModel> getAvatars() {
        return this.avatars;
    }

    public final long getCount() {
        return this.count;
    }

    public PromotionVisitor() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0L);
    }

    public final void setAvatars(List<? extends UrlModel> list) {
        this.avatars = list;
    }

    public final void setCount(long j) {
        this.count = j;
    }

    public PromotionVisitor(Parcel parcel) {
        this(CollectionsKt__CollectionsKt.emptyList(), 0L);
        this.avatars = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.count = parcel.readLong();
    }

    public PromotionVisitor(List<? extends UrlModel> list, long j) {
        this.avatars = list;
        this.count = j;
    }
}

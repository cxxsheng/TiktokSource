package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarGroupItemStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FamiliarGroupItemStruct> CREATOR = new C445510HSg(FamiliarGroupItemStruct.class);

    @SerializedName("aweme")
    public Aweme aweme;

    public final FamiliarGroupItemStruct copy(Aweme aweme) {
        return new FamiliarGroupItemStruct(aweme);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FamiliarGroupItemStruct) && Intrinsics.areEqual(this.aweme, ((FamiliarGroupItemStruct) obj).aweme);
    }

    public int hashCode() {
        Aweme aweme = this.aweme;
        if (aweme == null) {
            return 0;
        }
        return aweme.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarGroupItemStruct(aweme=");
        sb.append(this.aweme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.aweme, i);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public FamiliarGroupItemStruct() {
        this((Aweme) null);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public FamiliarGroupItemStruct(Aweme aweme) {
        this.aweme = aweme;
    }

    public FamiliarGroupItemStruct(Parcel parcel) {
        this((Aweme) null);
        this.aweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
    }
}

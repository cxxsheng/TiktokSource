package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NameMobActionMask implements Parcelable {
    public static final Parcelable.Creator<NameMobActionMask> CREATOR = new C445510HSg(NameMobActionMask.class);

    @SerializedName("group_id")
    public final String a;

    @SerializedName("act")
    public final String b;

    @SerializedName("event")
    public final String c;

    @SerializedName("mask")
    public final int d;

    @SerializedName("filter")
    public final Map<String, String[]> e;

    public final Object[] LJ() {
        return new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d), this.e};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NameMobActionMask) {
            return CheckNpe.checkEqual(((NameMobActionMask) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NameMobActionMask:%s,%s,%s,%s,%s", LJ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeMap(this.e);
    }

    public final String LIZ() {
        return this.c;
    }

    public final Map<String, String[]> LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final int LIZLLL() {
        return this.d;
    }

    public final String getName() {
        return this.b;
    }

    public NameMobActionMask() {
        this("group_id", "", "", 0, MapsKt__MapsKt.emptyMap());
    }

    public NameMobActionMask(Parcel parcel) {
        this("group_id", "", "", 0, MapsKt__MapsKt.emptyMap());
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readHashMap(NameMobActionMask.class.getClassLoader());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NameMobActionMask(String event, int i, Map<String, String[]> filters) {
        this("group_id", event, event, i, filters);
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(filters, "filters");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NameMobActionMask(String act, String event, int i, Map<String, String[]> filters) {
        this("group_id", act, event, i, filters);
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(filters, "filters");
    }

    public NameMobActionMask(String groupId, String name, String event, int i, Map<String, String[]> filters) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.a = groupId;
        this.b = name;
        this.c = event;
        this.d = i;
        this.e = filters;
    }
}

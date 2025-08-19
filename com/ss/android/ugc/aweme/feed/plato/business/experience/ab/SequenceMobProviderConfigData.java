package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceMobProviderConfigData implements Parcelable {
    public static final Parcelable.Creator<SequenceMobProviderConfigData> CREATOR = new C445510HSg(SequenceMobProviderConfigData.class);

    @SerializedName("name")
    public final String a;

    @SerializedName("action_mask")
    public final List<NameMobActionMask> b;

    public final Object[] LIZIZ() {
        return new Object[]{this.a, this.b};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SequenceMobProviderConfigData) {
            return CheckNpe.checkEqual(((SequenceMobProviderConfigData) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SequenceMobProviderConfigData:%s,%s", LIZIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeTypedList(this.b);
    }

    public final List<NameMobActionMask> LIZ() {
        return this.b;
    }

    public final String LIZJ() {
        return this.a;
    }

    public SequenceMobProviderConfigData() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public SequenceMobProviderConfigData(Parcel parcel) {
        this("", CollectionsKt__CollectionsKt.emptyList());
        this.a = parcel.readString();
        this.b = parcel.createTypedArrayList(NameMobActionMask.CREATOR);
    }

    public SequenceMobProviderConfigData(String providerName, List<NameMobActionMask> list) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = providerName;
        this.b = list;
    }
}

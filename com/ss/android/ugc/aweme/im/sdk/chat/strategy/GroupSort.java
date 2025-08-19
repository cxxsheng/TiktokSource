package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public final class GroupSort implements Parcelable {
    public static final Parcelable.Creator<GroupSort> CREATOR = new C445510HSg(GroupSort.class);

    @SerializedName("sort")
    public final List<Integer> a;

    @SerializedName("show_number")
    public final int b;

    @SerializedName("condition")
    public final ExitCondition c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.a);
        parcel.writeInt(this.b);
        parcel.writeParcelable(this.c, i);
    }

    public GroupSort() {
    }

    public final int LIZ() {
        return this.b;
    }

    public final List<Integer> LIZIZ() {
        return this.a;
    }

    public GroupSort(Parcel parcel) {
        this.a = parcel.readArrayList(GroupSort.class.getClassLoader());
        this.b = parcel.readInt();
        this.c = (ExitCondition) parcel.readParcelable(ExitCondition.class.getClassLoader());
    }
}

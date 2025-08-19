package com.ss.android.ugc.aweme.anchor.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorIcon;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AnchorIcon implements Parcelable {
    public static final Parcelable.Creator<AnchorIcon> CREATOR = new Parcelable.Creator<AnchorIcon>() { // from class: X.0zxv
        @Override // android.os.Parcelable.Creator
        public final AnchorIcon[] newArray(int i) {
            return new AnchorIcon[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AnchorIcon createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AnchorIcon(parcel.readString(), parcel.createStringArrayList());
        }
    };

    @SerializedName("uri")
    public String a;

    @SerializedName("url_list")
    public ArrayList<String> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeStringList(this.b);
    }

    public final String LIZ() {
        return this.a;
    }

    public final ArrayList<String> LIZIZ() {
        return this.b;
    }

    public AnchorIcon() {
        this(null, null);
    }

    public AnchorIcon(String str, ArrayList<String> arrayList) {
        this.a = str;
        this.b = arrayList;
    }
}

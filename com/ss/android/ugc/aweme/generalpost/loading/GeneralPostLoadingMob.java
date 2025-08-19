package com.ss.android.ugc.aweme.generalpost.loading;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingMob;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GeneralPostLoadingMob implements Parcelable {
    public static final Parcelable.Creator<GeneralPostLoadingMob> CREATOR = new Parcelable.Creator<GeneralPostLoadingMob>() { // from class: X.0fHZ
        @Override // android.os.Parcelable.Creator
        public final GeneralPostLoadingMob[] newArray(int i) {
            return new GeneralPostLoadingMob[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GeneralPostLoadingMob createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GeneralPostLoadingMob(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneralPostLoadingMob)) {
            return false;
        }
        GeneralPostLoadingMob generalPostLoadingMob = (GeneralPostLoadingMob) obj;
        return Intrinsics.areEqual(this.a, generalPostLoadingMob.a) && Intrinsics.areEqual(this.b, generalPostLoadingMob.b) && Intrinsics.areEqual(this.c, generalPostLoadingMob.c) && Intrinsics.areEqual(this.d, generalPostLoadingMob.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralPostLoadingMob(creationId=");
        sb.append(this.a);
        sb.append(", shootWay=");
        sb.append(this.b);
        sb.append(", storyCategory=");
        sb.append(this.c);
        sb.append(", title=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
    }

    public GeneralPostLoadingMob(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }
}

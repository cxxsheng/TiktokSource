package com.ss.android.ugc.aweme.shortvideo.cocreate.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.cocreate.api.GetCoInfoResponse;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GetCoInfoResponse implements Parcelable {
    public static final Parcelable.Creator<GetCoInfoResponse> CREATOR = new Parcelable.Creator<GetCoInfoResponse>() { // from class: X.0Ft2
        @Override // android.os.Parcelable.Creator
        public final GetCoInfoResponse[] newArray(int i) {
            return new GetCoInfoResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GetCoInfoResponse createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(CoSearchUser.CREATOR.createFromParcel(parcel));
                }
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new GetCoInfoResponse(arrayList, string, numValueOf);
        }
    };

    @SerializedName("cocreator_infos")
    public final List<CoSearchUser> a;

    @SerializedName("status_msg")
    public final String b;

    @SerializedName("status_code")
    public final Integer c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetCoInfoResponse)) {
            return false;
        }
        GetCoInfoResponse getCoInfoResponse = (GetCoInfoResponse) obj;
        return Intrinsics.areEqual(this.a, getCoInfoResponse.a) && Intrinsics.areEqual(this.b, getCoInfoResponse.b) && Intrinsics.areEqual(this.c, getCoInfoResponse.c);
    }

    public final int hashCode() {
        List<CoSearchUser> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetCoInfoResponse(cocreatorInfos=");
        sb.append(this.a);
        sb.append(", status_msg=");
        sb.append(this.b);
        sb.append(", status_code=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<CoSearchUser> list = this.a;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<CoSearchUser> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeString(this.b);
        Integer num = this.c;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final List<CoSearchUser> LIZ() {
        return this.a;
    }

    public final Integer LIZIZ() {
        return this.c;
    }

    public GetCoInfoResponse() {
        this(null, null, null);
    }

    public GetCoInfoResponse(List<CoSearchUser> list, String str, Integer num) {
        this.a = list;
        this.b = str;
        this.c = num;
    }
}

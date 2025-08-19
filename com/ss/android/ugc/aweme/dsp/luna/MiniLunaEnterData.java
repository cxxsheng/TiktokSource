package com.ss.android.ugc.aweme.dsp.luna;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniLunaEnterData implements Parcelable {
    public static final Parcelable.Creator<MiniLunaEnterData> CREATOR = new Parcelable.Creator<MiniLunaEnterData>() { // from class: X.1Alh
        @Override // android.os.Parcelable.Creator
        public final MiniLunaEnterData[] newArray(int i) {
            return new MiniLunaEnterData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MiniLunaEnterData createFromParcel(Parcel parcel) {
            EnterMiniMethod enterMiniMethodCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                enterMiniMethodCreateFromParcel = null;
            } else {
                enterMiniMethodCreateFromParcel = EnterMiniMethod.CREATOR.createFromParcel(parcel);
            }
            return new MiniLunaEnterData(string, enterMiniMethodCreateFromParcel, parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final EnterMiniMethod b;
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
        if (!(obj instanceof MiniLunaEnterData)) {
            return false;
        }
        MiniLunaEnterData miniLunaEnterData = (MiniLunaEnterData) obj;
        return Intrinsics.areEqual(this.a, miniLunaEnterData.a) && Intrinsics.areEqual(this.b, miniLunaEnterData.b) && Intrinsics.areEqual(this.c, miniLunaEnterData.c) && Intrinsics.areEqual(this.d, miniLunaEnterData.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        EnterMiniMethod enterMiniMethod = this.b;
        int iHashCode2 = (iHashCode + (enterMiniMethod == null ? 0 : enterMiniMethod.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniLunaEnterData(previousPage=");
        sb.append(this.a);
        sb.append(", enterMiniMethod=");
        sb.append(this.b);
        sb.append(", fromMetaSongId=");
        sb.append(this.c);
        sb.append(", fromItemId=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        EnterMiniMethod enterMiniMethod = this.b;
        if (enterMiniMethod == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            enterMiniMethod.writeToParcel(dest, i);
        }
        dest.writeString(this.c);
        dest.writeString(this.d);
    }

    public static MiniLunaEnterData LIZ(MiniLunaEnterData miniLunaEnterData, EnterMiniMethod enterMiniMethod) {
        return new MiniLunaEnterData(miniLunaEnterData.a, enterMiniMethod, miniLunaEnterData.c, miniLunaEnterData.d);
    }

    public MiniLunaEnterData(String str, EnterMiniMethod enterMiniMethod, String str2, String str3) {
        this.a = str;
        this.b = enterMiniMethod;
        this.c = str2;
        this.d = str3;
    }

    public /* synthetic */ MiniLunaEnterData(String str, EnterMiniMethod enterMiniMethod, String str2, String str3, int i) {
        this(str, (i & 2) != 0 ? null : enterMiniMethod, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }
}

package com.ss.android.ugc.aweme.dsp.luna;

import X.C21329818Sn;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import java.util.HashMap;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DiversionDialogTechData implements Parcelable {
    public static final C21329818Sn CREATOR = new Parcelable.Creator<DiversionDialogTechData>() { // from class: X.18Sn
        @Override // android.os.Parcelable.Creator
        public final DiversionDialogTechData[] newArray(int i) {
            return new DiversionDialogTechData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DiversionDialogTechData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (string == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            return new DiversionDialogTechData(string, parcel.readString(), parcel.readLong(), parcel.readString());
        }
    };
    public final String a;
    public String b;
    public long c;
    public String d;

    public DiversionDialogTechData() {
        this(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiversionDialogTechData)) {
            return false;
        }
        DiversionDialogTechData diversionDialogTechData = (DiversionDialogTechData) obj;
        return Intrinsics.areEqual(this.a, diversionDialogTechData.a) && Intrinsics.areEqual(this.b, diversionDialogTechData.b) && this.c == diversionDialogTechData.c && Intrinsics.areEqual(this.d, diversionDialogTechData.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.d;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiversionDialogTechData(processId=");
        sb.append(this.a);
        sb.append(", touchArea=");
        sb.append(this.b);
        sb.append(", startTime=");
        sb.append(this.c);
        sb.append(", guideUseLunaInfo=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, String> LIZ() {
        HashMap<String, String> map = new HashMap<>();
        map.put("process_id", this.a);
        map.put("duration_time", String.valueOf(System.currentTimeMillis() - this.c));
        String str = this.b;
        if (str != null) {
            map.put("touch_area", str);
        }
        String str2 = this.d;
        if (str2 != null) {
            map.put("guide_use_luna_info", str2);
        }
        return map;
    }

    public /* synthetic */ DiversionDialogTechData(int i) {
        this(UUID.randomUUID().toString(), null, System.currentTimeMillis(), null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        parcel.writeString(this.d);
    }

    public DiversionDialogTechData(String processId, String str, long j, String str2) {
        Intrinsics.checkNotNullParameter(processId, "processId");
        this.a = processId;
        this.b = str;
        this.c = j;
        this.d = str2;
    }
}

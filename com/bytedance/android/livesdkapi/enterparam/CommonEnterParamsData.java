package com.bytedance.android.livesdkapi.enterparam;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.enterparam.CommonEnterParamsData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CommonEnterParamsData implements Parcelable {
    public static final Parcelable.Creator<CommonEnterParamsData> CREATOR = new Parcelable.Creator<CommonEnterParamsData>() { // from class: X.0AlN
        @Override // android.os.Parcelable.Creator
        public final CommonEnterParamsData[] newArray(int i) {
            return new CommonEnterParamsData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommonEnterParamsData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            HashMap map = new HashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                map.put(parcel.readString(), parcel.readString());
            }
            int i3 = parcel.readInt();
            HashMap map2 = new HashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                map2.put(parcel.readString(), parcel.readString());
            }
            int i5 = parcel.readInt();
            HashMap map3 = new HashMap(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                map3.put(parcel.readString(), parcel.readString());
            }
            int i7 = parcel.readInt();
            HashMap map4 = new HashMap(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                map4.put(parcel.readString(), parcel.readString());
            }
            int i9 = parcel.readInt();
            HashMap map5 = new HashMap(i9);
            for (int i10 = 0; i10 != i9; i10++) {
                map5.put(parcel.readString(), parcel.readString());
            }
            int i11 = parcel.readInt();
            HashMap map6 = new HashMap(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                map6.put(parcel.readString(), parcel.readString());
            }
            return new CommonEnterParamsData(map, map2, map3, map4, map5, map6);
        }
    };
    public final HashMap<String, String> a;
    public final HashMap<String, String> b;
    public final HashMap<String, String> c;
    public final HashMap<String, String> d;
    public final HashMap<String, String> e;
    public final HashMap<String, String> f;

    public CommonEnterParamsData() {
        this(0);
    }

    public final Object[] LIZLLL() {
        return new Object[]{this.a, this.b, this.c, this.d, this.e, this.f};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonEnterParamsData) {
            return CheckNpe.checkEqual(((CommonEnterParamsData) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonEnterParamsData:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        HashMap<String, String> map = this.a;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        HashMap<String, String> map2 = this.b;
        dest.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
        HashMap<String, String> map3 = this.c;
        dest.writeInt(map3.size());
        for (Map.Entry<String, String> entry3 : map3.entrySet()) {
            dest.writeString(entry3.getKey());
            dest.writeString(entry3.getValue());
        }
        HashMap<String, String> map4 = this.d;
        dest.writeInt(map4.size());
        for (Map.Entry<String, String> entry4 : map4.entrySet()) {
            dest.writeString(entry4.getKey());
            dest.writeString(entry4.getValue());
        }
        HashMap<String, String> map5 = this.e;
        dest.writeInt(map5.size());
        for (Map.Entry<String, String> entry5 : map5.entrySet()) {
            dest.writeString(entry5.getKey());
            dest.writeString(entry5.getValue());
        }
        HashMap<String, String> map6 = this.f;
        dest.writeInt(map6.size());
        for (Map.Entry<String, String> entry6 : map6.entrySet()) {
            dest.writeString(entry6.getKey());
            dest.writeString(entry6.getValue());
        }
    }

    public final HashMap<String, String> LIZ() {
        return this.e;
    }

    public final HashMap<String, String> LIZJ() {
        return this.b;
    }

    public final HashMap<String, String> getEnterRoom() {
        return this.a;
    }

    public final Bundle LIZIZ() {
        return LJ(this.d);
    }

    public static Bundle LJ(HashMap map) {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return bundle;
    }

    public /* synthetic */ CommonEnterParamsData(int i) {
        this(new HashMap(), new HashMap(), new HashMap(), new HashMap(), new HashMap(), new HashMap());
    }

    public CommonEnterParamsData(HashMap<String, String> enterRoom, HashMap<String, String> mobParams, HashMap<String, String> params, HashMap<String, String> firstRoomParams, HashMap<String, String> firstRoomMobParams, HashMap<String, String> firstShowRoomParams) {
        Intrinsics.checkNotNullParameter(enterRoom, "enterRoom");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(firstRoomParams, "firstRoomParams");
        Intrinsics.checkNotNullParameter(firstRoomMobParams, "firstRoomMobParams");
        Intrinsics.checkNotNullParameter(firstShowRoomParams, "firstShowRoomParams");
        this.a = enterRoom;
        this.b = mobParams;
        this.c = params;
        this.d = firstRoomParams;
        this.e = firstRoomMobParams;
        this.f = firstShowRoomParams;
    }
}

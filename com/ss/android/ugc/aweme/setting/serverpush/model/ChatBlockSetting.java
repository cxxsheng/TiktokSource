package com.ss.android.ugc.aweme.setting.serverpush.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.setting.serverpush.model.SmartBlockType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ChatBlockSetting implements Parcelable {
    public static final Parcelable.Creator<ChatBlockSetting> CREATOR = new Parcelable.Creator<ChatBlockSetting>() { // from class: X.0Fti
        @Override // android.os.Parcelable.Creator
        public final ChatBlockSetting[] newArray(int i) {
            return new ChatBlockSetting[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChatBlockSetting createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            SmartBlockType smartBlockTypeCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(Long.valueOf(parcel.readLong()));
                }
            }
            long j = parcel.readLong();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i4 = parcel.readInt();
                arrayList2 = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    if (parcel.readInt() == 0) {
                        smartBlockTypeCreateFromParcel = null;
                    } else {
                        smartBlockTypeCreateFromParcel = SmartBlockType.CREATOR.createFromParcel(parcel);
                    }
                    arrayList2.add(smartBlockTypeCreateFromParcel);
                }
            }
            return new ChatBlockSetting(i, arrayList, j, arrayList2, parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readInt());
        }
    };

    @SerializedName("block_switch")
    public final int a;

    @SerializedName("all_block_duration")
    public final ArrayList<Long> b;

    @SerializedName("block_duration")
    public long c;

    @SerializedName("all_smart_block_type")
    public final ArrayList<SmartBlockType> d;

    @SerializedName("smart_block_type")
    public final ArrayList<String> e;

    @SerializedName("self_define_block_words")
    public final ArrayList<String> f;

    @SerializedName("smart_block_switch")
    public final int g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatBlockSetting)) {
            return false;
        }
        ChatBlockSetting chatBlockSetting = (ChatBlockSetting) obj;
        return this.a == chatBlockSetting.a && Intrinsics.areEqual(this.b, chatBlockSetting.b) && this.c == chatBlockSetting.c && Intrinsics.areEqual(this.d, chatBlockSetting.d) && Intrinsics.areEqual(this.e, chatBlockSetting.e) && Intrinsics.areEqual(this.f, chatBlockSetting.f) && this.g == chatBlockSetting.g;
    }

    public final int hashCode() {
        int i = this.a * 31;
        ArrayList<Long> arrayList = this.b;
        int iHashCode = arrayList == null ? 0 : arrayList.hashCode();
        long j = this.c;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        ArrayList<SmartBlockType> arrayList2 = this.d;
        int iHashCode2 = (i2 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<String> arrayList3 = this.e;
        int iHashCode3 = (iHashCode2 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        ArrayList<String> arrayList4 = this.f;
        return ((iHashCode3 + (arrayList4 != null ? arrayList4.hashCode() : 0)) * 31) + this.g;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatBlockSetting(globalSwitch=");
        sb.append(this.a);
        sb.append(", optionalDurations=");
        sb.append(this.b);
        sb.append(", selectedDuration=");
        sb.append(this.c);
        sb.append(", optionalSmartTypes=");
        sb.append(this.d);
        sb.append(", selectedSmartTypes=");
        sb.append(this.e);
        sb.append(", customWords=");
        sb.append(this.f);
        sb.append(", smartBlockSwitch=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        ArrayList<Long> arrayList = this.b;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator<Long> it = arrayList.iterator();
            while (it.hasNext()) {
                dest.writeLong(it.next().longValue());
            }
        }
        dest.writeLong(this.c);
        ArrayList<SmartBlockType> arrayList2 = this.d;
        if (arrayList2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList2.size());
            Iterator<SmartBlockType> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                SmartBlockType next = it2.next();
                if (next == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    next.writeToParcel(dest, i);
                }
            }
        }
        dest.writeStringList(this.e);
        dest.writeStringList(this.f);
        dest.writeInt(this.g);
    }

    public final ArrayList<String> LIZ() {
        return this.f;
    }

    public final int LIZIZ() {
        return this.a;
    }

    public final ArrayList<Long> LIZJ() {
        return this.b;
    }

    public final ArrayList<SmartBlockType> LIZLLL() {
        return this.d;
    }

    public final long LJ() {
        return this.c;
    }

    public final ArrayList<String> LJFF() {
        return this.e;
    }

    public final int LJI() {
        return this.g;
    }

    public ChatBlockSetting() {
        this(0, null, 0L, null, null, null, 0);
    }

    public ChatBlockSetting(int i, ArrayList<Long> arrayList, long j, ArrayList<SmartBlockType> arrayList2, ArrayList<String> arrayList3, ArrayList<String> arrayList4, int i2) {
        this.a = i;
        this.b = arrayList;
        this.c = j;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = arrayList4;
        this.g = i2;
    }
}

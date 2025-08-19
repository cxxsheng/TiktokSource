package com.ss.android.ugc.cut_ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.cut_ui.CutResultData;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CutResultData implements Parcelable {
    public static final Parcelable.Creator<CutResultData> CREATOR = new Parcelable.Creator<CutResultData>() { // from class: X.0Tg0
        @Override // android.os.Parcelable.Creator
        public final CutResultData[] newArray(int i) {
            return new CutResultData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutResultData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(MediaItem.CREATOR.createFromParcel(parcel));
                }
            }
            return new CutResultData(string, string2, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, arrayList);
        }
    };
    public final String a;
    public final String b;
    public final List<String> c;
    public final List<String> d;
    public final ArrayList<MediaItem> e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutResultData)) {
            return false;
        }
        CutResultData cutResultData = (CutResultData) obj;
        return Intrinsics.areEqual(this.a, cutResultData.a) && Intrinsics.areEqual(this.b, cutResultData.b) && Intrinsics.areEqual(this.c, cutResultData.c) && Intrinsics.areEqual(this.d, cutResultData.d) && Intrinsics.areEqual(this.e, cutResultData.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.d;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ArrayList<MediaItem> arrayList = this.e;
        return iHashCode4 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutResultData(conactFilePath=");
        sb.append((Object) this.a);
        sb.append(", conactWorksapceId=");
        sb.append((Object) this.b);
        sb.append(", originTextList=");
        sb.append(this.c);
        sb.append(", lastTextList=");
        sb.append(this.d);
        sb.append(", editMediaItemList=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.a);
        out.writeString(this.b);
        out.writeStringList(this.c);
        out.writeStringList(this.d);
        ArrayList<MediaItem> arrayList = this.e;
        if (arrayList == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(arrayList.size());
        Iterator<MediaItem> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(out, i);
        }
    }

    public /* synthetic */ CutResultData(String str, String str2) {
        this(str, str2, null, null, null);
    }

    public CutResultData(String str, String str2, List<String> list, List<String> list2, ArrayList<MediaItem> arrayList) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = list2;
        this.e = arrayList;
    }

    public static CutResultData LIZ(CutResultData cutResultData, List list, List list2, ArrayList arrayList, int i) {
        String str;
        ArrayList arrayList2 = arrayList;
        List list3 = list2;
        List list4 = list;
        String str2 = null;
        if ((i & 1) != 0) {
            str = cutResultData.a;
        } else {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = cutResultData.b;
        }
        if ((i & 4) != 0) {
            list4 = cutResultData.c;
        }
        if ((i & 8) != 0) {
            list3 = cutResultData.d;
        }
        if ((i & 16) != 0) {
            arrayList2 = cutResultData.e;
        }
        return new CutResultData(str, str2, list4, list3, arrayList2);
    }
}

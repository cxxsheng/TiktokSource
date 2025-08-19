package com.minigame.merge.miniapphost.ubasicbase.stark.download.impl;

import X.C494900JMf;
import android.os.Parcel;
import android.os.Parcelable;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ParcelDownloadData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ParcelDownloadData implements Parcelable {
    public static final C494900JMf CREATOR = new Parcelable.Creator<ParcelDownloadData>() { // from class: X.0JMf
        @Override // android.os.Parcelable.Creator
        public final ParcelDownloadData[] newArray(int i) {
            return new ParcelDownloadData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelDownloadData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            ArrayList arrayList2 = new ArrayList();
            parcel.readStringList(arrayList2);
            int i = parcel.readInt();
            if (string != null && string2 != null && string3 != null && string4 != null) {
                ParcelDownloadData parcelDownloadData = new ParcelDownloadData(string, string2, string3, arrayList, arrayList2, string4);
                for (int i2 = 0; i2 < i; i2++) {
                    List<ParcelDownloadData> list = parcelDownloadData.g;
                    Parcelable parcelable = parcel.readParcelable(ParcelDownloadData.CREATOR.getClass().getClassLoader());
                    Intrinsics.checkNotNull(parcelable);
                    ((ArrayList) list).add(parcelable);
                }
                return parcelDownloadData;
            }
            return new ParcelDownloadData("", "", "", arrayList, arrayList2, "");
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List<String> e;
    public final List<String> f;
    public final List<ParcelDownloadData> g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.c);
        dest.writeString(this.b);
        dest.writeString(this.d);
        dest.writeStringList(this.e);
        dest.writeStringList(this.f);
        dest.writeInt(((ArrayList) this.g).size());
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            dest.writeParcelable((ParcelDownloadData) it.next(), 1);
        }
    }

    public ParcelDownloadData(String key, String downloadType, String filename, List list, List list2, String md5) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(downloadType, "downloadType");
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.g = new ArrayList();
        this.a = key;
        this.c = downloadType;
        this.b = filename;
        this.d = md5;
        this.e = list;
        this.f = list2;
    }
}

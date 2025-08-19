package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniExternalTrackData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniExternalTrackData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniExternalTrackData> CREATOR = new Parcelable.Creator<InfiniExternalTrackData>() { // from class: X.0Fp9
        @Override // android.os.Parcelable.Creator
        public final InfiniExternalTrackData[] newArray(int i) {
            return new InfiniExternalTrackData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniExternalTrackData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readSerializable());
            }
            return new InfiniExternalTrackData(string, arrayList);
        }
    };

    @CCG(draftName = "external_data_list", owner = "liuhao.65537")
    public final List<InfiniClipOriginalData> externalDataList;

    @CCG(draftName = "external_track_name", owner = "liuhao.65537")
    public final String trackName;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.trackName);
        List<InfiniClipOriginalData> list = this.externalDataList;
        dest.writeInt(list.size());
        Iterator<InfiniClipOriginalData> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
    }

    public final List<InfiniClipOriginalData> getExternalDataList() {
        return this.externalDataList;
    }

    public final String getTrackName() {
        return this.trackName;
    }

    public InfiniExternalTrackData() {
        this("", new ArrayList());
    }

    public InfiniExternalTrackData(String trackName, List<InfiniClipOriginalData> externalDataList) {
        Intrinsics.checkNotNullParameter(trackName, "trackName");
        Intrinsics.checkNotNullParameter(externalDataList, "externalDataList");
        this.trackName = trackName;
        this.externalDataList = externalDataList;
    }
}

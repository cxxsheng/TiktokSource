package com.ss.android.ttve.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VETrackParams;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class VETrackParams implements Parcelable {
    public static final Parcelable.Creator<VETrackParams> CREATOR = new Parcelable.Creator<VETrackParams>() { // from class: X.0vmk
        @Override // android.os.Parcelable.Creator
        public final VETrackParams[] newArray(int i) {
            return new VETrackParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VETrackParams createFromParcel(Parcel parcel) {
            return new VETrackParams(parcel);
        }
    };
    public List<String> a;
    public List<Integer> b;
    public List<Integer> c;
    public List<Integer> d;
    public List<Integer> e;
    public List<Double> f;
    public int g;
    public TrackPriority h;
    public final int i;

    public enum TrackPriority {
        DEFAULT,
        HOST,
        External
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public VETrackParams() {
        this.g = -1;
        this.h = TrackPriority.DEFAULT;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VETrackParams{paths=");
        sb.append(this.a);
        sb.append(", trimIns=");
        sb.append(this.b);
        sb.append(", trimOuts=");
        sb.append(this.c);
        sb.append(", seqIns=");
        sb.append(this.d);
        sb.append(", seqOuts=");
        sb.append(this.e);
        sb.append(", speeds=");
        sb.append(this.f);
        sb.append(", layer=");
        sb.append(this.g);
        sb.append(", trackPriority=");
        sb.append(this.h);
        sb.append(", extFlag=");
        sb.append(this.i);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VETrackParams(Parcel parcel) {
        TrackPriority trackPriority;
        this.g = -1;
        this.h = TrackPriority.DEFAULT;
        this.a = parcel.createStringArrayList();
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.c = arrayList2;
        parcel.readList(arrayList2, Integer.class.getClassLoader());
        ArrayList arrayList3 = new ArrayList();
        this.d = arrayList3;
        parcel.readList(arrayList3, Integer.class.getClassLoader());
        ArrayList arrayList4 = new ArrayList();
        this.e = arrayList4;
        parcel.readList(arrayList4, Integer.class.getClassLoader());
        ArrayList arrayList5 = new ArrayList();
        this.f = arrayList5;
        parcel.readList(arrayList5, Double.class.getClassLoader());
        this.g = parcel.readInt();
        int i = parcel.readInt();
        if (i == -1) {
            trackPriority = null;
        } else {
            trackPriority = TrackPriority.values()[i];
        }
        this.h = trackPriority;
        this.i = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iOrdinal;
        parcel.writeStringList(this.a);
        parcel.writeList(this.b);
        parcel.writeList(this.c);
        parcel.writeList(this.d);
        parcel.writeList(this.e);
        parcel.writeList(this.f);
        parcel.writeInt(this.g);
        TrackPriority trackPriority = this.h;
        if (trackPriority == null) {
            iOrdinal = -1;
        } else {
            iOrdinal = trackPriority.ordinal();
        }
        parcel.writeInt(iOrdinal);
        parcel.writeInt(this.i);
    }
}

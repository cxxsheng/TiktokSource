package com.hihonor.mcs.system.diagnosis.core.stability;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.EnumSet;
import java.util.Iterator;

/* loaded from: classes36.dex */
public class Stability implements Parcelable {
    public static final Parcelable.Creator<Stability> CREATOR = new Parcelable.Creator<Stability>() { // from class: com.hihonor.mcs.system.diagnosis.core.stability.Stability.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Stability createFromParcel(Parcel parcel) {
            return new Stability(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Stability[] newArray(int i) {
            return new Stability[i];
        }
    };
    public EnumSet<Kind> kindSet;

    public static class Builder {
        public EnumSet<Kind> subscribeKinds = EnumSet.noneOf(Kind.class);

        public Stability build() {
            return new Stability(this);
        }

        public Builder withKind(Kind kind) {
            this.subscribeKinds.add(kind);
            return this;
        }
    }

    public enum Kind {
        ANR,
        CRASH,
        TOMBSTONE,
        FDLEAK,
        MEMORYLEAK,
        THREADLEAK,
        KILLED
    }

    public Stability(Parcel parcel) {
        this.kindSet = EnumSet.noneOf(Kind.class);
        this.kindSet = (EnumSet) parcel.readSerializable();
    }

    public Stability(Builder builder) {
        this.kindSet = EnumSet.noneOf(Kind.class);
        this.kindSet = builder.subscribeKinds;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Stability)) {
            return false;
        }
        Stability stability = (Stability) obj;
        if (this.kindSet.size() != stability.getKinds().size()) {
            return false;
        }
        Iterator<Kind> it = stability.getKinds().iterator();
        while (it.hasNext()) {
            if (!this.kindSet.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public EnumSet<Kind> getKinds() {
        return this.kindSet;
    }

    public int hashCode() {
        Iterator<Kind> it = getKinds().iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
        }
        return iHashCode;
    }

    public void readFromParcel(Parcel parcel) {
        this.kindSet = (EnumSet) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.kindSet);
    }
}

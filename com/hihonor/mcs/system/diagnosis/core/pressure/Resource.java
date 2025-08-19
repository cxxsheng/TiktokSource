package com.hihonor.mcs.system.diagnosis.core.pressure;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.EnumSet;
import java.util.Iterator;

/* loaded from: classes36.dex */
public class Resource implements Parcelable {
    public static final Parcelable.Creator<Resource> CREATOR = new Parcelable.Creator<Resource>() { // from class: com.hihonor.mcs.system.diagnosis.core.pressure.Resource.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Resource createFromParcel(Parcel parcel) {
            return new Resource(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Resource[] newArray(int i) {
            return new Resource[i];
        }
    };
    public EnumSet<Kind> kindSet;

    public static final class Builder {
        public EnumSet<Kind> subscribeKinds = EnumSet.noneOf(Kind.class);

        public Resource build() {
            return new Resource(this);
        }

        public Builder withKind(Kind kind) {
            this.subscribeKinds.add(kind);
            return this;
        }
    }

    public enum Kind {
        RESOURCE_CPU,
        RESOURCE_MEMORY,
        RESOURCE_TEMPERATURE,
        RESOURCE_IO
    }

    public Resource(Parcel parcel) {
        this.kindSet = EnumSet.noneOf(Kind.class);
        this.kindSet = (EnumSet) parcel.readSerializable();
    }

    public Resource(Builder builder) {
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
        if (!(obj instanceof Resource)) {
            return false;
        }
        Resource resource = (Resource) obj;
        if (this.kindSet.size() != resource.getKinds().size()) {
            return false;
        }
        Iterator<Kind> it = resource.getKinds().iterator();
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

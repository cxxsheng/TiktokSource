package com.ss.android.ugc.aweme.effect;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.effect.ClipsModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MultiSegmentPropExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<MultiSegmentPropExtra> CREATOR = new Parcelable.Creator<MultiSegmentPropExtra>() { // from class: X.0FtM
        @Override // android.os.Parcelable.Creator
        public final MultiSegmentPropExtra[] newArray(int i) {
            return new MultiSegmentPropExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MultiSegmentPropExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(ClipsModel.CREATOR.createFromParcel(parcel));
            }
            return new MultiSegmentPropExtra(arrayList);
        }
    };

    @SerializedName("clips")
    public final List<ClipsModel> clips;

    public final MultiSegmentPropExtra copy(List<ClipsModel> clips) {
        Intrinsics.checkNotNullParameter(clips, "clips");
        return new MultiSegmentPropExtra(clips);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<ClipsModel> list = this.clips;
        dest.writeInt(list.size());
        Iterator<ClipsModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<ClipsModel> getClips() {
        return this.clips;
    }

    public int hashCode() {
        return Objects.hash(this.clips);
    }

    public String toString() {
        return CheckNpe.toStringFormat("MultiSegmentPropExtra:%s", this.clips);
    }

    public final boolean checkValid() {
        boolean z;
        if (this.clips.size() <= 6) {
            z = true;
        } else {
            z = false;
        }
        double duration = 0.0d;
        for (ClipsModel clipsModel : this.clips) {
            duration += clipsModel.getDuration();
            if (z && clipsModel.getDuration() > 0.0d) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z && duration <= 60.0d) {
            return true;
        }
        return false;
    }

    public MultiSegmentPropExtra(List<ClipsModel> clips) {
        Intrinsics.checkNotNullParameter(clips, "clips");
        this.clips = clips;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiSegmentPropExtra)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((MultiSegmentPropExtra) obj).clips}, new Object[]{this.clips});
    }
}

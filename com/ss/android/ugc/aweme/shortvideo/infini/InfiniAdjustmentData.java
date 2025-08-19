package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniAdjustmentData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniAdjustmentData> CREATOR = new Parcelable.Creator<InfiniAdjustmentData>() { // from class: X.0Thi
        @Override // android.os.Parcelable.Creator
        public final InfiniAdjustmentData[] newArray(int i) {
            return new InfiniAdjustmentData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniAdjustmentData createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new InfiniAdjustmentData(z, z2);
        }
    };

    @CCG(draftName = "has_notice_all_to_all", owner = "fanxiafei")
    public boolean hasNoticeApplyAll;

    @CCG(draftName = "slot_track", owner = "fanxiafei")
    public boolean slotToTrack;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.slotToTrack), Boolean.valueOf(this.hasNoticeApplyAll)};
    }

    public final InfiniAdjustmentData copy(boolean z, boolean z2) {
        return new InfiniAdjustmentData(z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InfiniAdjustmentData) {
            return CheckNpe.checkEqual(((InfiniAdjustmentData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InfiniAdjustmentData:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.slotToTrack ? 1 : 0);
        dest.writeInt(this.hasNoticeApplyAll ? 1 : 0);
    }

    public final boolean getHasNoticeApplyAll() {
        return this.hasNoticeApplyAll;
    }

    public final boolean getSlotToTrack() {
        return this.slotToTrack;
    }

    public InfiniAdjustmentData() {
        this(false, false);
    }

    public final void setHasNoticeApplyAll(boolean z) {
        this.hasNoticeApplyAll = z;
    }

    public final void setSlotToTrack(boolean z) {
        this.slotToTrack = z;
    }

    public InfiniAdjustmentData(boolean z, boolean z2) {
        this.slotToTrack = z;
        this.hasNoticeApplyAll = z2;
    }
}

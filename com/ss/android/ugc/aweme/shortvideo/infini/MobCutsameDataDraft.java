package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.MobCutsameDataDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MobCutsameDataDraft implements Parcelable, Serializable {
    public static final Parcelable.Creator<MobCutsameDataDraft> CREATOR = new Parcelable.Creator<MobCutsameDataDraft>() { // from class: X.0TfS
        @Override // android.os.Parcelable.Creator
        public final MobCutsameDataDraft[] newArray(int i) {
            return new MobCutsameDataDraft[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MobCutsameDataDraft createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MobCutsameDataDraft(parcel.readInt(), parcel.readInt());
        }
    };

    @CCG(draftName = "pic_cnt", owner = "chenqian.io")
    public final int picCnt;

    @CCG(draftName = "video_cnt", owner = "chenqian.io")
    public final int videoCnt;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.picCnt), Integer.valueOf(this.videoCnt)};
    }

    public final MobCutsameDataDraft copy(int i, int i2) {
        return new MobCutsameDataDraft(i, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MobCutsameDataDraft) {
            return CheckNpe.checkEqual(((MobCutsameDataDraft) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MobCutsameDataDraft:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.picCnt);
        dest.writeInt(this.videoCnt);
    }

    public final int getPicCnt() {
        return this.picCnt;
    }

    public final int getVideoCnt() {
        return this.videoCnt;
    }

    public MobCutsameDataDraft() {
        this(0, 0);
    }

    public MobCutsameDataDraft(int i, int i2) {
        this.picCnt = i;
        this.videoCnt = i2;
    }
}

package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniProjectDataBackup implements Serializable, Parcelable {
    public static final Parcelable.Creator<InfiniProjectDataBackup> CREATOR = new Parcelable.Creator<InfiniProjectDataBackup>() { // from class: X.0TNI
        @Override // android.os.Parcelable.Creator
        public final InfiniProjectDataBackup[] newArray(int i) {
            return new InfiniProjectDataBackup[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniProjectDataBackup createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniProjectDataBackup((PackDataList) parcel.readParcelable(InfiniProjectDataBackup.class.getClassLoader()), (InfiniAudioModel) parcel.readSerializable());
        }
    };

    @CCG(draftName = "audio_data_backup", owner = "oujunli")
    public InfiniAudioModel audioData;

    @CCG(draftName = "pack_data_backup", owner = "oujunli")
    public PackDataList packData;

    public final InfiniProjectDataBackup copy(PackDataList packDataList, InfiniAudioModel infiniAudioModel) {
        return new InfiniProjectDataBackup(packDataList, infiniAudioModel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniProjectDataBackup)) {
            return false;
        }
        InfiniProjectDataBackup infiniProjectDataBackup = (InfiniProjectDataBackup) obj;
        return Intrinsics.areEqual(this.packData, infiniProjectDataBackup.packData) && Intrinsics.areEqual(this.audioData, infiniProjectDataBackup.audioData);
    }

    public int hashCode() {
        PackDataList packDataList = this.packData;
        int iHashCode = (packDataList == null ? 0 : packDataList.hashCode()) * 31;
        InfiniAudioModel infiniAudioModel = this.audioData;
        return iHashCode + (infiniAudioModel != null ? infiniAudioModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniProjectDataBackup(packData=");
        sb.append(this.packData);
        sb.append(", audioData=");
        sb.append(this.audioData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.packData, i);
        dest.writeSerializable(this.audioData);
    }

    public final InfiniAudioModel getAudioData() {
        return this.audioData;
    }

    public final PackDataList getPackData() {
        return this.packData;
    }

    public InfiniProjectDataBackup() {
        this(null, null);
    }

    public final void clearData() {
        PackDataList packDataList = this.packData;
        if (packDataList != null) {
            packDataList.clear();
        }
        this.audioData = null;
    }

    public final void setAudioData(InfiniAudioModel infiniAudioModel) {
        this.audioData = infiniAudioModel;
    }

    public final void setPackData(PackDataList packDataList) {
        this.packData = packDataList;
    }

    public final void updateAudioData(InfiniAudioModel infiniAudioModel) {
        this.audioData = infiniAudioModel;
    }

    public final void updatePackData(List<InfiniPackData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        PackDataList packDataList = this.packData;
        if (packDataList == null) {
            packDataList = new PackDataList();
        }
        this.packData = packDataList;
        packDataList.clear();
        PackDataList packDataList2 = this.packData;
        if (packDataList2 != null) {
            packDataList2.addAll(data);
        }
    }

    public InfiniProjectDataBackup(PackDataList packDataList, InfiniAudioModel infiniAudioModel) {
        this.packData = packDataList;
        this.audioData = infiniAudioModel;
    }
}

package com.ss.android.ugc.aweme.utils;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DiffType;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VeDiffInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<VeDiffInfo> CREATOR = new Parcelable.Creator<VeDiffInfo>() { // from class: X.0SM8
        @Override // android.os.Parcelable.Creator
        public final VeDiffInfo[] newArray(int i) {
            return new VeDiffInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VeDiffInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VeDiffInfo(parcel.readString(), parcel.readString(), DataBindingBizType.valueOf(parcel.readString()), DiffType.valueOf(parcel.readString()), parcel.readString(), parcel.readString());
        }
    };
    public final String audioType;
    public final DataBindingBizType bindingBizType;
    public final DiffType changeType;
    public final String extraKey;
    public final String slotId;
    public final String trackId;

    public final VeDiffInfo copy(String trackId, String slotId, DataBindingBizType bindingBizType, DiffType changeType, String str, String str2) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(bindingBizType, "bindingBizType");
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        return new VeDiffInfo(trackId, slotId, bindingBizType, changeType, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VeDiffInfo)) {
            return false;
        }
        VeDiffInfo veDiffInfo = (VeDiffInfo) obj;
        return Intrinsics.areEqual(this.trackId, veDiffInfo.trackId) && Intrinsics.areEqual(this.slotId, veDiffInfo.slotId) && this.bindingBizType == veDiffInfo.bindingBizType && this.changeType == veDiffInfo.changeType && Intrinsics.areEqual(this.extraKey, veDiffInfo.extraKey) && Intrinsics.areEqual(this.audioType, veDiffInfo.audioType);
    }

    public int hashCode() {
        int iHashCode = ((((((this.trackId.hashCode() * 31) + this.slotId.hashCode()) * 31) + this.bindingBizType.hashCode()) * 31) + this.changeType.hashCode()) * 31;
        String str = this.extraKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.audioType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VeDiffInfo(trackId=");
        sb.append(this.trackId);
        sb.append(", slotId=");
        sb.append(this.slotId);
        sb.append(", bindingBizType=");
        sb.append(this.bindingBizType);
        sb.append(", changeType=");
        sb.append(this.changeType);
        sb.append(", extraKey=");
        sb.append(this.extraKey);
        sb.append(", audioType=");
        sb.append(this.audioType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.trackId);
        dest.writeString(this.slotId);
        dest.writeString(this.bindingBizType.name());
        dest.writeString(this.changeType.name());
        dest.writeString(this.extraKey);
        dest.writeString(this.audioType);
    }

    public final String getAudioType() {
        return this.audioType;
    }

    public final DataBindingBizType getBindingBizType() {
        return this.bindingBizType;
    }

    public final DiffType getChangeType() {
        return this.changeType;
    }

    public final String getExtraKey() {
        return this.extraKey;
    }

    public final String getSlotId() {
        return this.slotId;
    }

    public final String getTrackId() {
        return this.trackId;
    }

    public VeDiffInfo(String trackId, String slotId, DataBindingBizType bindingBizType, DiffType changeType, String str, String str2) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(bindingBizType, "bindingBizType");
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.trackId = trackId;
        this.slotId = slotId;
        this.bindingBizType = bindingBizType;
        this.changeType = changeType;
        this.extraKey = str;
        this.audioType = str2;
    }
}

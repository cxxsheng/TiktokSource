package com.ss.android.ugc.aweme.external;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.external.MiniLunaInteractParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniLunaInteractParams implements Parcelable {
    public static final Parcelable.Creator<MiniLunaInteractParams> CREATOR = new Parcelable.Creator<MiniLunaInteractParams>() { // from class: X.0vnH
        @Override // android.os.Parcelable.Creator
        public final MiniLunaInteractParams[] newArray(int i) {
            return new MiniLunaInteractParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MiniLunaInteractParams createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new MiniLunaInteractParams(numValueOf, numValueOf2);
        }
    };
    public final Integer exitPopupType;
    public final Integer highlightPlaylistType;

    public final MiniLunaInteractParams copy(Integer num, Integer num2) {
        return new MiniLunaInteractParams(num, num2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniLunaInteractParams)) {
            return false;
        }
        MiniLunaInteractParams miniLunaInteractParams = (MiniLunaInteractParams) obj;
        return Intrinsics.areEqual(this.highlightPlaylistType, miniLunaInteractParams.highlightPlaylistType) && Intrinsics.areEqual(this.exitPopupType, miniLunaInteractParams.exitPopupType);
    }

    public int hashCode() {
        Integer num = this.highlightPlaylistType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.exitPopupType;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniLunaInteractParams(highlightPlaylistType=");
        sb.append(this.highlightPlaylistType);
        sb.append(", exitPopupType=");
        sb.append(this.exitPopupType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.highlightPlaylistType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.exitPopupType;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final Integer getExitPopupType() {
        return this.exitPopupType;
    }

    public final Integer getHighlightPlaylistType() {
        return this.highlightPlaylistType;
    }

    public MiniLunaInteractParams() {
        this(null, null);
    }

    public MiniLunaInteractParams(Integer num, Integer num2) {
        this.highlightPlaylistType = num;
        this.exitPopupType = num2;
    }
}

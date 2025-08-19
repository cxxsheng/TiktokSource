package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerCoverExtraData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextStickerCoverExtraData implements Parcelable {
    public static final Parcelable.Creator<TextStickerCoverExtraData> CREATOR = new Parcelable.Creator<TextStickerCoverExtraData>() { // from class: X.0SkF
        @Override // android.os.Parcelable.Creator
        public final TextStickerCoverExtraData[] newArray(int i) {
            return new TextStickerCoverExtraData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextStickerCoverExtraData createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new TextStickerCoverExtraData(z);
        }
    };
    public final boolean isPortrait;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isPortrait)};
    }

    public final TextStickerCoverExtraData copy(boolean z) {
        return new TextStickerCoverExtraData(z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextStickerCoverExtraData) {
            return CheckNpe.checkEqual(((TextStickerCoverExtraData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextStickerCoverExtraData:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isPortrait ? 1 : 0);
    }

    public final boolean isPortrait() {
        return this.isPortrait;
    }

    public TextStickerCoverExtraData() {
        this(true);
    }

    public TextStickerCoverExtraData(boolean z) {
        this.isPortrait = z;
    }
}

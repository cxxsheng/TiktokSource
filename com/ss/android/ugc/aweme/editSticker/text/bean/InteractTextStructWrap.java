package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.text.bean.AVCreateAnchorInfo;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextUnderlineIndexRange;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InteractTextStructWrap implements Parcelable {
    public static final Parcelable.Creator<InteractTextStructWrap> CREATOR = new Parcelable.Creator<InteractTextStructWrap>() { // from class: X.0T1o
        @Override // android.os.Parcelable.Creator
        public final InteractTextStructWrap[] newArray(int i) {
            return new InteractTextStructWrap[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InteractTextStructWrap createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InteractTextStructWrap(TextStickerTextUnderlineIndexRange.CREATOR.createFromParcel(parcel), AVCreateAnchorInfo.CREATOR.createFromParcel(parcel));
        }
    };
    public final TextStickerTextUnderlineIndexRange range;
    public final AVCreateAnchorInfo struct;

    private Object[] getObjects() {
        return new Object[]{this.range, this.struct};
    }

    public final InteractTextStructWrap copy(TextStickerTextUnderlineIndexRange range, AVCreateAnchorInfo struct) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(struct, "struct");
        return new InteractTextStructWrap(range, struct);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InteractTextStructWrap) {
            return CheckNpe.checkEqual(((InteractTextStructWrap) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InteractTextStructWrap:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.range.writeToParcel(dest, i);
        this.struct.writeToParcel(dest, i);
    }

    public final TextStickerTextUnderlineIndexRange getRange() {
        return this.range;
    }

    public final AVCreateAnchorInfo getStruct() {
        return this.struct;
    }

    public final boolean isValid(int i) {
        return this.range.isValid(i);
    }

    public InteractTextStructWrap(TextStickerTextUnderlineIndexRange range, AVCreateAnchorInfo struct) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.range = range;
        this.struct = struct;
    }
}

package com.ss.android.ugc.aweme.album.extra;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.extra.CutSameCompressExtraData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CutSameCompressExtraData implements Parcelable {
    public static final Parcelable.Creator<CutSameCompressExtraData> CREATOR = new Parcelable.Creator<CutSameCompressExtraData>() { // from class: X.0GtR
        @Override // android.os.Parcelable.Creator
        public final CutSameCompressExtraData[] newArray(int i) {
            return new CutSameCompressExtraData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutSameCompressExtraData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CutSameCompressExtraData(parcel.readString(), parcel.readString(), (InteractStickerStruct) parcel.readSerializable(), parcel.readString());
        }
    };
    public final String a;
    public final String b;
    public final InteractStickerStruct c;
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutSameCompressExtraData)) {
            return false;
        }
        CutSameCompressExtraData cutSameCompressExtraData = (CutSameCompressExtraData) obj;
        return Intrinsics.areEqual(this.a, cutSameCompressExtraData.a) && Intrinsics.areEqual(this.b, cutSameCompressExtraData.b) && Intrinsics.areEqual(this.c, cutSameCompressExtraData.c) && Intrinsics.areEqual(this.d, cutSameCompressExtraData.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct = this.c;
        return ((iHashCode2 + (interactStickerStruct != null ? interactStickerStruct.hashCode() : 0)) * 31) + this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutSameCompressExtraData(musicPath=");
        sb.append(this.a);
        sb.append(", musicId=");
        sb.append(this.b);
        sb.append(", liveNoticeStruct=");
        sb.append(this.c);
        sb.append(", creationId=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeSerializable(this.c);
        dest.writeString(this.d);
    }

    public CutSameCompressExtraData(String str, String str2, InteractStickerStruct interactStickerStruct, String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.a = str;
        this.b = str2;
        this.c = interactStickerStruct;
        this.d = creationId;
    }
}

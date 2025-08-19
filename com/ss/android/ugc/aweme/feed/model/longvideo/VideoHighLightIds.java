package com.ss.android.ugc.aweme.feed.model.longvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoHighLightIds implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoHighLightIds> CREATOR = new Creator();
    public final String highlightAuthToken;
    public final String highlightItemId;
    public final int highlightType;
    public final String parentAid;
    public final long parentCreateTime;
    public final long parentEpisodeType;

    public final Object[] LIZ() {
        return new Object[]{this.parentAid, this.highlightItemId, this.highlightAuthToken, Long.valueOf(this.parentEpisodeType), Long.valueOf(this.parentCreateTime), Integer.valueOf(this.highlightType)};
    }

    public final VideoHighLightIds copy(String parentAid, String highlightItemId, String highlightAuthToken, long j, long j2, int i) {
        Intrinsics.checkNotNullParameter(parentAid, "parentAid");
        Intrinsics.checkNotNullParameter(highlightItemId, "highlightItemId");
        Intrinsics.checkNotNullParameter(highlightAuthToken, "highlightAuthToken");
        return new VideoHighLightIds(parentAid, highlightItemId, highlightAuthToken, j, j2, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoHighLightIds) {
            return CheckNpe.checkEqual(((VideoHighLightIds) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoHighLightIds:%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.parentAid);
        dest.writeString(this.highlightItemId);
        dest.writeString(this.highlightAuthToken);
        dest.writeLong(this.parentEpisodeType);
        dest.writeLong(this.parentCreateTime);
        dest.writeInt(this.highlightType);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class HighlightType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HighlightType[] $VALUES;
        public static final HighlightType PLAYLET;
        public static final HighlightType UNDEFINE;
        public final int value;

        public static EnumEntries<HighlightType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static HighlightType[] values() {
            return (HighlightType[]) $VALUES.clone();
        }

        static {
            HighlightType highlightType = new HighlightType("UNDEFINE", 0, 0);
            UNDEFINE = highlightType;
            HighlightType highlightType2 = new HighlightType("PLAYLET", 1, 2);
            PLAYLET = highlightType2;
            HighlightType[] highlightTypeArr = {highlightType, highlightType2};
            $VALUES = highlightTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(highlightTypeArr);
        }

        public static HighlightType valueOf(String str) {
            return (HighlightType) Enum.valueOf(HighlightType.class, str);
        }

        public HighlightType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final String getHighlightAuthToken() {
        return this.highlightAuthToken;
    }

    public final String getHighlightItemId() {
        return this.highlightItemId;
    }

    public final int getHighlightType() {
        return this.highlightType;
    }

    public final String getParentAid() {
        return this.parentAid;
    }

    public final long getParentCreateTime() {
        return this.parentCreateTime;
    }

    public final long getParentEpisodeType() {
        return this.parentEpisodeType;
    }

    public static final class Creator implements Parcelable.Creator<VideoHighLightIds> {
        @Override // android.os.Parcelable.Creator
        public final VideoHighLightIds[] newArray(int i) {
            return new VideoHighLightIds[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoHighLightIds createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoHighLightIds(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt());
        }
    }

    public VideoHighLightIds(String parentAid, String highlightItemId, String highlightAuthToken, long j, long j2, int i) {
        Intrinsics.checkNotNullParameter(parentAid, "parentAid");
        Intrinsics.checkNotNullParameter(highlightItemId, "highlightItemId");
        Intrinsics.checkNotNullParameter(highlightAuthToken, "highlightAuthToken");
        this.parentAid = parentAid;
        this.highlightItemId = highlightItemId;
        this.highlightAuthToken = highlightAuthToken;
        this.parentEpisodeType = j;
        this.parentCreateTime = j2;
        this.highlightType = i;
    }
}

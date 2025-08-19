package com.ss.android.ugc.aweme.nearby;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyFeedStyle implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyFeedStyle[] $VALUES;
    public static final Parcelable.Creator<NearbyFeedStyle> CREATOR;
    public static final NearbyFeedStyle FULL = new NearbyFeedStyle("FULL", 0);
    public static final NearbyFeedStyle DUAL = new NearbyFeedStyle("DUAL", 1);

    public static final /* synthetic */ NearbyFeedStyle[] $values() {
        return new NearbyFeedStyle[]{FULL, DUAL};
    }

    public static EnumEntries<NearbyFeedStyle> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }

    public final boolean isDual() {
        if (this == DUAL) {
            return true;
        }
        return false;
    }

    public final boolean isFull() {
        if (this == FULL) {
            return true;
        }
        return false;
    }

    public static NearbyFeedStyle[] values() {
        return (NearbyFeedStyle[]) $VALUES.clone();
    }

    public final NearbyFeedStyle opposite() {
        NearbyFeedStyle nearbyFeedStyle = DUAL;
        if (this == nearbyFeedStyle) {
            return FULL;
        }
        NearbyFeedStyle nearbyFeedStyle2 = FULL;
        if (this == nearbyFeedStyle2) {
            return nearbyFeedStyle;
        }
        return nearbyFeedStyle2;
    }

    static {
        NearbyFeedStyle[] nearbyFeedStyleArr$values = $values();
        $VALUES = nearbyFeedStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyFeedStyleArr$values);
        CREATOR = new Parcelable.Creator<NearbyFeedStyle>() { // from class: X.0bsW
            @Override // android.os.Parcelable.Creator
            public final NearbyFeedStyle[] newArray(int i) {
                return new NearbyFeedStyle[i];
            }

            @Override // android.os.Parcelable.Creator
            public final NearbyFeedStyle createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return NearbyFeedStyle.valueOf(parcel.readString());
            }
        };
    }

    public static NearbyFeedStyle valueOf(String str) {
        return (NearbyFeedStyle) Enum.valueOf(NearbyFeedStyle.class, str);
    }

    public NearbyFeedStyle(String str, int i) {
    }
}

package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class SimilarAdGapType implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SimilarAdGapType[] $VALUES;
    public static final Parcelable.Creator<SimilarAdGapType> CREATOR = new C445510HSg(SimilarAdGapType.class);
    public static final SimilarAdGapType GAP_0;
    public static final SimilarAdGapType GAP_N;

    public SimilarAdGapType(Parcel parcel) {
    }

    public static EnumEntries<SimilarAdGapType> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public static SimilarAdGapType[] values() {
        return (SimilarAdGapType[]) $VALUES.clone();
    }

    static {
        SimilarAdGapType similarAdGapType = new SimilarAdGapType("GAP_0", 0);
        GAP_0 = similarAdGapType;
        SimilarAdGapType similarAdGapType2 = new SimilarAdGapType("GAP_N", 1);
        GAP_N = similarAdGapType2;
        SimilarAdGapType[] similarAdGapTypeArr = {similarAdGapType, similarAdGapType2};
        $VALUES = similarAdGapTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(similarAdGapTypeArr);
    }

    public static SimilarAdGapType valueOf(String str) {
        return (SimilarAdGapType) Enum.valueOf(SimilarAdGapType.class, str);
    }

    public SimilarAdGapType(String str, int i) {
    }
}

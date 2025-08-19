package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class SimilarAdStatus implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SimilarAdStatus[] $VALUES;
    public static final Parcelable.Creator<SimilarAdStatus> CREATOR = new C445510HSg(SimilarAdStatus.class);
    public static final SimilarAdStatus GAP_0_FAILED;
    public static final SimilarAdStatus GAP_0_SUCCESS;
    public static final SimilarAdStatus NONE;

    public SimilarAdStatus(Parcel parcel) {
    }

    public static EnumEntries<SimilarAdStatus> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public static SimilarAdStatus[] values() {
        return (SimilarAdStatus[]) $VALUES.clone();
    }

    static {
        SimilarAdStatus similarAdStatus = new SimilarAdStatus("NONE", 0);
        NONE = similarAdStatus;
        SimilarAdStatus similarAdStatus2 = new SimilarAdStatus("GAP_0_SUCCESS", 1);
        GAP_0_SUCCESS = similarAdStatus2;
        SimilarAdStatus similarAdStatus3 = new SimilarAdStatus("GAP_0_FAILED", 2);
        GAP_0_FAILED = similarAdStatus3;
        SimilarAdStatus[] similarAdStatusArr = {similarAdStatus, similarAdStatus2, similarAdStatus3};
        $VALUES = similarAdStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(similarAdStatusArr);
    }

    public static SimilarAdStatus valueOf(String str) {
        return (SimilarAdStatus) Enum.valueOf(SimilarAdStatus.class, str);
    }

    public SimilarAdStatus(String str, int i) {
    }
}

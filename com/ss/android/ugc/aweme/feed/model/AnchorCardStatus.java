package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class AnchorCardStatus implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorCardStatus[] $VALUES;
    public static final Parcelable.Creator<AnchorCardStatus> CREATOR = new C445510HSg(AnchorCardStatus.class);
    public static final AnchorCardStatus Fail;
    public static final AnchorCardStatus Loading;
    public static final AnchorCardStatus Success;

    public AnchorCardStatus(Parcel parcel) {
    }

    public static EnumEntries<AnchorCardStatus> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public static AnchorCardStatus[] values() {
        return (AnchorCardStatus[]) $VALUES.clone();
    }

    static {
        AnchorCardStatus anchorCardStatus = new AnchorCardStatus("Loading", 0);
        Loading = anchorCardStatus;
        AnchorCardStatus anchorCardStatus2 = new AnchorCardStatus("Fail", 1);
        Fail = anchorCardStatus2;
        AnchorCardStatus anchorCardStatus3 = new AnchorCardStatus("Success", 2);
        Success = anchorCardStatus3;
        AnchorCardStatus[] anchorCardStatusArr = {anchorCardStatus, anchorCardStatus2, anchorCardStatus3};
        $VALUES = anchorCardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorCardStatusArr);
    }

    public static AnchorCardStatus valueOf(String str) {
        return (AnchorCardStatus) Enum.valueOf(AnchorCardStatus.class, str);
    }

    public AnchorCardStatus(String str, int i) {
    }
}

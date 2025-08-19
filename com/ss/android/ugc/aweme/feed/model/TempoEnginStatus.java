package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class TempoEnginStatus implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TempoEnginStatus[] $VALUES;
    public static final Parcelable.Creator<TempoEnginStatus> CREATOR = new C445510HSg(TempoEnginStatus.class);
    public static final TempoEnginStatus Fail;
    public static final TempoEnginStatus Loading;
    public static final TempoEnginStatus Success;

    public TempoEnginStatus(Parcel parcel) {
    }

    public static EnumEntries<TempoEnginStatus> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public static TempoEnginStatus[] values() {
        return (TempoEnginStatus[]) $VALUES.clone();
    }

    static {
        TempoEnginStatus tempoEnginStatus = new TempoEnginStatus("Loading", 0);
        Loading = tempoEnginStatus;
        TempoEnginStatus tempoEnginStatus2 = new TempoEnginStatus("Fail", 1);
        Fail = tempoEnginStatus2;
        TempoEnginStatus tempoEnginStatus3 = new TempoEnginStatus("Success", 2);
        Success = tempoEnginStatus3;
        TempoEnginStatus[] tempoEnginStatusArr = {tempoEnginStatus, tempoEnginStatus2, tempoEnginStatus3};
        $VALUES = tempoEnginStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tempoEnginStatusArr);
    }

    public static TempoEnginStatus valueOf(String str) {
        return (TempoEnginStatus) Enum.valueOf(TempoEnginStatus.class, str);
    }

    public TempoEnginStatus(String str, int i) {
    }
}

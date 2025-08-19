package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class AnchorCardGeckoStatus implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorCardGeckoStatus[] $VALUES;
    public static final Parcelable.Creator<AnchorCardGeckoStatus> CREATOR = new C445510HSg(AnchorCardGeckoStatus.class);
    public static final AnchorCardGeckoStatus Fail;
    public static final AnchorCardGeckoStatus Loading;
    public static final AnchorCardGeckoStatus Success;

    public AnchorCardGeckoStatus(Parcel parcel) {
    }

    public static EnumEntries<AnchorCardGeckoStatus> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public static AnchorCardGeckoStatus[] values() {
        return (AnchorCardGeckoStatus[]) $VALUES.clone();
    }

    static {
        AnchorCardGeckoStatus anchorCardGeckoStatus = new AnchorCardGeckoStatus("Loading", 0);
        Loading = anchorCardGeckoStatus;
        AnchorCardGeckoStatus anchorCardGeckoStatus2 = new AnchorCardGeckoStatus("Fail", 1);
        Fail = anchorCardGeckoStatus2;
        AnchorCardGeckoStatus anchorCardGeckoStatus3 = new AnchorCardGeckoStatus("Success", 2);
        Success = anchorCardGeckoStatus3;
        AnchorCardGeckoStatus[] anchorCardGeckoStatusArr = {anchorCardGeckoStatus, anchorCardGeckoStatus2, anchorCardGeckoStatus3};
        $VALUES = anchorCardGeckoStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorCardGeckoStatusArr);
    }

    public static AnchorCardGeckoStatus valueOf(String str) {
        return (AnchorCardGeckoStatus) Enum.valueOf(AnchorCardGeckoStatus.class, str);
    }

    public AnchorCardGeckoStatus(String str, int i) {
    }
}

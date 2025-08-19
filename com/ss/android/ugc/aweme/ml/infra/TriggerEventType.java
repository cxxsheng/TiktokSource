package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class TriggerEventType implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerEventType[] $VALUES;
    public static final Parcelable.Creator<TriggerEventType> CREATOR = new C445510HSg(TriggerEventType.class);
    public static final TriggerEventType APP_LOG_EVENT = new TriggerEventType("APP_LOG_EVENT", 0);
    public static final TriggerEventType SMART_EVENT = new TriggerEventType("SMART_EVENT", 1);
    public static final TriggerEventType PITAYA_MSG = new TriggerEventType("PITAYA_MSG", 2);
    public static final TriggerEventType TIMER = new TriggerEventType("TIMER", 3);
    public static final TriggerEventType RUN_AFTER = new TriggerEventType("RUN_AFTER", 4);
    public static final TriggerEventType CUSTOM = new TriggerEventType("CUSTOM", 5);

    public static final /* synthetic */ TriggerEventType[] $values() {
        return new TriggerEventType[]{APP_LOG_EVENT, SMART_EVENT, PITAYA_MSG, TIMER, RUN_AFTER, CUSTOM};
    }

    public TriggerEventType(Parcel parcel) {
    }

    public static EnumEntries<TriggerEventType> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public static TriggerEventType[] values() {
        return (TriggerEventType[]) $VALUES.clone();
    }

    static {
        TriggerEventType[] triggerEventTypeArr$values = $values();
        $VALUES = triggerEventTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerEventTypeArr$values);
    }

    public static TriggerEventType valueOf(String str) {
        return (TriggerEventType) Enum.valueOf(TriggerEventType.class, str);
    }

    public TriggerEventType(String str, int i) {
    }
}

package com.bytedance.android.livesdk.revenue.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class EventModule {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventModule[] $VALUES;
    public static final EventModule DRESS;
    public static final EventModule GIFT;
    public static final EventModule LIVE_GIFT;
    public static final EventModule LIVE_PROFIT;
    public static final EventModule PCDN;
    public static final EventModule PK;
    public static final EventModule PRIVILEGE;
    public static final EventModule RECHARGE;
    public final String value;

    public static EnumEntries<EventModule> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EventModule[] values() {
        return (EventModule[]) $VALUES.clone();
    }

    static {
        EventModule eventModule = new EventModule("GIFT", 0, "gift");
        GIFT = eventModule;
        EventModule eventModule2 = new EventModule("LIVE_PROFIT", 1, "live_profit");
        LIVE_PROFIT = eventModule2;
        EventModule eventModule3 = new EventModule("PK", 2, "pk");
        PK = eventModule3;
        EventModule eventModule4 = new EventModule("PCDN", 3, "pcdn");
        PCDN = eventModule4;
        EventModule eventModule5 = new EventModule("LIVE_GIFT", 4, "live_gift");
        LIVE_GIFT = eventModule5;
        EventModule eventModule6 = new EventModule("DRESS", 5, "dress");
        DRESS = eventModule6;
        EventModule eventModule7 = new EventModule("PRIVILEGE", 6, "privilege");
        PRIVILEGE = eventModule7;
        EventModule eventModule8 = new EventModule("RECHARGE", 7, "recharge");
        RECHARGE = eventModule8;
        EventModule[] eventModuleArr = {eventModule, eventModule2, eventModule3, eventModule4, eventModule5, eventModule6, eventModule7, eventModule8};
        $VALUES = eventModuleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventModuleArr);
    }

    public static EventModule valueOf(String str) {
        return (EventModule) Enum.valueOf(EventModule.class, str);
    }

    public EventModule(String str, int i, String str2) {
        this.value = str2;
    }
}

package com.ss.android.ugc.tools.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MonitorServiceName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MonitorServiceName[] $VALUES;
    public static final MonitorServiceName SEARCH_PROP;
    public static final MonitorServiceName SEARCH_PROP_RECOMMEND_LIST;
    public static final MonitorServiceName SERVICE_RECORD_SEGMENTS_DELETE_ILLEGAL;
    public final String serviceName;

    public static EnumEntries<MonitorServiceName> getEntries() {
        return $ENTRIES;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public static MonitorServiceName[] values() {
        return (MonitorServiceName[]) $VALUES.clone();
    }

    static {
        MonitorServiceName monitorServiceName = new MonitorServiceName("SEARCH_PROP_RECOMMEND_LIST", 0, "search_prop_recommendation_list_shown_success_rate");
        SEARCH_PROP_RECOMMEND_LIST = monitorServiceName;
        MonitorServiceName monitorServiceName2 = new MonitorServiceName("SEARCH_PROP", 1, "search_prop_success_rate");
        SEARCH_PROP = monitorServiceName2;
        MonitorServiceName monitorServiceName3 = new MonitorServiceName("SERVICE_RECORD_SEGMENTS_DELETE_ILLEGAL", 2, "service_creative_record_segments_delete_illegal");
        SERVICE_RECORD_SEGMENTS_DELETE_ILLEGAL = monitorServiceName3;
        MonitorServiceName[] monitorServiceNameArr = {monitorServiceName, monitorServiceName2, monitorServiceName3};
        $VALUES = monitorServiceNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(monitorServiceNameArr);
    }

    public static MonitorServiceName valueOf(String str) {
        return (MonitorServiceName) Enum.valueOf(MonitorServiceName.class, str);
    }

    public MonitorServiceName(String str, int i, String str2) {
        this.serviceName = str2;
    }
}

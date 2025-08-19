package com.ss.android.ugc.aweme.homepage.controller;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HomePageControllerConst$ModuleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HomePageControllerConst$ModuleType[] $VALUES;
    public static final HomePageControllerConst$ModuleType GRID_LIST;
    public final String value = "grid_list";

    public static EnumEntries<HomePageControllerConst$ModuleType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static HomePageControllerConst$ModuleType[] values() {
        return (HomePageControllerConst$ModuleType[]) $VALUES.clone();
    }

    static {
        HomePageControllerConst$ModuleType homePageControllerConst$ModuleType = new HomePageControllerConst$ModuleType();
        GRID_LIST = homePageControllerConst$ModuleType;
        HomePageControllerConst$ModuleType[] homePageControllerConst$ModuleTypeArr = {homePageControllerConst$ModuleType};
        $VALUES = homePageControllerConst$ModuleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(homePageControllerConst$ModuleTypeArr);
    }

    public static HomePageControllerConst$ModuleType valueOf(String str) {
        return (HomePageControllerConst$ModuleType) Enum.valueOf(HomePageControllerConst$ModuleType.class, str);
    }
}

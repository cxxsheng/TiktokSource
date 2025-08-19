package com.bytedance.android.window.shop.utils.vane;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class WindowVaneConfigEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowVaneConfigEnum[] $VALUES;
    public static final WindowVaneConfigEnum HOT_SALE_VANE;
    public static final WindowVaneConfigEnum RECOMMEND_VANE;
    public static final WindowVaneConfigEnum SEARCH_VANE;
    public final String vaneType;

    public static EnumEntries<WindowVaneConfigEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getVaneType() {
        return this.vaneType;
    }

    public static WindowVaneConfigEnum[] values() {
        return (WindowVaneConfigEnum[]) $VALUES.clone();
    }

    static {
        WindowVaneConfigEnum windowVaneConfigEnum = new WindowVaneConfigEnum("SEARCH_VANE", 0, "0");
        SEARCH_VANE = windowVaneConfigEnum;
        WindowVaneConfigEnum windowVaneConfigEnum2 = new WindowVaneConfigEnum("RECOMMEND_VANE", 1, ProfileManager.VERSION);
        RECOMMEND_VANE = windowVaneConfigEnum2;
        WindowVaneConfigEnum windowVaneConfigEnum3 = new WindowVaneConfigEnum("HOT_SALE_VANE", 2, "2");
        HOT_SALE_VANE = windowVaneConfigEnum3;
        WindowVaneConfigEnum[] windowVaneConfigEnumArr = {windowVaneConfigEnum, windowVaneConfigEnum2, windowVaneConfigEnum3};
        $VALUES = windowVaneConfigEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowVaneConfigEnumArr);
    }

    public static WindowVaneConfigEnum valueOf(String str) {
        return (WindowVaneConfigEnum) Enum.valueOf(WindowVaneConfigEnum.class, str);
    }

    public WindowVaneConfigEnum(String str, int i, String str2) {
        this.vaneType = str2;
    }
}

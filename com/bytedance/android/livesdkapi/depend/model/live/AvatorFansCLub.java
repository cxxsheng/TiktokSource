package com.bytedance.android.livesdkapi.depend.model.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AvatorFansCLub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatorFansCLub[] $VALUES;
    public static final AvatorFansCLub AvatorFansCLubMediaClose;
    public static final AvatorFansCLub AvatorFansCLubOfficialChannel;
    public static final AvatorFansCLub AvatorFansCLubOpen;
    public final int style;

    public static EnumEntries<AvatorFansCLub> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static AvatorFansCLub[] values() {
        return (AvatorFansCLub[]) $VALUES.clone();
    }

    static {
        AvatorFansCLub avatorFansCLub = new AvatorFansCLub("AvatorFansCLubOpen", 0, 0);
        AvatorFansCLubOpen = avatorFansCLub;
        AvatorFansCLub avatorFansCLub2 = new AvatorFansCLub("AvatorFansCLubMediaClose", 1, 1);
        AvatorFansCLubMediaClose = avatorFansCLub2;
        AvatorFansCLub avatorFansCLub3 = new AvatorFansCLub("AvatorFansCLubOfficialChannel", 2, 2);
        AvatorFansCLubOfficialChannel = avatorFansCLub3;
        AvatorFansCLub[] avatorFansCLubArr = {avatorFansCLub, avatorFansCLub2, avatorFansCLub3};
        $VALUES = avatorFansCLubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatorFansCLubArr);
    }

    public static AvatorFansCLub valueOf(String str) {
        return (AvatorFansCLub) Enum.valueOf(AvatorFansCLub.class, str);
    }

    public AvatorFansCLub(String str, int i, int i2) {
        this.style = i2;
    }
}

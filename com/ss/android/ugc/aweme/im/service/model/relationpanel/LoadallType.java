package com.ss.android.ugc.aweme.im.service.model.relationpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class LoadallType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadallType[] $VALUES;
    public static final LoadallType FASTSHOW;
    public static final LoadallType PAGE;
    public static final LoadallType TOTAL;

    public static EnumEntries<LoadallType> getEntries() {
        return $ENTRIES;
    }

    public static LoadallType[] values() {
        return (LoadallType[]) $VALUES.clone();
    }

    static {
        LoadallType loadallType = new LoadallType("FASTSHOW", 0);
        FASTSHOW = loadallType;
        LoadallType loadallType2 = new LoadallType("TOTAL", 1);
        TOTAL = loadallType2;
        LoadallType loadallType3 = new LoadallType("PAGE", 2);
        PAGE = loadallType3;
        LoadallType[] loadallTypeArr = {loadallType, loadallType2, loadallType3};
        $VALUES = loadallTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadallTypeArr);
    }

    public static LoadallType valueOf(String str) {
        return (LoadallType) Enum.valueOf(LoadallType.class, str);
    }

    public LoadallType(String str, int i) {
    }
}

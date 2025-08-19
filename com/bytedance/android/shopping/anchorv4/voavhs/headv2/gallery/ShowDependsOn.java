package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import X.C333510Cva;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ShowDependsOn {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowDependsOn[] $VALUES;
    public static final C333510Cva Companion;
    public static final ShowDependsOn GALLERY_FIND_SIMILAR;
    public final String value = "gallery_find_similar";

    public static EnumEntries<ShowDependsOn> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ShowDependsOn[] values() {
        return (ShowDependsOn[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Cva] */
    static {
        ShowDependsOn showDependsOn = new ShowDependsOn();
        GALLERY_FIND_SIMILAR = showDependsOn;
        ShowDependsOn[] showDependsOnArr = {showDependsOn};
        $VALUES = showDependsOnArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showDependsOnArr);
        Companion = new Object() { // from class: X.0Cva
        };
    }

    public static ShowDependsOn valueOf(String str) {
        return (ShowDependsOn) Enum.valueOf(ShowDependsOn.class, str);
    }
}

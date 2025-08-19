package com.ss.android.ugc.aweme.poi.bridge.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class MaterialState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MaterialState[] $VALUES;
    public static final MaterialState COMPRESS;
    public static final MaterialState SELECTED;
    public static final MaterialState UNKNOWN;
    public static final MaterialState UPLOAD;
    public final int state;

    public static EnumEntries<MaterialState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static MaterialState[] values() {
        return (MaterialState[]) $VALUES.clone();
    }

    static {
        MaterialState materialState = new MaterialState("UNKNOWN", 0, 0);
        UNKNOWN = materialState;
        MaterialState materialState2 = new MaterialState("COMPRESS", 1, 1);
        COMPRESS = materialState2;
        MaterialState materialState3 = new MaterialState("UPLOAD", 2, 2);
        UPLOAD = materialState3;
        MaterialState materialState4 = new MaterialState("SELECTED", 3, 3);
        SELECTED = materialState4;
        MaterialState[] materialStateArr = {materialState, materialState2, materialState3, materialState4};
        $VALUES = materialStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(materialStateArr);
    }

    public static MaterialState valueOf(String str) {
        return (MaterialState) Enum.valueOf(MaterialState.class, str);
    }

    public MaterialState(String str, int i, int i2) {
        this.state = i2;
    }
}

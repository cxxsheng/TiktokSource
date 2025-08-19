package com.bytedance.android.shopping.commentv3.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ComponentViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentViewType[] $VALUES;
    public static final ComponentViewType LYNX;
    public static final ComponentViewType NATIVE;
    public static final ComponentViewType SLICE;
    public final String type;

    public static EnumEntries<ComponentViewType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ComponentViewType[] values() {
        return (ComponentViewType[]) $VALUES.clone();
    }

    static {
        ComponentViewType componentViewType = new ComponentViewType("LYNX", 0, "lynx");
        LYNX = componentViewType;
        ComponentViewType componentViewType2 = new ComponentViewType("SLICE", 1, "slice");
        SLICE = componentViewType2;
        ComponentViewType componentViewType3 = new ComponentViewType("NATIVE", 2, "native");
        NATIVE = componentViewType3;
        ComponentViewType[] componentViewTypeArr = {componentViewType, componentViewType2, componentViewType3};
        $VALUES = componentViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(componentViewTypeArr);
    }

    public static ComponentViewType valueOf(String str) {
        return (ComponentViewType) Enum.valueOf(ComponentViewType.class, str);
    }

    public ComponentViewType(String str, int i, String str2) {
        this.type = str2;
    }
}

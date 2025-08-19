package com.bytedance.android.shopping.commentv3.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ComponentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentType[] $VALUES;
    public static final ComponentType COMMENT_BROWSE;
    public static final ComponentType COMMENT_HEAD;
    public static final ComponentType COMMENT_MEDIA;
    public static final ComponentType COMMENT_NPS;
    public static final ComponentType SORT_HEADER;
    public static final ComponentType TAB_FILTER;
    public final String type;

    public static EnumEntries<ComponentType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ComponentType[] values() {
        return (ComponentType[]) $VALUES.clone();
    }

    static {
        ComponentType componentType = new ComponentType("TAB_FILTER", 0, "tab_filter_component");
        TAB_FILTER = componentType;
        ComponentType componentType2 = new ComponentType("COMMENT_NPS", 1, "comment_nps_component");
        COMMENT_NPS = componentType2;
        ComponentType componentType3 = new ComponentType("SORT_HEADER", 2, "sort_header_component");
        SORT_HEADER = componentType3;
        ComponentType componentType4 = new ComponentType("COMMENT_HEAD", 3, "comment_header_component");
        COMMENT_HEAD = componentType4;
        ComponentType componentType5 = new ComponentType("COMMENT_MEDIA", 4, "comment_media_component");
        COMMENT_MEDIA = componentType5;
        ComponentType componentType6 = new ComponentType("COMMENT_BROWSE", 5, "comment_browse_component");
        COMMENT_BROWSE = componentType6;
        ComponentType[] componentTypeArr = {componentType, componentType2, componentType3, componentType4, componentType5, componentType6};
        $VALUES = componentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(componentTypeArr);
    }

    public static ComponentType valueOf(String str) {
        return (ComponentType) Enum.valueOf(ComponentType.class, str);
    }

    public ComponentType(String str, int i, String str2) {
        this.type = str2;
    }
}

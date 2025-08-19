package com.ss.android.ugc.aweme.bizmodule.common.commonresource;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class ResourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResourceType[] $VALUES;
    public static final ResourceType ACTIVITY_ENTRANCE;
    public static final ResourceType BOTTOM_BANNER;
    public static final ResourceType GUIDE_TOP;
    public static final ResourceType PENDANT;
    public static final ResourceType POPUP;
    public final int value;

    public static EnumEntries<ResourceType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ResourceType[] values() {
        return (ResourceType[]) $VALUES.clone();
    }

    static {
        ResourceType resourceType = new ResourceType("PENDANT", 0, 1);
        PENDANT = resourceType;
        ResourceType resourceType2 = new ResourceType("POPUP", 1, 2);
        POPUP = resourceType2;
        ResourceType resourceType3 = new ResourceType("BOTTOM_BANNER", 2, 3);
        BOTTOM_BANNER = resourceType3;
        ResourceType resourceType4 = new ResourceType("GUIDE_TOP", 3, 4);
        GUIDE_TOP = resourceType4;
        ResourceType resourceType5 = new ResourceType("ACTIVITY_ENTRANCE", 4, 5);
        ACTIVITY_ENTRANCE = resourceType5;
        ResourceType[] resourceTypeArr = {resourceType, resourceType2, resourceType3, resourceType4, resourceType5};
        $VALUES = resourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resourceTypeArr);
    }

    public static ResourceType valueOf(String str) {
        return (ResourceType) Enum.valueOf(ResourceType.class, str);
    }

    public ResourceType(String str, int i, int i2) {
        this.value = i2;
    }
}

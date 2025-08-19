package com.ss.android.ugc.asve.editor.nlepro.resource;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ResourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResourceType[] $VALUES;
    public static final ResourceType BGM;
    public static final ResourceType EP;
    public static final ResourceType UNKNOWN;

    public static EnumEntries<ResourceType> getEntries() {
        return $ENTRIES;
    }

    public static ResourceType[] values() {
        return (ResourceType[]) $VALUES.clone();
    }

    static {
        ResourceType resourceType = new ResourceType("UNKNOWN", 0);
        UNKNOWN = resourceType;
        ResourceType resourceType2 = new ResourceType("BGM", 1);
        BGM = resourceType2;
        ResourceType resourceType3 = new ResourceType("EP", 2);
        EP = resourceType3;
        ResourceType[] resourceTypeArr = {resourceType, resourceType2, resourceType3};
        $VALUES = resourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resourceTypeArr);
    }

    public static ResourceType valueOf(String str) {
        return (ResourceType) Enum.valueOf(ResourceType.class, str);
    }

    public ResourceType(String str, int i) {
    }
}

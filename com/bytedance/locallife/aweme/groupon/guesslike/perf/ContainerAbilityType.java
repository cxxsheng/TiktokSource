package com.bytedance.locallife.aweme.groupon.guesslike.perf;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class ContainerAbilityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerAbilityType[] $VALUES;
    public static final ContainerAbilityType CACHE_RENDER;
    public static final ContainerAbilityType JATO;
    public static final ContainerAbilityType LYNX_ASYNC_LOAD;
    public static final ContainerAbilityType MEMORY;
    public static final ContainerAbilityType SCROLL_PRERENDER;

    public static EnumEntries<ContainerAbilityType> getEntries() {
        return $ENTRIES;
    }

    public static ContainerAbilityType[] values() {
        return (ContainerAbilityType[]) $VALUES.clone();
    }

    static {
        ContainerAbilityType containerAbilityType = new ContainerAbilityType("CACHE_RENDER", 0);
        CACHE_RENDER = containerAbilityType;
        ContainerAbilityType containerAbilityType2 = new ContainerAbilityType("JATO", 1);
        JATO = containerAbilityType2;
        ContainerAbilityType containerAbilityType3 = new ContainerAbilityType("SCROLL_PRERENDER", 2);
        SCROLL_PRERENDER = containerAbilityType3;
        ContainerAbilityType containerAbilityType4 = new ContainerAbilityType("MEMORY", 3);
        MEMORY = containerAbilityType4;
        ContainerAbilityType containerAbilityType5 = new ContainerAbilityType("LYNX_ASYNC_LOAD", 4);
        LYNX_ASYNC_LOAD = containerAbilityType5;
        ContainerAbilityType[] containerAbilityTypeArr = {containerAbilityType, containerAbilityType2, containerAbilityType3, containerAbilityType4, containerAbilityType5};
        $VALUES = containerAbilityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(containerAbilityTypeArr);
    }

    public static ContainerAbilityType valueOf(String str) {
        return (ContainerAbilityType) Enum.valueOf(ContainerAbilityType.class, str);
    }

    public ContainerAbilityType(String str, int i) {
    }
}

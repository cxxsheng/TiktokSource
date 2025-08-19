package com.bytedance.caijing.sdk.infra.base.api.trip.sidebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ComponentUiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentUiType[] $VALUES;
    public static final Companion Companion;
    public static final ComponentUiType GRID_LIST = new ComponentUiType("GRID_LIST", 0, "grid_list");
    public static final ComponentUiType UNKNOWN = new ComponentUiType("UNKNOWN", 1, "unknown");
    public final String type;

    public static final /* synthetic */ ComponentUiType[] $values() {
        return new ComponentUiType[]{GRID_LIST, UNKNOWN};
    }

    public static EnumEntries<ComponentUiType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ComponentUiType[] values() {
        return (ComponentUiType[]) $VALUES.clone();
    }

    static {
        ComponentUiType[] componentUiTypeArr$values = $values();
        $VALUES = componentUiTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(componentUiTypeArr$values);
        Companion = new Companion();
    }

    public static ComponentUiType valueOf(String str) {
        return (ComponentUiType) Enum.valueOf(ComponentUiType.class, str);
    }

    public static final class Companion {
        public final ComponentUiType fromString(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            for (ComponentUiType componentUiType : ComponentUiType.values()) {
                if (Intrinsics.areEqual(componentUiType.getType(), type)) {
                    return componentUiType;
                }
            }
            return ComponentUiType.UNKNOWN;
        }
    }

    public ComponentUiType(String str, int i, String str2) {
        this.type = str2;
    }
}

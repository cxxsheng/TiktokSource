package com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Type[] $VALUES;
    public static final Companion Companion;
    public static final Type TEXT = new Type("TEXT", 0);
    public static final Type ICON = new Type("ICON", 1);

    public static final /* synthetic */ Type[] $values() {
        return new Type[]{TEXT, ICON};
    }

    public static EnumEntries<Type> getEntries() {
        return $ENTRIES;
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }

    static {
        Type[] typeArr$values = $values();
        $VALUES = typeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
        Companion = new Companion();
    }

    public static Type valueOf(String str) {
        return (Type) Enum.valueOf(Type.class, str);
    }

    public static final class Companion {
        public final boolean valid(String typeStr) {
            Intrinsics.checkNotNullParameter(typeStr, "typeStr");
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"text", "icon"}).contains(typeStr);
        }
    }

    public Type(String str, int i) {
    }
}

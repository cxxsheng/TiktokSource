package com.bytedance.android.shopping.mall.homepage.tools;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class EcomSceneIdUrlType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EcomSceneIdUrlType[] $VALUES;
    public static final EcomSceneIdUrlType URL;
    public final String value = "url";

    public static EnumEntries<EcomSceneIdUrlType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EcomSceneIdUrlType[] values() {
        return (EcomSceneIdUrlType[]) $VALUES.clone();
    }

    static {
        EcomSceneIdUrlType ecomSceneIdUrlType = new EcomSceneIdUrlType();
        URL = ecomSceneIdUrlType;
        EcomSceneIdUrlType[] ecomSceneIdUrlTypeArr = {ecomSceneIdUrlType};
        $VALUES = ecomSceneIdUrlTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ecomSceneIdUrlTypeArr);
    }

    public static EcomSceneIdUrlType valueOf(String str) {
        return (EcomSceneIdUrlType) Enum.valueOf(EcomSceneIdUrlType.class, str);
    }
}

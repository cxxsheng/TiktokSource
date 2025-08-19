package com.ss.android.ugc.gamora.editor.effectsticker.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GenericTemplateDataSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GenericTemplateDataSource[] $VALUES;
    public static final GenericTemplateDataSource Cache;
    public static final GenericTemplateDataSource Default;
    public static final GenericTemplateDataSource Recommend;
    public final String value;

    public static EnumEntries<GenericTemplateDataSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GenericTemplateDataSource[] values() {
        return (GenericTemplateDataSource[]) $VALUES.clone();
    }

    static {
        GenericTemplateDataSource genericTemplateDataSource = new GenericTemplateDataSource("Default", 0, "default");
        Default = genericTemplateDataSource;
        GenericTemplateDataSource genericTemplateDataSource2 = new GenericTemplateDataSource("Recommend", 1, "recommend");
        Recommend = genericTemplateDataSource2;
        GenericTemplateDataSource genericTemplateDataSource3 = new GenericTemplateDataSource("Cache", 2, "cache");
        Cache = genericTemplateDataSource3;
        GenericTemplateDataSource[] genericTemplateDataSourceArr = {genericTemplateDataSource, genericTemplateDataSource2, genericTemplateDataSource3};
        $VALUES = genericTemplateDataSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(genericTemplateDataSourceArr);
    }

    public static GenericTemplateDataSource valueOf(String str) {
        return (GenericTemplateDataSource) Enum.valueOf(GenericTemplateDataSource.class, str);
    }

    public GenericTemplateDataSource(String str, int i, String str2) {
        this.value = str2;
    }
}

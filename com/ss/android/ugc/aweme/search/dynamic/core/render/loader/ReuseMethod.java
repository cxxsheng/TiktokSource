package com.ss.android.ugc.aweme.search.dynamic.core.render.loader;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class ReuseMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReuseMethod[] $VALUES;
    public static final ReuseMethod reloadTemplate;
    public static final ReuseMethod resetData;
    public static final ReuseMethod updateData;
    public final String value;

    public static EnumEntries<ReuseMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ReuseMethod[] values() {
        return (ReuseMethod[]) $VALUES.clone();
    }

    static {
        ReuseMethod reuseMethod = new ReuseMethod("updateData", 0, "UpdateData");
        updateData = reuseMethod;
        ReuseMethod reuseMethod2 = new ReuseMethod("resetData", 1, "ResetData");
        resetData = reuseMethod2;
        ReuseMethod reuseMethod3 = new ReuseMethod("reloadTemplate", 2, "ReloadTemplate");
        reloadTemplate = reuseMethod3;
        ReuseMethod[] reuseMethodArr = {reuseMethod, reuseMethod2, reuseMethod3};
        $VALUES = reuseMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reuseMethodArr);
    }

    public static ReuseMethod valueOf(String str) {
        return (ReuseMethod) Enum.valueOf(ReuseMethod.class, str);
    }

    public ReuseMethod(String str, int i, String str2) {
        this.value = str2;
    }
}

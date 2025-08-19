package com.ss.android.ugc.aweme.user_export_api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ExportMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExportMethod[] $VALUES;
    public static final ExportMethod DEEPLINK;
    public static final ExportMethod ZLINK;

    public static EnumEntries<ExportMethod> getEntries() {
        return $ENTRIES;
    }

    public static ExportMethod[] values() {
        return (ExportMethod[]) $VALUES.clone();
    }

    static {
        ExportMethod exportMethod = new ExportMethod("ZLINK", 0);
        ZLINK = exportMethod;
        ExportMethod exportMethod2 = new ExportMethod("DEEPLINK", 1);
        DEEPLINK = exportMethod2;
        ExportMethod[] exportMethodArr = {exportMethod, exportMethod2};
        $VALUES = exportMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exportMethodArr);
    }

    public static ExportMethod valueOf(String str) {
        return (ExportMethod) Enum.valueOf(ExportMethod.class, str);
    }

    public ExportMethod(String str, int i) {
    }
}

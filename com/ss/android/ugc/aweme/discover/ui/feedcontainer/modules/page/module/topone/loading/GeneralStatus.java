package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class GeneralStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralStatus[] $VALUES;
    public static final GeneralStatus GENERATE_FAIL;
    public static final GeneralStatus GENERATE_SUCCEED;
    public static final GeneralStatus GENERATING;
    public final String value;

    public static EnumEntries<GeneralStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GeneralStatus[] values() {
        return (GeneralStatus[]) $VALUES.clone();
    }

    static {
        GeneralStatus generalStatus = new GeneralStatus("GENERATING", 0, "generating");
        GENERATING = generalStatus;
        GeneralStatus generalStatus2 = new GeneralStatus("GENERATE_SUCCEED", 1, "generate_succeed");
        GENERATE_SUCCEED = generalStatus2;
        GeneralStatus generalStatus3 = new GeneralStatus("GENERATE_FAIL", 2, "generate_fail");
        GENERATE_FAIL = generalStatus3;
        GeneralStatus[] generalStatusArr = {generalStatus, generalStatus2, generalStatus3};
        $VALUES = generalStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalStatusArr);
    }

    public static GeneralStatus valueOf(String str) {
        return (GeneralStatus) Enum.valueOf(GeneralStatus.class, str);
    }

    public GeneralStatus(String str, int i, String str2) {
        this.value = str2;
    }
}

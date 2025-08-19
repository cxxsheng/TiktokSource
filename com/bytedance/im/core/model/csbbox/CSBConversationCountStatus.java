package com.bytedance.im.core.model.csbbox;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CSBConversationCountStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CSBConversationCountStatus[] $VALUES;
    public static final CSBConversationCountStatus Discard;
    public static final CSBConversationCountStatus Never;
    public static final CSBConversationCountStatus Normal;
    public final int status;

    public static EnumEntries<CSBConversationCountStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static CSBConversationCountStatus[] values() {
        return (CSBConversationCountStatus[]) $VALUES.clone();
    }

    static {
        CSBConversationCountStatus cSBConversationCountStatus = new CSBConversationCountStatus("Normal", 0, 0);
        Normal = cSBConversationCountStatus;
        CSBConversationCountStatus cSBConversationCountStatus2 = new CSBConversationCountStatus("Discard", 1, 2);
        Discard = cSBConversationCountStatus2;
        CSBConversationCountStatus cSBConversationCountStatus3 = new CSBConversationCountStatus("Never", 2, 3);
        Never = cSBConversationCountStatus3;
        CSBConversationCountStatus[] cSBConversationCountStatusArr = {cSBConversationCountStatus, cSBConversationCountStatus2, cSBConversationCountStatus3};
        $VALUES = cSBConversationCountStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cSBConversationCountStatusArr);
    }

    public static CSBConversationCountStatus valueOf(String str) {
        return (CSBConversationCountStatus) Enum.valueOf(CSBConversationCountStatus.class, str);
    }

    public CSBConversationCountStatus(String str, int i, int i2) {
        this.status = i2;
    }
}

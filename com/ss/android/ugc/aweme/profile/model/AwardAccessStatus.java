package com.ss.android.ugc.aweme.profile.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class AwardAccessStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwardAccessStatus[] $VALUES;
    public static final AwardAccessStatus ALREADY_ACUQIRED_FLOW;
    public static final Companion Companion;
    public static final AwardAccessStatus HAS_FLOW_TO_ACQUIRE;
    public static final AwardAccessStatus NO_ACCESS_TO_FLOW;
    public static final AwardAccessStatus NO_ACCESS_TO_FOOL_TOOLS;
    public final int value;

    public static EnumEntries<AwardAccessStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AwardAccessStatus[] values() {
        return (AwardAccessStatus[]) $VALUES.clone();
    }

    static {
        AwardAccessStatus awardAccessStatus = new AwardAccessStatus("NO_ACCESS_TO_FOOL_TOOLS", 0, 0);
        NO_ACCESS_TO_FOOL_TOOLS = awardAccessStatus;
        AwardAccessStatus awardAccessStatus2 = new AwardAccessStatus("NO_ACCESS_TO_FLOW", 1, 1);
        NO_ACCESS_TO_FLOW = awardAccessStatus2;
        AwardAccessStatus awardAccessStatus3 = new AwardAccessStatus("HAS_FLOW_TO_ACQUIRE", 2, 2);
        HAS_FLOW_TO_ACQUIRE = awardAccessStatus3;
        AwardAccessStatus awardAccessStatus4 = new AwardAccessStatus("ALREADY_ACUQIRED_FLOW", 3, 3);
        ALREADY_ACUQIRED_FLOW = awardAccessStatus4;
        AwardAccessStatus[] awardAccessStatusArr = {awardAccessStatus, awardAccessStatus2, awardAccessStatus3, awardAccessStatus4};
        $VALUES = awardAccessStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awardAccessStatusArr);
        Companion = new Companion();
    }

    public static AwardAccessStatus valueOf(String str) {
        return (AwardAccessStatus) Enum.valueOf(AwardAccessStatus.class, str);
    }

    public static final class Companion {
        public static AwardAccessStatus LIZ(int i) {
            for (AwardAccessStatus awardAccessStatus : AwardAccessStatus.values()) {
                if (awardAccessStatus.getValue() == i) {
                    return awardAccessStatus;
                }
            }
            return null;
        }
    }

    public AwardAccessStatus(String str, int i, int i2) {
        this.value = i2;
    }
}

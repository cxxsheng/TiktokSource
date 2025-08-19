package com.ss.android.ugc.aweme.memories.cloudalbum.datasource;

import X.C1294690jge;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class EcVideoInfoStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EcVideoInfoStatus[] $VALUES;
    public static final C1294690jge Companion;
    public static final EcVideoInfoStatus FETCH_FAILED;
    public static final EcVideoInfoStatus TRANS_DOING;
    public static final EcVideoInfoStatus TRANS_FAILED;
    public static final EcVideoInfoStatus TRANS_MISS;
    public static final EcVideoInfoStatus TRANS_SUCCESS;

    public static EnumEntries<EcVideoInfoStatus> getEntries() {
        return $ENTRIES;
    }

    public static EcVideoInfoStatus[] values() {
        return (EcVideoInfoStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0jge] */
    static {
        EcVideoInfoStatus ecVideoInfoStatus = new EcVideoInfoStatus("TRANS_SUCCESS", 0);
        TRANS_SUCCESS = ecVideoInfoStatus;
        EcVideoInfoStatus ecVideoInfoStatus2 = new EcVideoInfoStatus("TRANS_DOING", 1);
        TRANS_DOING = ecVideoInfoStatus2;
        EcVideoInfoStatus ecVideoInfoStatus3 = new EcVideoInfoStatus("TRANS_FAILED", 2);
        TRANS_FAILED = ecVideoInfoStatus3;
        EcVideoInfoStatus ecVideoInfoStatus4 = new EcVideoInfoStatus("TRANS_MISS", 3);
        TRANS_MISS = ecVideoInfoStatus4;
        EcVideoInfoStatus ecVideoInfoStatus5 = new EcVideoInfoStatus("FETCH_FAILED", 4);
        FETCH_FAILED = ecVideoInfoStatus5;
        EcVideoInfoStatus[] ecVideoInfoStatusArr = {ecVideoInfoStatus, ecVideoInfoStatus2, ecVideoInfoStatus3, ecVideoInfoStatus4, ecVideoInfoStatus5};
        $VALUES = ecVideoInfoStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ecVideoInfoStatusArr);
        Companion = new Object() { // from class: X.0jge
        };
    }

    public static EcVideoInfoStatus valueOf(String str) {
        return (EcVideoInfoStatus) Enum.valueOf(EcVideoInfoStatus.class, str);
    }

    @JvmStatic
    public static final EcVideoInfoStatus fromInt(int i) {
        Companion.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return TRANS_MISS;
                }
                return TRANS_FAILED;
            }
            return TRANS_DOING;
        }
        return TRANS_SUCCESS;
    }

    public EcVideoInfoStatus(String str, int i) {
    }
}

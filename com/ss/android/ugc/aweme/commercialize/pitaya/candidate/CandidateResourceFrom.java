package com.ss.android.ugc.aweme.commercialize.pitaya.candidate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CandidateResourceFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CandidateResourceFrom[] $VALUES;
    public static final CandidateResourceFrom HIDDEN;
    public static final CandidateResourceFrom NORMAL_REQUEST;
    public static final CandidateResourceFrom PROACTIVE_REQUEST;
    public static final CandidateResourceFrom UN_SHOW;
    public final String SRC;

    public static EnumEntries<CandidateResourceFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getSRC() {
        return this.SRC;
    }

    public static CandidateResourceFrom[] values() {
        return (CandidateResourceFrom[]) $VALUES.clone();
    }

    static {
        CandidateResourceFrom candidateResourceFrom = new CandidateResourceFrom("NORMAL_REQUEST", 0, "reg_req");
        NORMAL_REQUEST = candidateResourceFrom;
        CandidateResourceFrom candidateResourceFrom2 = new CandidateResourceFrom("PROACTIVE_REQUEST", 1, "proactive_req");
        PROACTIVE_REQUEST = candidateResourceFrom2;
        CandidateResourceFrom candidateResourceFrom3 = new CandidateResourceFrom("UN_SHOW", 2, "unshow");
        UN_SHOW = candidateResourceFrom3;
        CandidateResourceFrom candidateResourceFrom4 = new CandidateResourceFrom("HIDDEN", 3, "hidden");
        HIDDEN = candidateResourceFrom4;
        CandidateResourceFrom[] candidateResourceFromArr = {candidateResourceFrom, candidateResourceFrom2, candidateResourceFrom3, candidateResourceFrom4};
        $VALUES = candidateResourceFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(candidateResourceFromArr);
    }

    public static CandidateResourceFrom valueOf(String str) {
        return (CandidateResourceFrom) Enum.valueOf(CandidateResourceFrom.class, str);
    }

    public CandidateResourceFrom(String str, int i, String str2) {
        this.SRC = str2;
    }
}

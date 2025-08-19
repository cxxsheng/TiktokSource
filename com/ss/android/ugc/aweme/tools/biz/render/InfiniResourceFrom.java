package com.ss.android.ugc.aweme.tools.biz.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class InfiniResourceFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniResourceFrom[] $VALUES;
    public static final InfiniResourceFrom NONE;
    public static final InfiniResourceFrom SHOOT;
    public static final InfiniResourceFrom UPLOAD;

    public static EnumEntries<InfiniResourceFrom> getEntries() {
        return $ENTRIES;
    }

    public static InfiniResourceFrom[] values() {
        return (InfiniResourceFrom[]) $VALUES.clone();
    }

    static {
        InfiniResourceFrom infiniResourceFrom = new InfiniResourceFrom("UPLOAD", 0);
        UPLOAD = infiniResourceFrom;
        InfiniResourceFrom infiniResourceFrom2 = new InfiniResourceFrom("SHOOT", 1);
        SHOOT = infiniResourceFrom2;
        InfiniResourceFrom infiniResourceFrom3 = new InfiniResourceFrom("NONE", 2);
        NONE = infiniResourceFrom3;
        InfiniResourceFrom[] infiniResourceFromArr = {infiniResourceFrom, infiniResourceFrom2, infiniResourceFrom3};
        $VALUES = infiniResourceFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniResourceFromArr);
    }

    public static InfiniResourceFrom valueOf(String str) {
        return (InfiniResourceFrom) Enum.valueOf(InfiniResourceFrom.class, str);
    }

    public InfiniResourceFrom(String str, int i) {
    }
}

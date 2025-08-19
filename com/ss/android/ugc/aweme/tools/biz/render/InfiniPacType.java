package com.ss.android.ugc.aweme.tools.biz.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class InfiniPacType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniPacType[] $VALUES;
    public static final InfiniPacType MEMORIES_MUSIC_BEAT;
    public static final InfiniPacType MULTI_PIXEL_TEMPLATE;
    public static final InfiniPacType NORMAL;

    public static EnumEntries<InfiniPacType> getEntries() {
        return $ENTRIES;
    }

    public static InfiniPacType[] values() {
        return (InfiniPacType[]) $VALUES.clone();
    }

    static {
        InfiniPacType infiniPacType = new InfiniPacType("NORMAL", 0);
        NORMAL = infiniPacType;
        InfiniPacType infiniPacType2 = new InfiniPacType("MULTI_PIXEL_TEMPLATE", 1);
        MULTI_PIXEL_TEMPLATE = infiniPacType2;
        InfiniPacType infiniPacType3 = new InfiniPacType("MEMORIES_MUSIC_BEAT", 2);
        MEMORIES_MUSIC_BEAT = infiniPacType3;
        InfiniPacType[] infiniPacTypeArr = {infiniPacType, infiniPacType2, infiniPacType3};
        $VALUES = infiniPacTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniPacTypeArr);
    }

    public static InfiniPacType valueOf(String str) {
        return (InfiniPacType) Enum.valueOf(InfiniPacType.class, str);
    }

    public InfiniPacType(String str, int i) {
    }
}

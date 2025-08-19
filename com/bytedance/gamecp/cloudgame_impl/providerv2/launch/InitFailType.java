package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import X.C129W;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class InitFailType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InitFailType[] $VALUES;
    public static final C129W Companion;
    public static final InitFailType ENGINE_INIT;
    public static final InitFailType INIT_REQUEST;
    public static final InitFailType INIT_WITH_QUEUE;
    public static final InitFailType UNKNOWN;

    public static EnumEntries<InitFailType> getEntries() {
        return $ENTRIES;
    }

    public static InitFailType[] values() {
        return (InitFailType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.129W] */
    static {
        InitFailType initFailType = new InitFailType("UNKNOWN", 0);
        UNKNOWN = initFailType;
        InitFailType initFailType2 = new InitFailType("INIT_REQUEST", 1);
        INIT_REQUEST = initFailType2;
        InitFailType initFailType3 = new InitFailType("INIT_WITH_QUEUE", 2);
        INIT_WITH_QUEUE = initFailType3;
        InitFailType initFailType4 = new InitFailType("ENGINE_INIT", 3);
        ENGINE_INIT = initFailType4;
        InitFailType[] initFailTypeArr = {initFailType, initFailType2, initFailType3, initFailType4};
        $VALUES = initFailTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(initFailTypeArr);
        Companion = new Object() { // from class: X.129W
        };
    }

    public static InitFailType valueOf(String str) {
        return (InitFailType) Enum.valueOf(InitFailType.class, str);
    }

    public InitFailType(String str, int i) {
    }
}

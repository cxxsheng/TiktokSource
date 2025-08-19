package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class GrassTypeForKind {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GrassTypeForKind[] $VALUES;
    public static final GrassTypeForKind IMPLICIT_ACTION;
    public static final GrassTypeForKind INTEREST_ACTION;
    public static final GrassTypeForKind NMIN_ACTION;
    public static final GrassTypeForKind PREDICT_PRODUCT_ACTION;
    public static final GrassTypeForKind REQ_ACTION;
    public static final GrassTypeForKind SPECIAL_IMPLICIT_ACTION;
    public final int kind;

    public static EnumEntries<GrassTypeForKind> getEntries() {
        return $ENTRIES;
    }

    public final int getKind() {
        return this.kind;
    }

    public static GrassTypeForKind[] values() {
        return (GrassTypeForKind[]) $VALUES.clone();
    }

    static {
        GrassTypeForKind grassTypeForKind = new GrassTypeForKind("INTEREST_ACTION", 0, 0);
        INTEREST_ACTION = grassTypeForKind;
        GrassTypeForKind grassTypeForKind2 = new GrassTypeForKind("NMIN_ACTION", 1, 1);
        NMIN_ACTION = grassTypeForKind2;
        GrassTypeForKind grassTypeForKind3 = new GrassTypeForKind("IMPLICIT_ACTION", 2, 2);
        IMPLICIT_ACTION = grassTypeForKind3;
        GrassTypeForKind grassTypeForKind4 = new GrassTypeForKind("SPECIAL_IMPLICIT_ACTION", 3, 3);
        SPECIAL_IMPLICIT_ACTION = grassTypeForKind4;
        GrassTypeForKind grassTypeForKind5 = new GrassTypeForKind("REQ_ACTION", 4, 4);
        REQ_ACTION = grassTypeForKind5;
        GrassTypeForKind grassTypeForKind6 = new GrassTypeForKind("PREDICT_PRODUCT_ACTION", 5, 5);
        PREDICT_PRODUCT_ACTION = grassTypeForKind6;
        GrassTypeForKind[] grassTypeForKindArr = {grassTypeForKind, grassTypeForKind2, grassTypeForKind3, grassTypeForKind4, grassTypeForKind5, grassTypeForKind6};
        $VALUES = grassTypeForKindArr;
        $ENTRIES = EnumEntriesKt.enumEntries(grassTypeForKindArr);
    }

    public static GrassTypeForKind valueOf(String str) {
        return (GrassTypeForKind) Enum.valueOf(GrassTypeForKind.class, str);
    }

    public GrassTypeForKind(String str, int i, int i2) {
        this.kind = i2;
    }
}

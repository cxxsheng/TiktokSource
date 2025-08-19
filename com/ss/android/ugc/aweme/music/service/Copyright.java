package com.ss.android.ugc.aweme.music.service;

import X.C1338680kpb;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class Copyright {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Copyright[] $VALUES;
    public static final C1338680kpb Companion;
    public static final Copyright DOUYIN;
    public static final Copyright MIGU;
    public final int appFlag;

    @JvmStatic
    public static final Copyright generateFrom(MatchedSongStruct matchedSongStruct) {
        Companion.getClass();
        return C1338680kpb.LIZ(matchedSongStruct);
    }

    public static EnumEntries<Copyright> getEntries() {
        return $ENTRIES;
    }

    public final int getAppFlag() {
        return this.appFlag;
    }

    public static Copyright[] values() {
        return (Copyright[]) $VALUES.clone();
    }

    static {
        Copyright copyright = new Copyright("DOUYIN", 0, 1);
        DOUYIN = copyright;
        Copyright copyright2 = new Copyright("MIGU", 1, 2);
        MIGU = copyright2;
        Copyright[] copyrightArr = {copyright, copyright2};
        $VALUES = copyrightArr;
        $ENTRIES = EnumEntriesKt.enumEntries(copyrightArr);
        Companion = new C1338680kpb();
    }

    public static Copyright valueOf(String str) {
        return (Copyright) Enum.valueOf(Copyright.class, str);
    }

    public Copyright(String str, int i, int i2) {
        this.appFlag = i2;
    }
}

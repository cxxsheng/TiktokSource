package com.ss.android.ugc.aweme.apibean.miniluna.idl;

import X.C2199011AvA;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class Quality {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Quality[] $VALUES;
    public static final C2199011AvA Companion;
    public static final Quality HIGHER;
    public static final Quality HIGHERER;
    public static final Quality HIGHEST;
    public static final Quality LOSSLESS;
    public static final Quality LOWER;
    public static final Quality LOWEST;
    public static final Quality MEDIUM;
    public static final Quality ORIGINAL;
    public static final Quality UNKNOWN;
    public static final Lazy<List<Quality>> validAudioQuality$delegate;
    public final String serverKey;
    public final int value;

    public static EnumEntries<Quality> getEntries() {
        return $ENTRIES;
    }

    public final String getServerKey() {
        return this.serverKey;
    }

    public final int getValue() {
        return this.value;
    }

    public static Quality[] values() {
        return (Quality[]) $VALUES.clone();
    }

    static {
        Quality quality = new Quality("UNKNOWN", 0, 0, "unknown");
        UNKNOWN = quality;
        Quality quality2 = new Quality("LOWEST", 1, -2, "lowest");
        LOWEST = quality2;
        Quality quality3 = new Quality("LOWER", 2, -1, "lower");
        LOWER = quality3;
        Quality quality4 = new Quality("MEDIUM", 3, 1, "medium");
        MEDIUM = quality4;
        Quality quality5 = new Quality("HIGHER", 4, 2, "higher");
        HIGHER = quality5;
        Quality quality6 = new Quality("HIGHERER", 5, 3, "higherer");
        HIGHERER = quality6;
        Quality quality7 = new Quality("HIGHEST", 6, 4, "highest");
        HIGHEST = quality7;
        Quality quality8 = new Quality("LOSSLESS", 7, 5, "lossless");
        LOSSLESS = quality8;
        Quality quality9 = new Quality("ORIGINAL", 8, 6, "original");
        ORIGINAL = quality9;
        Quality[] qualityArr = {quality, quality2, quality3, quality4, quality5, quality6, quality7, quality8, quality9};
        $VALUES = qualityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qualityArr);
        Companion = new C2199011AvA();
        validAudioQuality$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(56));
    }

    public static Quality valueOf(String str) {
        return (Quality) Enum.valueOf(Quality.class, str);
    }

    public Quality(String str, int i, int i2, String str2) {
        this.value = i2;
        this.serverKey = str2;
    }
}

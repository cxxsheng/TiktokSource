package com.ss.android.ugc.aweme.ruler_adapter_impl.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Providers {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Providers[] $VALUES;
    public static final Providers GeckoInit;
    public static final Providers GeckoUpdate;
    public static final Providers LocalAsset;
    public final int value;

    public static EnumEntries<Providers> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Providers[] values() {
        return (Providers[]) $VALUES.clone();
    }

    static {
        Providers providers = new Providers("LocalAsset", 0, 0);
        LocalAsset = providers;
        Providers providers2 = new Providers("GeckoInit", 1, 1);
        GeckoInit = providers2;
        Providers providers3 = new Providers("GeckoUpdate", 2, 2);
        GeckoUpdate = providers3;
        Providers[] providersArr = {providers, providers2, providers3};
        $VALUES = providersArr;
        $ENTRIES = EnumEntriesKt.enumEntries(providersArr);
    }

    public static Providers valueOf(String str) {
        return (Providers) Enum.valueOf(Providers.class, str);
    }

    public Providers(String str, int i, int i2) {
        this.value = i2;
    }
}

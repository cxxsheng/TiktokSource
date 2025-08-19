package com.ss.android.ugc.aweme.feed.experiment;

import X.C20122513hc;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class ClickVideoOptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClickVideoOptType[] $VALUES;
    public static final ClickVideoOptType AUTO;
    public static final C20122513hc Companion;
    public static final ClickVideoOptType NOTHING;
    public static final ClickVideoOptType PRELOAD;
    public static final ClickVideoOptType PRERENDER;
    public static final Lazy<Map<String, ClickVideoOptType>> map$delegate;
    public final String desc;

    public static EnumEntries<ClickVideoOptType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static ClickVideoOptType[] values() {
        return (ClickVideoOptType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.13hc] */
    static {
        ClickVideoOptType clickVideoOptType = new ClickVideoOptType("NOTHING", 0, "nothing");
        NOTHING = clickVideoOptType;
        ClickVideoOptType clickVideoOptType2 = new ClickVideoOptType("PRELOAD", 1, "preload");
        PRELOAD = clickVideoOptType2;
        ClickVideoOptType clickVideoOptType3 = new ClickVideoOptType("PRERENDER", 2, "prerender");
        PRERENDER = clickVideoOptType3;
        ClickVideoOptType clickVideoOptType4 = new ClickVideoOptType("AUTO", 3, "auto");
        AUTO = clickVideoOptType4;
        ClickVideoOptType[] clickVideoOptTypeArr = {clickVideoOptType, clickVideoOptType2, clickVideoOptType3, clickVideoOptType4};
        $VALUES = clickVideoOptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clickVideoOptTypeArr);
        Companion = new Object() { // from class: X.13hc
        };
        map$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(361));
    }

    public static ClickVideoOptType valueOf(String str) {
        return (ClickVideoOptType) Enum.valueOf(ClickVideoOptType.class, str);
    }

    public ClickVideoOptType(String str, int i, String str2) {
        this.desc = str2;
    }
}

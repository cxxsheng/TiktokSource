package com.ss.android.ugc.aweme.sharer.ui.utils;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class KeyFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyFrom[] $VALUES;
    public static final KeyFrom business;
    public static final KeyFrom common;
    public static final KeyFrom feed;
    public static final KeyFrom im;
    public static final KeyFrom live;
    public static final KeyFrom miniapp;
    public static final KeyFrom poi;
    public static final KeyFrom shop;
    public static final KeyFrom tools;
    public static final KeyFrom video;
    public String key;

    public static EnumEntries<KeyFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static KeyFrom[] values() {
        return (KeyFrom[]) $VALUES.clone();
    }

    static {
        KeyFrom keyFrom = new KeyFrom("common", 0, "common");
        common = keyFrom;
        KeyFrom keyFrom2 = new KeyFrom(UGCMonitor.TYPE_VIDEO, 1, UGCMonitor.TYPE_VIDEO);
        video = keyFrom2;
        KeyFrom keyFrom3 = new KeyFrom("im", 2, "im");
        im = keyFrom3;
        KeyFrom keyFrom4 = new KeyFrom("poi", 3, "poi");
        poi = keyFrom4;
        KeyFrom keyFrom5 = new KeyFrom("live", 4, "live");
        live = keyFrom5;
        KeyFrom keyFrom6 = new KeyFrom("business", 5, "business");
        business = keyFrom6;
        KeyFrom keyFrom7 = new KeyFrom("shop", 6, "shop");
        shop = keyFrom7;
        KeyFrom keyFrom8 = new KeyFrom("miniapp", 7, "miniapp");
        miniapp = keyFrom8;
        KeyFrom keyFrom9 = new KeyFrom("feed", 8, "feed");
        feed = keyFrom9;
        KeyFrom keyFrom10 = new KeyFrom("tools", 9, "tools");
        tools = keyFrom10;
        KeyFrom[] keyFromArr = {keyFrom, keyFrom2, keyFrom3, keyFrom4, keyFrom5, keyFrom6, keyFrom7, keyFrom8, keyFrom9, keyFrom10};
        $VALUES = keyFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyFromArr);
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public static KeyFrom valueOf(String str) {
        return (KeyFrom) Enum.valueOf(KeyFrom.class, str);
    }

    public KeyFrom(String str, int i, String str2) {
        this.key = str2;
    }
}

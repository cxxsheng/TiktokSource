package com.ss.android.ugc.aweme.sharer.ui.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ExtraKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExtraKey[] $VALUES;
    public static final ExtraKey enterFrom;
    public static final ExtraKey forwardPageType;
    public static final ExtraKey isLandscapeFirst;
    public static final ExtraKey pageType;
    public static final ExtraKey privateType;
    public static final ExtraKey videoSource;
    public static final ExtraKey visibleInFirstScreen;
    public KeyFrom from;
    public String key;

    public static EnumEntries<ExtraKey> getEntries() {
        return $ENTRIES;
    }

    public final KeyFrom getFrom() {
        return this.from;
    }

    public final String getKey() {
        return this.key;
    }

    public static ExtraKey[] values() {
        return (ExtraKey[]) $VALUES.clone();
    }

    public final String getValue() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.key);
        sb.append(' ');
        sb.append(this.from.name());
        return StringBuilderCache.release(sb);
    }

    static {
        KeyFrom keyFrom = KeyFrom.common;
        ExtraKey extraKey = new ExtraKey("enterFrom", 0, "enterfrom", keyFrom);
        enterFrom = extraKey;
        ExtraKey extraKey2 = new ExtraKey("privateType", 1, "privateType", keyFrom);
        privateType = extraKey2;
        ExtraKey extraKey3 = new ExtraKey("isLandscapeFirst", 2, "isLandscapeFirst", keyFrom);
        isLandscapeFirst = extraKey3;
        KeyFrom keyFrom2 = KeyFrom.video;
        ExtraKey extraKey4 = new ExtraKey("pageType", 3, "pageType", keyFrom2);
        pageType = extraKey4;
        ExtraKey extraKey5 = new ExtraKey("forwardPageType", 4, "forwardPageType", keyFrom2);
        forwardPageType = extraKey5;
        ExtraKey extraKey6 = new ExtraKey("videoSource", 5, "videoSource", keyFrom);
        videoSource = extraKey6;
        ExtraKey extraKey7 = new ExtraKey("visibleInFirstScreen", 6, "visibleInFirstScreen", keyFrom);
        visibleInFirstScreen = extraKey7;
        ExtraKey[] extraKeyArr = {extraKey, extraKey2, extraKey3, extraKey4, extraKey5, extraKey6, extraKey7};
        $VALUES = extraKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(extraKeyArr);
    }

    public final void setFrom(KeyFrom keyFrom) {
        Intrinsics.checkNotNullParameter(keyFrom, "<set-?>");
        this.from = keyFrom;
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public static ExtraKey valueOf(String str) {
        return (ExtraKey) Enum.valueOf(ExtraKey.class, str);
    }

    public ExtraKey(String str, int i, String str2, KeyFrom keyFrom) {
        this.key = str2;
        this.from = keyFrom;
    }
}

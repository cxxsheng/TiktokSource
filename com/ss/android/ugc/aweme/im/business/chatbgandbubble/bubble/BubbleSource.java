package com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BubbleSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BubbleSource[] $VALUES;
    public static final BubbleSource CACHE;
    public static final BubbleSource DEFAULT;
    public static final BubbleSource FAILED;
    public static final BubbleSource NET;
    public final String value;

    public static EnumEntries<BubbleSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BubbleSource[] values() {
        return (BubbleSource[]) $VALUES.clone();
    }

    static {
        BubbleSource bubbleSource = new BubbleSource("CACHE", 0, "cache");
        CACHE = bubbleSource;
        BubbleSource bubbleSource2 = new BubbleSource("NET", 1, "net");
        NET = bubbleSource2;
        BubbleSource bubbleSource3 = new BubbleSource("FAILED", 2, "failed");
        FAILED = bubbleSource3;
        BubbleSource bubbleSource4 = new BubbleSource("DEFAULT", 3, "default");
        DEFAULT = bubbleSource4;
        BubbleSource[] bubbleSourceArr = {bubbleSource, bubbleSource2, bubbleSource3, bubbleSource4};
        $VALUES = bubbleSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bubbleSourceArr);
    }

    public static BubbleSource valueOf(String str) {
        return (BubbleSource) Enum.valueOf(BubbleSource.class, str);
    }

    public BubbleSource(String str, int i, String str2) {
        this.value = str2;
    }
}

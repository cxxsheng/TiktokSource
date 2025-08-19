package com.ss.android.ugc.aweme.im.format.model;

import X.C1704920uMJ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class TopicCardStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopicCardStyle[] $VALUES;
    public static final C1704920uMJ Companion;
    public static final TopicCardStyle DEFAULT;
    public static final TopicCardStyle NORMAL;
    public static final TopicCardStyle VISUAL;
    public final int style;

    public static EnumEntries<TopicCardStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static TopicCardStyle[] values() {
        return (TopicCardStyle[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0uMJ] */
    static {
        TopicCardStyle topicCardStyle = new TopicCardStyle("DEFAULT", 0, 0);
        DEFAULT = topicCardStyle;
        TopicCardStyle topicCardStyle2 = new TopicCardStyle("NORMAL", 1, 1);
        NORMAL = topicCardStyle2;
        TopicCardStyle topicCardStyle3 = new TopicCardStyle("VISUAL", 2, 2);
        VISUAL = topicCardStyle3;
        TopicCardStyle[] topicCardStyleArr = {topicCardStyle, topicCardStyle2, topicCardStyle3};
        $VALUES = topicCardStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topicCardStyleArr);
        Companion = new Object() { // from class: X.0uMJ
        };
    }

    public static TopicCardStyle valueOf(String str) {
        return (TopicCardStyle) Enum.valueOf(TopicCardStyle.class, str);
    }

    public TopicCardStyle(String str, int i, int i2) {
        this.style = i2;
    }
}

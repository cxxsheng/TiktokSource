package com.ss.android.ugc.aweme.modules.topBar.more;

import X.InterfaceC841560Wt5;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class RelatedPriority implements InterfaceC841560Wt5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RelatedPriority[] $VALUES;
    public static final RelatedPriority DISLIKE;
    public static final RelatedPriority REPORT;
    public static final RelatedPriority SHARE_MORE;
    public final String token;

    public static EnumEntries<RelatedPriority> getEntries() {
        return $ENTRIES;
    }

    public final String getToken() {
        return this.token;
    }

    public static RelatedPriority[] values() {
        return (RelatedPriority[]) $VALUES.clone();
    }

    static {
        RelatedPriority relatedPriority = new RelatedPriority("REPORT", 0, "report");
        REPORT = relatedPriority;
        RelatedPriority relatedPriority2 = new RelatedPriority("SHARE_MORE", 1, "share_more");
        SHARE_MORE = relatedPriority2;
        RelatedPriority relatedPriority3 = new RelatedPriority("DISLIKE", 2, "dislike");
        DISLIKE = relatedPriority3;
        RelatedPriority[] relatedPriorityArr = {relatedPriority, relatedPriority2, relatedPriority3};
        $VALUES = relatedPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(relatedPriorityArr);
    }

    public static RelatedPriority valueOf(String str) {
        return (RelatedPriority) Enum.valueOf(RelatedPriority.class, str);
    }

    public RelatedPriority(String str, int i, String str2) {
        this.token = str2;
    }
}

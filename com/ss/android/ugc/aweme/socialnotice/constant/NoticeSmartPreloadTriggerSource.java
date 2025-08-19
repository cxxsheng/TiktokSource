package com.ss.android.ugc.aweme.socialnotice.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NoticeSmartPreloadTriggerSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoticeSmartPreloadTriggerSource[] $VALUES;
    public static final NoticeSmartPreloadTriggerSource SOURCE_ENTER_MESSAGE_TAB;
    public static final NoticeSmartPreloadTriggerSource SOURCE_RECEIVE_NEW_IN_MESSAGE;
    public final int source;

    public static EnumEntries<NoticeSmartPreloadTriggerSource> getEntries() {
        return $ENTRIES;
    }

    public final int getSource() {
        return this.source;
    }

    public static NoticeSmartPreloadTriggerSource[] values() {
        return (NoticeSmartPreloadTriggerSource[]) $VALUES.clone();
    }

    static {
        NoticeSmartPreloadTriggerSource noticeSmartPreloadTriggerSource = new NoticeSmartPreloadTriggerSource("SOURCE_ENTER_MESSAGE_TAB", 0, 1);
        SOURCE_ENTER_MESSAGE_TAB = noticeSmartPreloadTriggerSource;
        NoticeSmartPreloadTriggerSource noticeSmartPreloadTriggerSource2 = new NoticeSmartPreloadTriggerSource("SOURCE_RECEIVE_NEW_IN_MESSAGE", 1, 2);
        SOURCE_RECEIVE_NEW_IN_MESSAGE = noticeSmartPreloadTriggerSource2;
        NoticeSmartPreloadTriggerSource[] noticeSmartPreloadTriggerSourceArr = {noticeSmartPreloadTriggerSource, noticeSmartPreloadTriggerSource2};
        $VALUES = noticeSmartPreloadTriggerSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noticeSmartPreloadTriggerSourceArr);
    }

    public static NoticeSmartPreloadTriggerSource valueOf(String str) {
        return (NoticeSmartPreloadTriggerSource) Enum.valueOf(NoticeSmartPreloadTriggerSource.class, str);
    }

    public NoticeSmartPreloadTriggerSource(String str, int i, int i2) {
        this.source = i2;
    }
}

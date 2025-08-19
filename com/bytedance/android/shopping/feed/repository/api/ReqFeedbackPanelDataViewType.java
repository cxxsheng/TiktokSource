package com.bytedance.android.shopping.feed.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ReqFeedbackPanelDataViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReqFeedbackPanelDataViewType[] $VALUES;
    public static final ReqFeedbackPanelDataViewType VIDEO_INNER_FLOW;
    public final String type = "video_inner_flow";

    public static EnumEntries<ReqFeedbackPanelDataViewType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ReqFeedbackPanelDataViewType[] values() {
        return (ReqFeedbackPanelDataViewType[]) $VALUES.clone();
    }

    static {
        ReqFeedbackPanelDataViewType reqFeedbackPanelDataViewType = new ReqFeedbackPanelDataViewType();
        VIDEO_INNER_FLOW = reqFeedbackPanelDataViewType;
        ReqFeedbackPanelDataViewType[] reqFeedbackPanelDataViewTypeArr = {reqFeedbackPanelDataViewType};
        $VALUES = reqFeedbackPanelDataViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reqFeedbackPanelDataViewTypeArr);
    }

    public static ReqFeedbackPanelDataViewType valueOf(String str) {
        return (ReqFeedbackPanelDataViewType) Enum.valueOf(ReqFeedbackPanelDataViewType.class, str);
    }
}

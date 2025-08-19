package com.ss.android.ugc.aweme.im.smartclient;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ImSmartClientBusiness {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImSmartClientBusiness[] $VALUES;
    public static final ImSmartClientBusiness CONVERSATION_CELL_CLICK_PREDICT;
    public final String businessName = "pitaya_message_cell_click_predict";

    public static EnumEntries<ImSmartClientBusiness> getEntries() {
        return $ENTRIES;
    }

    public final String getBusinessName() {
        return this.businessName;
    }

    public static ImSmartClientBusiness[] values() {
        return (ImSmartClientBusiness[]) $VALUES.clone();
    }

    static {
        ImSmartClientBusiness imSmartClientBusiness = new ImSmartClientBusiness();
        CONVERSATION_CELL_CLICK_PREDICT = imSmartClientBusiness;
        ImSmartClientBusiness[] imSmartClientBusinessArr = {imSmartClientBusiness};
        $VALUES = imSmartClientBusinessArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imSmartClientBusinessArr);
    }

    public static ImSmartClientBusiness valueOf(String str) {
        return (ImSmartClientBusiness) Enum.valueOf(ImSmartClientBusiness.class, str);
    }
}

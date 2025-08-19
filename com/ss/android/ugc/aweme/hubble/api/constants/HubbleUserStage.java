package com.ss.android.ugc.aweme.hubble.api.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class HubbleUserStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HubbleUserStage[] $VALUES;
    public static final HubbleUserStage AFTER_LOGIN_CANCEL;
    public static final HubbleUserStage AFTER_LOGIN_SUCCESS;
    public static final HubbleUserStage BEFORE_LOGIN_NOTIFY_SHOW;
    public final String type;

    public static EnumEntries<HubbleUserStage> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static HubbleUserStage[] values() {
        return (HubbleUserStage[]) $VALUES.clone();
    }

    static {
        HubbleUserStage hubbleUserStage = new HubbleUserStage("BEFORE_LOGIN_NOTIFY_SHOW", 0, "before_login_notify_show");
        BEFORE_LOGIN_NOTIFY_SHOW = hubbleUserStage;
        HubbleUserStage hubbleUserStage2 = new HubbleUserStage("AFTER_LOGIN_SUCCESS", 1, "after_login_success");
        AFTER_LOGIN_SUCCESS = hubbleUserStage2;
        HubbleUserStage hubbleUserStage3 = new HubbleUserStage("AFTER_LOGIN_CANCEL", 2, "after_login_cancel");
        AFTER_LOGIN_CANCEL = hubbleUserStage3;
        HubbleUserStage[] hubbleUserStageArr = {hubbleUserStage, hubbleUserStage2, hubbleUserStage3};
        $VALUES = hubbleUserStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hubbleUserStageArr);
    }

    public static HubbleUserStage valueOf(String str) {
        return (HubbleUserStage) Enum.valueOf(HubbleUserStage.class, str);
    }

    public HubbleUserStage(String str, int i, String str2) {
        this.type = str2;
    }
}

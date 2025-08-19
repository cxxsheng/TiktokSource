package com.bytedance.gamecp.cloudgame_impl.jsb;

import X.C775460UNh;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CloudGameSecondaryPanelAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloudGameSecondaryPanelAction[] $VALUES;
    public static final CloudGameSecondaryPanelAction CANCEL;
    public static final C775460UNh Companion;
    public static final CloudGameSecondaryPanelAction SWITCH_DEFINITION;
    public final String key;

    public static EnumEntries<CloudGameSecondaryPanelAction> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static CloudGameSecondaryPanelAction[] values() {
        return (CloudGameSecondaryPanelAction[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0UNh] */
    static {
        CloudGameSecondaryPanelAction cloudGameSecondaryPanelAction = new CloudGameSecondaryPanelAction("SWITCH_DEFINITION", 0, "switch_resolution");
        SWITCH_DEFINITION = cloudGameSecondaryPanelAction;
        CloudGameSecondaryPanelAction cloudGameSecondaryPanelAction2 = new CloudGameSecondaryPanelAction("CANCEL", 1, "cancel");
        CANCEL = cloudGameSecondaryPanelAction2;
        CloudGameSecondaryPanelAction[] cloudGameSecondaryPanelActionArr = {cloudGameSecondaryPanelAction, cloudGameSecondaryPanelAction2};
        $VALUES = cloudGameSecondaryPanelActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cloudGameSecondaryPanelActionArr);
        Companion = new Object() { // from class: X.0UNh
        };
    }

    public static CloudGameSecondaryPanelAction valueOf(String str) {
        return (CloudGameSecondaryPanelAction) Enum.valueOf(CloudGameSecondaryPanelAction.class, str);
    }

    public CloudGameSecondaryPanelAction(String str, int i, String str2) {
        this.key = str2;
    }
}

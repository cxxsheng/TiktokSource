package com.ss.android.ugc.aweme.app;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DeepLinkConstants$DeeplinkEnable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeepLinkConstants$DeeplinkEnable[] $VALUES;
    public static final DeepLinkConstants$DeeplinkEnable IS_DEEPLINK;
    public static final DeepLinkConstants$DeeplinkEnable NOT_DEEPLINK;
    public final String value;

    public static EnumEntries<DeepLinkConstants$DeeplinkEnable> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DeepLinkConstants$DeeplinkEnable[] values() {
        return (DeepLinkConstants$DeeplinkEnable[]) $VALUES.clone();
    }

    static {
        DeepLinkConstants$DeeplinkEnable deepLinkConstants$DeeplinkEnable = new DeepLinkConstants$DeeplinkEnable("NOT_DEEPLINK", 0, "0");
        NOT_DEEPLINK = deepLinkConstants$DeeplinkEnable;
        DeepLinkConstants$DeeplinkEnable deepLinkConstants$DeeplinkEnable2 = new DeepLinkConstants$DeeplinkEnable("IS_DEEPLINK", 1, ProfileManager.VERSION);
        IS_DEEPLINK = deepLinkConstants$DeeplinkEnable2;
        DeepLinkConstants$DeeplinkEnable[] deepLinkConstants$DeeplinkEnableArr = {deepLinkConstants$DeeplinkEnable, deepLinkConstants$DeeplinkEnable2};
        $VALUES = deepLinkConstants$DeeplinkEnableArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deepLinkConstants$DeeplinkEnableArr);
    }

    public static DeepLinkConstants$DeeplinkEnable valueOf(String str) {
        return (DeepLinkConstants$DeeplinkEnable) Enum.valueOf(DeepLinkConstants$DeeplinkEnable.class, str);
    }

    public DeepLinkConstants$DeeplinkEnable(String str, int i, String str2) {
        this.value = str2;
    }
}

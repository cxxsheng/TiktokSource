package com.bytedance.android.livesdk.revenue.text;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class RevRenderConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevRenderConfig[] $VALUES;
    public static final RevRenderConfig ASyncDecodeContext;
    public static final RevRenderConfig SyncDecodeContext;

    public static EnumEntries<RevRenderConfig> getEntries() {
        return $ENTRIES;
    }

    public static RevRenderConfig[] values() {
        return (RevRenderConfig[]) $VALUES.clone();
    }

    static {
        RevRenderConfig revRenderConfig = new RevRenderConfig("SyncDecodeContext", 0);
        SyncDecodeContext = revRenderConfig;
        RevRenderConfig revRenderConfig2 = new RevRenderConfig("ASyncDecodeContext", 1);
        ASyncDecodeContext = revRenderConfig2;
        RevRenderConfig[] revRenderConfigArr = {revRenderConfig, revRenderConfig2};
        $VALUES = revRenderConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revRenderConfigArr);
    }

    public static RevRenderConfig valueOf(String str) {
        return (RevRenderConfig) Enum.valueOf(RevRenderConfig.class, str);
    }

    public RevRenderConfig(String str, int i) {
    }
}

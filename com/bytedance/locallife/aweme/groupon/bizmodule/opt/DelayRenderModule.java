package com.bytedance.locallife.aweme.groupon.bizmodule.opt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DelayRenderModule {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DelayRenderModule[] $VALUES;
    public static final DelayRenderModule DIAMOND;
    public static final DelayRenderModule FEED;

    public static EnumEntries<DelayRenderModule> getEntries() {
        return $ENTRIES;
    }

    public static DelayRenderModule[] values() {
        return (DelayRenderModule[]) $VALUES.clone();
    }

    static {
        DelayRenderModule delayRenderModule = new DelayRenderModule("FEED", 0);
        FEED = delayRenderModule;
        DelayRenderModule delayRenderModule2 = new DelayRenderModule("DIAMOND", 1);
        DIAMOND = delayRenderModule2;
        DelayRenderModule[] delayRenderModuleArr = {delayRenderModule, delayRenderModule2};
        $VALUES = delayRenderModuleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(delayRenderModuleArr);
    }

    public static DelayRenderModule valueOf(String str) {
        return (DelayRenderModule) Enum.valueOf(DelayRenderModule.class, str);
    }

    public DelayRenderModule(String str, int i) {
    }
}

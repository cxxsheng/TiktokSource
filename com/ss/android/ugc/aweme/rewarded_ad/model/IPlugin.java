package com.ss.android.ugc.aweme.rewarded_ad.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IPlugin {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IPlugin[] $VALUES;
    public static final IPlugin LYNX;
    public static final IPlugin REWARD_AD;

    public static EnumEntries<IPlugin> getEntries() {
        return $ENTRIES;
    }

    public static IPlugin[] values() {
        return (IPlugin[]) $VALUES.clone();
    }

    static {
        IPlugin iPlugin = new IPlugin("LYNX", 0);
        LYNX = iPlugin;
        IPlugin iPlugin2 = new IPlugin("REWARD_AD", 1);
        REWARD_AD = iPlugin2;
        IPlugin[] iPluginArr = {iPlugin, iPlugin2};
        $VALUES = iPluginArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iPluginArr);
    }

    public static IPlugin valueOf(String str) {
        return (IPlugin) Enum.valueOf(IPlugin.class, str);
    }

    public IPlugin(String str, int i) {
    }
}

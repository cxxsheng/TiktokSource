package com.ss.android.ugc.aweme.profile.panda.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PandaComponentKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PandaComponentKey[] $VALUES;
    public static final PandaComponentKey banner_hotlist;
    public static final PandaComponentKey banner_lvideo;
    public static final PandaComponentKey banner_punish;
    public static final PandaComponentKey banner_rip;
    public static final PandaComponentKey banner_vs;
    public static final PandaComponentKey signature_lvideo;
    public static final PandaComponentKey signature_vs;
    public final String value;

    public static EnumEntries<PandaComponentKey> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PandaComponentKey[] values() {
        return (PandaComponentKey[]) $VALUES.clone();
    }

    static {
        PandaComponentKey pandaComponentKey = new PandaComponentKey("signature_vs", 0, "signature_vs");
        signature_vs = pandaComponentKey;
        PandaComponentKey pandaComponentKey2 = new PandaComponentKey("signature_lvideo", 1, "signature_lvideo");
        signature_lvideo = pandaComponentKey2;
        PandaComponentKey pandaComponentKey3 = new PandaComponentKey("banner_hotlist", 2, "banner_hotlist");
        banner_hotlist = pandaComponentKey3;
        PandaComponentKey pandaComponentKey4 = new PandaComponentKey("banner_vs", 3, "banner_vs");
        banner_vs = pandaComponentKey4;
        PandaComponentKey pandaComponentKey5 = new PandaComponentKey("banner_lvideo", 4, "banner_lvideo");
        banner_lvideo = pandaComponentKey5;
        PandaComponentKey pandaComponentKey6 = new PandaComponentKey("banner_rip", 5, "banner_rip");
        banner_rip = pandaComponentKey6;
        PandaComponentKey pandaComponentKey7 = new PandaComponentKey("banner_punish", 6, "banner_punish");
        banner_punish = pandaComponentKey7;
        PandaComponentKey[] pandaComponentKeyArr = {pandaComponentKey, pandaComponentKey2, pandaComponentKey3, pandaComponentKey4, pandaComponentKey5, pandaComponentKey6, pandaComponentKey7};
        $VALUES = pandaComponentKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pandaComponentKeyArr);
    }

    public static PandaComponentKey valueOf(String str) {
        return (PandaComponentKey) Enum.valueOf(PandaComponentKey.class, str);
    }

    public PandaComponentKey(String str, int i, String str2) {
        this.value = str2;
    }
}

package com.ss.android.ugc.aweme.poi.model;

import X.C16XQ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class AnchorPostRole {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorPostRole[] $VALUES;
    public static final C16XQ Companion;
    public static final AnchorPostRole DianYuan;
    public static final AnchorPostRole KEY_USER;
    public static final AnchorPostRole KEY_USER_MERCHANT;
    public static final AnchorPostRole MERCHANT;
    public static final AnchorPostRole UGC;
    public static final AnchorPostRole UNKNOWN;
    public static final AnchorPostRole ZhiRen;
    public final String label;
    public final int value;

    public static EnumEntries<AnchorPostRole> getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorPostRole[] values() {
        return (AnchorPostRole[]) $VALUES.clone();
    }

    static {
        AnchorPostRole anchorPostRole = new AnchorPostRole("UNKNOWN", 0, -1, "");
        UNKNOWN = anchorPostRole;
        AnchorPostRole anchorPostRole2 = new AnchorPostRole("UGC", 1, 0, "ugc");
        UGC = anchorPostRole2;
        AnchorPostRole anchorPostRole3 = new AnchorPostRole("KEY_USER", 2, 1, "life_daren");
        KEY_USER = anchorPostRole3;
        AnchorPostRole anchorPostRole4 = new AnchorPostRole("MERCHANT", 3, 2, "life_account");
        MERCHANT = anchorPostRole4;
        AnchorPostRole anchorPostRole5 = new AnchorPostRole("KEY_USER_MERCHANT", 4, 3, "life_shuangxi");
        KEY_USER_MERCHANT = anchorPostRole5;
        AnchorPostRole anchorPostRole6 = new AnchorPostRole("ZhiRen", 5, 4, "life_zhiren");
        ZhiRen = anchorPostRole6;
        AnchorPostRole anchorPostRole7 = new AnchorPostRole("DianYuan", 6, 5, "life_dianyuan");
        DianYuan = anchorPostRole7;
        AnchorPostRole[] anchorPostRoleArr = {anchorPostRole, anchorPostRole2, anchorPostRole3, anchorPostRole4, anchorPostRole5, anchorPostRole6, anchorPostRole7};
        $VALUES = anchorPostRoleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorPostRoleArr);
        Companion = new C16XQ();
    }

    public static AnchorPostRole valueOf(String str) {
        return (AnchorPostRole) Enum.valueOf(AnchorPostRole.class, str);
    }

    public AnchorPostRole(String str, int i, int i2, String str2) {
        this.value = i2;
        this.label = str2;
    }
}

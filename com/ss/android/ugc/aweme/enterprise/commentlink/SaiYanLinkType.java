package com.ss.android.ugc.aweme.enterprise.commentlink;

import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SaiYanLinkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SaiYanLinkType[] $VALUES;
    public static final SaiYanLinkType CONTACT_US;
    public static final SaiYanLinkType GROUP_INVITE;
    public static final SaiYanLinkType IM_CONSULTATION;
    public final int id;

    public static EnumEntries<SaiYanLinkType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static SaiYanLinkType[] values() {
        return (SaiYanLinkType[]) $VALUES.clone();
    }

    static {
        SaiYanLinkType saiYanLinkType = new SaiYanLinkType("CONTACT_US", 0, 7);
        CONTACT_US = saiYanLinkType;
        SaiYanLinkType saiYanLinkType2 = new SaiYanLinkType("GROUP_INVITE", 1, 120);
        GROUP_INVITE = saiYanLinkType2;
        SaiYanLinkType saiYanLinkType3 = new SaiYanLinkType("IM_CONSULTATION", 2, BuildConfig.VERSION_CODE);
        IM_CONSULTATION = saiYanLinkType3;
        SaiYanLinkType[] saiYanLinkTypeArr = {saiYanLinkType, saiYanLinkType2, saiYanLinkType3};
        $VALUES = saiYanLinkTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(saiYanLinkTypeArr);
    }

    public static SaiYanLinkType valueOf(String str) {
        return (SaiYanLinkType) Enum.valueOf(SaiYanLinkType.class, str);
    }

    public SaiYanLinkType(String str, int i, int i2) {
        this.id = i2;
    }
}

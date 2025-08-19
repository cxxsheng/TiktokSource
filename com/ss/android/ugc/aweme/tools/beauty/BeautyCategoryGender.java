package com.ss.android.ugc.aweme.tools.beauty;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class BeautyCategoryGender {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BeautyCategoryGender[] $VALUES;
    public static final BeautyCategoryGender ALL;
    public static final BeautyCategoryGender CUR;
    public static final BeautyCategoryGender FEMALE;
    public static final BeautyCategoryGender MALE;
    public final String flag;

    public static EnumEntries<BeautyCategoryGender> getEntries() {
        return $ENTRIES;
    }

    public final String getFlag() {
        return this.flag;
    }

    public static BeautyCategoryGender[] values() {
        return (BeautyCategoryGender[]) $VALUES.clone();
    }

    static {
        BeautyCategoryGender beautyCategoryGender = new BeautyCategoryGender("MALE", 0, "0");
        MALE = beautyCategoryGender;
        BeautyCategoryGender beautyCategoryGender2 = new BeautyCategoryGender("FEMALE", 1, ProfileManager.VERSION);
        FEMALE = beautyCategoryGender2;
        BeautyCategoryGender beautyCategoryGender3 = new BeautyCategoryGender("ALL", 2, "2");
        ALL = beautyCategoryGender3;
        BeautyCategoryGender beautyCategoryGender4 = new BeautyCategoryGender("CUR", 3, GeckoXAdapter.INVALID_BUCKET_ID);
        CUR = beautyCategoryGender4;
        BeautyCategoryGender[] beautyCategoryGenderArr = {beautyCategoryGender, beautyCategoryGender2, beautyCategoryGender3, beautyCategoryGender4};
        $VALUES = beautyCategoryGenderArr;
        $ENTRIES = EnumEntriesKt.enumEntries(beautyCategoryGenderArr);
    }

    public static BeautyCategoryGender valueOf(String str) {
        return (BeautyCategoryGender) Enum.valueOf(BeautyCategoryGender.class, str);
    }

    public BeautyCategoryGender(String str, int i, String str2) {
        this.flag = str2;
    }
}

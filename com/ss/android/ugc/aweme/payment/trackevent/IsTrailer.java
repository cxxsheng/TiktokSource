package com.ss.android.ugc.aweme.payment.trackevent;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class IsTrailer {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IsTrailer[] $VALUES;
    public static final IsTrailer NO;
    public static final IsTrailer YES;
    public final String value;

    public static EnumEntries<IsTrailer> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static IsTrailer[] values() {
        return (IsTrailer[]) $VALUES.clone();
    }

    static {
        IsTrailer isTrailer = new IsTrailer("NO", 0, "0");
        NO = isTrailer;
        IsTrailer isTrailer2 = new IsTrailer("YES", 1, ProfileManager.VERSION);
        YES = isTrailer2;
        IsTrailer[] isTrailerArr = {isTrailer, isTrailer2};
        $VALUES = isTrailerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(isTrailerArr);
    }

    public static IsTrailer valueOf(String str) {
        return (IsTrailer) Enum.valueOf(IsTrailer.class, str);
    }

    public IsTrailer(String str, int i, String str2) {
        this.value = str2;
    }
}

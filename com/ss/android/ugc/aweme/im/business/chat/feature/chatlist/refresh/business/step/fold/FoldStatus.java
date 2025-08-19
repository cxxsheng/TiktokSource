package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.fold;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class FoldStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FoldStatus[] $VALUES;
    public static final FoldStatus EXPAND;
    public static final FoldStatus FOLD;
    public final String value;

    public static EnumEntries<FoldStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FoldStatus[] values() {
        return (FoldStatus[]) $VALUES.clone();
    }

    static {
        FoldStatus foldStatus = new FoldStatus("FOLD", 0, "0");
        FOLD = foldStatus;
        FoldStatus foldStatus2 = new FoldStatus("EXPAND", 1, ProfileManager.VERSION);
        EXPAND = foldStatus2;
        FoldStatus[] foldStatusArr = {foldStatus, foldStatus2};
        $VALUES = foldStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(foldStatusArr);
    }

    public static FoldStatus valueOf(String str) {
        return (FoldStatus) Enum.valueOf(FoldStatus.class, str);
    }

    public FoldStatus(String str, int i, String str2) {
        this.value = str2;
    }
}

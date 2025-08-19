package com.ss.android.ugc.aweme.minilunaplayer.views.infos.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ShareResultGroup {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareResultGroup[] $VALUES;
    public static final ShareResultGroup CopyLink;
    public static final ShareResultGroup IMMessage;
    public static final ShareResultGroup ShareDaily;
    public final String teaName;

    public static EnumEntries<ShareResultGroup> getEntries() {
        return $ENTRIES;
    }

    public final String getTeaName() {
        return this.teaName;
    }

    public static ShareResultGroup[] values() {
        return (ShareResultGroup[]) $VALUES.clone();
    }

    static {
        ShareResultGroup shareResultGroup = new ShareResultGroup("IMMessage", 0, "im_message");
        IMMessage = shareResultGroup;
        ShareResultGroup shareResultGroup2 = new ShareResultGroup("CopyLink", 1, "copy_link");
        CopyLink = shareResultGroup2;
        ShareResultGroup shareResultGroup3 = new ShareResultGroup("ShareDaily", 2, "share_daily");
        ShareDaily = shareResultGroup3;
        ShareResultGroup[] shareResultGroupArr = {shareResultGroup, shareResultGroup2, shareResultGroup3};
        $VALUES = shareResultGroupArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareResultGroupArr);
    }

    public static ShareResultGroup valueOf(String str) {
        return (ShareResultGroup) Enum.valueOf(ShareResultGroup.class, str);
    }

    public ShareResultGroup(String str, int i, String str2) {
        this.teaName = str2;
    }
}

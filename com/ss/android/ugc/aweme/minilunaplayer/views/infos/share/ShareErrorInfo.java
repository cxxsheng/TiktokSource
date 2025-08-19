package com.ss.android.ugc.aweme.minilunaplayer.views.infos.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ShareErrorInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareErrorInfo[] $VALUES;
    public static final ShareErrorInfo DIGITAL_ALBUM_OFFLINE;
    public static final ShareErrorInfo NO_PERMISSION;
    public static final ShareErrorInfo UGC_CLIP_DISABLE;
    public final String toastMsg;

    public static EnumEntries<ShareErrorInfo> getEntries() {
        return $ENTRIES;
    }

    public final String getToastMsg() {
        return this.toastMsg;
    }

    public static ShareErrorInfo[] values() {
        return (ShareErrorInfo[]) $VALUES.clone();
    }

    static {
        ShareErrorInfo shareErrorInfo = new ShareErrorInfo("DIGITAL_ALBUM_OFFLINE", 0, "专辑已下架，不支持当前操作");
        DIGITAL_ALBUM_OFFLINE = shareErrorInfo;
        ShareErrorInfo shareErrorInfo2 = new ShareErrorInfo("UGC_CLIP_DISABLE", 1, "该原声暂不支持分享功能");
        UGC_CLIP_DISABLE = shareErrorInfo2;
        ShareErrorInfo shareErrorInfo3 = new ShareErrorInfo("NO_PERMISSION", 2, "该歌曲暂不支持分享，换一首试试吧～");
        NO_PERMISSION = shareErrorInfo3;
        ShareErrorInfo[] shareErrorInfoArr = {shareErrorInfo, shareErrorInfo2, shareErrorInfo3};
        $VALUES = shareErrorInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareErrorInfoArr);
    }

    public static ShareErrorInfo valueOf(String str) {
        return (ShareErrorInfo) Enum.valueOf(ShareErrorInfo.class, str);
    }

    public ShareErrorInfo(String str, int i, String str2) {
        this.toastMsg = str2;
    }
}

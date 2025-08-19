package com.ss.android.ugc.aweme.im.share.api.postscriptpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SharePanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharePanelType[] $VALUES;
    public static final SharePanelType SHARE_COMMENT_PANEL;
    public static final SharePanelType SHARE_CONTACT_SELECT_PANEL;
    public static final SharePanelType SHARE_FEED_PANEL;
    public static final SharePanelType SHARE_LIVE_PANEL;
    public static final SharePanelType SHARE_QRCODE_PANEL;
    public final String scene;

    public static EnumEntries<SharePanelType> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static SharePanelType[] values() {
        return (SharePanelType[]) $VALUES.clone();
    }

    static {
        SharePanelType sharePanelType = new SharePanelType("SHARE_LIVE_PANEL", 0, "share_live_panel");
        SHARE_LIVE_PANEL = sharePanelType;
        SharePanelType sharePanelType2 = new SharePanelType("SHARE_FEED_PANEL", 1, "share_feed_panel");
        SHARE_FEED_PANEL = sharePanelType2;
        SharePanelType sharePanelType3 = new SharePanelType("SHARE_CONTACT_SELECT_PANEL", 2, "share_contact_select_panel");
        SHARE_CONTACT_SELECT_PANEL = sharePanelType3;
        SharePanelType sharePanelType4 = new SharePanelType("SHARE_COMMENT_PANEL", 3, "share_comment_panel");
        SHARE_COMMENT_PANEL = sharePanelType4;
        SharePanelType sharePanelType5 = new SharePanelType("SHARE_QRCODE_PANEL", 4, "share_qrcode_panel");
        SHARE_QRCODE_PANEL = sharePanelType5;
        SharePanelType[] sharePanelTypeArr = {sharePanelType, sharePanelType2, sharePanelType3, sharePanelType4, sharePanelType5};
        $VALUES = sharePanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharePanelTypeArr);
    }

    public static SharePanelType valueOf(String str) {
        return (SharePanelType) Enum.valueOf(SharePanelType.class, str);
    }

    public SharePanelType(String str, int i, String str2) {
        this.scene = str2;
    }
}

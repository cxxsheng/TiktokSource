package com.ss.android.ugc.aweme.im.share.api.data.source;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class SharePanelScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharePanelScene[] $VALUES;
    public static final SharePanelScene EDIT_PAGE_SHARE;
    public static final SharePanelScene FEED_AD_SHARE_PANEL;
    public static final SharePanelScene FEED_SHARE_PANEL;
    public static final SharePanelScene GROUP_CHAT_QRCODE_PANEL;
    public static final SharePanelScene GROUP_SHARE_PANEL;
    public static final SharePanelScene JX_CONTENT_MANAGER;
    public static final SharePanelScene LANDSCAPE_SHARE_PANEL;
    public static final SharePanelScene LIVE_STREAMER_SHARE;
    public static final SharePanelScene LONG_ARTICLE;
    public static final SharePanelScene MINI_PROGRAM_SHARE_PANEL;
    public static final SharePanelScene PET_ELF_INVITE;
    public static final SharePanelScene TEMPLATE_SHARE_PANEL;
    public static final SharePanelScene USER_CARD_SHARE_PANEL;
    public final String scene;

    public static EnumEntries<SharePanelScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static SharePanelScene[] values() {
        return (SharePanelScene[]) $VALUES.clone();
    }

    static {
        SharePanelScene sharePanelScene = new SharePanelScene("LIVE_STREAMER_SHARE", 0, "live_streamer_share");
        LIVE_STREAMER_SHARE = sharePanelScene;
        SharePanelScene sharePanelScene2 = new SharePanelScene("PET_ELF_INVITE", 1, "pet_elf_invite");
        PET_ELF_INVITE = sharePanelScene2;
        SharePanelScene sharePanelScene3 = new SharePanelScene("FEED_SHARE_PANEL", 2, "feed_aweme");
        FEED_SHARE_PANEL = sharePanelScene3;
        SharePanelScene sharePanelScene4 = new SharePanelScene("FEED_AD_SHARE_PANEL", 3, "feed_ad");
        FEED_AD_SHARE_PANEL = sharePanelScene4;
        SharePanelScene sharePanelScene5 = new SharePanelScene("MINI_PROGRAM_SHARE_PANEL", 4, "mini_program");
        MINI_PROGRAM_SHARE_PANEL = sharePanelScene5;
        SharePanelScene sharePanelScene6 = new SharePanelScene("GROUP_SHARE_PANEL", 5, "group_chat");
        GROUP_SHARE_PANEL = sharePanelScene6;
        SharePanelScene sharePanelScene7 = new SharePanelScene("GROUP_CHAT_QRCODE_PANEL", 6, "group_chat_qr_code");
        GROUP_CHAT_QRCODE_PANEL = sharePanelScene7;
        SharePanelScene sharePanelScene8 = new SharePanelScene("USER_CARD_SHARE_PANEL", 7, "user_card");
        USER_CARD_SHARE_PANEL = sharePanelScene8;
        SharePanelScene sharePanelScene9 = new SharePanelScene("LANDSCAPE_SHARE_PANEL", 8, "landscape");
        LANDSCAPE_SHARE_PANEL = sharePanelScene9;
        SharePanelScene sharePanelScene10 = new SharePanelScene("JX_CONTENT_MANAGER", 9, "jx_content_manager");
        JX_CONTENT_MANAGER = sharePanelScene10;
        SharePanelScene sharePanelScene11 = new SharePanelScene("EDIT_PAGE_SHARE", 10, "edit_page_share");
        EDIT_PAGE_SHARE = sharePanelScene11;
        SharePanelScene sharePanelScene12 = new SharePanelScene("LONG_ARTICLE", 11, "long_article");
        LONG_ARTICLE = sharePanelScene12;
        SharePanelScene sharePanelScene13 = new SharePanelScene("TEMPLATE_SHARE_PANEL", 12, "template_share");
        TEMPLATE_SHARE_PANEL = sharePanelScene13;
        SharePanelScene[] sharePanelSceneArr = {sharePanelScene, sharePanelScene2, sharePanelScene3, sharePanelScene4, sharePanelScene5, sharePanelScene6, sharePanelScene7, sharePanelScene8, sharePanelScene9, sharePanelScene10, sharePanelScene11, sharePanelScene12, sharePanelScene13};
        $VALUES = sharePanelSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharePanelSceneArr);
    }

    public static SharePanelScene valueOf(String str) {
        return (SharePanelScene) Enum.valueOf(SharePanelScene.class, str);
    }

    public SharePanelScene(String str, int i, String str2) {
        this.scene = str2;
    }
}

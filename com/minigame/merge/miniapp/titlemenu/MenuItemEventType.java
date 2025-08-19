package com.minigame.merge.miniapp.titlemenu;

/* loaded from: classes4.dex */
public enum MenuItemEventType {
    QUICK_SHARE("quick_share"),
    QUICK_SHARE_MORE("quick_share_more"),
    CAMERA("camera"),
    SHARE("share"),
    COLLECT("collect"),
    COLLECT_CANCEL("collect_cancel"),
    RESTART("restart"),
    SETTING("setting"),
    DIAMOND_PAY_SETTING("diamond_pay_setting"),
    FEEDBACK("feedback"),
    DESKTOP("desktop"),
    ABOUT("about"),
    CANCEL("cancel"),
    LIVE("live"),
    GAME_COMMUNITY("game_community"),
    CLOUD_QUALITY("cloud_quality");

    public final String typeName;

    public final String getTypeName() {
        return this.typeName;
    }

    MenuItemEventType(String str) {
        this.typeName = str;
    }
}

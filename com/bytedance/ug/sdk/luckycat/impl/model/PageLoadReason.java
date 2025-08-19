package com.bytedance.ug.sdk.luckycat.impl.model;

/* loaded from: classes19.dex */
public enum PageLoadReason {
    NEW_PAGE("open_new_page"),
    PRE_LOAD("pre_load"),
    TAB_PRE_LOAD("tab_pre_load"),
    TAB_REFRESH("tab_refresh"),
    TAB_CLICK("tab_click"),
    PAGE_RELOAD("page_reload"),
    KEEP_LIVE_RETRY("keep_live_retry"),
    MANUAL_RETRY("manual_retry"),
    PLUGIN_MANUAL_RETRY("plugin_manual_retry"),
    RENDER_PROCESS_GONE("render_process_gone"),
    URL_REPLACE("url_replace"),
    BULLET_CONTAINER("bullet_container");

    public String reason;

    PageLoadReason(String str) {
        this.reason = str;
    }
}

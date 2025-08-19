package com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class ILaunchStatus {
    public static ArrayList<Status> sStatusList = new ArrayList<>();
    public static int STATUS_INIT = addStatus(0, "st_init");
    public static int STATUS_LOAD_TMA_CORE_SUCCESS = addStatus(8, "st_load_tma_core");
    public static int STATUS_LOAD_TMG_CORE_SUCCESS = addStatus(8, "st_load_tmg_core");
    public static int STATUS_LOAD_TMPLATE_HTML_SUCCESS = addStatus(10, "st_load_template_html");
    public static int STATUS_META_SUCCESS = addStatus(9, "st_meta");
    public static int STATUS_PKG_INSTALL_SUCCESS = addStatus(13, "st_pkg_install");
    public static int STATUS_LOAD_MAIN_JS_SUCCESS = addStatus(27, "st_load_main_js");
    public static int STATUS_LOAD_PAGE_FRAME_JS_SUCCESS = addStatus(28, "st_load_page_frame_js");
    public static int STATUS_LOAD_ENTRY_PAGE_SUCCESS = addStatus(3, "st_dom_ready");
    public static int STATUS_FIRST_PAGE_RENDER_SUCCESS = addStatus(2, "st_first_page_render");
    public static int STATUS_FIRST_SCREEN_PAINT = addStatus(0, "st_first_screen_paint");

    public static class StatusType {
    }

    public static Status[] statusArray() {
        return (Status[]) sStatusList.toArray(new Status[0]);
    }

    public static int addStatus(int i, String str) {
        int size = sStatusList.size();
        sStatusList.add(new Status(size, i, str));
        return size;
    }

    public static class Status {
        public final int mIdx;
        public final String mName;
        public final int mScore;

        public Status(int i, int i2, String str) {
            this.mIdx = i;
            this.mScore = i2;
            this.mName = str;
        }
    }
}

package com.bytedance.ug.sdk.luckycat.impl.browser.webview;

import com.bytedance.ug.sdk.luckycat.impl.model.ContainerType;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PageInfo {
    public PageLoadReason LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public boolean LJII;
    public ContainerType LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJJI;
    public JSONObject LJIIL;
    public boolean LJIILJJIL;
    public long LJIILL;
    public boolean LJIIZILJ;
    public boolean LJJIZ;
    public String LIZ = "";
    public String LIZIZ = "";
    public long LJIIJ = -1;
    public String LJIILIIL = "";
    public String LJIILLIIL = "init";
    public long LJIJ = -1;
    public long LJIJI = -1;
    public long LJIJJ = -1;
    public long LJIJJLI = -1;
    public long LJIL = -1;
    public long LJJ = -1;
    public long LJJI = -1;
    public long LJJIFFI = -1;
    public long LJJII = -1;
    public long LJJIII = -1;
    public long LJJIIJ = -1;
    public long LJJIIJZLJL = -1;
    public long LJJIIZ = -1;
    public long LJJIIZI = -1;
    public long LJJIJ = -1;
    public long LJJIJIIJI = -1;
    public long LJJIJIIJIL = -1;
    public long LJJIJIL = -1;
    public long LJJIJL = -1;
    public long LJJIJLIJ = -1;
    public long LJJIL = -1;
    public PAGE_LOAD_STATUS LJJJ = PAGE_LOAD_STATUS.UNKNOWN;

    public enum PAGE_LOAD_STATUS {
        UNKNOWN("unknown"),
        LOAD_TEMPLATE_READY_START("load_template_start"),
        LOAD_TEMPLATE_READY_END("load_template_end"),
        READ_TEMPLATE_START("read_template_start"),
        READ_TEMPLATE_END("read_template_end"),
        LOAD_TEMPLATE_SUCCESS("load_template_success"),
        RENDER_START("render_start"),
        LYNX_PAGE_START("lynx_page_start"),
        RENDER_END("render_end"),
        FIRST_SCREEN("first_screen"),
        PAGE_LOAD_END("page_load_end");

        public String value;

        public String getValue() {
            return this.value;
        }

        PAGE_LOAD_STATUS(String str) {
            this.value = str;
        }
    }
}

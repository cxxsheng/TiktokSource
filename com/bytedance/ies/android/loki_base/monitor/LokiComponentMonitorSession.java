package com.bytedance.ies.android.loki_base.monitor;

import X.C1519420pX7;
import X.C1553790qQY;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LokiComponentMonitorSession {
    public static final /* synthetic */ int LJJIIJZLJL = 0;
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public final CopyOnWriteArrayList<String> LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public long LJIL;
    public long LJJ;
    public String LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final Integer LJJIII;
    public final C1553790qQY LJJIIJ;

    public final void LIZJ() {
        this.LJFF = System.currentTimeMillis();
        this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "load_template_start_from_forest", this.LJJII).LIZJ();
        this.LJIIL.add("start_load_template_from_forest");
    }

    public final void LIZLLL() {
        this.LJ = System.currentTimeMillis();
        this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "load_template_start_from_gecko", this.LJJII).LIZJ();
        this.LJIIL.add("start_load_template_from_gecko");
    }

    public final void LJII() {
        System.currentTimeMillis();
        this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "start_async_create_lynx_view", this.LJJII).LIZJ();
        this.LJIIL.add("start_async_create_lynxview");
    }

    public final void LJIIIZ() {
        this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "reuse_template_bundle", this.LJJII).LIZJ();
    }

    public final void LJIIJ() {
        this.LJIIJ = System.currentTimeMillis();
        this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "start_init_lynx_view", this.LJJII).LIZJ();
    }

    public final void componentLoadStart() {
        this.LIZIZ = System.currentTimeMillis();
        this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "load_start", this.LJJII).LIZJ();
        this.LJIIL.add("start");
    }

    public final void loadTemplateStart() {
        this.LIZJ = System.currentTimeMillis();
        this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "load_template_start", this.LJJII).LIZJ();
        this.LJIIL.add("start_load_template");
    }

    public final void renderPageStart() {
        this.LJII = System.currentTimeMillis();
        this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "page_start_load", this.LJJII).LIZJ();
        this.LJIIL.add("page_start_load");
    }

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIIJJI = jCurrentTimeMillis;
        this.LJJ = jCurrentTimeMillis - this.LJIIJ;
        C1519420pX7 c1519420pX7LIZ = this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "finish_init_lynx_view", this.LJJII);
        c1519420pX7LIZ.LIZ(Long.valueOf(this.LJJ), "init_lynx_view_duration");
        c1519420pX7LIZ.LIZJ();
    }

    public final void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
        C1519420pX7 c1519420pX7LIZ = this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "load_template_fail_from_gecko", this.LJJII);
        c1519420pX7LIZ.LIZ(Long.valueOf(jCurrentTimeMillis), "load_template_duration_from_gecko_failed");
        c1519420pX7LIZ.LIZJ();
        this.LJIIL.add("fail_load_template_from_gecko");
    }

    public final void LJ() {
        this.LJIILL = System.currentTimeMillis() - this.LJFF;
        C1519420pX7 c1519420pX7LIZ = this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "load_template_success_from_forest_cdn", this.LJJII);
        c1519420pX7LIZ.LIZ(Long.valueOf(this.LJIILL), "load_template_duration_from_forest");
        c1519420pX7LIZ.LIZJ();
        this.LJJI = "cdn";
        this.LJIIL.add("success_load_template_from_forest_cdn");
    }

    public final void LJFF() {
        this.LJIILL = System.currentTimeMillis() - this.LJFF;
        C1519420pX7 c1519420pX7LIZ = this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "load_template_success_from_forest_gecko", this.LJJII);
        c1519420pX7LIZ.LIZ(Long.valueOf(this.LJIILL), "load_template_duration_from_forest");
        c1519420pX7LIZ.LIZJ();
        this.LJJI = "gecko";
        this.LJIIL.add("success_load_template_from_forest_gecko");
    }

    public final void LJI() {
        this.LJIILJJIL = System.currentTimeMillis() - this.LJ;
        C1519420pX7 c1519420pX7LIZ = this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "load_template_success_from_gecko", this.LJJII);
        c1519420pX7LIZ.LIZ(Long.valueOf(this.LJIILJJIL), "load_template_duration_from_gecko");
        c1519420pX7LIZ.LIZJ();
        this.LJJI = "gecko";
        this.LJIIL.add("success_load_template_from_gecko");
    }

    public final void loadTemplateFinish() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZLLL = jCurrentTimeMillis;
        this.LJIILIIL = jCurrentTimeMillis - this.LIZJ;
        C1519420pX7 c1519420pX7LIZ = this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "load_template_finish", this.LJJII);
        c1519420pX7LIZ.LIZ(Long.valueOf(this.LJIILIIL), "load_template_duration");
        String str = this.LJJI;
        if (str == null) {
            str = "";
        }
        c1519420pX7LIZ.LIZ(str, "source_from");
        c1519420pX7LIZ.LIZJ();
        this.LJIIL.add("template_load_finish");
    }

    public final void renderFirstScreenFinish() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIIIIZZ = jCurrentTimeMillis;
        this.LJIJ = jCurrentTimeMillis - this.LJII;
        long j = jCurrentTimeMillis - this.LIZJ;
        this.LJIJI = jCurrentTimeMillis - this.LIZIZ;
        C1519420pX7 c1519420pX7LIZ = this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "render_first_screen", this.LJJII);
        c1519420pX7LIZ.LIZ(Long.valueOf(this.LJIJ), "render_first_screen_duration");
        c1519420pX7LIZ.LIZ(Long.valueOf(this.LJIJI), "first_screen_duration");
        c1519420pX7LIZ.LIZ(Long.valueOf(j), "total_load_duration");
        Integer num = this.LJJIII;
        if (num != null && num.intValue() == 3) {
            c1519420pX7LIZ.LIZ(Long.valueOf(this.LJIIIIZZ - 0), "sheo_render_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(this.LJIJ), "sheo_load_duration");
        }
        c1519420pX7LIZ.LIZJ();
        this.LJIIL.add("render_first_screen");
    }

    public final void LJIIIIZZ(boolean z, boolean z2) {
        C1519420pX7 c1519420pX7LIZ = this.LJJIIJ.LIZ(this.LJJIII, this.LJJIFFI, "render_without_bundle", this.LJJII);
        c1519420pX7LIZ.LIZ(Boolean.valueOf(z), "is_loaded");
        c1519420pX7LIZ.LIZ(Boolean.valueOf(z2), "enable_reuse_template");
        c1519420pX7LIZ.LIZJ();
    }

    public LokiComponentMonitorSession(String componentId, String str, Integer num, C1553790qQY mobCenter) {
        Map<String, Object> map;
        Map<String, Object> map2;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(mobCenter, "mobCenter");
        this.LJJIFFI = componentId;
        this.LJJII = str;
        this.LJJIII = num;
        this.LJJIIJ = mobCenter;
        this.LJIIL = new CopyOnWriteArrayList<>();
        this.LJIILIIL = -1L;
        this.LJIILJJIL = -1L;
        this.LJIILL = -1L;
        this.LJIILLIIL = -1L;
        this.LJIIZILJ = -1L;
        this.LJIJ = -1L;
        this.LJIJI = -1L;
        this.LJIJJ = -1L;
        this.LJIJJLI = -1L;
        this.LJIL = -1L;
        this.LJJ = -1L;
        if (str != null && str.length() != 0) {
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("channel");
                String queryParameter2 = uri.getQueryParameter("bundle");
                if (queryParameter != null && (map2 = mobCenter.LIZIZ) != null) {
                    map2.put("channel", queryParameter);
                }
                if (queryParameter2 != null && (map = mobCenter.LIZIZ) != null) {
                    map.put("bundle", queryParameter2);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_base.mon.LokiComponentMonitorSession", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}

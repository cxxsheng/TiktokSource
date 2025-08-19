package com.bytedance.frameworks.baselib.network;

import X.InterfaceC1145280fnf;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class TTNetInitMetrics {
    public static volatile CopyOnWriteArrayList<InterfaceC1145280fnf> LJJJLL = new CopyOnWriteArrayList<>();
    public static final AtomicBoolean LJJJLZIJ = new AtomicBoolean(false);
    public static volatile TTNetInitMetrics LJJJZ;
    public CronetInitMode LIZ = CronetInitMode.NONE;
    public boolean LIZIZ = true;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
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
    public long LJJI;
    public long LJJIFFI;
    public long LJJII;
    public long LJJIII;
    public long LJJIIJ;
    public long LJJIIJZLJL;
    public long LJJIIZ;
    public long LJJIIZI;
    public long LJJIJ;
    public long LJJIJIIJI;
    public long LJJIJIIJIL;
    public String LJJIJIL;
    public long LJJIJL;
    public String LJJIJLIJ;
    public long LJJIL;
    public long LJJIZ;
    public long LJJJ;
    public long LJJJI;
    public long LJJJIL;
    public long LJJJJ;
    public long LJJJJI;
    public long LJJJJIZL;
    public long LJJJJJ;
    public long LJJJJJL;
    public long LJJJJL;
    public long LJJJJLI;
    public long LJJJJLL;
    public long LJJJJZ;
    public long LJJJJZI;
    public long LJJJLIIL;

    public static boolean LJFF() {
        return LJJJLZIJ.get();
    }

    public static TTNetInitMetrics LJ() {
        if (LJJJZ == null) {
            synchronized (TTNetInitMetrics.class) {
                if (LJJJZ == null) {
                    LJJJZ = new TTNetInitMetrics();
                }
            }
        }
        return LJJJZ;
    }

    public final JSONObject LIZ() throws JSONException {
        long j;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put("mode", this.LIZ.initMode);
            jSONObject.put("is_main_process", this.LIZIZ);
            jSONObject.put("net_thread_priority", this.LIZJ);
            jSONObject2.put("ttnet_start", this.LIZLLL);
            jSONObject2.put("ttnet_end", (this.LIZLLL + this.LJII) - this.LJ);
            jSONObject2.put("engine_start", (this.LIZLLL + this.LJIILIIL) - this.LJ);
            jSONObject2.put("engine_end", (this.LIZLLL + this.LJJIIZ) - this.LJ);
            jSONObject2.put("init_start", (this.LIZLLL + this.LJJIIZI) - this.LJ);
            jSONObject2.put("init_end", (this.LIZLLL + this.LJJIJ) - this.LJ);
            jSONObject2.put("preconnect_start", this.LJJIL);
            jSONObject3.put("builder_build", LIZJ(this.LJJII, this.LJJIII));
            jSONObject3.put("load_cronet", LIZJ(this.LJJIJIIJI, this.LJJIJIIJIL));
            jSONObject3.put("init_metasec", LIZJ(this.LJFF, this.LJI));
            jSONObject3.put("init_ttnet", LIZJ(this.LJ, this.LJII));
            jSONObject3.put("init_mssdk", LIZJ(this.LJJIIJ, this.LJJIIJZLJL));
            jSONObject3.put("create_engine", LIZJ(this.LJIILIIL, this.LJJIIZ));
            jSONObject3.put("init_thread", LIZJ(this.LJJIIZI, this.LJJIJ));
            jSONObject3.put("init_total", LIZJ(Math.min(this.LIZLLL, this.LJIIL) * 1000000, this.LJJJ * 1000000));
            jSONObject3.put("init_preconnect", LIZJ(this.LIZLLL, this.LJJIL));
            long j2 = this.LJJIZ;
            long j3 = this.LJJJ;
            long j4 = -1;
            if (j2 > j3) {
                j = -1;
            } else {
                j = j3 - j2;
            }
            jSONObject3.put("network_thread", j);
            long j5 = this.LJJJ;
            long j6 = this.LJJJI;
            if (j5 <= j6) {
                j4 = j6 - j5;
            }
            jSONObject3.put("exec_tasks", j4);
            jSONObject3.put("nqe_init", this.LJJJIL);
            jSONObject3.put("prefs_init", this.LJJJJ);
            jSONObject3.put("channel_init", this.LJJJJI);
            jSONObject3.put("context_build", this.LJJJJIZL);
            jSONObject3.put("tnc_config", this.LJJJJJ);
            jSONObject3.put("update_appinfo", this.LJJJJJL);
            jSONObject3.put("netlog_init", this.LJJJJL);
            jSONObject3.put("nqe_detect", this.LJJJJLI);
            jSONObject3.put("preconnect", this.LJJJJLL);
            jSONObject3.put("ssl_session", this.LJJJJZ);
            jSONObject3.put("ttnet_config", this.LJJJJZI);
            jSONObject3.put("install_cert", this.LJJJLIIL);
            jSONObject.put("ttnet_timestamp", jSONObject2);
            jSONObject.put("ttnet_duration", jSONObject3);
            jSONObject.put("ab_test", this.LJJIJLIJ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.TTNetInitMetrics", "constructTTNetInitTimingInfo", "org/json/JSONException", ProfileManager.VERSION);
        }
        Logger.debug();
        return jSONObject;
    }

    public final JSONObject LIZIZ(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("mssdk", LIZLLL(this.LJJIIJ, this.LJJIIJZLJL));
            jSONObject4.put("app_info_subset", LIZLLL(this.LJIILLIIL, this.LJIIZILJ));
            jSONObject4.put("thread_config_list", LIZLLL(this.LJIJ, this.LJIJI));
            jSONObject4.put("sla_samp_setting", LIZLLL(this.LJIL, this.LJJ));
            jSONObject4.put("build_ctx_config", LIZLLL(this.LJJI, this.LJJIFFI));
            jSONObject4.put("init_total", LIZLLL(Math.min(this.LIZLLL, this.LJIIL) * 1000000, this.LJJJ * 1000000));
            String strLIZLLL = GeckoXAdapter.INVALID_BUCKET_ID;
            if (j != -1) {
                strLIZLLL = LIZLLL(j, this.LJ);
            }
            jSONObject4.put("app_init_time", strLIZLLL);
            jSONObject3.put("cross_plfm", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("ttnet_init", LIZLLL(this.LJ, this.LJII));
            jSONObject5.put("init_stack_config", LIZLLL(this.LJIIJ, this.LJIIJJI));
            jSONObject5.put("get_stack_config", LIZLLL(this.LJIILJJIL, this.LJIILL));
            jSONObject5.put("init_cookie_mgr", LIZLLL(this.LJIIIIZZ, this.LJIIIZ));
            jSONObject5.put("pre_init_mssdk", LIZLLL(this.LJFF, this.LJI));
            jSONObject5.put("builder_build", LIZLLL(this.LJJII, this.LJJIII));
            jSONObject5.put("create_engine", LIZLLL(this.LJIILIIL, this.LJJIIZ));
            jSONObject5.put("cronet_init_thread", LIZLLL(this.LJJIIZI, this.LJJIJ));
            jSONObject5.put("cronet_load_so", LIZLLL(this.LJJIJIIJI, this.LJJIJIIJIL));
            jSONObject5.put("thread_config_callback", LIZLLL(this.LJIJJ, this.LJIJJLI));
            jSONObject3.put("android_spec", jSONObject5);
            jSONObject2.put("durations_us", jSONObject3);
            jSONObject2.put("cronet_init_mode", this.LIZ.initMode);
            jSONObject.put("ttnet_layer", jSONObject2);
            jSONObject.put("cronet_layer", new JSONObject(this.LJJIJIL));
            jSONObject.put("ab_test", this.LJJIJLIJ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.TTNetInitMetrics", "constructTTNetInitTimingInfoV2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static long LIZJ(long j, long j2) {
        if (j != 0 && j2 != 0 && j <= j2) {
            long j3 = (j2 - j) / 1000;
            if (j3 != -1) {
                return j3 / 1000;
            }
        }
        return -1L;
    }

    public static String LIZLLL(long j, long j2) {
        long j3 = -1;
        if (j != 0 && j2 != 0 && j <= j2) {
            j3 = (j2 - j) / 1000;
        }
        return String.valueOf(j3);
    }

    public static boolean LJI(Context context, List list) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        HashMap map = null;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.mobsec.metasec.ml.MSB");
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.TTNetInitMetrics", "setCallbackAddress", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.mobsec.metasec.ov.MSB");
            } catch (ClassNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.TTNetInitMetrics", "setCallbackAddress", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
        }
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
            return false;
        }
        if (list != null) {
            try {
                if (list.size() == 2) {
                    map = new HashMap();
                    map.put("http_callback", String.valueOf(list.get(0)));
                    map.put("ws_callback", String.valueOf(list.get(1)));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.TTNetInitMetrics", "setCallbackAddress", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("a", Context.class, Integer.TYPE, Map.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{context, 1, map});
        return true;
    }

    /* loaded from: classes41.dex */
    public enum CronetInitMode {
        NONE(0),
        LAZY_INIT(1),
        PRE_INIT(2),
        FORCE_INIT(3),
        DEPRECATED_API(4),
        BIZ_HTTPDNS_API(5),
        ZSTD_API(6),
        COOKIE_INIT_COMPLETE_API(7);

        public final int initMode;

        CronetInitMode(int i) {
            this.initMode = i;
        }
    }
}

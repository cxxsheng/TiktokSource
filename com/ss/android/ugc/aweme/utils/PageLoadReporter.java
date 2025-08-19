package com.ss.android.ugc.aweme.utils;

import X.C19353610gt;
import X.C19353710gu;
import X.C202455143m;
import X.InterfaceC20123613hn;
import X.RunnableC202456143n;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.utils.PageLoadReporter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class PageLoadReporter implements InterfaceC20123613hn {
    public static final C19353710gu LJJIJIL = new InterfaceC20123613hn() { // from class: X.10gu
        @Override // X.InterfaceC20123613hn
        public final void LIZ() {
        }

        @Override // X.InterfaceC20123613hn
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC20123613hn
        public final void LIZJ(Object obj, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
        }

        @Override // X.InterfaceC20123613hn
        public final void LIZLLL() {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJ(int i) {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJFF() {
        }

        @Override // X.InterfaceC20123613hn
        public final boolean LJI() {
            return false;
        }

        @Override // X.InterfaceC20123613hn
        public final void LJII(int i) {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIIIIZZ() {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIIIZ(int i) {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIIJ(int i) {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIIJJI(int i) {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIILIIL() {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIILJJIL() {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIILL(int i) {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIILLIIL() {
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIIZILJ() {
        }

        @Override // X.InterfaceC20123613hn
        public final long getStart() {
            return -1L;
        }

        @Override // X.InterfaceC20123613hn
        public final boolean isValid() {
            return false;
        }

        @Override // X.InterfaceC20123613hn
        public final void LJIIL(String key, Object obj) {
            Intrinsics.checkNotNullParameter(key, "key");
        }
    };
    public static final HashMap<String, InterfaceC20123613hn> LJJIJL = new HashMap<>();
    public final String LIZ;
    public final int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final long LJ;
    public long LJFF;
    public boolean LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public boolean LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public boolean LJJIFFI;
    public SparseIntArray LJJII;
    public long LJJIII;
    public long LJJIIJ;
    public JSONObject LJJIIJZLJL;
    public HashMap<String, Object> LJJIIZ;
    public final Lazy LJJIIZI;
    public long LJJIJ;
    public boolean LJJIJIIJI;
    public final RunnableC202456143n LJJIJIIJIL;

    @JvmStatic
    public static final void LJIJI(String str) {
        C19353610gt.LIZIZ(str);
    }

    @JvmStatic
    public static final InterfaceC20123613hn LJIJJLI(String str) {
        return C19353610gt.LIZJ(str);
    }

    @Override // X.InterfaceC20123613hn
    public final boolean isValid() {
        return true;
    }

    @Override // X.InterfaceC20123613hn
    public final long getStart() {
        return this.LJ;
    }

    @Override // X.InterfaceC20123613hn
    public final boolean LJI() {
        return LJJ(ViewCompat.MEASURED_STATE_TOO_SMALL);
    }

    public void LJIJJ() {
        LJJIJL.remove(this.LIZ);
    }

    @Override // X.InterfaceC20123613hn
    public final void LIZIZ() {
        if (this.LJJIJIIJI) {
            return;
        }
        this.LJIJI = System.currentTimeMillis();
    }

    public final Handler LJIL() {
        return (Handler) this.LJJIIZI.getValue();
    }

    @Override // X.InterfaceC20123613hn
    public final void LIZ() {
        if (!this.LJJIJIIJI && Long.MAX_VALUE == this.LJJIII) {
            this.LJJIII = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC20123613hn
    public final void LIZLLL() {
        if (this.LJJIJIIJI) {
            return;
        }
        this.LJFF = System.currentTimeMillis();
        if (LJJIFFI(16)) {
            LJJII();
        }
    }

    @Override // X.InterfaceC20123613hn
    public final void LJFF() {
        if (this.LJJIJIIJI || this.LJII > 0) {
            return;
        }
        this.LJII = System.currentTimeMillis();
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIIIIZZ() {
        if (this.LJJIJIIJI) {
            return;
        }
        this.LJJIIJ = System.currentTimeMillis();
        if (this.LJIILL && LJJIFFI(268435456)) {
            LJJII();
        }
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIIZILJ() {
        if (this.LJJIJIIJI || this.LJIILIIL > 0) {
            return;
        }
        this.LJIILIIL = System.currentTimeMillis();
    }

    public final boolean LJJI() {
        if (!this.LJI && 0 == this.LJIILJJIL && this.LJIIJ > 0) {
            return true;
        }
        return false;
    }

    public final void LJJII() {
        Runnable runnable = new Runnable() { // from class: X.143l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    try {
                        JSONObject jSONObjectLJJIII = this.a.LJJIII();
                        PageLoadReporter pageLoadReporter = this.a;
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(pageLoadReporter.LIZJ, jSONObjectLJJIII, "com.ss.android.ugc.aweme.utils.PageLoadReporter", "com.ss.android.ugc.aweme.utils.PageLoadReporter$report$reportRunnable$1", "run", "()V", "0");
                        C202455143m.LIZIZ.LIZ(pageLoadReporter.LJ, jSONObjectLJJIII);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.PageLoadReporter$report$reportRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } finally {
                    this.a.LJIJJ();
                }
            }
        };
        if (this.LJJIJ > 0) {
            this.LJJIJIIJI = true;
            LJIL().postDelayed(runnable, this.LJJIJ);
        } else {
            runnable.run();
        }
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIILIIL() {
        if (this.LJJIJIIJI || this.LJIILJJIL > 0) {
            return;
        }
        this.LJIILL = true;
        if (!this.LJI && !this.LJIIL) {
            this.LJIIL = true;
            this.LJIIIZ = System.currentTimeMillis();
            QmiHandler.removeCallbacks2(LJIL(), this.LJJIJIIJIL);
        }
        this.LJIILJJIL = System.currentTimeMillis();
        this.LJIIZILJ = System.currentTimeMillis();
        this.LJJIIJ = System.currentTimeMillis();
        if (this.LJFF == 0) {
            this.LJFF = System.currentTimeMillis();
        }
        this.LJIJJ = 0;
        if (LJJ(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)) {
            LJJII();
            C19353610gt.LIZIZ(this.LIZ);
        }
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIILJJIL() {
        if (this.LJJIJIIJI) {
            return;
        }
        if (LJJI() && !this.LJIIL) {
            this.LJIIIZ = System.currentTimeMillis();
            QmiHandler.removeCallbacks2(LJIL(), this.LJJIJIIJIL);
            this.LJIIL = true;
            if (LJJIFFI(4096)) {
                LJJII();
                return;
            }
            return;
        }
        if (this.LJIJJ <= 0 || this.LJJIFFI) {
            return;
        }
        this.LJIIZILJ = System.currentTimeMillis();
        QmiHandler.removeCallbacks2(LJIL(), this.LJJIJIIJIL);
        this.LJJIFFI = true;
        if (!LJJIFFI(1048576)) {
            return;
        }
        LJJII();
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIILLIIL() {
        if (LJJI() && !this.LJIIL) {
            this.LJIIJJI++;
            this.LJIIIZ = System.currentTimeMillis();
            QmiHandler.removeCallbacks2(LJIL(), this.LJJIJIIJIL);
            LJIL().postDelayed(this.LJJIJIIJIL, 300L);
            return;
        }
        if (this.LJIJJ <= 0 || this.LJJIFFI) {
            return;
        }
        this.LJIJJLI++;
        this.LJIIZILJ = System.currentTimeMillis();
        QmiHandler.removeCallbacks2(LJIL(), this.LJJIJIIJIL);
        LJIL().postDelayed(this.LJJIJIIJIL, 300L);
    }

    public final JSONObject LJJIII() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, this.LIZ);
        String str = this.LIZLLL;
        if (str != null && str.length() != 0) {
            jSONObject.put("sub_scene", this.LIZLLL);
        }
        jSONObject.put("mode", this.LIZIZ);
        jSONObject.put("data_count", this.LJIJJ);
        if (LJJ(16)) {
            jSONObject.put("page_load", this.LJFF - this.LJ);
        }
        boolean zLJJ = LJJ(1);
        if (LJJ(256)) {
            jSONObject.put("cache_skip", this.LJI);
            if (!this.LJI) {
                jSONObject.put("cache_count", this.LJIIJ);
                if (zLJJ) {
                    jSONObject.put("cache_data_load", this.LJIIIIZZ - this.LJ);
                }
                jSONObject.put("cache_data_load_cost", this.LJIIIIZZ - this.LJII);
                if (LJJ(4096)) {
                    jSONObject.put("cache_item_count", this.LJIIJJI);
                    if (zLJJ) {
                        jSONObject.put("cache_show", this.LJIIIZ - this.LJ);
                    }
                    jSONObject.put("cache_show_cost", this.LJIIIZ - this.LJIIIIZZ);
                }
            }
        }
        if (LJJ(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)) {
            if (zLJJ) {
                jSONObject.put("data_load", this.LJIILJJIL - this.LJ);
            }
            jSONObject.put("data_load_cost", this.LJIILJJIL - this.LJIILIIL);
        }
        if (LJJ(1048576)) {
            jSONObject.put("item_count", this.LJIJJLI);
            if (zLJJ) {
                jSONObject.put("finish_show", RangesKt___RangesKt.coerceAtLeast(this.LJIIZILJ - this.LJ, 0L));
            }
            jSONObject.put("data_show_cost", RangesKt___RangesKt.coerceAtLeast(this.LJIIZILJ - this.LJIILJJIL, 0L));
        }
        if (LJJ(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
            jSONObject.put("image_limit", this.LJIL);
            jSONObject.put("image_count", this.LJJI);
            if (zLJJ) {
                jSONObject.put("image_load", this.LJIJ - this.LJ);
            }
            jSONObject.put("image_load_cost", this.LJIJ - this.LJIILLIIL);
        }
        if (LJJ(268435456)) {
            if (zLJJ) {
                jSONObject.put("first_render", this.LJJIIJ - this.LJ);
                long j = this.LJJIII;
                if (Long.MAX_VALUE != j) {
                    long j2 = j - this.LJ;
                    if (j2 > 0) {
                        LIZJ(Long.valueOf(j2), "page_select_cost");
                    }
                }
            }
            LIZJ(Long.valueOf(this.LJIJI - this.LJIIZILJ), "finish_show_to_prepare");
            LIZJ(Long.valueOf(this.LJJIIJ - this.LJIJI), "prepare_to_first_render");
            jSONObject.put("first_render_cost", this.LJJIIJ - this.LJIIZILJ);
        }
        JSONObject jSONObject2 = this.LJJIIJZLJL;
        if (jSONObject2 != null) {
            jSONObject.put("virtual_properties", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        HashMap<String, Object> map = this.LJJIIZ;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    @Override // X.InterfaceC20123613hn
    public final void LJ(int i) {
        if (this.LJJIJIIJI) {
            return;
        }
        LJIJ(i, false);
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIIJ(int i) {
        if (this.LJJIJIIJI) {
            return;
        }
        LJIJ(i, true);
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIIJJI(int i) {
        if (this.LJJIJIIJI) {
            return;
        }
        LJIJ(i, false);
    }

    public final boolean LJJ(int i) {
        if ((i & this.LIZIZ) != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJJIFFI(int i) {
        if ((this.LIZIZ ^ i) < i) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIIIZ(int i) {
        if (!this.LJJIJIIJI && i > 0 && this.LJIJJ <= 0 && this.LJIIIIZZ <= 0) {
            this.LJI = false;
            this.LJIIIIZZ = System.currentTimeMillis();
            this.LJIIJ = i;
            if (LJJIFFI(256)) {
                LJJII();
            }
        }
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIILL(int i) {
        if (this.LJJIJIIJI) {
            return;
        }
        if (i <= 0) {
            C19353610gt.LIZIZ(this.LIZ);
            return;
        }
        this.LJIILLIIL = System.currentTimeMillis();
        this.LJIJJ = i;
        if (i > 6) {
            i = 6;
        }
        this.LJIL = i;
        this.LJJII = new SparseIntArray(6);
    }

    @Override // X.InterfaceC20123613hn
    public final void LJII(int i) {
        if (this.LJJIJIIJI || this.LJIILJJIL > 0) {
            return;
        }
        this.LJIILL = true;
        if (!this.LJI && !this.LJIIL) {
            this.LJIIL = true;
            this.LJIIIZ = System.currentTimeMillis();
            QmiHandler.removeCallbacks2(LJIL(), this.LJJIJIIJIL);
        }
        this.LJIILJJIL = System.currentTimeMillis();
        this.LJIJJ = i;
        if (i <= 0) {
            C202455143m.LIZIZ.LIZIZ(this.LIZ);
            C19353610gt.LIZIZ(this.LIZ);
        } else if (LJJIFFI(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)) {
            LJJII();
        }
    }

    @Override // X.InterfaceC20123613hn
    public final void LIZJ(Object obj, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LJJIIJZLJL == null) {
            this.LJJIIJZLJL = new JSONObject();
        }
        JSONObject jSONObject = this.LJJIIJZLJL;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("virtualProperty");
            jSONObject = null;
        }
        jSONObject.put(key, obj);
    }

    @Override // X.InterfaceC20123613hn
    public final void LJIIL(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LJJIIZ == null) {
            this.LJJIIZ = new HashMap<>();
        }
        HashMap<String, Object> map = this.LJJIIZ;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraInfo");
            map = null;
        }
        map.put(key, obj);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.143n] */
    public PageLoadReporter(String scene, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = i;
        this.LIZJ = "prf_page_load_monitor_xyz";
        this.LJ = System.currentTimeMillis();
        this.LJI = true;
        this.LJJIII = Long.MAX_VALUE;
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy((PageLoadReporter$uiHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.utils.PageLoadReporter$uiHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PageLoadReporter$uiHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJJIJIIJIL = new Runnable() { // from class: X.143n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJJI()) {
                    PageLoadReporter pageLoadReporter = this.a;
                    pageLoadReporter.LJIIL = true;
                    if (pageLoadReporter.LJJIFFI(4096)) {
                        this.a.LJJII();
                        return;
                    }
                    return;
                }
                PageLoadReporter pageLoadReporter2 = this.a;
                pageLoadReporter2.LJJIFFI = true;
                if (!pageLoadReporter2.LJJIFFI(1048576)) {
                    return;
                }
                this.a.LJJII();
            }
        };
    }

    public final void LJIJ(int i, boolean z) {
        int i2 = this.LJIL;
        if (i2 > 0 && i < i2) {
            SparseIntArray sparseIntArray = this.LJJII;
            if (sparseIntArray == null) {
                C19353610gt.LIZIZ(this.LIZ);
                return;
            }
            if (sparseIntArray.indexOfKey(i) >= 0) {
                return;
            }
            if (z) {
                this.LJJI++;
            }
            sparseIntArray.put(i, 1);
            int i3 = this.LJJ + 1;
            this.LJJ = i3;
            if (i3 >= this.LJIL) {
                this.LJIJ = System.currentTimeMillis();
                if (LJJIFFI(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
                    LJJII();
                }
            }
        }
    }
}

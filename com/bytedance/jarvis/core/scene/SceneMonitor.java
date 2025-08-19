package com.bytedance.jarvis.core.scene;

import X.C1094810eUG;
import X.C1260320inD;
import X.C1260530inY;
import X.C1260700inp;
import X.C440490H8y;
import Y.ARunnableS160S0200000_27;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.jarvis.base.monitor.SceneMonitorConfig;
import com.bytedance.jarvis.core.scene.SceneMonitor;
import com.bytedance.jarvis.trace.binder.BinderMonitor;
import com.bytedance.jarvis.trace.lock.LockMonitor;
import com.bytedance.jarvis.trace.message.MessageMonitor;
import com.bytedance.jarvis.trace.stack.SamplingMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public abstract class SceneMonitor {
    public boolean a;
    public final List<String> b;
    public final C1260700inp c;
    public volatile boolean d;
    public volatile SceneMonitorConfig e;
    public long f;

    public abstract List<String> LIZIZ();

    public abstract int LIZLLL();

    public int LJ() {
        return LivePhotoEditExperiments.DEFAULT;
    }

    public JSONObject LJII(String str) {
        return null;
    }

    public void LJIIIIZZ() {
    }

    public boolean LJIIL() {
        return false;
    }

    public SceneMonitorConfig LJFF() {
        return this.e;
    }

    public String LIZJ() {
        return C1260320inD.LIZIZ();
    }

    public final void LIZ() {
        if (!this.d || LJIIL()) {
            return;
        }
        LJIIIZ();
    }

    public SceneMonitor() {
        Math.max(LJ(), LivePhotoEditExperiments.DEFAULT);
        this.b = LIZIZ();
        this.c = new C1260700inp();
    }

    public void LJIIIZ() {
        final int iLIZLLL = LIZLLL();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.f = jCurrentTimeMillis;
        C440490H8y.LIZ().post(new Runnable() { // from class: X.0ino
            @Override // java.lang.Runnable
            public final void run() {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                SceneMonitor sceneMonitor = this.a;
                int i = iLIZLLL;
                long j = jCurrentTimeMillis;
                String strLIZJ = sceneMonitor.LIZJ();
                if (strLIZJ != null) {
                    for (String str : sceneMonitor.b) {
                        JSONObject jSONObjectLJIIJ = sceneMonitor.LJIIJ(i, j, str);
                        if (jSONObjectLJIIJ != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIJ);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        }
                        if ("cprf_jarvis_binder".equals(str) && sceneMonitor.c.LIZ != null) {
                            BinderMonitor.INSTANCE.flush(strLIZJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } else if ("cprf_jarvis_lock".equals(str) && sceneMonitor.c.LIZIZ != null) {
                            LockMonitor.INSTANCE.flush(strLIZJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } else if ("cprf_jarvis_main_looper_message".equals(str)) {
                            MessageMonitor.INSTANCE.flush(strLIZJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } else if ("cprf_jarvis_sampling".equals(str)) {
                            SamplingMonitor.INSTANCE.flush(strLIZJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                    }
                    sceneMonitor.LJIIJJI(j, strLIZJ);
                }
            }
        });
    }

    public boolean LJI() {
        int iNextInt = new Random().nextInt(1000);
        if (LJFF() != null && ((int) (LJFF().getSamplingRate() * 1000.0d)) > iNextInt) {
            return true;
        }
        return false;
    }

    public void LJIILIIL() {
        for (String str : this.b) {
            if ("cprf_jarvis_binder".equals(str)) {
                this.c.LIZ = BinderMonitor.INSTANCE.mark();
            } else if ("cprf_jarvis_lock".equals(str)) {
                this.c.LIZIZ = LockMonitor.INSTANCE.mark();
            } else if ("cprf_jarvis_main_looper_message".equals(str)) {
                this.c.LIZJ = MessageMonitor.INSTANCE.mark();
            } else if ("cprf_jarvis_sampling".equals(str)) {
                this.c.LIZLLL = SamplingMonitor.INSTANCE.mark();
            }
        }
    }

    public final void LJIILL() {
        int iLIZLLL;
        new C1260530inY();
        this.d = LJI();
        if (!this.d || LJIIL() || (iLIZLLL = LIZLLL()) <= 0) {
            return;
        }
        C1094810eUG c1094810eUGLIZ = C1094810eUG.LIZ();
        synchronized (c1094810eUGLIZ) {
            if (((ArrayList) c1094810eUGLIZ.LIZ).contains(Integer.valueOf(iLIZLLL))) {
                String.format("scene %s has been registered!", Integer.valueOf(iLIZLLL));
                return;
            }
            ((ArrayList) c1094810eUGLIZ.LIZ).add(Integer.valueOf(iLIZLLL));
            if (!this.a) {
                this.a = true;
                LJIIIIZZ();
            }
            LJIILIIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append(" start");
            StringBuilderCache.release(sb);
            SystemClock.uptimeMillis();
        }
    }

    public final void LJIILLIIL() {
        int iLIZLLL;
        if (!this.d || LJIIL() || (iLIZLLL = LIZLLL()) <= 0) {
            return;
        }
        C1094810eUG c1094810eUGLIZ = C1094810eUG.LIZ();
        synchronized (c1094810eUGLIZ) {
            int iIndexOf = ((ArrayList) c1094810eUGLIZ.LIZ).indexOf(Integer.valueOf(iLIZLLL));
            if (iIndexOf == -1) {
                String.format("scene %s has not been registered!", Integer.valueOf(iLIZLLL));
            } else {
                ((ArrayList) c1094810eUGLIZ.LIZ).remove(iIndexOf);
                LJIILJJIL();
            }
        }
    }

    public void LJIILJJIL() {
        LIZLLL();
        this.f = System.currentTimeMillis();
        C1260700inp c1260700inp = new C1260700inp();
        for (String str : this.b) {
            if ("cprf_jarvis_binder".equals(str) && this.c.LIZ != null) {
                c1260700inp.LIZ = BinderMonitor.INSTANCE.mark();
            } else if ("cprf_jarvis_lock".equals(str) && this.c.LIZIZ != null) {
                c1260700inp.LIZIZ = LockMonitor.INSTANCE.mark();
            } else if ("cprf_jarvis_main_looper_message".equals(str) && this.c.LIZJ != null) {
                c1260700inp.LIZJ = MessageMonitor.INSTANCE.mark();
            } else if ("cprf_jarvis_sampling".equals(str) && this.c.LIZLLL != null) {
                c1260700inp.LIZLLL = SamplingMonitor.INSTANCE.mark();
            }
        }
        C440490H8y.LIZ().post(new ARunnableS160S0200000_27(this, c1260700inp, 32));
    }

    public void LJIIJJI(long j, String str) {
        C1260320inD.LIZLLL(LIZLLL(), j, str);
    }

    public JSONObject LJIIJ(int i, long j, String str) {
        return C1260320inD.LIZ(i, j, null);
    }
}

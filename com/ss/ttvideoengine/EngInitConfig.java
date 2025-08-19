package com.ss.ttvideoengine;

import X.AbstractC469300ILt;
import X.C0IMO;
import X.C0IMU;
import X.C469280ILr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class EngInitConfig {
    public C0IMU LIZ;
    public final EngInitConfig LIZIZ;
    public final Map<Integer, Integer> LIZJ;
    public boolean LIZLLL;

    public static boolean LIZJ(int i) {
        return i >= 42000 && i < 50000;
    }

    public final void LIZ() {
        this.LIZLLL = true;
    }

    public final void LIZLLL() {
        C0IMU c0imu = this.LIZ;
        if (c0imu != null) {
            c0imu.LIZ();
        }
    }

    static {
        if (PlayerSettingCenter.getDeleteReflectionInCC()) {
            C0IMU.LIZJ = new C0IMO() { // from class: X.0ILu
            };
        }
    }

    public EngInitConfig(C469280ILr c469280ILr) {
        if (c469280ILr != null) {
            c469280ILr.LIZLLL = true;
        }
        this.LIZIZ = c469280ILr;
        this.LIZJ = new ConcurrentHashMap();
    }

    public final int LIZIZ(int i, int i2) {
        AbstractC469300ILt abstractC469300ILt;
        if (LIZJ(i)) {
            C0IMU c0imu = this.LIZ;
            if (c0imu != null && (abstractC469300ILt = c0imu.LIZ) != null) {
                return abstractC469300ILt.LIZ(i, i2);
            }
            return i2;
        }
        Integer num = (Integer) ((ConcurrentHashMap) this.LIZJ).get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        EngInitConfig engInitConfig = this.LIZIZ;
        if (engInitConfig != null) {
            return engInitConfig.LIZIZ(i, i2);
        }
        return i2;
    }

    public final void LJ(int i, int i2) {
        if (!this.LIZLLL) {
            if (LIZJ(i)) {
                C0IMU c0imu = this.LIZ;
                if (c0imu != null) {
                    c0imu.LIZIZ(i, i2);
                    return;
                }
                return;
            }
            ((ConcurrentHashMap) this.LIZJ).put(Integer.valueOf(i), Integer.valueOf(i2));
            return;
        }
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cc2c ignored when committed k:");
        sb.append(i);
        sb.append(" v:");
        sb.append(i2);
        TTVideoEngineLog.i("EngInitConfig", StringBuilderCache.release(sb));
    }
}

package com.ss.android.ugc.quota;

import X.C1IEL;
import X.C1IEM;
import X.C1IEN;
import X.C1IEQ;
import X.C1IES;
import X.C2372521HnL;
import android.app.Application;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.launcher.config.impl.BDNetworkTagConfigImpl;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.quota.IBDNetworkTagConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes49.dex */
public class BDNetworkTagManager {
    public static volatile BDNetworkTagManager LJI;
    public static final Pair<String, String> LJII = new Pair<>("x-tt-request-tag", "");
    public boolean LIZLLL;
    public final C1IEN LIZ = new C2372521HnL<Application>() { // from class: X.1IEN
        @Override // X.C2372521HnL
        public final Application LIZIZ() {
            IBDNetworkTagConfig bDNetworkTagConfigImpl;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBDNetworkTagConfig.class, false);
            if (serviceFromMap != null) {
                bDNetworkTagConfigImpl = (IBDNetworkTagConfig) serviceFromMap;
            } else {
                bDNetworkTagConfigImpl = new BDNetworkTagConfigImpl();
            }
            return bDNetworkTagConfigImpl.getApplication();
        }
    };
    public final C1IEL LIZIZ = new C2372521HnL<C1IEQ>() { // from class: X.1IEL
        @Override // X.C2372521HnL
        public final C1IEQ LIZIZ() {
            IBDNetworkTagConfig bDNetworkTagConfigImpl;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBDNetworkTagConfig.class, false);
            if (serviceFromMap != null) {
                bDNetworkTagConfigImpl = (IBDNetworkTagConfig) serviceFromMap;
            } else {
                bDNetworkTagConfigImpl = new BDNetworkTagConfigImpl();
            }
            C1IEQ c1ieqLIZ = bDNetworkTagConfigImpl.LIZ();
            if (c1ieqLIZ != null) {
                this.LIZJ.LJ.set(c1ieqLIZ.enable());
                this.LIZJ.LIZLLL = c1ieqLIZ.LIZIZ();
            }
            return c1ieqLIZ;
        }
    };
    public final C1IEM LIZJ = new C2372521HnL<C1IES>() { // from class: X.1IEM
        @Override // X.C2372521HnL
        public final C1IES LIZIZ() {
            if (LIZ() != null) {
                LIZ().LIZJ();
                return new C1IES() { // from class: X.1IER
                    @Override // X.C1IES
                    public final int LIZ() {
                        return WarmBootLogger.LJ;
                    }
                };
            }
            return new C1IEP(LIZ());
        }
    };
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public int LJFF = -999;

    public static BDNetworkTagManager getInstance() {
        if (LJI == null) {
            synchronized (BDNetworkTagManager.class) {
                if (LJI == null) {
                    LJI = new BDNetworkTagManager();
                }
            }
        }
        return LJI;
    }

    public final boolean LIZ() {
        if (LIZ() != null && this.LJ.get()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(int i) {
        if (!LIZ()) {
            return;
        }
        this.LJFF = i;
        if (LIZ() != null) {
            LIZ().LIZ(i);
        }
    }

    public Pair<String, String> buildBDNetworkTag(IBDNetworkTagContextProvider iBDNetworkTagContextProvider) {
        if (!LIZ()) {
            return LJII;
        }
        if (iBDNetworkTagContextProvider == null) {
            return LJII;
        }
        int iLIZ = LIZ().LIZ();
        if (this.LJFF != iLIZ) {
            LIZIZ(iLIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("t=");
        sb.append(iBDNetworkTagContextProvider.triggerType());
        sb.append(";n=");
        sb.append(iBDNetworkTagContextProvider.markAsNewUser() ? 1 : 0);
        return new Pair<>("x-tt-request-tag", StringBuilderCache.release(sb));
    }
}

package com.ss.android.ugc.aweme.power.powersave;

import X.AbstractC20036713Le;
import X.C0UGK;
import X.C1290030jZ8;
import X.C13LX;
import X.C1757570vjE;
import X.C20037113Li;
import X.C20037613Ln;
import X.HandlerC20037713Lo;
import X.InterfaceC20165613oZ;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.watson.assist.utils.DebugLog;
import com.douyin.janna.Janna;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLowPowerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes36.dex */
public final class PowerSavingMode {
    public static PowerSavingMode LJIIJJI;
    public static final CopyOnWriteArrayList<C0UGK> LJIIL = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<Object> LJIILIIL = new CopyOnWriteArrayList<>();
    public static int LJIILJJIL = 0;
    public static String LJIILL = "";
    public static boolean LJIILLIIL = false;
    public static boolean LJIIZILJ = false;
    public final int LIZ;
    public final int LIZIZ;
    public C1757570vjE LIZJ;
    public C1757570vjE LIZLLL;
    public HandlerC20037713Lo LJ;
    public final float LJFF;
    public long LJI;
    public final List<AbstractC20036713Le> LJII;
    public C20037613Ln LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public class OemPowerSaveTrigger extends AbstractC20036713Le {
        @Override // X.AbstractC20036713Le
        public final String LIZIZ() {
            return "oem";
        }

        @Override // X.AbstractC20036713Le
        public final int LIZ() {
            return this.LIZ;
        }

        public OemPowerSaveTrigger() {
            if (C13LX.LIZJ() != 0) {
                Janna janna = C1290030jZ8.LIZ;
                if (janna != null && !janna.LIZ) {
                    janna.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
                }
                ArrayList<Integer> arrayList = new ArrayList<Integer>() { // from class: com.ss.android.ugc.aweme.power.powersave.PowerSavingMode.OemPowerSaveTrigger.1
                    {
                        add(11);
                    }
                };
                if (janna != null) {
                    janna.LIZLLL(new InterfaceC20165613oZ() { // from class: X.13Lh
                        @Override // X.InterfaceC20165613oZ
                        public void onEvent(C20037413Ll c20037413Ll) {
                            Bundle bundle;
                            boolean z;
                            if (c20037413Ll != null && c20037413Ll.LIZ == 11 && (bundle = c20037413Ll.LIZIZ) != null) {
                                int i = 0;
                                int i2 = bundle.getInt("open", 0);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onEvent changed:");
                                sb.append(c20037413Ll.LIZ);
                                sb.append(",open:");
                                sb.append(i2);
                                sb.append(",oemPolicy:");
                                sb.append(C13LX.LIZJ());
                                DebugLog.LIZLLL("POWER_SAVE", StringBuilderCache.release(sb));
                                PowerSavingMode powerSavingMode = PowerSavingMode.this;
                                if (i2 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                powerSavingMode.LJIIIZ = z;
                                C1757560vjD.LIZ().LIZLLL(8);
                                C20037113Li c20037113LiLIZIZ = C20037113Li.LIZIZ();
                                boolean z2 = PowerSavingMode.this.LJIIIZ;
                                if (c20037113LiLIZIZ.LIZLLL != z2) {
                                    c20037113LiLIZIZ.LIZLLL = z2;
                                    c20037113LiLIZIZ.LIZJ();
                                    IFeedAdLowPowerService iFeedAdLowPowerServiceLIZJ = FeedAdLowPowerServiceImpl.LIZJ();
                                    if (iFeedAdLowPowerServiceLIZJ != null) {
                                        iFeedAdLowPowerServiceLIZJ.LIZ(c20037113LiLIZIZ.LIZ);
                                    }
                                    c20037113LiLIZIZ.LIZLLL();
                                }
                                if (C13LX.LIZJ() == 1) {
                                    PowerSavingMode.OemPowerSaveTrigger oemPowerSaveTrigger = this.LIZ;
                                    if (i2 == 1) {
                                        i = 1;
                                    }
                                    oemPowerSaveTrigger.LIZ = i;
                                    PowerSavingMode.this.LJFF();
                                }
                            }
                        }
                    }, arrayList);
                }
            }
        }
    }

    public static PowerSavingMode LIZ() {
        if (LJIIJJI == null) {
            synchronized (PowerSavingMode.class) {
                if (LJIIJJI == null) {
                    LJIIJJI = new PowerSavingMode();
                }
            }
        }
        return LJIIJJI;
    }

    public final void LIZLLL() {
        HandlerC20037713Lo handlerC20037713Lo = this.LJ;
        if (handlerC20037713Lo == null) {
            return;
        }
        if (QmiHandler.hasMessages2(handlerC20037713Lo, 1)) {
            QmiHandler.removeMessages2(this.LJ, 1);
        }
        sendEmptyMessageDelayed(1, 0L);
    }

    public final void LJFF() {
        HandlerC20037713Lo handlerC20037713Lo = this.LJ;
        if (handlerC20037713Lo != null && LJIIZILJ) {
            QmiHandler.removeMessages2(handlerC20037713Lo, 2);
            sendEmptyMessageDelayed(2, 0L);
        }
    }

    public PowerSavingMode() {
        if (C13LX.LIZ == null) {
            C13LX.LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_power_mode", 31744, 3));
        }
        int iIntValue = C13LX.LIZ.intValue();
        this.LIZ = iIntValue;
        if (C13LX.LIZIZ == null) {
            C13LX.LIZIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_power_mode_always_on", 31744, 0));
        }
        this.LIZIZ = C13LX.LIZIZ.intValue();
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJFF = -1.0f;
        this.LJI = -1L;
        this.LJII = new ArrayList();
        this.LJIIIIZZ = null;
        this.LJIIIZ = false;
        this.LJIIJ = false;
        if (iIntValue != 0) {
            LJ(C20037113Li.LIZIZ());
            LJIILIIL.add(C20037113Li.LIZIZ());
        }
    }

    public final void LIZIZ() {
        boolean z;
        boolean z2;
        if (this.LIZ != 0) {
            String strLIZIZ = "";
            Iterator it = ((ArrayList) this.LJII).iterator();
            int i = 0;
            while (it.hasNext()) {
                AbstractC20036713Le abstractC20036713Le = (AbstractC20036713Le) it.next();
                int iLIZ = abstractC20036713Le.LIZ();
                if (iLIZ > i) {
                    strLIZIZ = abstractC20036713Le.LIZIZ();
                    i = iLIZ;
                }
            }
            if (i > 0 && LJIILJJIL == 0) {
                z = true;
            } else {
                z = false;
            }
            if (LJIILJJIL > 0 && i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                this.LJI = -1L;
            } else if (z2 && this.LJI == -1) {
                this.LJI = SystemClock.elapsedRealtime();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get new power mode level:");
            sb.append(i);
            sb.append(", now level:");
            sb.append(LJIILJJIL);
            sb.append(",start:");
            sb.append(z);
            sb.append(", end:");
            sb.append(z2);
            sb.append(",reason:");
            sb.append(strLIZIZ);
            DebugLog.LIZLLL("POWER_SAVE", StringBuilderCache.release(sb));
            int iLIZ2 = this.LJIIIIZZ.LIZ();
            if (z2 && iLIZ2 > 0) {
                this.LJIIIIZZ.getClass();
                strLIZIZ = "session";
                i = iLIZ2;
            }
            int i2 = LJIILJJIL;
            if (i > i2) {
                synchronized (PowerSavingMode.class) {
                    if (i <= LJIILJJIL) {
                        return;
                    }
                    LJIILJJIL = i;
                    LJIILL = strLIZIZ;
                    Iterator<C0UGK> it2 = LJIIL.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZ(i);
                    }
                    if (i >= 1) {
                        if (this.LIZJ == null) {
                            this.LIZJ = new C1757570vjE(0, C13LX.LIZIZ());
                        }
                        this.LIZJ.LIZ(true);
                        if (i >= 2) {
                            if (this.LIZLLL == null) {
                                this.LIZLLL = new C1757570vjE(5, C13LX.LIZLLL());
                            }
                            this.LIZLLL.LIZ(true);
                        }
                    }
                    return;
                }
            }
            if (i < i2) {
                LIZJ(i, strLIZIZ);
            } else {
                if (strLIZIZ.equals(LJIILL) || i <= 0) {
                    return;
                }
                LJIILL = strLIZIZ;
            }
        }
    }

    public static void LJ(C0UGK c0ugk) {
        if (c0ugk == null) {
            return;
        }
        CopyOnWriteArrayList<C0UGK> copyOnWriteArrayList = LJIIL;
        if (!copyOnWriteArrayList.contains(c0ugk)) {
            copyOnWriteArrayList.add(c0ugk);
            if (LJIILLIIL) {
                c0ugk.LIZ(LJIILJJIL);
            }
        }
    }

    public final void LIZJ(int i, String str) {
        synchronized (PowerSavingMode.class) {
            if (i >= LJIILJJIL) {
                return;
            }
            LJIILJJIL = i;
            LJIILL = str;
            Iterator<C0UGK> it = LJIIL.iterator();
            while (it.hasNext()) {
                it.next().LIZ(i);
            }
            if (i <= 1) {
                C1757570vjE c1757570vjE = this.LIZLLL;
                if (c1757570vjE != null) {
                    c1757570vjE.LIZ(false);
                }
                if (i <= 0) {
                    LJIILL = "";
                    C1757570vjE c1757570vjE2 = this.LIZJ;
                    if (c1757570vjE2 != null) {
                        c1757570vjE2.LIZ(false);
                    }
                }
            }
        }
    }
}

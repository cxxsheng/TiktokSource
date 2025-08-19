package com.ss.android.ugc.aweme.power.sleep;

import O.O;
import X.C1281950jM6;
import X.C1289540jYL;
import X.C20014513Cq;
import X.C20152713mU;
import X.C20152813mV;
import X.C20152913mW;
import X.C20154213mj;
import X.HandlerC20153013mX;
import X.InterfaceC1303040ju7;
import X.InterfaceC20154813mp;
import X.InterfaceC773600UGd;
import Y.ARunnableS376S0100000_40;
import android.app.Activity;
import android.provider.Settings;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SleepMode implements InterfaceC1303040ju7, InterfaceC20154813mp, InterfaceC773600UGd {
    public static volatile SleepMode B;
    public static boolean C;
    public boolean A;
    public Date b;
    public Date c;
    public float h;
    public boolean j;
    public HandlerC20153013mX k;
    public C20152913mW l;

    /* renamed from: m, reason: collision with root package name */
    public C20014513Cq f11777m;
    public SleepModeAppLog n;
    public C20152813mV o;
    public int p;
    public long q;
    public boolean r;
    public boolean w;
    public boolean z;
    public String a = "";
    public long d = -1;
    public long e = -1;
    public int f = -1;
    public int g = -1;
    public int i = -1;
    public int s = -1;

    /* renamed from: t, reason: collision with root package name */
    public long f11778t = -1;
    public long u = -1;
    public boolean v = true;
    public long x = -1;
    public long y = -1;

    @Override // X.InterfaceC20154813mp
    public final void LIZ(C20154213mj c20154213mj) {
    }

    @Override // X.InterfaceC20154813mp
    public final void LIZJ(boolean z) {
    }

    public static SleepMode LJFF() {
        if (B == null) {
            synchronized (SleepMode.class) {
                if (B == null) {
                    B = new SleepMode();
                }
            }
        }
        return B;
    }

    public final void LJIIJJI() {
        ALog.d("POWER_SleepMode", "trySleepMode");
        HandlerC20153013mX handlerC20153013mX = this.k;
        if (handlerC20153013mX != null) {
            if (QmiHandler.hasMessages2(handlerC20153013mX, 3)) {
                QmiHandler.removeMessages2(this.k, 3);
            }
            sendEmptyMessageDelayed(3, PageSessionHandleDelay.DEFAULT);
        }
    }

    public final void LJIIJ() {
        if (this.p > 0) {
            long j = this.q;
            if (j > 0 && LJI(j) != 0) {
                this.p = 0;
                this.q = 0L;
                LJIIL();
                ALog.i("POWER_SleepMode", "sleep mode last acted not in this period ,just clear");
            }
        }
    }

    public final void LJIIL() {
        Keva repo = Keva.getRepo("sleep_mode");
        if (repo != null) {
            repo.storeInt("action_count", this.p);
            repo.storeLong("action_time", this.q);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("write history cnt:");
            sb.append(this.p);
            sb.append(",time:");
            sb.append(this.q);
            ALog.i("POWER_SleepMode", StringBuilderCache.release(sb));
        }
    }

    public final boolean LJIIIIZZ() {
        if (!this.r) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iLJI = LJI(jCurrentTimeMillis);
            if (iLJI == 0) {
                this.r = true;
                ALog.i("POWER_SleepMode", "now in sleep time range");
                C20152813mV c20152813mV = this.o;
                if (c20152813mV != null) {
                    ALog.d("POWER_SleepMode", "enterSleepModeRange");
                    c20152813mV.LIZ = true;
                    SleepMode sleepMode = c20152813mV.LJII;
                    if (sleepMode.p >= sleepMode.f) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("not do action when enter sleep mode, already action count:");
                        sb.append(c20152813mV.LJII.p);
                        sb.append(", limitCnt:");
                        sb.append(c20152813mV.LJII.f);
                        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb));
                        c20152813mV.LJFF = true;
                    } else {
                        c20152813mV.LJFF = false;
                        c20152813mV.LIZJ(jCurrentTimeMillis);
                        c20152813mV.LIZ();
                    }
                }
                if (QmiHandler.hasMessages2(this.k, 1)) {
                    QmiHandler.removeMessages2(this.k, 1);
                }
                if (this.e - jCurrentTimeMillis >= 0) {
                    if (QmiHandler.hasMessages2(this.k, 2)) {
                        QmiHandler.removeMessages2(this.k, 2);
                    }
                    sendEmptyMessageDelayed(2, this.e - jCurrentTimeMillis);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("in sleep time range, set new check end delay time:");
                    sb2.append(this.e - jCurrentTimeMillis);
                    ALog.d("POWER_SleepMode", StringBuilderCache.release(sb2));
                }
                return true;
            }
            if (this.k != null && iLJI != -2) {
                if (iLJI == 1) {
                    LJ(this.b, this.c);
                    LJIIJ();
                    ALog.d("POWER_SleepMode", "try start，now beyond sleep time range，adjust");
                }
                if (this.d - jCurrentTimeMillis >= 0) {
                    if (QmiHandler.hasMessages2(this.k, 1)) {
                        QmiHandler.removeMessages2(this.k, 1);
                    }
                    sendEmptyMessageDelayed(1, this.d - jCurrentTimeMillis);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("not in sleep time range, set new check start delay time:");
                    sb3.append(this.d - jCurrentTimeMillis);
                    ALog.d("POWER_SleepMode", StringBuilderCache.release(sb3));
                }
            }
        }
        return false;
    }

    public final boolean LJIIIZ() {
        if (!this.r) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iLJI = LJI(jCurrentTimeMillis);
        if (iLJI != 1 && iLJI != -1 && iLJI != -2) {
            HandlerC20153013mX handlerC20153013mX = this.k;
            if (handlerC20153013mX != null && this.e - jCurrentTimeMillis >= 0) {
                if (QmiHandler.hasMessages2(handlerC20153013mX, 2)) {
                    QmiHandler.removeMessages2(this.k, 2);
                }
                sendEmptyMessageDelayed(2, this.e - jCurrentTimeMillis);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("in sleep time range, set new check end delay time:");
                sb.append(this.e - jCurrentTimeMillis);
                ALog.d("POWER_SleepMode", StringBuilderCache.release(sb));
            }
            return false;
        }
        this.r = false;
        ALog.i("POWER_SleepMode", "now out sleep time range");
        C20152813mV c20152813mV = this.o;
        if (c20152813mV != null) {
            ALog.d("POWER_SleepMode", "exitSleepModeRange");
            c20152813mV.LIZ = false;
            c20152813mV.LJFF = false;
            c20152813mV.LIZ();
            c20152813mV.LIZIZ();
        }
        LJ(this.b, this.c);
        LJIIJ();
        if (QmiHandler.hasMessages2(this.k, 2)) {
            QmiHandler.removeMessages2(this.k, 2);
        }
        if (this.d - jCurrentTimeMillis >= 0) {
            if (QmiHandler.hasMessages2(this.k, 1)) {
                QmiHandler.removeMessages2(this.k, 1);
            }
            sendEmptyMessageDelayed(1, this.d - jCurrentTimeMillis);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not in sleep time range, set new check start delay time:");
            sb2.append(this.d - jCurrentTimeMillis);
            ALog.d("POWER_SleepMode", StringBuilderCache.release(sb2));
        }
        return true;
    }

    public class SleepModeAppLog {
        public final HashMap<Integer, String> LIZ = new HashMap<Integer, String>() { // from class: com.ss.android.ugc.aweme.power.sleep.SleepMode.SleepModeAppLog.1
            {
                put(0, "enter_sleep_mode");
                put(1, "touch_resume_bright_after_bright_low");
                put(2, "screen_off_because_sleep_mode");
                put(3, "screen_on_after_sleep_mode_screen_off");
                put(4, "screen_off_normal");
                put(5, "screen_on_background");
            }
        };

        public SleepModeAppLog() {
        }

        public final void LIZ(int i) {
            int i2;
            long j;
            long j2;
            C1289540jYL c1289540jYL = new C1289540jYL();
            if (SleepMode.this.p > 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            c1289540jYL.LIZ(Integer.valueOf(i2), "has_hit_strategy");
            long j3 = SleepMode.this.q;
            if (j3 == 0) {
                j3 = -1;
            }
            c1289540jYL.LIZ(Long.valueOf(j3), "hit_strategy_timestamp");
            SleepMode sleepMode = SleepMode.this;
            long j4 = sleepMode.y;
            long j5 = sleepMode.x;
            if (j4 > j5 && j5 > 0) {
                j = j4 - j5;
            } else {
                j = -1;
            }
            c1289540jYL.LIZ(Long.valueOf(j), "doused_reawaken_duration");
            c1289540jYL.LIZ(Long.valueOf(SleepMode.this.o.LJ), "dousing_reawaken_duration");
            c1289540jYL.LIZ(Long.valueOf(SleepMode.this.u), "latest_interaction_timestamp");
            c1289540jYL.LIZ(Integer.valueOf(C1281950jM6.LJIIZILJ(AppContextManager.INSTANCE.getApplicationContext()).getBatteryLevel()), "battery_pct");
            if (i == 2) {
                j2 = SleepMode.this.x;
            } else {
                j2 = -1;
            }
            c1289540jYL.LIZ(Long.valueOf(j2), "report_timestamp");
            C20014513Cq c20014513Cq = SleepMode.this.f11777m;
            if (i == 0) {
                c20014513Cq.LIZLLL = Settings.System.getInt(r2.getApplicationContext().getContentResolver(), "screen_off_timeout", UserPublishActiveness.INVALID_VALUE);
            }
            c1289540jYL.LIZ(Long.valueOf(c20014513Cq.LIZLLL), "user_screen_off_policy");
            c1289540jYL.LIZ(Integer.valueOf(i), "report_mode");
            C20152813mV c20152813mV = SleepMode.this.o;
            if (c20152813mV.LJ >= 0) {
                c20152813mV.LJ = -1L;
            }
            JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
            ALog.d("POWER_SleepMode", O.C("onDataUpload mode:", this.LIZ.get(Integer.valueOf(i)), ", msg:", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ)));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("track_sleep_recognition", jSONObjectLIZJ, "com.ss.android.ugc.aweme.power.sleep.SleepMode", "com.ss.android.ugc.aweme.power.sleep.SleepMode$SleepModeAppLog", "uploadEvent", "(I)V", "0");
        }
    }

    @Override // X.InterfaceC20154813mp
    public final void LIZIZ(int i) {
        this.s = i;
        this.f11778t = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFeedStateChanged:");
        sb.append(i);
        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb));
    }

    public static long LIZLLL(Date date) {
        if (date == null) {
            return -1L;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        calendar2.set(1, calendar.get(1));
        calendar2.set(2, calendar.get(2));
        calendar2.set(5, calendar.get(5));
        return calendar2.getTimeInMillis();
    }

    public final int LJI(long j) {
        long j2 = this.d;
        if (j2 != -1) {
            long j3 = this.e;
            if (j3 != -1 && j2 <= j3) {
                if (j >= j2 && j <= j3) {
                    return 0;
                }
                if (j < j2) {
                    return -1;
                }
                return 1;
            }
            return -2;
        }
        return -2;
    }

    public final void LJII(Activity activity) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFgActivityChanged:");
        sb.append(activity);
        sb.append(",isNeedForceResume:");
        sb.append(this.z);
        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb));
        if (this.z && activity != null && (str = this.a) != null && str.equals(activity.getClass().getName())) {
            this.z = false;
            this.a = "";
            C20152813mV c20152813mV = this.o;
            c20152813mV.LJII.f11777m.LIZIZ(-1.0f, activity);
            c20152813mV.LJII.f11777m.LIZJ(activity, true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resumeForce,activity:");
            sb2.append(activity);
            ALog.d("POWER_SleepMode", StringBuilderCache.release(sb2));
            C20152713mU.LJI().s = null;
        }
    }

    @Override // X.InterfaceC1303040ju7
    public void onTouchEvent(MotionEvent motionEvent) {
        HandlerC20153013mX handlerC20153013mX;
        if (motionEvent.getActionMasked() == 1) {
            this.u = System.currentTimeMillis();
            ALog.d("POWER_SleepMode", "onTouchEvent:up");
            if (this.o.LIZIZ > 0 && (handlerC20153013mX = this.k) != null) {
                if (QmiHandler.hasMessages2(handlerC20153013mX, 4)) {
                    QmiHandler.removeMessages2(this.k, 4);
                }
                sendEmptyMessage(4);
                ALog.d("POWER_SleepMode", "set action check when touch");
                if (this.o.LIZJ > 0) {
                    post(new ARunnableS376S0100000_40(this, 23));
                }
            }
        }
    }

    public final void LJ(Date date, Date date2) {
        if (date != null && date2 != null) {
            this.d = LIZLLL(date);
            this.e = LIZLLL(date2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.d;
            long j2 = this.e;
            if (j >= j2) {
                if (jCurrentTimeMillis < j2) {
                    this.d = j - 86400000;
                    ALog.i("POWER_SleepMode", "sleep mode adapt startTime ,minus a day");
                    return;
                } else {
                    this.e = j2 + 86400000;
                    ALog.i("POWER_SleepMode", "sleep mode adapt endTime ,add a day");
                    return;
                }
            }
            if (jCurrentTimeMillis <= j2) {
                return;
            }
            this.d = j + 86400000;
            this.e = j2 + 86400000;
            ALog.i("POWER_SleepMode", "sleep mode adapt startTime endTime when now beyond endTime");
        }
    }
}

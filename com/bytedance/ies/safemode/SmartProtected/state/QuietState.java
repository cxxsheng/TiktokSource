package com.bytedance.ies.safemode.SmartProtected.state;

import X.AbstractC2370741HkT;
import X.C1301700jrx;
import X.C1302040jsV;
import X.C1302770jtg;
import X.C1A1Y;
import X.C2370721HkR;
import X.C2370731HkS;
import X.C2370751HkU;
import X.C2370771HkW;
import X.C2370781HkX;
import X.C2370811Hka;
import X.C2370841Hkd;
import X.C440290H8e;
import X.InterfaceC2371071Hl0;
import Y.ARunnableS388S0100000_52;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class QuietState extends AbstractC2370741HkT {

    @SerializedName("curForeQuietTime")
    @Expose
    public volatile int LIZJ;
    public volatile int LJ;
    public volatile boolean LJFF;
    public long LJI;
    public long LJII;
    public volatile long LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public volatile long LJIIJJI;
    public ScheduledFuture<?> LJIIL;

    @SerializedName("needReportBootProtectedResult")
    @Expose
    public volatile boolean LIZLLL = true;
    public volatile int LJIIJ = -1;

    @Override // X.InterfaceC2371071Hl0
    public final String getName() {
        return "QuietState";
    }

    public final boolean LJIIJ(C1301700jrx c1301700jrx) {
        if (c1301700jrx == null) {
            return false;
        }
        if (System.currentTimeMillis() - c1301700jrx.LIZ > C2370781HkX.LJIJI.LIZIZ() * 2) {
            C2370841Hkd.LIZLLL("QuietState", "checking invalid bootprotect result");
            this.LIZLLL = false;
            this.LIZ.LJIIIIZZ();
            return true;
        }
        if (c1301700jrx.LIZIZ == 1) {
            C2370841Hkd.LIZIZ("QuietState", "checking click bootprotect clean btn");
            C2370841Hkd.LJ("QuietState", String.format("curtime: %d starttime: %d maxQuietTime: %d", Long.valueOf(System.currentTimeMillis()), Long.valueOf(C1A1Y.LIZ(this.LIZ.LJIIJ).LIZIZ()), Long.valueOf(this.LJI)));
            if (System.currentTimeMillis() - C1A1Y.LIZ(this.LIZ.LJIIJ).LIZIZ() <= this.LJI) {
                return false;
            }
            C2370841Hkd.LJ("QuietState", "reach bootprotect quiet time");
            this.LIZ.LJIIIIZZ();
            return true;
        }
        C2370841Hkd.LIZIZ("QuietState", "checking click bootprotect exit btn");
        this.LIZLLL = false;
        this.LIZ.LJIIIIZZ();
        return true;
    }

    public static void LJIIIZ(QuietState quietState) {
        quietState.LJIIIIZZ++;
        if (C440290H8e.LIZIZ(quietState.LIZ.LJIIJ)) {
            quietState.LIZJ++;
            quietState.LIZ.LJI();
        }
        if (!quietState.LJIIIZ) {
            C2370841Hkd.LIZIZ("QuietState", String.format("smartboot smartEnterTimeStamp: %d maxQuietTime: %d curdiff %d", Long.valueOf(quietState.LJIIJJI), Long.valueOf(quietState.LJI), Long.valueOf(System.currentTimeMillis() - quietState.LJIIJJI)));
            if (System.currentTimeMillis() - quietState.LJIIJJI > quietState.LJI) {
                C2370841Hkd.LJ("QuietState", "reach smartboot quiet time");
                quietState.LIZ.LJIIIIZZ();
                return;
            }
            return;
        }
        if (!C440290H8e.LIZ(quietState.LIZ.LJIIJ)) {
            if (C2370751HkU.LIZIZ().LIZJ != null) {
                if (quietState.LJIIIIZZ * 1000 < 60000) {
                    C2370841Hkd.LJ("QuietState", "wait bootprtect proccess");
                    return;
                } else {
                    C2370751HkU c2370751HkULIZIZ = C2370751HkU.LIZIZ();
                    c2370751HkULIZIZ.LIZJ = null;
                    c2370751HkULIZIZ.LIZLLL = -1;
                }
            } else if (quietState.LJII == 0 || System.currentTimeMillis() - quietState.LJII < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                C2370841Hkd.LJ("QuietState", "skip dispose boot protected logic");
                return;
            }
            C1301700jrx c1301700jrxLIZ = C1302770jtg.LIZ();
            if (c1301700jrxLIZ != null) {
                quietState.LJIIJ(c1301700jrxLIZ);
                return;
            }
            C1302040jsV c1302040jsVLIZ = C1302040jsV.LIZ(quietState.LJ().LIZJ());
            int i = quietState.LJIIJ;
            Gson gson = C2370771HkW.LIZ;
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("reachType", i);
                jSONObject.put("crash", c1302040jsVLIZ.LIZLLL());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rkilprcan1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_kill_process_cancel_v2", jSONObject);
            C2370841Hkd.LJ("QuietState", "check kill bootprotect process");
            quietState.LIZLLL = false;
            quietState.LIZ.LJIIIIZZ();
            return;
        }
        C2370841Hkd.LJ("QuietState", "checking bootprotect process");
        if (quietState.LJIIIIZZ * 1000 <= C2370781HkX.LJIJI.LIZIZ()) {
            return;
        }
        C2370841Hkd.LIZLLL("QuietState", "too long wait bootprotect time, so give up");
        quietState.LIZLLL = false;
        quietState.LIZ.LJIIIIZZ();
    }

    @Override // X.AbstractC2370741HkT
    public final void LJII(InterfaceC2371071Hl0 interfaceC2371071Hl0) throws JSONException {
        if (!this.LJFF) {
            if (interfaceC2371071Hl0 instanceof C2370811Hka) {
                List<ExceptionManager.ExceptionRecord> listLIZ = LJ().LIZJ.LIZ();
                ExceptionManager.ExceptionRecord exceptionRecordLIZJ = LJ().LIZJ();
                if (listLIZ != null && listLIZ.size() != 0) {
                    if (this.LJIIIZ) {
                        if (this.LIZLLL) {
                            Context context = this.LIZ.LJIIJ;
                            C1302040jsV[] c1302040jsVArrLIZJ = C1302040jsV.LIZJ(listLIZ);
                            long j = this.LIZJ;
                            int i = this.LJIIJ;
                            Gson gson = C2370771HkW.LIZ;
                            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("reachType", i);
                                jSONObject.put("realUseTime", j * 1000);
                                if (c1302040jsVArrLIZJ != null) {
                                    jSONObject.put("crash_times", c1302040jsVArrLIZJ.length);
                                    jSONObject.put("crashs", GsonProtectorUtils.toJson(C2370771HkW.LIZ, c1302040jsVArrLIZJ));
                                }
                                C2370841Hkd.LIZIZ("SafeModeReporter", "addEnterRollBackStack safemode_protect_success_v2_2");
                                C2370771HkW.LIZ(context, jSONObject);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rpro14suv22", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_protect_success_v2_2", jSONObject);
                            this.LIZ.getClass();
                            if (exceptionRecordLIZJ != null) {
                                C2370771HkW.LJI("reportProtectSuccessV22", exceptionRecordLIZJ, "LOG_TYPE_SMART_PROTECTOR_SUCCESSFUL_EXCEPTION");
                            }
                        }
                    } else {
                        Context context2 = this.LIZ.LJIIJ;
                        C1302040jsV[] c1302040jsVArrLIZJ2 = C1302040jsV.LIZJ(listLIZ);
                        int i2 = this.LIZJ;
                        Gson gson2 = C2370771HkW.LIZ;
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("realUseTime", i2 * 1000);
                            if (c1302040jsVArrLIZJ2 != null) {
                                jSONObject2.put("crash_times", c1302040jsVArrLIZJ2.length);
                                jSONObject2.put("crashs", GsonProtectorUtils.toJson(C2370771HkW.LIZ, c1302040jsVArrLIZJ2));
                            }
                            C2370841Hkd.LIZIZ("SafeModeReporter", "addEnterRollBackStack safemode_roll_back_protect_success_2");
                            C2370771HkW.LIZ(context2, jSONObject2);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.sa.saf", "rrolbacstsuc8", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2, "safemode_roll_back_protect_success_2", jSONObject2);
                        this.LIZ.getClass();
                        if (exceptionRecordLIZJ != null) {
                            C2370771HkW.LJI("reportRollBackStartSuccess2", exceptionRecordLIZJ, "LOG_TYPE_SMART_PROTECTOR_SUCCESSFUL_EXCEPTION");
                        }
                    }
                } else if (this.LJIIIZ) {
                    if (this.LIZLLL) {
                        Context context3 = this.LIZ.LJIIJ;
                        long j2 = this.LIZJ;
                        int i3 = this.LJIIJ;
                        Gson gson3 = C2370771HkW.LIZ;
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("reachType", i3);
                            jSONObject3.put("realUseTime", j2 * 1000);
                            C2370841Hkd.LIZIZ("SafeModeReporter", "addEnterRollBackStack safemode_protect_success_v2_1");
                            C2370771HkW.LIZ(context3, jSONObject3);
                        } catch (JSONException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.ie.sa.saf", "rpro14suv21", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        }
                        C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo3, "safemode_protect_success_v2_1", jSONObject3);
                        this.LIZ.getClass();
                        if (exceptionRecordLIZJ != null) {
                            C2370771HkW.LJI("reportProtectSuccessV21", exceptionRecordLIZJ, "LOG_TYPE_SMART_PROTECTOR_SUCCESSFUL_EXCEPTION");
                        }
                    }
                } else {
                    Context context4 = this.LIZ.LJIIJ;
                    int i4 = this.LIZJ;
                    Gson gson4 = C2370771HkW.LIZ;
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4.put("realUseTime", i4 * 1000);
                        C2370841Hkd.LIZIZ("SafeModeReporter", "addEnterRollBackStack safemode_roll_back_protect_success");
                        C2370771HkW.LIZ(context4, jSONObject4);
                    } catch (JSONException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.ie.sa.saf", "rrolbacpro14su", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                    C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo4, "safemode_roll_back_protect_success", jSONObject4);
                    this.LIZ.getClass();
                    if (exceptionRecordLIZJ != null) {
                        C2370771HkW.LJI("reportRollBackProtectSuccess", exceptionRecordLIZJ, "LOG_TYPE_SMART_PROTECTOR_SUCCESSFUL_EXCEPTION");
                    }
                }
                if (this.LJIIIZ) {
                    synchronized (C1302770jtg.class) {
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_status", 1);
                        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo5.contains("protected_activity_result")) {
                            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo5.erase("protected_activity_result");
                        }
                    }
                }
                ExceptionManager exceptionManagerLJ = LJ();
                exceptionManagerLJ.LIZ.LIZ().clear();
                exceptionManagerLJ.LJIIIIZZ(exceptionManagerLJ.LJII, exceptionManagerLJ.LIZ.LIZ());
            }
            ScheduledFuture<?> scheduledFuture = this.LJIIL;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ExceptionManager exceptionManagerLJ2 = LJ();
            exceptionManagerLJ2.LIZJ.LIZ().clear();
            if (exceptionManagerLJ2.LJIIJJI) {
                exceptionManagerLJ2.LJIIIIZZ(exceptionManagerLJ2.LJIIIZ, exceptionManagerLJ2.LIZJ.LIZ());
            } else {
                exceptionManagerLJ2.LJIIIIZZ(exceptionManagerLJ2.LJIIJ, exceptionManagerLJ2.LIZJ.LIZ());
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first enter quiet so skip onExitState logic pid ");
            sb.append(this.LJ);
            C2370841Hkd.LJ("QuietState", StringBuilderCache.release(sb));
        }
        this.LIZJ = 0;
        this.LJI = 0L;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = false;
        this.LIZLLL = true;
        C2370841Hkd.LJ("QuietState", "Exit QuietState");
    }

    @Override // X.AbstractC2370741HkT
    public final void LJI(InterfaceC2371071Hl0 interfaceC2371071Hl0, C2370731HkS c2370731HkS) {
        if (c2370731HkS instanceof C2370721HkR) {
            C2370721HkR c2370721HkR = (C2370721HkR) c2370731HkS;
            this.LJI = c2370721HkR.LIZJ;
            this.LJIIIZ = c2370721HkR.LIZLLL;
            this.LJIIJ = c2370721HkR.LJ;
            this.LJIIJJI = c2370721HkR.LJFF;
        }
        if (C2370751HkU.LIZIZ().LIZJ == null && this.LJ != 0) {
            this.LJFF = true;
        } else {
            this.LJFF = false;
        }
        if (this.LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first enter quiet so skip enter logic pid ");
            sb.append(this.LJ);
            C2370841Hkd.LJ("QuietState", StringBuilderCache.release(sb));
            return;
        }
        this.LJII = System.currentTimeMillis();
        C2370841Hkd.LJ("QuietState", String.format("Enter maxQuietTime: %d fromBootProtected: %b", Long.valueOf(this.LJI), Boolean.valueOf(this.LJIIIZ)));
        ExceptionManager exceptionManagerLIZIZ = ExceptionManager.LIZIZ(this.LIZ.LJIIJ);
        boolean z = true ^ this.LJIIIZ;
        exceptionManagerLIZIZ.getClass();
        synchronized (ExceptionManager.class) {
            if (!z) {
                ExceptionManager.LJIILL.LIZJ.LIZJ(exceptionManagerLIZIZ.LJ(ExceptionManager.LJIILL.LJIIJ));
            } else {
                ExceptionManager.LJIILL.LIZJ.LIZJ(exceptionManagerLIZIZ.LJ(ExceptionManager.LJIILL.LJIIIZ));
            }
            exceptionManagerLIZIZ.LJIIJJI = z;
        }
        if (!this.LJIIIZ || !LJIIJ(C1302770jtg.LIZ())) {
            this.LJIIL = this.LIZ.LJIIL.scheduleWithFixedDelay(new ARunnableS388S0100000_52(this, 1), 10L, 1L, TimeUnit.SECONDS);
        }
    }

    public static class QuietStateDeserializer implements JsonDeserializer<QuietState> {
        @Override // com.google.gson.JsonDeserializer
        public final QuietState deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            QuietState quietState = new QuietState();
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject == null) {
                C2370841Hkd.LIZLLL("QuietState", "deserialize failed");
                return quietState;
            }
            if (asJsonObject.has("curForeQuietTime")) {
                quietState.LIZJ = asJsonObject.get("curForeQuietTime").getAsInt();
            }
            if (asJsonObject.has("stateParam")) {
                quietState.LIZIZ = (C2370731HkS) GsonProtectorUtils.fromJson(SmartProtectedStateMachine.LJIILIIL, asJsonObject.get("stateParam").toString(), C2370721HkR.class);
                return quietState;
            }
            quietState.LIZIZ = null;
            return quietState;
        }
    }

    @Override // X.AbstractC2370741HkT, X.InterfaceC2371071Hl0
    public final void LIZLLL(long j, String str, String str2) throws JSONException {
        ExceptionManager.ExceptionRecord exceptionRecordLJII;
        C2370841Hkd.LJ("QuietState", "doException: ");
        if (this.LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first enter quiet so skip doException logic pid ");
            sb.append(this.LJ);
            C2370841Hkd.LJ("QuietState", StringBuilderCache.release(sb));
            return;
        }
        ExceptionManager exceptionManagerLJ = LJ();
        if (exceptionManagerLJ.LJIIJJI) {
            exceptionRecordLJII = exceptionManagerLJ.LJII(str, str2, j, exceptionManagerLJ.LIZJ.LIZ(), exceptionManagerLJ.LJIIIZ, C2370781HkX.LJIJI.LJIIJJI.LIZ().longValue());
        } else {
            exceptionRecordLJII = exceptionManagerLJ.LJII(str, str2, j, exceptionManagerLJ.LIZJ.LIZ(), exceptionManagerLJ.LJIIJ, C2370781HkX.LJIJI.LJIIJJI.LIZ().longValue());
        }
        if (!this.LJIIIZ) {
            C2370841Hkd.LIZIZ("QuietState", "smart protected to dispose exception");
            if (exceptionRecordLJII.isSameException(exceptionManagerLJ.LIZJ())) {
                C2370841Hkd.LIZIZ("QuietState", "smart protected to dispose exception(same exception)");
                ExceptionManager exceptionManagerLIZIZ = ExceptionManager.LIZIZ(this.LIZ.LJIIJ);
                exceptionManagerLIZIZ.getClass();
                exceptionRecordLJII.white = true;
                exceptionManagerLIZIZ.LIZIZ.LIZ().add(exceptionRecordLJII);
                while (exceptionManagerLIZIZ.LIZIZ.LIZ().size() > 5) {
                    exceptionManagerLIZIZ.LIZIZ.LIZ().remove(0);
                }
                exceptionManagerLIZIZ.LJIIIIZZ(exceptionManagerLIZIZ.LJIIIIZZ, exceptionManagerLIZIZ.LIZIZ.LIZ());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(exceptionRecordLJII.crashType);
                sb2.append(exceptionRecordLJII.crashReason);
                C2370841Hkd.LIZIZ("ExceptionManager", String.format("add %s exception to white list", C440290H8e.LIZJ(StringBuilderCache.release(sb2))));
                C1302040jsV c1302040jsVLIZ = C1302040jsV.LIZ(exceptionRecordLJII);
                long j2 = this.LIZJ;
                long j3 = this.LJIIIIZZ;
                Gson gson = C2370771HkW.LIZ;
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("frontTime", j2 * 1000);
                    jSONObject.put("liveTime", j3 * 1000);
                    jSONObject.put("crash", c1302040jsVLIZ.LIZLLL());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rrolbacpro14fasam", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_roll_back_protect_fail_same", jSONObject);
                SmartProtectedStateMachine smartProtectedStateMachine = this.LIZ;
                ExceptionManager.ExceptionRecord exceptionRecordLIZJ = exceptionManagerLJ.LIZJ();
                smartProtectedStateMachine.getClass();
                if (exceptionRecordLIZJ != null) {
                    C2370771HkW.LJI("reportRollBackProtectFailSame", exceptionRecordLIZJ, "LOG_TYPE_SMART_PROTECTOR_FAILED_EXCEPTION");
                }
                LJIIIIZZ(this.LIZ.LIZJ, new C2370731HkS(2, 1));
                return;
            }
            C2370841Hkd.LIZIZ("QuietState", "smart protected to dispose exception(other exception)");
            int iLJIIIZ = exceptionManagerLJ.LJIIIZ();
            if (iLJIIIZ != 0) {
                C1302040jsV[] c1302040jsVArrLIZJ = C1302040jsV.LIZJ(exceptionManagerLJ.LIZJ.LIZ());
                long j4 = this.LIZJ;
                long j5 = this.LJIIIIZZ;
                Gson gson2 = C2370771HkW.LIZ;
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("frontTime", j4 * 1000);
                    jSONObject2.put("liveTime", j5 * 1000);
                    jSONObject2.put("reasonType", iLJIIIZ);
                    if (c1302040jsVArrLIZJ != null) {
                        jSONObject2.put("crash_times", c1302040jsVArrLIZJ.length);
                        jSONObject2.put("crashs", GsonProtectorUtils.toJson(C2370771HkW.LIZ, c1302040jsVArrLIZJ));
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.sa.saf", "rrolbacpro14faot", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2, "safemode_roll_back_protect_fail_other", jSONObject2);
                SmartProtectedStateMachine smartProtectedStateMachine2 = this.LIZ;
                ExceptionManager.ExceptionRecord exceptionRecordLIZJ2 = exceptionManagerLJ.LIZJ();
                smartProtectedStateMachine2.getClass();
                if (exceptionRecordLIZJ2 != null) {
                    C2370771HkW.LJI("reportRollBackProtectFailOther", exceptionRecordLIZJ2, "LOG_TYPE_SMART_PROTECTOR_FAILED_EXCEPTION");
                }
                LJIIIIZZ(this.LIZ.LIZJ, new C2370731HkS(2, 1));
                return;
            }
            return;
        }
        if (C1302770jtg.LIZ() == null && (this.LJII == 0 || System.currentTimeMillis() - this.LJII < ImSdkSlowDbOpCostLimitSettings.DEFAULT || C440290H8e.LIZ(this.LIZ.LJIIJ))) {
            C2370841Hkd.LJ("QuietState", "skip dispose boot protected doException");
            return;
        }
        C2370841Hkd.LIZIZ("QuietState", "boot protected to dispose exception");
        if (exceptionRecordLJII.isSameException(exceptionManagerLJ.LIZJ())) {
            C2370841Hkd.LJ("QuietState", "boot protected to dispose exception(same exception)");
            C1302040jsV c1302040jsVLIZ2 = C1302040jsV.LIZ(exceptionRecordLJII);
            long j6 = this.LIZJ;
            int i = this.LJIIJ;
            Gson gson3 = C2370771HkW.LIZ;
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("reachType", i);
                jSONObject3.put("frontTime", j6 * 1000);
                jSONObject3.put("crash", c1302040jsVLIZ2.LIZLLL());
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.sa.saf", "rpro14fa", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo3, "safemode_protect_fail_v2", jSONObject3);
            SmartProtectedStateMachine smartProtectedStateMachine3 = this.LIZ;
            ExceptionManager.ExceptionRecord exceptionRecordLIZJ3 = exceptionManagerLJ.LIZJ();
            smartProtectedStateMachine3.getClass();
            if (exceptionRecordLIZJ3 != null) {
                C2370771HkW.LJI("reportProtectFail", exceptionRecordLIZJ3, "LOG_TYPE_SMART_PROTECTOR_FAILED_EXCEPTION");
            }
            this.LIZLLL = false;
            this.LIZ.LJIIIIZZ();
            return;
        }
        C2370841Hkd.LJ("QuietState", "boot protected to dispose exception(other exception)");
        int iLJIIIZ2 = exceptionManagerLJ.LJIIIZ();
        if (iLJIIIZ2 != 0) {
            C1302040jsV[] c1302040jsVArrLIZJ2 = C1302040jsV.LIZJ(exceptionManagerLJ.LIZJ.LIZ());
            long j7 = this.LIZJ;
            long j8 = this.LJIIIIZZ;
            int i2 = this.LJIIJ;
            Gson gson4 = C2370771HkW.LIZ;
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("reachType", i2);
                jSONObject4.put("frontTime", j7 * 1000);
                jSONObject4.put("liveTime", j8 * 1000);
                jSONObject4.put("reasonType", iLJIIIZ2);
                if (c1302040jsVArrLIZJ2 != null) {
                    jSONObject4.put("crash_times", c1302040jsVArrLIZJ2.length);
                    jSONObject4.put("crashs", GsonProtectorUtils.toJson(C2370771HkW.LIZ, c1302040jsVArrLIZJ2));
                }
            } catch (JSONException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ie.sa.saf", "rpro14otcra", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
            C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo4, "safemode_protect_other_crash_v2", jSONObject4);
            SmartProtectedStateMachine smartProtectedStateMachine4 = this.LIZ;
            ExceptionManager.ExceptionRecord exceptionRecordLIZJ4 = exceptionManagerLJ.LIZJ();
            smartProtectedStateMachine4.getClass();
            if (exceptionRecordLIZJ4 != null) {
                C2370771HkW.LJI("reportProtectOtherCrash", exceptionRecordLIZJ4, "LOG_TYPE_SMART_PROTECTOR_FAILED_EXCEPTION");
            }
            C2370841Hkd.LJ("QuietState", "exit boot protected quiet ahead of time");
            this.LIZLLL = false;
            this.LIZ.LJIIIIZZ();
        }
    }
}

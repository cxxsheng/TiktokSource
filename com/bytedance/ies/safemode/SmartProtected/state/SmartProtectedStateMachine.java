package com.bytedance.ies.safemode.SmartProtected.state;

import X.AbstractC2370741HkT;
import X.C1302040jsV;
import X.C2370711HkQ;
import X.C2370731HkS;
import X.C2370751HkU;
import X.C2370761HkV;
import X.C2370771HkW;
import X.C2370791HkY;
import X.C2370811Hka;
import X.C2370831Hkc;
import X.C2370841Hkd;
import X.C337201Cl;
import X.C440290H8e;
import X.InterfaceC2371071Hl0;
import X.InterfaceC2371081Hl1;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.ies.safemode.SafeModeOptConfig;
import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.ies.safemode.SmartProtected.state.QuietState;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import org.apache.commons.io.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class SmartProtectedStateMachine {
    public static final Gson LJIILIIL;

    @SerializedName("mBuildingState")
    @Expose
    public InterfaceC2371071Hl0 LIZ;

    @SerializedName("mCheckingState")
    @Expose
    public InterfaceC2371071Hl0 LIZIZ;

    @SerializedName("mRollBackState")
    @Expose
    public InterfaceC2371071Hl0 LIZJ;

    @SerializedName("mQuietState")
    @Expose
    public InterfaceC2371071Hl0 LIZLLL;

    @SerializedName("mStopState")
    @Expose
    public InterfaceC2371071Hl0 LJ;

    @SerializedName("lastStateName")
    @Expose
    public String LJFF;
    public volatile InterfaceC2371071Hl0 LJI;
    public File LJII;
    public volatile boolean LJIIIIZZ;
    public final List<InterfaceC2371081Hl1> LJIIIZ;
    public Context LJIIJ;
    public boolean LJIIJJI;
    public final ScheduledExecutorService LJIIL;

    public final synchronized InterfaceC2371071Hl0 LIZ() {
        return this.LJI;
    }

    public SmartProtectedStateMachine() {
        this.LJIIIZ = new ArrayList();
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        this.LJFF = "";
        this.LJIIJJI = false;
    }

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setLenient();
        gsonBuilder.excludeFieldsWithoutExposeAnnotation();
        StateMachineDeserializer stateMachineDeserializer = new StateMachineDeserializer();
        QuietState.QuietStateDeserializer quietStateDeserializer = new QuietState.QuietStateDeserializer();
        gsonBuilder.registerTypeAdapter(SmartProtectedStateMachine.class, stateMachineDeserializer);
        gsonBuilder.registerTypeAdapter(QuietState.class, quietStateDeserializer);
        LJIILIIL = gsonBuilder.create();
    }

    public final void LJFF() {
        try {
            this.LJI = new C2370831Hkc();
            this.LJI.LIZ(this);
            this.LJI.LIZJ(null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.sta3.sma6", "res12", "java/lang/Exception", ProfileManager.VERSION);
            LJ(5, e);
        }
    }

    public final void LJI() {
        try {
            FileUtils.writeStringToFile(this.LJII, GsonProtectorUtils.toJson(LJIILIIL, this), Charset.forName("UTF-8"));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.sta3.sma6", "sasta1", "java/io/IOException", ProfileManager.VERSION);
            LJ(9, e);
            C2370841Hkd.LIZJ("saveState", e);
        }
    }

    public final void LJIIIIZZ() {
        try {
            synchronized (this) {
                LJIIIZ(this.LJ, new C2370731HkS());
                this.LJI.LIZIZ(this.LJ);
                Iterator it = ((ArrayList) this.LJIIIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2371081Hl1) it.next()).LIZ();
                }
                this.LJI = null;
                LJI();
                if (!this.LJIIL.isShutdown()) {
                    this.LJIIL.shutdownNow();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.sta3.sma6", "sto", "java/lang/Exception", ProfileManager.VERSION);
            LJ(6, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            r5 = this;
            monitor-enter(r5)     // Catch: java.lang.Exception -> La9
            boolean r0 = r5.LJIIIIZZ     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L7
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La6
            return
        L7:
            android.content.Context r0 = r5.LJIIJ     // Catch: java.lang.Throwable -> La6
            java.io.File r0 = LIZIZ(r0)     // Catch: java.lang.Throwable -> La6
            r5.LJII = r0     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LIZ     // Catch: java.lang.Throwable -> La6
            r0.LIZ(r5)     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> La6
            r0.LIZ(r5)     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LIZJ     // Catch: java.lang.Throwable -> La6
            r0.LIZ(r5)     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> La6
            r0.LIZ(r5)     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LJ     // Catch: java.lang.Throwable -> La6
            r0.LIZ(r5)     // Catch: java.lang.Throwable -> La6
            android.content.Context r0 = r5.LJIIJ     // Catch: java.lang.Throwable -> La6
            com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager r1 = com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager.LIZIZ(r0)     // Catch: java.lang.Throwable -> La6
            X.1HkX r0 = X.C2370781HkX.LJIJI     // Catch: java.lang.Throwable -> La6
            X.1Hku r0 = r0.LJIILL     // Catch: java.lang.Throwable -> La6
            java.lang.Object r0 = r0.LIZ()     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> La6
            r1.LIZ(r0)     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = r5.LJFF     // Catch: java.lang.Throwable -> La6
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La6
            r2 = 0
            if (r0 != 0) goto La3
            java.lang.String r1 = r5.LJFF     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> La6
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L70
            X.1Hl0 r1 = r5.LIZIZ     // Catch: java.lang.Throwable -> La6
        L54:
            r0 = 1
            r5.LJIIIIZZ = r0     // Catch: java.lang.Throwable -> La6
            X.1Hkc r0 = new X.1Hkc     // Catch: java.lang.Throwable -> La6
            r0.<init>()     // Catch: java.lang.Throwable -> La6
            r5.LJI = r0     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LJI     // Catch: java.lang.Throwable -> La6
            r0.LIZ(r5)     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LJI     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L6b
            X.1HkS r2 = r1.getParam()     // Catch: java.lang.Throwable -> La6
        L6b:
            r0.LIZJ(r1, r2)     // Catch: java.lang.Throwable -> La6
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La6
            goto La5
        L70:
            java.lang.String r1 = r5.LJFF     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LIZ     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> La6
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L81
            X.1Hl0 r1 = r5.LIZ     // Catch: java.lang.Throwable -> La6
            goto L54
        L81:
            java.lang.String r1 = r5.LJFF     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LIZJ     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> La6
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L92
            X.1Hl0 r1 = r5.LIZJ     // Catch: java.lang.Throwable -> La6
            goto L54
        L92:
            java.lang.String r1 = r5.LJFF     // Catch: java.lang.Throwable -> La6
            X.1Hl0 r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> La6
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto La3
            X.1Hl0 r1 = r5.LIZLLL     // Catch: java.lang.Throwable -> La6
            goto L54
        La3:
            r1 = r2
            goto L54
        La5:
            return
        La6:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La6
            throw r0     // Catch: java.lang.Exception -> La9
        La9:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.sa.sm.sta3.sma6"
            java.lang.String r2 = "st"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 4
            r5.LJ(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.safemode.SmartProtected.state.SmartProtectedStateMachine.LJII():void");
    }

    public static File LIZIZ(Context context) {
        return new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath(), "machine"), "machine.json");
    }

    public static SmartProtectedStateMachine LIZLLL(Context context) {
        String fileToString = "{}";
        try {
            if (LIZIZ(context).exists()) {
                fileToString = FileUtils.readFileToString(LIZIZ(context), Charset.forName("UTF-8"));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.sta3.sma6", "lo", "java/io/IOException", ProfileManager.VERSION);
            C440290H8e.LIZLLL(8, e);
            C2370841Hkd.LIZJ("loadState", e);
        }
        SmartProtectedStateMachine smartProtectedStateMachine = (SmartProtectedStateMachine) GsonProtectorUtils.fromJson(LJIILIIL, fileToString, SmartProtectedStateMachine.class);
        if (smartProtectedStateMachine != null) {
            smartProtectedStateMachine.LJIIJ = context;
            return smartProtectedStateMachine;
        }
        C2370841Hkd.LIZLLL("SmartProtectedStateMachine", "SmartProtectedStateMachine load failed");
        return smartProtectedStateMachine;
    }

    public final void LJ(int i, Exception exc) {
        C440290H8e.LIZLLL(i, exc);
        C2370841Hkd.LIZJ(String.format("onExceptionInStage %d", Integer.valueOf(i)), exc);
        this.LJI = this.LJ;
        if (this.LJIIJJI) {
            C2370841Hkd.LIZLLL("SmartProtectedStateMachine", "onExceptionInStage skipResetMachineStateOnException");
            return;
        }
        try {
            IOUtils.deleteFile(LIZIZ(this.LJIIJ).getAbsolutePath());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.sta3.sma6", "oexcinsta6", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIIIZ(InterfaceC2371071Hl0 interfaceC2371071Hl0, C2370731HkS c2370731HkS) {
        if (interfaceC2371071Hl0 == null) {
            return;
        }
        try {
            synchronized (this) {
                InterfaceC2371071Hl0 interfaceC2371071Hl02 = this.LJI;
                LJI();
                if (this.LJI != null) {
                    this.LJI.LIZIZ(interfaceC2371071Hl0);
                }
                Iterator it = ((ArrayList) this.LJIIIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2371081Hl1) it.next()).LIZ();
                }
                LJI();
                this.LJI = interfaceC2371071Hl0;
                this.LJFF = interfaceC2371071Hl0.getName();
                LJI();
                this.LJI.LIZJ(interfaceC2371071Hl02, c2370731HkS);
                Iterator it2 = ((ArrayList) this.LJIIIZ).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC2371081Hl1) it2.next()).LIZIZ();
                }
                LJI();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.sta3.sma6", "swsta1", "java/lang/Exception", ProfileManager.VERSION);
            LJ(7, e);
        }
    }

    public static class StateMachineDeserializer implements JsonDeserializer<SmartProtectedStateMachine> {
        @Override // com.google.gson.JsonDeserializer
        public final SmartProtectedStateMachine deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            SmartProtectedStateMachine smartProtectedStateMachine = new SmartProtectedStateMachine();
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject == null) {
                C2370841Hkd.LIZLLL("SmartProtectedStateMachine", "deserialize failed");
                return smartProtectedStateMachine;
            }
            if (asJsonObject.has("lastStateName")) {
                smartProtectedStateMachine.LJFF = asJsonObject.get("lastStateName").getAsString();
            }
            if (asJsonObject.has("mBuildingState")) {
                smartProtectedStateMachine.LIZ = (InterfaceC2371071Hl0) GsonProtectorUtils.fromJson(SmartProtectedStateMachine.LJIILIIL, asJsonObject.get("mBuildingState").toString(), C2370791HkY.class);
            } else {
                smartProtectedStateMachine.LIZ = new AbstractC2370741HkT() { // from class: X.1HkY
                    public final List<InterfaceC2371031Hkw> LIZJ = new ArrayList();

                    @Override // X.InterfaceC2371071Hl0
                    public final String getName() {
                        return "BuildingState";
                    }

                    @Override // X.AbstractC2370741HkT
                    public final void LJFF() {
                        ((ArrayList) this.LIZJ).add(C2370801HkZ.LJIIIZ(this.LIZ.LJIIJ));
                        Iterator it = ((ArrayList) this.LIZJ).iterator();
                        while (it.hasNext()) {
                            InterfaceC2371031Hkw interfaceC2371031Hkw = (InterfaceC2371031Hkw) it.next();
                            C2370781HkX.LJIJI.getClass();
                            interfaceC2371031Hkw.LIZIZ();
                        }
                    }

                    @Override // X.AbstractC2370741HkT, X.InterfaceC2371071Hl0
                    public final void LIZIZ(InterfaceC2371071Hl0 interfaceC2371071Hl0) {
                        C2370841Hkd.LJ("BuildingState", "exitState: ");
                    }

                    @Override // X.AbstractC2370741HkT
                    public final void LJI(InterfaceC2371071Hl0 interfaceC2371071Hl0, C2370731HkS c2370731HkS) throws JSONException {
                        if (interfaceC2371071Hl0.getClass() == C2370831Hkc.class) {
                            C2370841Hkd.LIZLLL("BuildingState", "find last building abnormal exit");
                            Iterator it = ((ArrayList) this.LIZJ).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC2371031Hkw) it.next()).clearAll();
                            }
                            C2370841Hkd.LJ("BuildingState", "cleanAllSnapshot: ");
                            this.LIZ.LJFF();
                            return;
                        }
                        StringBuffer stringBuffer = new StringBuffer();
                        Iterator it2 = ((ArrayList) this.LIZJ).iterator();
                        while (it2.hasNext()) {
                            InterfaceC2371031Hkw interfaceC2371031Hkw = (InterfaceC2371031Hkw) it2.next();
                            int iLIZJ = interfaceC2371031Hkw.LIZJ();
                            if (iLIZJ == 0) {
                                stringBuffer.append(",SettingAndAB");
                                interfaceC2371031Hkw.getName();
                                if (InterfaceC21285918Bq.LIZIZ) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    interfaceC2371031Hkw.getName();
                                    sb.append("SettingAndAB");
                                    sb.append(" makeSnapshot ");
                                    sb.append(iLIZJ);
                                    C2370841Hkd.LJ("BuildingState", StringBuilderCache.release(sb));
                                }
                            }
                            if (!InterfaceC21285918Bq.LIZIZ) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                interfaceC2371031Hkw.getName();
                                sb2.append("SettingAndAB");
                                sb2.append(" makeSnapshot ");
                                sb2.append(iLIZJ);
                                C2370841Hkd.LJ("BuildingState", StringBuilderCache.release(sb2));
                            }
                        }
                        if (stringBuffer.length() > 0) {
                            C2370771HkW.LIZLLL(stringBuffer.substring(1));
                        } else if (C2370801HkZ.LJIIIIZZ()) {
                            C2370771HkW.LIZLLL("LOW_MEM");
                        }
                        this.LIZ.LJIIIIZZ();
                    }

                    @Override // X.AbstractC2370741HkT, X.InterfaceC2371071Hl0
                    public final void LIZLLL(long j, String str, String str2) {
                        C2370841Hkd.LIZLLL("BuildingState", "find exception in building");
                    }
                };
            }
            if (asJsonObject.has("mCheckingState")) {
                smartProtectedStateMachine.LIZIZ = (InterfaceC2371071Hl0) GsonProtectorUtils.fromJson(SmartProtectedStateMachine.LJIILIIL, asJsonObject.get("mCheckingState").toString(), C2370711HkQ.class);
            } else {
                smartProtectedStateMachine.LIZIZ = new AbstractC2370741HkT() { // from class: X.1HkQ
                    public ScheduledFuture<?> LIZJ;

                    @Override // X.InterfaceC2371071Hl0
                    public final String getName() {
                        return "CheckingState";
                    }

                    @Override // X.AbstractC2370741HkT, X.InterfaceC2371071Hl0
                    public final void LIZIZ(InterfaceC2371071Hl0 interfaceC2371071Hl0) {
                        this.LIZJ.cancel(false);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:9:0x0062  */
                    @Override // X.AbstractC2370741HkT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJI(X.InterfaceC2371071Hl0 r9, X.C2370731HkS r10) {
                        /*
                            r8 = this;
                            r0 = 1
                            java.lang.Object[] r2 = new java.lang.Object[r0]
                            X.1HkX r0 = X.C2370781HkX.LJIJI
                            X.1Hkm r0 = r0.LJFF
                            java.lang.Object r0 = r0.LIZ()
                            java.lang.Integer r0 = (java.lang.Integer) r0
                            int r0 = r0.intValue()
                            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                            r0 = 0
                            r2[r0] = r1
                            java.lang.String r0 = "enterState maxCrashCount: %d"
                            java.lang.String r1 = java.lang.String.format(r0, r2)
                            java.lang.String r0 = "CheckingState"
                            X.C2370841Hkd.LJ(r0, r1)
                            kotlin.Lazy r0 = com.bytedance.ies.safemode.SafeModeOptConfig.LIZIZ
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 == 0) goto L62
                            kotlin.Lazy r5 = com.bytedance.ies.safemode.SafeModeOptConfig.LIZJ
                            java.lang.Object r0 = r5.getValue()
                            java.lang.Number r0 = (java.lang.Number) r0
                            long r3 = r0.longValue()
                            r1 = 0
                            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                            if (r0 <= 0) goto L62
                            java.lang.Object r0 = r5.getValue()
                            java.lang.Number r0 = (java.lang.Number) r0
                            long r5 = r0.longValue()
                        L4d:
                            com.bytedance.ies.safemode.SmartProtected.state.SmartProtectedStateMachine r0 = r8.LIZ
                            java.util.concurrent.ScheduledExecutorService r1 = r0.LJIIL
                            Y.ARunnableS388S0100000_52 r2 = new Y.ARunnableS388S0100000_52
                            r0 = 0
                            r2.<init>(r8, r0)
                            r3 = 1
                            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS
                            java.util.concurrent.ScheduledFuture r0 = r1.scheduleWithFixedDelay(r2, r3, r5, r7)
                            r8.LIZJ = r0
                            return
                        L62:
                            r5 = 1
                            goto L4d
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2370711HkQ.LJI(X.1Hl0, X.1HkS):void");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x00a5  */
                    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
                    @Override // X.AbstractC2370741HkT, X.InterfaceC2371071Hl0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZLLL(long r22, java.lang.String r24, java.lang.String r25) {
                        /*
                            Method dump skipped, instructions count: 431
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2370711HkQ.LIZLLL(long, java.lang.String, java.lang.String):void");
                    }
                };
            }
            if (asJsonObject.has("mRollBackState")) {
                smartProtectedStateMachine.LIZJ = (InterfaceC2371071Hl0) GsonProtectorUtils.fromJson(SmartProtectedStateMachine.LJIILIIL, asJsonObject.get("mRollBackState").toString(), C2370761HkV.class);
            } else {
                smartProtectedStateMachine.LIZJ = new AbstractC2370741HkT() { // from class: X.1HkV
                    public final List<InterfaceC2371031Hkw> LIZJ = new ArrayList();

                    @Override // X.InterfaceC2371071Hl0
                    public final String getName() {
                        return "RollBackState";
                    }

                    @Override // X.AbstractC2370741HkT
                    public final void LJFF() {
                        ((ArrayList) this.LIZJ).add(C2370801HkZ.LJIIIZ(this.LIZ.LJIIJ));
                    }

                    @Override // X.AbstractC2370741HkT
                    public final void LJII(InterfaceC2371071Hl0 interfaceC2371071Hl0) {
                        C2370841Hkd.LJ("RollBackState", "onExitState: ");
                        C2370731HkS c2370731HkS = this.LIZIZ;
                        if (c2370731HkS != null) {
                            c2370731HkS.LIZJ();
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:45:0x01a7  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJIIIZ(int r23) throws org.json.JSONException, java.lang.InterruptedException {
                        /*
                            Method dump skipped, instructions count: 692
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2370761HkV.LJIIIZ(int):void");
                    }

                    @Override // X.AbstractC2370741HkT
                    public final void LJI(InterfaceC2371071Hl0 interfaceC2371071Hl0, C2370731HkS c2370731HkS) throws JSONException, InterruptedException {
                        boolean z;
                        int i;
                        int iLIZIZ;
                        if (interfaceC2371071Hl0 instanceof C2370831Hkc) {
                            Gson gson = C2370771HkW.LIZ;
                            C2370771HkW.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1), "safemode_abort_roll_back", new JSONObject());
                            C2370841Hkd.LIZLLL("RollBackState", "find last RollBackState abnormal exit");
                            C2370841Hkd.LIZIZ("RollBackState", "Begin cleanAllSnapshot");
                            Iterator it = ((ArrayList) this.LIZJ).iterator();
                            while (it.hasNext()) {
                                InterfaceC2371031Hkw interfaceC2371031Hkw = (InterfaceC2371031Hkw) it.next();
                                interfaceC2371031Hkw.clearAll();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("cleanAllSnapshot ");
                                interfaceC2371031Hkw.getName();
                                sb.append("SettingAndAB");
                                C2370841Hkd.LJ("RollBackState", StringBuilderCache.release(sb));
                            }
                            C2370841Hkd.LIZIZ("RollBackState", "End cleanAllSnapshot");
                            this.LIZ.LJFF();
                            return;
                        }
                        C2370841Hkd.LJ("RollBackState", "onEnterState ");
                        int iLIZIZ2 = -1;
                        if (c2370731HkS != null && (c2370731HkS.LIZ() & 2) == 2 && (iLIZIZ = c2370731HkS.LIZIZ()) > -1) {
                            LJIIIZ(iLIZIZ);
                            return;
                        }
                        C2370781HkX.LJIJI.getClass();
                        Iterator it2 = ((ArrayList) this.LIZJ).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((InterfaceC2371031Hkw) it2.next()).LIZ().size() >= 2) {
                                    z = true;
                                    break;
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (c2370731HkS != null) {
                            iLIZIZ2 = c2370731HkS.LIZIZ();
                        }
                        if (z) {
                            this.LIZ.LJIIJJI = true;
                            C2370841Hkd.LJ("RollBackState", "Begin smart rollback");
                            ArrayList arrayList = new ArrayList();
                            ExceptionManager.ExceptionRecord exceptionRecordLIZJ = LJ().LIZJ();
                            if (exceptionRecordLIZJ == null) {
                                C2370771HkW.LJ("can't find enter rollback record");
                                C2370841Hkd.LJ("RollBackState", "can't find enter rollback record");
                            } else {
                                C1302040jsV c1302040jsVLIZ = C1302040jsV.LIZ(exceptionRecordLIZJ);
                                Gson gson2 = C2370771HkW.LIZ;
                                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("crash", c1302040jsVLIZ.LIZLLL());
                                    jSONObject.put("reachType", iLIZIZ2);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf", "rrea5rolbac", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "safemode_reach_roll_back", jSONObject);
                                boolean z2 = false;
                                C2370841Hkd.LIZ(String.format("%s reachType:%d", "safemode_reach_roll_back", Integer.valueOf(iLIZIZ2)));
                                C2370781HkX.LJIJI.getClass();
                                StringBuffer stringBuffer = new StringBuffer();
                                Iterator it3 = ((ArrayList) this.LIZJ).iterator();
                                while (it3.hasNext()) {
                                    InterfaceC2371031Hkw interfaceC2371031Hkw2 = (InterfaceC2371031Hkw) it3.next();
                                    C2370841Hkd.LIZIZ("RollBackState", "Begin rollBack: " + interfaceC2371031Hkw2.toString());
                                    List<C2371091Hl2> listLIZ = interfaceC2371031Hkw2.LIZ();
                                    if (listLIZ.size() >= 2) {
                                        if (interfaceC2371031Hkw2.LIZLLL(listLIZ.get(listLIZ.size() - 2))) {
                                            for (List<C2371091Hl2> listLIZ2 = interfaceC2371031Hkw2.LIZ(); listLIZ2.size() != 0; listLIZ2 = interfaceC2371031Hkw2.LIZ()) {
                                                interfaceC2371031Hkw2.LJ(listLIZ2.get(0));
                                            }
                                            interfaceC2371031Hkw2.getName();
                                            arrayList.add("SettingAndAB");
                                            C2370841Hkd.LJ("RollBackState", "rollBack: " + interfaceC2371031Hkw2.toString() + " successfully");
                                            z2 = true;
                                        } else {
                                            stringBuffer.append(",SettingAndAB");
                                            interfaceC2371031Hkw2.getName();
                                            C2370841Hkd.LIZLLL("RollBackState", "rollBack: " + interfaceC2371031Hkw2.toString() + " failed");
                                        }
                                    } else {
                                        C2370841Hkd.LIZLLL("RollBackState", "rollBack: can't find " + interfaceC2371031Hkw2.toString() + " stable snapshot");
                                    }
                                    C2370841Hkd.LIZIZ("RollBackState", "End rollBack: " + interfaceC2371031Hkw2.toString());
                                }
                                if (z2) {
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    Iterator it4 = arrayList.iterator();
                                    while (it4.hasNext()) {
                                        String str = (String) it4.next();
                                        stringBuffer2.append(',');
                                        stringBuffer2.append(str);
                                    }
                                    C2370821Hkb c2370821HkbLJII = C2370801HkZ.LJIIIZ(this.LIZ.LJIIJ).LJII();
                                    if (c2370821HkbLJII != null) {
                                        try {
                                            new JSONObject().put("settingsAndAB", c2370821HkbLJII.LIZIZ);
                                        } catch (JSONException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.ie.sa.sm.sta3.rol2", "rolbac", "org/json/JSONException", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                        }
                                    }
                                    C1302040jsV.LIZ(exceptionRecordLIZJ);
                                    String strSubstring = stringBuffer2.substring(1);
                                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
                                    JSONObject jSONObject2 = new JSONObject();
                                    try {
                                        jSONObject2.put("cf_names", strSubstring);
                                    } catch (JSONException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.ie.sa.saf", "rdon1rolbac", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                    }
                                    C2370771HkW.LIZJ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2, "safemode_done_roll_back", jSONObject2);
                                }
                                if (stringBuffer.length() > 0) {
                                    C2370771HkW.LJ(stringBuffer.substring(1));
                                }
                                C2370841Hkd.LJ("RollBackState", "End smart rollback result " + z2);
                                this.LIZ.LJIIJJI = false;
                                if (z2) {
                                    C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
                                    C2370841Hkd.LJ("RollBackState", String.format("try to enter mQuietState QuietPeriod: %d", Long.valueOf(c2370781HkX.LJIIL.LIZ().longValue())));
                                    InterfaceC2371071Hl0 interfaceC2371071Hl02 = this.LIZ.LIZLLL;
                                    if (interfaceC2371071Hl02 instanceof QuietState) {
                                        ((QuietState) interfaceC2371071Hl02).LJ = Process.myPid();
                                        C2370841Hkd.LJ("RollBackState", "setEnterQuietStatePid");
                                    }
                                    LJIIIIZZ(this.LIZ.LIZLLL, new C2370721HkR(c2370781HkX.LJIIL.LIZ().longValue(), false, -1, System.currentTimeMillis()));
                                    return;
                                }
                            }
                            i = 3;
                        } else {
                            i = 0;
                        }
                        LJIIIZ(i);
                    }

                    @Override // X.AbstractC2370741HkT, X.InterfaceC2371071Hl0
                    public final void LIZLLL(long j, String str, String str2) {
                        C2370841Hkd.LIZLLL("RollBackState", "find exception in Rolling Back");
                    }
                };
            }
            if (asJsonObject.has("mQuietState")) {
                smartProtectedStateMachine.LIZLLL = (InterfaceC2371071Hl0) GsonProtectorUtils.fromJson(SmartProtectedStateMachine.LJIILIIL, asJsonObject.get("mQuietState").toString(), QuietState.class);
            } else {
                smartProtectedStateMachine.LIZLLL = new QuietState();
            }
            if (asJsonObject.has("mStopState")) {
                smartProtectedStateMachine.LJ = (InterfaceC2371071Hl0) GsonProtectorUtils.fromJson(SmartProtectedStateMachine.LJIILIIL, asJsonObject.get("mStopState").toString(), C2370811Hka.class);
                return smartProtectedStateMachine;
            }
            smartProtectedStateMachine.LJ = new AbstractC2370741HkT() { // from class: X.1Hka
                @Override // X.InterfaceC2371071Hl0
                public final String getName() {
                    return "StopState";
                }

                @Override // X.AbstractC2370741HkT
                public final void LJII(InterfaceC2371071Hl0 interfaceC2371071Hl0) {
                    C2370841Hkd.LJ("StopState", "onExitState: ");
                    if (((Boolean) SafeModeOptConfig.LIZIZ.getValue()).booleanValue()) {
                        C2370801HkZ c2370801HkZLJIIIZ = C2370801HkZ.LJIIIZ(this.LIZ.LJIIJ);
                        c2370801HkZLJIIIZ.LIZLLL = null;
                        c2370801HkZLJIIIZ.LJ = null;
                        c2370801HkZLJIIIZ.LIZIZ.clear();
                        c2370801HkZLJIIIZ.LIZJ = null;
                    }
                }

                @Override // X.AbstractC2370741HkT
                public final void LJI(InterfaceC2371071Hl0 interfaceC2371071Hl0, C2370731HkS c2370731HkS) {
                    if (c2370731HkS instanceof C2370731HkS) {
                        this.LIZIZ = c2370731HkS;
                    }
                    C2370841Hkd.LJ("StopState", "onEnterState: ");
                }
            };
            return smartProtectedStateMachine;
        }
    }

    public final synchronized void LIZJ(long j, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C2370841Hkd.LIZLLL("SmartProtectedStateMachine", String.format("skip handleException crashReason is null", new Object[0]));
            C2370771HkW.LIZIZ(C1302040jsV.LIZIZ(str, str2), 1);
            return;
        }
        if (C440290H8e.LIZ(this.LJIIJ)) {
            C2370841Hkd.LJ("SmartProtectedStateMachine", String.format("has safe mode process so skip this crash", new Object[0]));
            C2370771HkW.LIZIZ(C1302040jsV.LIZIZ(str, str2), 2);
            return;
        }
        C2370841Hkd.LJ("SmartProtectedStateMachine", String.format("crash type: %s reason: %s", str, str2));
        if (!this.LJIIIIZZ && this.LJI == null) {
            C2370841Hkd.LJ("SmartProtectedStateMachine", String.format("try start immediately", new Object[0]));
            LJII();
        }
        if (this.LJI != null) {
            this.LJI.LIZLLL(j, str, str2);
            C2370751HkU.LIZIZ().getClass();
            if (!C337201Cl.LIZ) {
                ExceptionManager.LIZIZ(this.LJIIJ).LJI();
            }
            return;
        }
        C2370771HkW.LIZIZ(C1302040jsV.LIZIZ(str, str2), 3);
    }
}

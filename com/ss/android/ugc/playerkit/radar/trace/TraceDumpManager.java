package com.ss.android.ugc.playerkit.radar.trace;

import X.AbstractC1259290ilY;
import X.C0ITO;
import X.C1260940ioD;
import X.C1260950ioE;
import X.C1261570ipE;
import X.C1282220jMX;
import X.InterfaceC1258320ijz;
import X.InterfaceC1260960ioF;
import com.bytedance.jarvis.scene.VideoPlayMonitorConfig;
import com.bytedance.jarvis.trace.stack.StackTrace;
import com.ss.android.ugc.aweme.scalpel.VideoUploadAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TraceDumpManager {
    public static boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1430));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1429));
    public static InterfaceC1258320ijz LIZLLL;

    public static void LIZ() {
        if (LIZ && LIZLLL != null) {
            StackTrace.capture();
        }
    }

    public static Map LIZIZ() {
        return (Map) LIZJ.getValue();
    }

    public static Map LIZJ() {
        return (Map) LIZIZ.getValue();
    }

    public static void LJIIIIZZ(int i, String str) {
        if (LIZ && str != null) {
            InterfaceC1260960ioF interfaceC1260960ioF = (InterfaceC1260960ioF) LIZIZ().remove(str);
            if (interfaceC1260960ioF != null) {
                interfaceC1260960ioF.stop(i);
            }
            LIZJ().remove(str);
        }
    }

    public static void LJI(int i, String str) {
        if (LIZ && str != null) {
            InterfaceC1260960ioF interfaceC1260960ioF = (InterfaceC1260960ioF) LIZIZ().get(str);
            if (interfaceC1260960ioF != null) {
                interfaceC1260960ioF.LIZ(i, str);
            } else {
                if (LIZLLL == null) {
                    return;
                }
                InterfaceC1260960ioF interfaceC1260960ioF2 = new InterfaceC1260960ioF() { // from class: com.ss.android.ugc.aweme.util.TraceDumpServiceImpl$createPlayTraceDumper$1
                    public long LIZ = -1;
                    public String LIZIZ = "";
                    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1403));
                    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1404));

                    public final C1260940ioD LIZLLL() {
                        return (C1260940ioD) this.LIZLLL.getValue();
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void LIZIZ(String stageName) throws JSONException {
                        Intrinsics.checkNotNullParameter(stageName, "stageName");
                        StackTrace.capture();
                        LIZLLL().LJIIZILJ(stageName);
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void LIZJ(String stageName) throws JSONException {
                        Intrinsics.checkNotNullParameter(stageName, "stageName");
                        StackTrace.capture();
                        LIZLLL().LJIJ(stageName);
                    }

                    public final void LJ(int i2) throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("start_play_time", this.LIZ);
                        jSONObject.put("play_stop_type", i2);
                        jSONObject.put("source_id", this.LIZIZ);
                        C1261570ipE.LJFF(C1282220jMX.LJJJJIZL, System.currentTimeMillis(), jSONObject, null);
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void stop(int i2) throws JSONException {
                        StackTrace.capture();
                        LIZLLL().i = i2;
                        VideoPlayMonitorConfig videoPlayMonitorConfig = AbstractC1259290ilY.l;
                        if (videoPlayMonitorConfig != null && videoPlayMonitorConfig.isOpen()) {
                            ((JSONObject) this.LIZJ.getValue()).put("duration", System.currentTimeMillis() - this.LIZ);
                            if (i2 == 1) {
                                long j = this.LIZ;
                                int playMinDuration = videoPlayMonitorConfig.getPlayMinDuration();
                                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                                if (j > 0 && jCurrentTimeMillis > playMinDuration) {
                                    LIZLLL().j = (JSONObject) this.LIZJ.getValue();
                                    LIZLLL().LJIILLIIL();
                                    LJ(i2);
                                    if (VideoUploadAB.LIZ()) {
                                        C0ITO.LIZ.LIZ().post(new Runnable() { // from class: X.0irH
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                C1274950jAo.LIZ("video_first_frame_probe", C1263480isJ.LIZIZ().LIZ(), 1);
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (i2 == 1) {
                                return;
                            }
                            LIZLLL().j = (JSONObject) this.LIZJ.getValue();
                            LIZLLL().LJIILLIIL();
                            LJ(i2);
                            if (!VideoUploadAB.LIZ()) {
                                return;
                            }
                            C0ITO.LIZ.LIZ().post(new Runnable() { // from class: X.0irH
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1274950jAo.LIZ("video_first_frame_probe", C1263480isJ.LIZIZ().LIZ(), 1);
                                }
                            });
                        }
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void setExtra(String name, Object any) throws JSONException {
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(any, "any");
                        ((JSONObject) this.LIZJ.getValue()).put(name, any);
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void LIZ(int i2, String id) {
                        Intrinsics.checkNotNullParameter(id, "id");
                        this.LIZ = System.currentTimeMillis();
                        this.LIZIZ = id;
                        LIZLLL().g = id;
                        LIZLLL().h = i2;
                        LIZLLL().LJIILL();
                        StackTrace.capture();
                    }
                };
                interfaceC1260960ioF2.LIZ(i, str);
                LIZIZ().put(str, interfaceC1260960ioF2);
            }
        }
    }

    public static void LJII(int i, String str) {
        if (LIZ && str != null) {
            InterfaceC1260960ioF interfaceC1260960ioF = (InterfaceC1260960ioF) LIZJ().get(str);
            if (interfaceC1260960ioF != null) {
                interfaceC1260960ioF.LIZ(i, str);
            } else {
                if (LIZLLL == null) {
                    return;
                }
                InterfaceC1260960ioF interfaceC1260960ioF2 = new InterfaceC1260960ioF() { // from class: com.ss.android.ugc.aweme.util.TraceDumpServiceImpl$createPrepareTraceDumper$1
                    public long LIZ = -1;
                    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1406));
                    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1405));

                    public final C1260950ioE LIZLLL() {
                        return (C1260950ioE) this.LIZIZ.getValue();
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void LIZIZ(String stageName) throws JSONException {
                        Intrinsics.checkNotNullParameter(stageName, "stageName");
                        StackTrace.capture();
                        LIZLLL().LJIIZILJ(stageName);
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void LIZJ(String stageName) throws JSONException {
                        Intrinsics.checkNotNullParameter(stageName, "stageName");
                        StackTrace.capture();
                        LIZLLL().LJIJ(stageName);
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void stop(int i2) {
                        StackTrace.capture();
                        LIZLLL().i = i2;
                        VideoPlayMonitorConfig videoPlayMonitorConfig = AbstractC1259290ilY.l;
                        if (videoPlayMonitorConfig != null && videoPlayMonitorConfig.isOpen()) {
                            long j = this.LIZ;
                            int prepareMinDuration = videoPlayMonitorConfig.getPrepareMinDuration();
                            long jCurrentTimeMillis = System.currentTimeMillis() - j;
                            if (j > 0 && jCurrentTimeMillis > prepareMinDuration) {
                                LIZLLL().j = (JSONObject) this.LIZJ.getValue();
                                LIZLLL().LJIILLIIL();
                            }
                        }
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void setExtra(String name, Object any) throws JSONException {
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(any, "any");
                        ((JSONObject) this.LIZJ.getValue()).put(name, any);
                    }

                    @Override // X.InterfaceC1260960ioF
                    public final void LIZ(int i2, String id) {
                        Intrinsics.checkNotNullParameter(id, "id");
                        this.LIZ = System.currentTimeMillis();
                        LIZLLL().g = id;
                        LIZLLL().h = i2;
                        LIZLLL().LJIILL();
                        StackTrace.capture();
                    }
                };
                interfaceC1260960ioF2.LIZ(i, str);
                LIZJ().put(str, interfaceC1260960ioF2);
            }
        }
    }

    public static void LJFF(Object any, String str, String name) {
        InterfaceC1260960ioF interfaceC1260960ioF;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(any, "any");
        if (str != null && (interfaceC1260960ioF = (InterfaceC1260960ioF) LIZIZ().get(str)) != null) {
            interfaceC1260960ioF.setExtra(name, any);
        }
    }

    public static void LIZLLL(String str, String stageName, boolean z) {
        InterfaceC1260960ioF interfaceC1260960ioF;
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        if (LIZ && str != null) {
            if (z) {
                interfaceC1260960ioF = (InterfaceC1260960ioF) LIZJ().get(str);
            } else {
                interfaceC1260960ioF = (InterfaceC1260960ioF) LIZIZ().get(str);
            }
            if (interfaceC1260960ioF != null) {
                interfaceC1260960ioF.LIZIZ(stageName);
            }
        }
    }

    public static void LJ(String str, String stageName, boolean z) {
        InterfaceC1260960ioF interfaceC1260960ioF;
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        if (LIZ && str != null) {
            if (z) {
                interfaceC1260960ioF = (InterfaceC1260960ioF) LIZJ().get(str);
            } else {
                interfaceC1260960ioF = (InterfaceC1260960ioF) LIZIZ().get(str);
            }
            if (interfaceC1260960ioF != null) {
                interfaceC1260960ioF.LIZJ(stageName);
            }
        }
    }
}

package com.ss.android.ad.splash.core.ui.parallax;

import X.C0IOE;
import X.C0IOF;
import X.C18WZ;
import X.C18XH;
import X.C18XO;
import X.C21331618Tf;
import X.C21349118Zy;
import X.InterfaceC21349318a0;
import X.InterfaceC21354118am;
import Y.ARunnableS380S0100000_44;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.ui.parallax.BDASplashParallaxStrategy;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class BDASplashParallaxStrategy implements InterfaceC21354118am {
    public static final C18XH LJJIIZI = new C18XH();
    public static int LJJIJ;
    public final String LIZ;
    public C21349118Zy LIZIZ;
    public int[] LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public float[] LJIIIZ;
    public float[] LJIIJ;
    public float[] LJIIJJI;
    public float[] LJIIL;
    public InterfaceC21349318a0 LJIILIIL;
    public int LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public float LJIIZILJ;
    public float LJIJ;
    public float LJIJI;
    public int LJIJJ;
    public final double[] LJIJJLI;
    public final ArrayList<Integer> LJIL;
    public final ArrayList<Integer> LJJ;
    public final ArrayList<Integer> LJJI;
    public int LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public final Lazy LJJIIJ;
    public boolean LJJIIJZLJL;
    public long LJJIIZ;

    public static int LJIIJJI(float f, float f2, int i) {
        return (f < f2 ? 1 : 2) | i;
    }

    public static float LJIIL(float f) {
        float f2 = (float) (((f / 3.141592653589793d) / 3) * 8);
        float f3 = 1.0f;
        if (f2 <= 1.0f) {
            f3 = -1.0f;
            if (f2 >= -1.0f) {
                return f2;
            }
        }
        return f3;
    }

    @Override // X.InterfaceC21354118am
    public final void LIZJ(FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public final boolean LJIIIIZZ() {
        C21349118Zy c21349118Zy = this.LIZIZ;
        if ((c21349118Zy != null && c21349118Zy.LIZLLL == 0) || this.LJJIFFI == 3 || this.LJJII == 3 || this.LJJIII == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21354118am
    public final void LIZLLL() {
        this.LJIIIIZZ = 0L;
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = 0.0f;
        }
        this.LJIIIZ = fArr;
        float[] fArr2 = new float[3];
        int i2 = 0;
        do {
            fArr2[i2] = 0.0f;
            i2++;
        } while (i2 < 3);
        this.LJIIJ = fArr2;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILJJIL = 0;
        this.LJIILL = 0L;
        this.LJJIFFI = 0;
        this.LJJII = 0;
        this.LJJIII = 0;
    }

    public final void LJIILJJIL() {
        double[] dArr = this.LJIJJLI;
        int i = (int) dArr[0];
        int i2 = (int) dArr[1];
        int i3 = (int) dArr[2];
        if (i != 0 || i2 != 0 || i3 != 0) {
            this.LJIL.add(Integer.valueOf(i));
            this.LJJ.add(Integer.valueOf(i2));
            this.LJJI.add(Integer.valueOf(i3));
        }
        int length = this.LJIJJLI.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.LJIJJLI[i4] = 0.0d;
        }
    }

    @Override // X.InterfaceC21354118am
    public final void LJ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("twist_clean_list_x", CollectionsKt___CollectionsKt.joinToString$default(this.LJIL, null, null, null, 0, null, null, 63, null));
            jSONObject.put("twist_clean_list_y", CollectionsKt___CollectionsKt.joinToString$default(this.LJJ, null, null, null, 0, null, null, 63, null));
            jSONObject.put("twist_clean_list_z", CollectionsKt___CollectionsKt.joinToString$default(this.LJJI, null, null, null, 0, null, null, 63, null));
            SplashAdLogger.SHOW.aLogI("BDASplashParallaxStrategy", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 0L);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.parallax.BDASplashParallaxStrategy", "sendTwistCleanEventLog", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ() {
        /*
            r8 = this;
            X.18Zy r0 = r8.LIZIZ
            r6 = 1
            if (r0 == 0) goto L60
            X.18Zz r3 = r0.LJFF
            if (r3 == 0) goto L60
            int r0 = r8.LJIILJJIL
            int r2 = r0 + 1
            r8.LJIILJJIL = r2
            int r0 = r3.LIZ
            r7 = 0
            r1 = -1
            if (r0 != 0) goto L36
            int r0 = r3.LIZIZ
            if (r0 == r1) goto L1d
            if (r2 >= r0) goto L1c
            r6 = 0
        L1c:
            return r6
        L1d:
            int r2 = r3.LIZJ
            if (r2 == r1) goto L5f
            long r3 = java.lang.System.currentTimeMillis()
            int r0 = r8.LJIILJJIL
            if (r0 > r6) goto L2c
            r8.LJIILL = r3
            return r7
        L2c:
            long r0 = r8.LJIILL
            long r3 = r3 - r0
            long r1 = (long) r2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L35
            r6 = 0
        L35:
            return r6
        L36:
            if (r0 != r6) goto L5f
            int r0 = r3.LIZIZ
            if (r0 == r1) goto L5d
            if (r2 >= r0) goto L5d
            r5 = 0
        L3f:
            int r2 = r3.LIZJ
            if (r2 == r1) goto L5b
            long r3 = java.lang.System.currentTimeMillis()
            int r0 = r8.LJIILJJIL
            if (r0 > r6) goto L53
            r8.LJIILL = r3
        L4d:
            r0 = 0
        L4e:
            if (r5 == 0) goto L5f
            if (r0 == 0) goto L5f
            return r6
        L53:
            long r0 = r8.LJIILL
            long r3 = r3 - r0
            long r1 = (long) r2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L4d
        L5b:
            r0 = 1
            goto L4e
        L5d:
            r5 = 1
            goto L3f
        L5f:
            return r7
        L60:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.splash.core.ui.parallax.BDASplashParallaxStrategy.LJIIJ():boolean");
    }

    @Override // X.InterfaceC21354118am
    public final void LIZIZ(InterfaceC21349318a0 sensorCallback) {
        Intrinsics.checkNotNullParameter(sensorCallback, "sensorCallback");
        this.LJIILIIL = sensorCallback;
    }

    @Override // X.InterfaceC21354118am
    public final void LJII(SensorEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SensorManager sensorManager = (SensorManager) this.LIZLLL.getValue();
        if (sensorManager != null) {
            sensorManager.unregisterListener(listener);
        }
        this.LJFF = false;
    }

    public BDASplashParallaxStrategy(String mStyleTraceTag) {
        Intrinsics.checkNotNullParameter(mStyleTraceTag, "mStyleTraceTag");
        this.LIZ = mStyleTraceTag;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(105));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(104));
        this.LJI = true;
        float[] fArr = new float[3];
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            fArr[i2] = 0.0f;
        }
        this.LJIIIZ = fArr;
        float[] fArr2 = new float[3];
        int i3 = 0;
        do {
            fArr2[i3] = 0.0f;
            i3++;
        } while (i3 < 3);
        this.LJIIJ = fArr2;
        double[] dArr = new double[3];
        do {
            dArr[i] = 0.0d;
            i++;
        } while (i < 3);
        this.LJIJJLI = dArr;
        this.LJIL = new ArrayList<>();
        this.LJJ = new ArrayList<>();
        this.LJJI = new ArrayList<>();
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(103));
    }

    @Override // X.InterfaceC21354118am
    public final void LJFF(SensorEventListener listener) {
        SensorManager sensorManager;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILLIIL = System.currentTimeMillis();
        this.LJI = true;
        if (this.LJFF || (sensorManager = (SensorManager) this.LIZLLL.getValue()) == null) {
            return;
        }
        boolean zLIZIZ = C18WZ.LIZJ().LIZIZ(listener, sensorManager, 4, 1);
        this.LJFF = zLIZIZ;
        if (!zLIZIZ) {
            this.LJFF = C18WZ.LIZJ().LIZIZ(listener, sensorManager, 9, 1);
        }
        C21349118Zy c21349118Zy = this.LIZIZ;
        if (c21349118Zy != null) {
            float f = c21349118Zy.LIZJ;
            if (f != 0.0f && C18WZ.LIZJ().LIZIZ(listener, sensorManager, 10, 1)) {
                this.LJIIZILJ = (float) Math.pow(f, 2);
            }
        }
    }

    @Override // X.InterfaceC21354118am
    public final boolean LIZ(C21349118Zy parallaxStrategyModel, View rootView, SensorEventListener listener) {
        Intrinsics.checkNotNullParameter(parallaxStrategyModel, "parallaxStrategyModel");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            this.LIZIZ = parallaxStrategyModel;
            LJFF(listener);
            long j = parallaxStrategyModel.LIZ;
            if (j > 0) {
                this.LJII = true;
                TimonTransmit.android_view_View_postDelayed(rootView, new ARunnableS380S0100000_44(this, 103), j);
            }
            this.LJIJI = parallaxStrategyModel.LIZIZ;
            this.LJIJJ = parallaxStrategyModel.LJ;
            if (this.LJFF) {
                LJJIIZI.getClass();
                if (C18XH.LIZ()) {
                    this.LJJIIZ = System.currentTimeMillis();
                    C0IOE c0ioe = new C0IOE(new C0IOF() { // from class: X.18XI
                        @Override // X.C0IOF
                        public final void handleMsg(Message message) {
                            BDASplashParallaxStrategy this$0 = this.a;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            if (message.what == 1) {
                                if (this$0.LJJIIJZLJL) {
                                    BDASplashParallaxStrategy.LJJIIZI.getClass();
                                    C18XH.LIZIZ(true);
                                } else {
                                    if (System.currentTimeMillis() - this$0.LJJIIZ <= ((Number) this$0.LJJIIJ.getValue()).intValue()) {
                                        return;
                                    }
                                    BDASplashParallaxStrategy.LJJIIZI.getClass();
                                    C18XH.LIZIZ(false);
                                    Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                                    C21331618Tf.LIZ().getClass();
                                    HashMap map = new HashMap();
                                    map.put("sence", "parallax_end");
                                    SplashMonitorEventManager.LIZ("bdas_parallax_fallback_monitor", map);
                                }
                            }
                        }
                    });
                    QmiHandler.setName2(c0ioe, "BDASplashParallaxStrategy_delayCheckSensor_weakHandler");
                    c0ioe.sendEmptyMessageDelayed(1, ((Number) this.LJJIIJ.getValue()).intValue());
                }
            }
            return this.LJFF;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.parallax.BDASplashParallaxStrategy", "initRegisterSensor", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC21354118am
    public final void LJI(SensorEvent event, boolean z, int[] twistAngle) {
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(twistAngle, "twistAngle");
        this.LIZJ = twistAngle;
        if (this.LJI) {
            this.LJI = false;
            return;
        }
        if (!this.LJJIIJZLJL) {
            this.LJJIIJZLJL = true;
        }
        int type = event.sensor.getType();
        if (type != 4) {
            if (type != 9) {
                if (type == 10) {
                    float[] fArr = event.values;
                    double d = 2;
                    this.LJIJ = ((float) Math.pow(fArr[0], d)) + ((float) Math.pow(fArr[1], d)) + ((float) Math.pow(fArr[2], d));
                    return;
                }
                return;
            }
            int iIntValue = ((Number) this.LJ.getValue()).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            f2 = 0.0f;
                            f = 0.0f;
                        } else {
                            float[] fArr2 = event.values;
                            f = fArr2[1];
                            f3 = fArr2[0];
                        }
                    } else {
                        float[] fArr3 = event.values;
                        f = -fArr3[0];
                        f3 = fArr3[1];
                    }
                    f2 = -f3;
                } else {
                    float[] fArr4 = event.values;
                    f = -fArr4[1];
                    f2 = fArr4[0];
                }
            } else {
                float[] fArr5 = event.values;
                f = fArr5[0];
                f2 = fArr5[1];
            }
            float f4 = event.values[2];
            if (this.LJIIJJI == null) {
                this.LJIIJJI = new float[]{f, f2, f4};
            }
            if (this.LJIIL == null) {
                this.LJIIL = new float[]{f, f2, f4};
            }
            float f5 = this.LJIIZILJ;
            if (f5 == 0.0f) {
                float[] fArr6 = this.LJIIIZ;
                fArr6[0] = f;
                fArr6[1] = f2;
                fArr6[2] = f4;
            } else if (this.LJIJ < f5) {
                float[] fArr7 = this.LJIIIZ;
                fArr7[0] = f;
                fArr7[1] = f2;
                fArr7[2] = f4;
            } else if (this.LJIJJ == 1) {
                LJIILJJIL();
                float[] fArr8 = this.LJIIJJI;
                if (fArr8 != null) {
                    float[] fArr9 = this.LJIIIZ;
                    fArr8[0] = fArr9[0];
                    fArr8[1] = fArr9[1];
                    fArr8[2] = fArr9[2];
                }
                float[] fArr10 = this.LJIIL;
                if (fArr10 != null) {
                    float[] fArr11 = this.LJIIIZ;
                    fArr10[0] = fArr11[0];
                    fArr10[1] = fArr11[1];
                    fArr10[2] = fArr11[2];
                }
            }
            float[] fArr12 = this.LJIIIZ;
            float f6 = fArr12[0] / 9.8f;
            float f7 = fArr12[1] / 9.8f;
            InterfaceC21349318a0 interfaceC21349318a0 = this.LJIILIIL;
            if (interfaceC21349318a0 != null) {
                interfaceC21349318a0.LIZ(f7, -f6);
            }
            LJIIIZ(false, z, twistAngle);
            return;
        }
        if (this.LJIIIIZZ != 0) {
            float[] fArr13 = event.values;
            float f8 = fArr13[0];
            float f9 = fArr13[1];
            float f10 = fArr13[2];
            float f11 = (event.timestamp - r2) * 1.0E-9f;
            float[] fArr14 = this.LJIIJ;
            fArr14[0] = fArr14[0] + (f8 * f11);
            fArr14[1] = fArr14[1] + (f9 * f11);
            float f12 = this.LJIIZILJ;
            if (f12 == 0.0f) {
                float f13 = this.LJIJI;
                if (f13 == 0.0f) {
                    LJIILL(f8, f9, f10, f11);
                } else if (Math.abs(f8) < f13 && Math.abs(f9) < this.LJIJI && Math.abs(f10) < this.LJIJI) {
                    LJIILL(f8, f9, f10, f11);
                } else if (this.LJIJJ == 1) {
                    LJIILJJIL();
                    float[] fArr15 = this.LJIIIZ;
                    fArr15[0] = 0.0f;
                    fArr15[1] = 0.0f;
                    fArr15[2] = 0.0f;
                }
            } else if (this.LJIJ < f12) {
                LJIILL(f8, f9, f10, f11);
            } else if (this.LJIJJ == 1) {
                LJIILJJIL();
                float[] fArr16 = this.LJIIIZ;
                fArr16[0] = 0.0f;
                fArr16[1] = 0.0f;
                fArr16[2] = 0.0f;
            }
            float fLJIIL = LJIIL(this.LJIIJ[0]);
            float fLJIIL2 = LJIIL(this.LJIIJ[1]);
            InterfaceC21349318a0 interfaceC21349318a02 = this.LJIILIIL;
            if (interfaceC21349318a02 != null) {
                interfaceC21349318a02.LIZ(fLJIIL, fLJIIL2);
            }
            LJIIIZ(true, z, twistAngle);
        }
        this.LJIIIIZZ = event.timestamp;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x014e A[PHI: r6
      0x014e: PHI (r6v1 double) = (r6v0 double), (r6v4 double) binds: [B:79:0x0146, B:81:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(boolean r18, boolean r19, int[] r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.splash.core.ui.parallax.BDASplashParallaxStrategy.LJIIIZ(boolean, boolean, int[]):void");
    }

    public final void LJIILL(float f, float f2, float f3, float f4) {
        float[] fArr = this.LJIIIZ;
        fArr[0] = fArr[0] + (f * f4);
        fArr[1] = fArr[1] + (f2 * f4);
        fArr[2] = fArr[2] + (f3 * f4);
    }

    public final void LJIILIIL(double d, double d2, String str, double d3, double d4, int i) throws JSONException {
        Object objValueOf;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LJIILLIIL);
        boolean zAreEqual = Intrinsics.areEqual("type_gravity", str);
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
        String traceTag = this.LIZ;
        splashMonitorEventManagerLIZ.getClass();
        Intrinsics.checkNotNullParameter(traceTag, "traceTag");
        HashMap map = new HashMap();
        map.put("twist_axis", Integer.valueOf(i));
        map.put("twist_angle", Integer.valueOf((int) d));
        map.put("twist_interval", Integer.valueOf(iCurrentTimeMillis));
        map.put("is_fallback", Integer.valueOf(zAreEqual ? 1 : 0));
        map.put("trace_tag", traceTag);
        C18XO.LIZ().onEvent("bdas_style_twist_click_info", map);
        C21349118Zy c21349118Zy = this.LIZIZ;
        if (c21349118Zy == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("s_twist_delay_after", c21349118Zy.LIZ);
            int[] iArr = this.LIZJ;
            if (iArr != null && iArr.length == 3) {
                jSONObject.put("s_twist_axis_x", Integer.valueOf(iArr[0]));
                int[] iArr2 = this.LIZJ;
                Object objValueOf2 = null;
                if (iArr2 != null) {
                    objValueOf = Integer.valueOf(iArr2[1]);
                } else {
                    objValueOf = null;
                }
                jSONObject.put("s_twist_axis_y", objValueOf);
                int[] iArr3 = this.LIZJ;
                if (iArr3 != null) {
                    objValueOf2 = Integer.valueOf(iArr3[2]);
                }
                jSONObject.put("s_twist_axis_z", objValueOf2);
            }
            jSONObject.put("twist_axis", i);
            jSONObject.put("twist_angle_x", d2);
            jSONObject.put("twist_angle_y", d3);
            jSONObject.put("twist_angle_z", d4);
            jSONObject.put("twist_interval", iCurrentTimeMillis);
            jSONObject.put("sensor_name", str);
            jSONObject.put("trace_tag", this.LIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.parallax.BDASplashParallaxStrategy", "sendTwistEventLog", "org/json/JSONException", ProfileManager.VERSION);
        }
        SplashAdLogger.SHOW.aLogI("BDASplashParallaxStrategy", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 0L);
    }
}

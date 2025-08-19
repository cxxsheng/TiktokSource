package com.ss.android.ugc.aweme.shortvideo.scan.record.orientation;

import X.C1295370jhk;
import X.C683990QlW;
import X.C778700UZt;
import X.InterfaceC684520QmN;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class OrientationSensor implements InterfaceC684520QmN, SensorEventListener {
    public static final double l;

    /* renamed from: m, reason: collision with root package name */
    public static final double f12530m;
    public static final double n;
    public static final double o;
    public static final float p = C778700UZt.LJ;
    public final TokenCert a;
    public final Lazy b;
    public final boolean c;
    public ScreenDirection d;
    public BalanceDirection e;
    public Function1<? super Pair<Integer, Integer>, Unit> f;
    public Function1<? super C683990QlW, Unit> g;
    public long h;
    public long i;
    public final float[] j;
    public boolean k;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // X.InterfaceC684520QmN
    public final void Ia() {
        this.d = ScreenDirection.VERTICAL;
        this.e = BalanceDirection.BALANCE;
        SensorManager sensorManager = (SensorManager) this.b.getValue();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    static {
        double d = 9.81f;
        l = Math.sin(Math.toRadians(C778700UZt.LIZLLL)) * d;
        f12530m = Math.sin(Math.toRadians(C778700UZt.LIZJ)) * d;
        n = Math.cos(Math.toRadians(C778700UZt.LIZ)) * d;
        o = d * Math.cos(Math.toRadians(C778700UZt.LIZIZ));
    }

    public OrientationSensor() {
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-deviceinfo_search_question_accelerometer_sensor");
        this.a = tokenCertWith;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1380));
        this.b = lazy;
        SensorManager sensorManager = (SensorManager) lazy.getValue();
        this.c = (sensorManager == null || SensorEntry.Companion.getDefaultSensor(sensorManager, 1, tokenCertWith) == null) ? false : true;
        this.d = ScreenDirection.VERTICAL;
        this.e = BalanceDirection.BALANCE;
        this.f = AFLambdaS353S0000000_1.get$arr$(412);
        this.g = AFLambdaS371S0000000_16.get$arr$(244);
        this.j = new float[3];
    }

    @Override // X.InterfaceC684520QmN
    public final void cb() {
        Sensor defaultSensor;
        SensorManager sensorManager = (SensorManager) this.b.getValue();
        if (sensorManager != null && (defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, 1, this.a)) != null) {
            SensorManager sensorManager2 = (SensorManager) this.b.getValue();
            if (sensorManager2 != null) {
                sensorManager2.unregisterListener(this);
            }
            SensorManager sensorManager3 = (SensorManager) this.b.getValue();
            if (sensorManager3 != null) {
                if (!HeliosOptimize.shouldSkip(100700, sensorManager3)) {
                    Object[] objArr = {this, defaultSensor, 3};
                    if (!HeliosOptimize.shouldSkip(100700, sensorManager3, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                        extraInfo.setHashTokenValue(-1583984140);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager3, objArr, "boolean", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                            return;
                        }
                    }
                }
                sensorManager3.registerListener(this, defaultSensor, 3);
            }
        }
    }

    @Override // X.InterfaceC684520QmN
    public final void LIZ(Function1<? super C683990QlW, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    @Override // X.InterfaceC684520QmN
    public final void LIZIZ(Function1<? super Pair<Integer, Integer>, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor;
        BalanceDirection balanceDirection;
        double d;
        ScreenDirection screenDirection;
        Pair pair;
        boolean z;
        if (sensorEvent != null && (sensor = sensorEvent.sensor) != null && sensor.getType() == 1) {
            float[] values = sensorEvent.values;
            Intrinsics.checkNotNullExpressionValue(values, "values");
            Float orNull = ArraysKt___ArraysKt.getOrNull(values, 0);
            float[] values2 = sensorEvent.values;
            Intrinsics.checkNotNullExpressionValue(values2, "values");
            Float orNull2 = ArraysKt___ArraysKt.getOrNull(values2, 1);
            float[] values3 = sensorEvent.values;
            Intrinsics.checkNotNullExpressionValue(values3, "values");
            Float orNull3 = ArraysKt___ArraysKt.getOrNull(values3, 2);
            if (orNull != null && orNull2 != null && orNull3 != null) {
                if (!this.k) {
                    this.j[0] = orNull.floatValue();
                    this.j[1] = orNull2.floatValue();
                    this.j[2] = orNull3.floatValue();
                    this.k = true;
                }
                float[] fArr = this.j;
                float f = p;
                float f2 = 1;
                fArr[0] = (fArr[0] * f) + ((f2 - f) * orNull.floatValue());
                float[] fArr2 = this.j;
                fArr2[1] = (fArr2[1] * f) + ((f2 - f) * orNull2.floatValue());
                float[] fArr3 = this.j;
                fArr3[2] = (fArr3[2] * f) + ((f2 - f) * orNull3.floatValue());
                BalanceDirection balanceDirection2 = this.e;
                BalanceDirection balanceDirection3 = BalanceDirection.BALANCE;
                if (balanceDirection2 == balanceDirection3) {
                    if (Math.abs(this.j[2]) < o) {
                        balanceDirection = BalanceDirection.UNBALANCE;
                    } else {
                        balanceDirection = this.e;
                    }
                } else if (Math.abs(this.j[2]) > n) {
                    balanceDirection = balanceDirection3;
                } else {
                    balanceDirection = this.e;
                }
                if (this.e != balanceDirection) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.h > 500) {
                        this.e = balanceDirection;
                        Function1<? super C683990QlW, Unit> function1 = this.g;
                        if (balanceDirection == balanceDirection3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        function1.invoke(new C683990QlW(z, false));
                        this.h = jCurrentTimeMillis;
                    }
                }
                if (this.e == balanceDirection3) {
                    d = f12530m;
                } else {
                    d = l;
                }
                if (Math.abs(this.j[0]) > d) {
                    if (this.j[0] < 0.0f) {
                        screenDirection = ScreenDirection.LEFT_HORIZONTAL;
                    } else {
                        screenDirection = ScreenDirection.RIGHT_HORIZONTAL;
                    }
                } else if (Math.abs(this.j[1]) > d) {
                    if (this.j[1] < 0.0f) {
                        screenDirection = ScreenDirection.VERTICAL_INVERSE;
                    } else {
                        screenDirection = ScreenDirection.VERTICAL;
                    }
                } else {
                    screenDirection = ScreenDirection.UNKNOWN;
                }
                if (screenDirection != ScreenDirection.UNKNOWN && screenDirection != ScreenDirection.VERTICAL_INVERSE && screenDirection != this.d) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jCurrentTimeMillis2 - this.i > 500) {
                        ScreenDirection screenDirection2 = this.d;
                        this.d = screenDirection;
                        Function1<? super Pair<Integer, Integer>, Unit> function12 = this.f;
                        int[] iArr = C1295370jhk.LIZ;
                        int i = iArr[screenDirection2.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    pair = TuplesKt.to(0, 0);
                                } else {
                                    int i2 = iArr[screenDirection.ordinal()];
                                    if (i2 != 1) {
                                        if (i2 != 2) {
                                            pair = TuplesKt.to(0, 0);
                                        } else {
                                            pair = TuplesKt.to(0, 90);
                                        }
                                    } else {
                                        pair = TuplesKt.to(0, -90);
                                    }
                                }
                            } else {
                                int i3 = iArr[screenDirection.ordinal()];
                                if (i3 != 1) {
                                    if (i3 != 3) {
                                        pair = TuplesKt.to(90, 90);
                                    } else {
                                        pair = TuplesKt.to(90, 0);
                                    }
                                } else {
                                    pair = TuplesKt.to(90, 270);
                                }
                            }
                        } else {
                            int i4 = iArr[screenDirection.ordinal()];
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    pair = TuplesKt.to(-90, -90);
                                } else {
                                    pair = TuplesKt.to(-90, 0);
                                }
                            } else {
                                pair = TuplesKt.to(270, 90);
                            }
                        }
                        function12.invoke(pair);
                        this.i = jCurrentTimeMillis2;
                    }
                }
            }
        }
    }
}

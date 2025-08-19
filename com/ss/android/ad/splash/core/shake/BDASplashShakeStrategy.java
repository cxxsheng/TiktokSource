package com.ss.android.ad.splash.core.shake;

import X.C18WZ;
import X.C18YE;
import X.C19517611Hn;
import X.C19522211Jh;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BDASplashShakeStrategy {
    public final C18YE LIZ;
    public final SensorManager LIZIZ;
    public final float LIZJ;
    public float LIZLLL;
    public int LJ;
    public long LJFF;
    public long LJI;
    public final Lazy LJII;
    public final float[] LJIIIIZZ;
    public boolean LJIIIZ;

    public final float[] LIZ() {
        return (float[]) this.LJII.getValue();
    }

    public final boolean LIZIZ() {
        C18YE c18ye = this.LIZ;
        int i = c18ye.LJIILLIIL;
        int i2 = c18ye.LJIIZILJ;
        int i3 = c18ye.LJIJ;
        if (i == -1 && i2 == -1 && i3 == -1) {
            return false;
        }
        return true;
    }

    public final void LIZJ(SensorEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SensorManager sensorManager = this.LIZIZ;
        if (sensorManager != null) {
            C18WZ.LIZJ().LIZIZ(listener, sensorManager, 1, 2);
            if (LIZIZ() && !C18WZ.LIZJ().LIZIZ(listener, sensorManager, 9, 2)) {
                this.LJIIIZ = true;
            }
        }
    }

    public BDASplashShakeStrategy(C18YE mShakeAdInfo) {
        SensorManager sensorManager;
        float f;
        int i;
        Intrinsics.checkNotNullParameter(mShakeAdInfo, "mShakeAdInfo");
        this.LIZ = mShakeAdInfo;
        Object systemService = C18WZ.LJII.getSystemService("sensor");
        if (systemService instanceof SensorManager) {
            sensorManager = (SensorManager) systemService;
        } else {
            sensorManager = null;
        }
        this.LIZIZ = sensorManager;
        this.LIZJ = 324.0f;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(99));
        this.LJIIIIZZ = new float[]{0.0f, 0.0f, 0.0f};
        List<C19517611Hn> list = mShakeAdInfo.LJ;
        Intrinsics.checkNotNullExpressionValue(list, "it.shakeSensitivity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (it.hasNext()) {
                C19517611Hn c19517611Hn = (C19517611Hn) it.next();
                C19522211Jh c19522211Jh = c19517611Hn.LIZ;
                if (c19522211Jh != null && 12 <= (i = c19517611Hn.LIZIZ) && i < 19 && jCurrentTimeMillis >= c19522211Jh.LIZ && jCurrentTimeMillis <= c19522211Jh.LIZIZ) {
                    f = i;
                    break;
                }
            } else {
                f = 18.0f;
                break;
            }
        }
        this.LIZJ = (float) Math.pow(f, 2);
    }
}

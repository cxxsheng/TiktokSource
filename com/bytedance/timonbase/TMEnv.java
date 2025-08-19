package com.bytedance.timonbase;

import android.app.Application;
import android.os.SystemClock;
import com.bytedance.timonbase.pipeline.TimonBasicModeCenter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class TMEnv {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static Application LJ;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static boolean LJIILL;
    public static boolean LJIJI;
    public static boolean LJIJJ;
    public static boolean LJJ;
    public static int LJFF = -1;
    public static String LJI = "";
    public static String LJII = "";
    public static Function0<String> LJIIJ = AFLambdaS325S0000000_27.get$arr$(353);
    public static final String LJIIJJI = "";
    public static String LJIIL = "";
    public static final long LJIILIIL = SystemClock.elapsedRealtime();
    public static boolean LJIILJJIL = true;
    public static boolean LJIILLIIL = true;
    public static boolean LJIIZILJ = true;
    public static boolean LJIJ = true;
    public static final boolean LJIJJLI = true;
    public static boolean LJIL = true;
    public static String LJJI = "";
    public static final long LJJIFFI = System.currentTimeMillis();

    public static boolean LIZ() {
        AtomicBoolean atomicBoolean = TimonBasicModeCenter.LJFF;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            TimonBasicModeCenter.LJ.run();
        }
        return LIZJ;
    }
}

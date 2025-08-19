package com.ss.android.ugc.aweme.message2.onlinelist;

import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC559030LpS;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;

/* loaded from: classes31.dex */
public final class OnlineListMonitor {
    public static InterfaceC559030LpS LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static Disposable LJ;
    public static long LJFF;

    public static void LIZIZ() {
        IMLog2.LJIIJ(IMModuleTag.INIT, "start  monitor observeMsgTabClick ", null);
        LJ = PlatformAbility.LIZIZ.getPerfOpt().LJIIIZ(AFLambdaS394S0000000_36.get$arr$(145), AFLambdaS365S0000000_12.get$arr$(508));
    }

    public static void LIZ(int i, String str) {
        C1849320y7D c1849320y7DLJIJJLI;
        InterfaceC559030LpS interfaceC559030LpS = LIZ;
        if (interfaceC559030LpS != null && (c1849320y7DLJIJJLI = interfaceC559030LpS.LJIJJLI(System.currentTimeMillis() - LIZJ, "post_request_duration")) != null) {
            c1849320y7DLJIJJLI.LJJIFFI("source", str);
            c1849320y7DLJIJJLI.LJIL(i, "status");
            C1866710yZG.LJFF("im_skylight_performance", c1849320y7DLJIJJLI.builder());
        }
    }
}

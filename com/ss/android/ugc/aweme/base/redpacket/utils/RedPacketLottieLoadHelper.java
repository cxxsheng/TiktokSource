package com.ss.android.ugc.aweme.base.redpacket.utils;

import X.C21380218ez;
import X.C21380318f0;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ug.gecko.GeckoClient;
import com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RedPacketLottieLoadHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C21380318f0 c21380318f0, LottieAnimationView rpHeadLottie) {
        boolean z;
        String strLIZ;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(rpHeadLottie, "rpHeadLottie");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadRedPacketHeadLottie is called, lottie is null ? ");
        if (c21380318f0 == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("LottieLoadHelper", StringBuilderCache.release(sb));
        String strLIZJ = null;
        if (c21380318f0 != null) {
            strLIZ = c21380318f0.LIZ();
            strLIZLLL = c21380318f0.LIZLLL();
            strLIZJ = c21380318f0.LIZJ();
        } else {
            strLIZ = null;
            strLIZLLL = null;
        }
        if (strLIZ != null && strLIZLLL != null && strLIZJ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resource/lottie/");
            sb2.append(strLIZJ);
            sb2.append(".json");
            ResLoaderExtensionKt.LIZIZ(rpHeadLottie, strLIZ, StringBuilderCache.release(sb2), strLIZLLL, GeckoClient.LUCKYCAT, new ALambdaS888S0100000_4(rpHeadLottie, 141));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("channel = ");
        sb3.append(strLIZ);
        sb3.append(", lottieCdn = ");
        sb3.append(strLIZLLL);
        sb3.append(", lottieJson = ");
        sb3.append(strLIZJ);
        ALog.i("LottieLoadHelper", StringBuilderCache.release(sb3));
    }

    public static void LIZIZ(C21380218ez c21380218ez, LottieAnimationView lottieAnimationView) {
        boolean z;
        String strLIZ;
        String strLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadTopAtmosphereLottie is called, lottie is null ? ");
        if (c21380218ez == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("LottieLoadHelper", StringBuilderCache.release(sb));
        String strLIZJ = null;
        if (c21380218ez != null) {
            strLIZ = c21380218ez.LIZ();
            strLIZLLL = c21380218ez.LIZLLL();
            strLIZJ = c21380218ez.LIZJ();
        } else {
            strLIZ = null;
            strLIZLLL = null;
        }
        if (strLIZ != null && strLIZLLL != null && strLIZJ != null) {
            if (lottieAnimationView != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resource/lottie/");
                sb2.append(strLIZJ);
                sb2.append(".json");
                ResLoaderExtensionKt.LIZIZ(lottieAnimationView, strLIZ, StringBuilderCache.release(sb2), strLIZLLL, GeckoClient.LUCKYCAT, new ALambdaS888S0100000_4(lottieAnimationView, 142));
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("channel = ");
        sb3.append(strLIZ);
        sb3.append(", lottieCdn = ");
        sb3.append(strLIZLLL);
        sb3.append(", lottieJson = ");
        sb3.append(strLIZJ);
        ALog.i("LottieLoadHelper", StringBuilderCache.release(sb3));
    }
}

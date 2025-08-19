package com.ss.android.ugc.aweme.im.business.baninfo;

import X.C1750190vXK;
import X.C961050b0W;
import X.C961060b0X;
import X.C970330bFU;
import Y.AConsumerS110S0100000_23;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ImBanInfoManager {
    public static C970330bFU LIZ;
    public static volatile boolean LIZIZ;

    public static boolean LIZIZ() {
        C970330bFU c970330bFULIZ;
        long jLongValue;
        Long lLIZIZ;
        Long lLIZIZ2;
        if (!ABIMDisableActionExp.LIZ() || (c970330bFULIZ = LIZ()) == null || !Intrinsics.areEqual(c970330bFULIZ.LIZ(), Boolean.TRUE)) {
            return false;
        }
        if (c970330bFULIZ != null && (lLIZIZ2 = c970330bFULIZ.LIZIZ()) != null) {
            jLongValue = lLIZIZ2.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue * 1000 <= System.currentTimeMillis() && (c970330bFULIZ == null || (lLIZIZ = c970330bFULIZ.LIZIZ()) == null || lLIZIZ.longValue() != -1)) {
            return false;
        }
        return true;
    }

    public static void LIZJ() {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        CommonNetApiUtil.LIZLLL().subscribeOn(Schedulers.io()).doOnError(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(225), 61)).onErrorResumeNext(Observable.empty()).doOnNext(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(226), 61)).subscribe();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public static C970330bFU LIZ() {
        boolean z;
        long jLongValue;
        if (((C961060b0X) ImBanInfoNoticeSettings.LIZIZ.getValue()).LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        C970330bFU c970330bFU = null;
        ?? r5 = 0;
        if (!z) {
            return null;
        }
        C970330bFU c970330bFU2 = LIZ;
        if (c970330bFU2 != null) {
            return c970330bFU2;
        }
        IMKevaConfig.Companion.getClass();
        String imBanInfoSp = C1750190vXK.LIZ().getImBanInfoSp();
        if (imBanInfoSp != null) {
            try {
                r5 = (C970330bFU) GsonUtil.LIZ(imBanInfoSp, C970330bFU.class);
                c970330bFU = r5;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.ban11.imb11", "trlolocimban1i", "java/lang/Exception", ProfileManager.VERSION);
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_BAN;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local banInfo parse error: ");
                sb.append(e);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), r5);
                c970330bFU = r5;
            }
        }
        LIZ = c970330bFU;
        if (c970330bFU != null) {
            Lazy lazy = ImBanInfoNoticeSettings.LIZIZ;
            if (((C961060b0X) lazy.getValue()).LIZIZ() == 1) {
                if ((c970330bFU.LJFF() || ((C961050b0W) ABIMDisableActionExp.LIZIZ.getValue()).LIZIZ()) && ((C961060b0X) lazy.getValue()).LIZIZ() == 1) {
                    LIZJ();
                } else {
                    Long lLIZLLL = c970330bFU.LIZLLL();
                    if (lLIZLLL != null) {
                        jLongValue = lLIZLLL.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jLongValue + (((C961060b0X) lazy.getValue()).LIZLLL() * 60 * 1000) < System.currentTimeMillis()) {
                        LIZJ();
                    }
                }
            }
            return LIZ;
        }
        LIZJ();
        return LIZ;
    }
}

package com.ss.android.ugc.aweme.im.service.experiment;

import X.C1863950yUo;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey(IMOptSubThreadExperiment.KEY_AB_KEVA)
/* loaded from: classes31.dex */
public final class IMOptSubThreadExperiment {

    @Group("优化全开")
    public static final int ALL_OPEN = 63;

    @Group(english = "disable", isDefault = true, value = "不开启任何优化")
    public static final int DISABLE = 0;
    public static final IMOptSubThreadExperiment INSTANCE = new IMOptSubThreadExperiment();
    public static final String KEY_AB_KEVA = "im_opt_sub_thread_exp";

    @Group("优化 IMOptions 获取")
    public static final int OPT_1 = 1;

    @Group("优化 DELETE MESSAGE")
    public static final int OPT_2 = 2;

    @Group("优化 MainThread Opt")
    public static final int OPT_3 = 4;

    @Group("优化 RedPointManager")
    public static final int OPT_4 = 8;

    @Group("其他逻辑优化")
    public static final int OPT_5 = 16;

    @Group("数据库阻塞")
    public static final int OPT_6 = 32;
    public static final int value;

    private final boolean tryDbBlock() {
        return isOpenOpt(32);
    }

    public final boolean optIMOptionsGet() {
        return isOpenOpt(1);
    }

    public final boolean optMainThreadInit() {
        return isOpenOpt(4);
    }

    public final boolean optMessageDelete() {
        return isOpenOpt(2);
    }

    public final boolean optOtherLogic() {
        return isOpenOpt(16);
    }

    @JvmStatic
    public static final boolean optRedPointInit() {
        return INSTANCE.isOpenOpt(8);
    }

    static {
        Keva keva = C1863950yUo.LIZ;
        value = C1863950yUo.LIZ.getInt(KEY_AB_KEVA, 0);
    }

    private final boolean isMainThread() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    private final boolean isOpenOpt(int i) {
        if ((value & i) == i) {
            return true;
        }
        return false;
    }

    public final void updateKeva(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        int intValue = ABManager.getInstance().getIntValue(true, KEY_AB_KEVA, 31744, 0);
        IMLog.i(KEY_AB_KEVA, "updateKeva:" + intValue);
        keva.storeInt(KEY_AB_KEVA, intValue);
    }
}

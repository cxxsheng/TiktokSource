package com.ss.android.ugc.aweme.services;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("nita_new_opt")
/* loaded from: classes.dex */
public final class NitaOptAB {

    @Group("延时策略")
    public static final int DELAY = 1;

    @Group(isDefault = true, value = "不执行")
    public static final int DISABLE = 0;

    @Group("inflate锁")
    public static final int INFLATE_LOCK = 4;

    @Group("锁优化策略")
    public static final int LOCK = 2;

    @Group("打开所有")
    public static final int OPEN_ALL = 127;

    @Group("inflateCancel优化")
    public static final int OPT_INFLATE_CANCEL = 16;

    @Group("relay优化")
    public static final int OPT_INFLATE_RELAY = 32;

    @Group("lifecycle优化")
    public static final int OPT_LIFECYCLE = 8;

    @Group("使用inflateHandler的Looper")
    public static final int OPT_USE_INFLATE_HANDLER = 64;
    public static final NitaOptAB INSTANCE = new NitaOptAB();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.services.NitaOptAB.isEnable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "nita_new_opt", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.NitaOptAB$isEnable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    @JvmStatic
    public static /* synthetic */ void isEnable$annotations() {
    }

    public static final int isEnable() {
        return ((Number) isEnable$delegate.getValue()).intValue();
    }
}

package com.ss.android.ugc.aweme.im.business.b2c.libra;

import X.C1754050vdY;
import X.C1859190yN8;
import Y.AConsumerS123S0100000_36;
import com.ss.android.ugc.aweme.im.business.b2c.libra.IB2CLibraConfigApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class B2CLibraConfigUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(325));
    public static volatile Disposable LIZIZ;

    public static final boolean LIZIZ() {
        return !Intrinsics.areEqual(((C1859190yN8) IMB2CDisableReachMsgHintSetting.LIZIZ.getValue()).LIZ(), Boolean.TRUE);
    }

    public static void LIZ() {
        if (((Boolean) IMB2CDisableServerLibraQuerySetting.LIZ.getValue()).booleanValue()) {
            IMLog iMLog = IMLog.LIZ;
            return;
        }
        Disposable disposable = LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            IMLog iMLog2 = IMLog.LIZ;
        } else {
            if (System.currentTimeMillis() - C1754050vdY.LJ().LIZ.getLong("key_b2c_stranger_libra_query_time", 0L) < 86400000) {
                IMLog iMLog3 = IMLog.LIZ;
                return;
            }
            IMLog iMLog4 = IMLog.LIZ;
            IB2CLibraConfigApi.LIZ.getClass();
            LIZIZ = IB2CLibraConfigApi.Companion.LIZIZ.getValue().getServiceLibraConfig("enter_stranger_box_scene").subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(43), 9), new AConsumerS123S0100000_36((Function1) AFLambdaS365S0000000_12.get$arr$(304), 9));
        }
    }
}

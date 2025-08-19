package com.ss.android.ugc.aweme.pad_impl.device_connect;

import O.O;
import X.C11KT;
import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_api.device_connect.DeviceConnectService;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadMIHandoExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS110S1000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public final class DeviceConnectServiceImpl implements DeviceConnectService {
    public static volatile DeviceConnectServiceImpl LIZ;

    public static DeviceConnectServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (DeviceConnectServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DeviceConnectServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.device_connect.DeviceConnectService
    public final void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (PadMIHandoExperiment.LIZ() && RomUtils.isMiuiRom() && Build.VERSION.SDK_INT >= 29) {
            try {
                C11KT.LIZ.remove(activity.getClass().getName());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.dev5.dev13", "stoxihan3", "java/lang/Exception", ProfileManager.VERSION);
                ALog.i("handover", O.C("stopXiaomiHando 调用异常-", e.getMessage()));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.device_connect.DeviceConnectService
    public final void LIZIZ(String schemeUrl) {
        Intrinsics.checkNotNullParameter(schemeUrl, "schemeUrl");
        if (PadMIHandoExperiment.LIZ() && RomUtils.isMiuiRom() && Build.VERSION.SDK_INT >= 29) {
            try {
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    if (!StringsKt__StringsJVMKt.startsWith$default(schemeUrl, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemeUrl, "https://", false, 2, null)) {
                        C11KT.LIZ(topActivity, null, new ALambdaS110S1000000_12(schemeUrl, 4), 2);
                    } else {
                        C11KT.LIZ(topActivity, new ALambdaS110S1000000_12(schemeUrl, 3), null, 4);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.dev5.dev13", "begxihan3", "java/lang/Exception", ProfileManager.VERSION);
                ALog.i("handover", O.C("beginXiaomiHando 调用异常-", e.getMessage()));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.device_connect.DeviceConnectService
    public final void LIZJ(Activity activity, Function0<? extends Uri> supplier) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        ALog.i("handover", "beginXiaomiHando 调用");
        if (PadMIHandoExperiment.LIZ() && RomUtils.isMiuiRom() && Build.VERSION.SDK_INT >= 29) {
            try {
                ALog.i("MuiHandoHelper", "handover: hando 调用");
                C11KT.LIZ(activity, null, supplier, 2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.dev5.dev13", "begxihan3", "java/lang/Exception", ProfileManager.VERSION);
                ALog.i("handover", O.C("beginXiaomiHando 调用异常-", e.getMessage()));
            }
        }
    }
}

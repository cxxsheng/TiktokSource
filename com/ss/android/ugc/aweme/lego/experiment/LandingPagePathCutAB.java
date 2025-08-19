package com.ss.android.ugc.aweme.lego.experiment;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(LandingPagePathCutAB.key)
/* loaded from: classes21.dex */
public final class LandingPagePathCutAB {
    public static final String AB_REPO_COLD_BOOT = "ab_repo_cold_boot";
    public static final int CUT_DEEPLINK_ACTIVITY_AFTERACTION_APPLICATION = 4;
    public static final int CUT_DEEPLINK_ACTIVITY_BACKGROUND = 2;
    public static final int CUT_DEEPLINK_ACTIVITY_BACKGROUND_PRIORITY = 32;
    public static final int CUT_DEEPLINK_ACTIVITY_FINISH_IN_BACKGROUND = 128;
    public static final int CUT_DEEPLINK_ACTIVITY_HOOK_CALLBACK = 64;
    public static final int CUT_DEEPLINK_ACTIVITY_MESSAGE = 16;
    public static final int CUT_DEEPLINK_ACTIVITY_OPEN_READ_FROM_EXTRA = 8;
    public static final int CUT_DEEPLINK_CUT_CLOSE = 512;
    public static final int CUT_DEEPLINK_HOOK_IN_ONCREATE = 256;
    public static final int CUT_DEEPLINK_IMSDK = 2048;
    public static final int CUT_DEEPLINK_MOVE_MSG = 1024;

    @Group(isDefault = true, value = "关闭裁剪")
    public static final int DEFAULT = 0;
    public static final int OPEN = 1;
    public static final String key = "landing_page_path_cut_ab";
    public static final LandingPagePathCutAB INSTANCE = new LandingPagePathCutAB();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LandingPagePathCutAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ProcessRuntime.INSTANCE.checkProcess(1) && Build.VERSION.SDK_INT >= 28) {
                try {
                    i = Keva.getRepo("ab_repo_cold_boot").getInt(LandingPagePathCutAB.key, 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.LandingPagePathCutAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Integer.valueOf(i);
        }
    });
    public static final Lazy inOpen$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1145));
    public static final Lazy cutDpActivityInBackground$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1136));
    public static final Lazy cutDpActivityAfterActionInApplication$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1134));
    public static final Lazy cutDpActivityOpenReadFromExtra$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1140));
    public static final Lazy cutDpActivityMessage$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1138));
    public static final Lazy cutDpActivityInBackgroundPriority$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1137));
    public static final Lazy cutDpActivityMessageHookCallback$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1139));
    public static final Lazy cutDpActivityFinishInBackground$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1135));
    public static final Lazy cutDpHookInOnCreate$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1142));
    public static final Lazy cutDpCutClose$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1141));
    public static final Lazy cutDpMoveMsg$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1143));
    public static final Lazy cutIMSDK$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1144));

    public final boolean getCutDpActivityAfterActionInApplication() {
        return ((Boolean) cutDpActivityAfterActionInApplication$delegate.getValue()).booleanValue();
    }

    public final boolean getCutDpActivityFinishInBackground() {
        return ((Boolean) cutDpActivityFinishInBackground$delegate.getValue()).booleanValue();
    }

    public final boolean getCutDpActivityInBackground() {
        return ((Boolean) cutDpActivityInBackground$delegate.getValue()).booleanValue();
    }

    public final boolean getCutDpActivityInBackgroundPriority() {
        return ((Boolean) cutDpActivityInBackgroundPriority$delegate.getValue()).booleanValue();
    }

    public final boolean getCutDpActivityMessage() {
        return ((Boolean) cutDpActivityMessage$delegate.getValue()).booleanValue();
    }

    public final boolean getCutDpActivityMessageHookCallback() {
        return ((Boolean) cutDpActivityMessageHookCallback$delegate.getValue()).booleanValue();
    }

    public final boolean getCutDpActivityOpenReadFromExtra() {
        return ((Boolean) cutDpActivityOpenReadFromExtra$delegate.getValue()).booleanValue();
    }

    public final boolean getCutDpCutClose() {
        return ((Boolean) cutDpCutClose$delegate.getValue()).booleanValue();
    }

    public final boolean getCutDpHookInOnCreate() {
        return ((Boolean) cutDpHookInOnCreate$delegate.getValue()).booleanValue();
    }

    public final boolean getCutDpMoveMsg() {
        return ((Boolean) cutDpMoveMsg$delegate.getValue()).booleanValue();
    }

    public final boolean getCutIMSDK() {
        return ((Boolean) cutIMSDK$delegate.getValue()).booleanValue();
    }

    public final boolean getInOpen() {
        return ((Boolean) inOpen$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final void update() {
        int intValue;
        if (ProcessRuntime.INSTANCE.checkProcess(1) && Build.VERSION.SDK_INT >= 28) {
            try {
                Keva repo = Keva.getRepo("ab_repo_cold_boot");
                JsonElement preciseExpValue = LandingPagePathCutABKt.getPreciseExpValue(key);
                if (preciseExpValue != null) {
                    intValue = preciseExpValue.getAsInt();
                } else {
                    intValue = ABManager.getInstance().getIntValue(true, key, 31744, 0);
                }
                repo.storeInt(key, intValue);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.lan38", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}

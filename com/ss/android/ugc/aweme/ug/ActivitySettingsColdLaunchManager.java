package com.ss.android.ugc.aweme.ug;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;

/* loaded from: classes5.dex */
public final class ActivitySettingsColdLaunchManager {
    public static boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile int LIZLLL;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS307S0000000_11.get$arr$(472));

    public static void LIZIZ() {
        LIZJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("separateActivitySettingRequest START retryCount:");
        sb.append(LIZLLL);
        ALog.i("ActivitySettingsColdLaunchManager", StringBuilderCache.release(sb));
        KproPopupRequestManager.LIZ().coldSettingRequest(AFLambdaS383S0000000_25.get$arr$(588), AFLambdaS365S0000000_12.get$arr$(906));
    }

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("coin_business_state", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_coin_business_state_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ug.ActivitySettingsColdLaunchManager", "com.ss.android.ugc.aweme.ug.ActivitySettingsColdLaunchManager", "mobSeparateEvent", "(Ljava/lang/String;)V", "0");
    }
}

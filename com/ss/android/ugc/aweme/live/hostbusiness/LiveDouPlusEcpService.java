package com.ss.android.ugc.aweme.live.hostbusiness;

import X.C1092000ePj;
import X.InterfaceC1801606up;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.DouPlusEntryConfigData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class LiveDouPlusEcpService implements InterfaceC1801606up {
    public static final Lazy<LiveDouPlusEcpService> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS322S0000000_24.get$arr$(545));

    @Override // X.InterfaceC1801606up
    public final Pair<Integer, String> LIZ() {
        String ecpPath;
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f084323);
        try {
            ecpPath = ((DouPlusEntryConfigData) SettingsManager.getInstance().getValue("dou_plus_config_client", DouPlusEntryConfigData.class)).getEcpPath();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ab.dou9", "gecppat", "java/lang/Throwable", ProfileManager.VERSION);
            ecpPath = C1092000ePj.LIZ.getEcpPath();
            if (ecpPath == null) {
            }
        }
        if (ecpPath == null) {
            ecpPath = "/falcon/douyin_falcon/douplus_ecommerce/live_delivery?should_full_screen=true&hide_source=true&loading_bgcolor=00000000&dp_can_gesture_close=1&status_bar_style_type=0&status_bar_color=00000000&dp_max_loading_interval=10&entrance_type=live_before&hide_status_bar=0&container_bgcolor=00000000&hide_nav_bar=1";
        }
        return new Pair<>(numValueOf, ecpPath);
    }
}

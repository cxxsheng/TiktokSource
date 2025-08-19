package com.ss.android.ugc.aweme.playlet.service;

import X.C1114030ezG;
import X.C1114040ezH;
import X.C1694080u4p;
import X.C781610Uea;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletAppWidgetGuideStyleV3StrategyExp;
import com.ss.android.ugc.aweme.playlet.widget.IPlayletAppWidgetGuideService;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PlayletAppWidgetGuideServiceImpl implements IPlayletAppWidgetGuideService {
    public static volatile PlayletAppWidgetGuideServiceImpl LIZIZ;
    public boolean LIZ;

    public static PlayletAppWidgetGuideServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (PlayletAppWidgetGuideServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PlayletAppWidgetGuideServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.widget.IPlayletAppWidgetGuideService
    public final boolean LIZ() {
        return this.LIZ;
    }

    public static IPlayletAppWidgetGuideService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletAppWidgetGuideService.class, false);
        if (serviceFromMap != null) {
            return (IPlayletAppWidgetGuideService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.playlet.widget.IPlayletAppWidgetGuideService
    public final void LIZJ(boolean z) {
        this.LIZ = z;
    }

    public static void LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowGuideReal: ");
        sb.append(str);
        ALog.i("PlayletAppWidgetGuideService", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb2.append(strTryGetDeviceId);
        sb2.append('_');
        sb2.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("playlet_desktop_business", str, "none_guide", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb2), null);
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(true, desktopRequestData);
    }

    public static void LIZLLL(String str, Function1 function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanShowDesktopGuide: ");
        sb.append(str);
        ALog.i("PlayletAppWidgetGuideService", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb2.append(strTryGetDeviceId);
        sb2.append('_');
        sb2.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("playlet_desktop_business", str, "none_guide", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb2), null);
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(function1, (Function1<? super Boolean, Unit>) 75);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS941S0100000_4);
    }

    @Override // com.ss.android.ugc.aweme.playlet.widget.IPlayletAppWidgetGuideService
    public final void LIZIZ(PlayletAppWidgetGuideSource source, String enterFrom, Function0<Unit> function0) {
        boolean z;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!PlayletAppWidgetGuideStyleV3StrategyExp.LIZ()) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Lazy lazy = PlayletAppWidgetGuideStyleV3StrategyExp.LIZIZ;
        if (((C781610Uea) lazy.getValue()).LIZIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((z && C1114040ezH.LIZIZ().contains(source)) || (((C781610Uea) lazy.getValue()).LIZIZ() == 2 && C1114040ezH.LIZ().contains(source))) {
            int i = C1114030ezG.LIZ[source.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                } else if (C1694080u4p.LIZIZ.LJI()) {
                    LIZLLL(enterFrom, new ALambdaS107S1200000_25((Function0) function0, (Function0<Unit>) this, (PlayletAppWidgetGuideServiceImpl) enterFrom, (String) 7));
                    return;
                } else {
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
            }
            LIZLLL(enterFrom, new ALambdaS107S1200000_25((Function0) function0, (Function0<Unit>) this, (PlayletAppWidgetGuideServiceImpl) enterFrom, (String) 6));
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}

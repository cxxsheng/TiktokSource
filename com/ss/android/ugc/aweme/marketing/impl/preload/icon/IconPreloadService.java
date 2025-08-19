package com.ss.android.ugc.aweme.marketing.impl.preload.icon;

import X.C1111820evh;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.local_test.services.IEcomWidgetService;
import com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils;
import com.ss.android.ugc.aweme.marketing.impl.preload.AbstractPreloadService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS188S1200000_25;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IconPreloadService extends AbstractPreloadService {
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(767));

    @Override // com.ss.android.ugc.aweme.marketing.impl.preload.AbstractPreloadService
    public final void LIZJ(final String enterFrom, final ConcurrentHashMap map) {
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1111820evh c1111820evh = (C1111820evh) map.get(enterFrom);
        if (c1111820evh != null) {
            jLIZIZ = c1111820evh.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable(this) { // from class: com.ss.android.ugc.aweme.marketing.impl.preload.icon.IconPreloadService$innerPreloadGuide$1
            public CallbackRunnable _d_p;
            public final /* synthetic */ IconPreloadService b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str = enterFrom;
                Long lValueOf = null;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Default_");
                String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                if (strTryGetDeviceId == null) {
                    strTryGetDeviceId = "empty";
                }
                sb.append(strTryGetDeviceId);
                sb.append('_');
                sb.append(System.currentTimeMillis());
                DesktopRequestData desktopRequestData = new DesktopRequestData("ecom_desktop_icon", str, "none_guide", "", "0", StringBuilderCache.release(sb), null);
                if (CouponUtils.LIZJ()) {
                    lValueOf = Long.valueOf((CouponUtils.LIZIZ() / 60) / 1000);
                }
                DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                ALambdaS188S1200000_25 aLambdaS188S1200000_25 = new ALambdaS188S1200000_25(this.b, (IconPreloadService) map, (ConcurrentHashMap<String, C1111820evh>) enterFrom, (String) 1);
                desktopAppManager.getClass();
                DesktopAppManager.LJIILIIL(desktopRequestData, lValueOf, null, aLambdaS188S1200000_25);
            }
        }, jLIZIZ, TimeUnit.MILLISECONDS);
    }

    @Override // com.ss.android.ugc.aweme.marketing.impl.preload.AbstractPreloadService
    public final void LIZIZ(String enterFrom, Function1<? super Boolean, Unit> function1) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IEcomWidgetService iEcomWidgetService = (IEcomWidgetService) this.LIZIZ.getValue();
        if (iEcomWidgetService != null && iEcomWidgetService.ignoreFrequencyControl()) {
            str = "passAll";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("ecom_desktop_icon", enterFrom, "none_guide", str, "0", StringBuilderCache.release(sb), null);
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(function1, (Function1<? super Boolean, Unit>) 65);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, "ug_desktop_guide", true, null, aLambdaS941S0100000_4);
    }
}

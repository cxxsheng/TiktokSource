package com.tt.miniapphost.ad.util;

import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapphost.util.JsonBuilder;

/* loaded from: classes40.dex */
public class AdMonitorHelper {

    /* renamed from: com.tt.miniapphost.ad.util.AdMonitorHelper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tt$miniapp$ad$model$AdType;

        static {
            int[] iArr = new int[AdType.values().length];
            $SwitchMap$com$tt$miniapp$ad$model$AdType = iArr;
            try {
                iArr[AdType.APP_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.uti.AdMonitorHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_FEED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.min1.ad.uti.AdMonitorHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_EXCITING_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.min1.ad.uti.AdMonitorHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_VIDEO_PATCH_AD_PRE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.min1.ad.uti.AdMonitorHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_VIDEO_PATCH_AD_POST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.min1.ad.uti.AdMonitorHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_INTERSTITIAL.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.min1.ad.uti.AdMonitorHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static int getStatusForAdType(AdType adType) {
        switch (AnonymousClass1.$SwitchMap$com$tt$miniapp$ad$model$AdType[adType.ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            default:
                return -1;
        }
    }

    public static void monitorUnsupportedAd(BdpAppContext bdpAppContext, AdType adType) {
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        int statusForAdType = getStatusForAdType(adType);
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("type", adType.getStrType());
        BdpAppMonitor.statusRate(appInfo, "mp_unsupported_ad", statusForAdType, jsonBuilder.build());
    }

    public static void monitorVideoStatus(BdpAppContext bdpAppContext, int i, boolean z) {
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("inMpSdk", Integer.valueOf(z ? 1 : 0));
        BdpAppMonitor.statusRate(appInfo, "mp_ad_video_status", i, jsonBuilder.build());
    }
}

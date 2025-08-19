package com.ss.android.ugc.aweme.miniapp.ad;

import X.C1532120prb;
import X.C1532150pre;
import android.app.Application;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.service.LynxServiceInitializer;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.util.ProcessUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BdpLynxServiceInitUtils {
    public static final BdpLynxServiceInitUtils LIZ = new BdpLynxServiceInitUtils();
    public static volatile boolean LIZIZ;

    public static void LIZ(Application applicationContext) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (ProcessUtils.isBdpProcess() && !LIZIZ) {
            try {
                BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
                LynxServiceConfig.Builder builder = new LynxServiceConfig.Builder(applicationContext);
                String appId = hostInfo.getAppId();
                Intrinsics.checkNotNullExpressionValue(appId, "getAppId(...)");
                builder.LJ = appId;
                String versionCode = hostInfo.getVersionCode();
                Intrinsics.checkNotNullExpressionValue(versionCode, "getVersionCode(...)");
                builder.LJFF = versionCode;
                String deviceId = hostInfo.getDeviceId("");
                Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                builder.LIZIZ(deviceId);
                hostInfo.isDebugMode();
                String updateVersionCode = hostInfo.getUpdateVersionCode();
                Intrinsics.checkNotNullExpressionValue(updateVersionCode, "getUpdateVersionCode(...)");
                builder.LJII = updateVersionCode;
                String channel = hostInfo.getChannel();
                Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
                builder.LJI = channel;
                C1532150pre c1532150pre = C1532150pre.LJ;
                c1532150pre.getClass();
                String str = C1532120prb.LIZ;
                builder.LIZIZ = "gecko.zijieapi.com";
                Intrinsics.checkNotNullExpressionValue(c1532150pre.LIZ(), "getGeckoAccessKey(...)");
                LynxServiceInitializer.INSTANCE.initialize(builder.LIZ());
                LIZIZ = true;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.ad.BdpLynxServiceInitUtils", "initLynxService", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BdpLynxServiceInitUtils LynxServiceInitializer init fail: ");
                sb.append(thM1869exceptionOrNullimpl);
                BdpLogger.e("LynxServiceInitUtils", StringBuilderCache.release(sb));
            }
        }
    }
}

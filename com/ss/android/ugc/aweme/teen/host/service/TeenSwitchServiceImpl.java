package com.ss.android.ugc.aweme.teen.host.service;

import X.C1305360jxr;
import X.C1312080k8h;
import X.C1495505mY;
import X.C2405091Iym;
import X.C345050DXw;
import com.bytedance.apm.ApmAgent;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.optimize.statistics.FrescoMonitor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.teen.api.ITeenCreationRecordService;
import com.ss.android.ugc.aweme.teen.api.ITeenSwitchService;
import com.ss.android.ugc.aweme.teen.host.service.eyeprotection.EyeProtectionManager;
import com.ss.android.ugc.aweme.teen.host.ui.IPublishResult;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TeenSwitchServiceImpl implements ITeenSwitchService {
    public static volatile TeenSwitchServiceImpl LIZJ;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final C345050DXw LIZIZ = C345050DXw.LIZ;

    public static TeenSwitchServiceImpl LIZ() {
        if (LIZJ == null) {
            synchronized (TeenSwitchServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new TeenSwitchServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenSwitchService
    public final void enterTeenMode() {
        IInterceptor videoRecordInterceptor;
        if (this.LIZ.compareAndSet(false, true)) {
            CrashlyticsWrapper.log(4, "TeenSwitchServiceImpl", "enterTeenMode");
            Npth.addTag("custom_teen_mode", "teen_mode");
            ApmAgent.monitorEvent("teen_mode_launch", null, null, null);
            FrescoMonitor.addMonitorHookV2(this.LIZIZ);
            if (C2405091Iym.LIZ().LIZ()) {
                SmartRouter.addInterceptor(C1312080k8h.a);
            }
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ITeenCreationRecordService iTeenCreationRecordService = (ITeenCreationRecordService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ITeenCreationRecordService.class));
            if (iTeenCreationRecordService != null && (videoRecordInterceptor = iTeenCreationRecordService.getVideoRecordInterceptor()) != null) {
                SmartRouter.addInterceptor(videoRecordInterceptor);
            }
            IPublishResult.LIZ.getClass();
            IPublishResult iPublishResultLIZ = C1305360jxr.LIZ();
            if (iPublishResultLIZ != null) {
                EventBusWrapper.register(iPublishResultLIZ);
            }
            Lazy<EyeProtectionManager> lazy = EyeProtectionManager.LIZLLL;
            C1495505mY.LIZ().LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenSwitchService
    public final void exitTeenMode() {
        IInterceptor videoRecordInterceptor;
        if (this.LIZ.compareAndSet(true, false)) {
            CrashlyticsWrapper.log(4, "TeenSwitchServiceImpl", "exitTeenMode");
            Npth.removeTag("custom_teen_mode");
            FrescoMonitor.removeMonitorHookV2(this.LIZIZ);
            if (C2405091Iym.LIZ().LIZ()) {
                SmartRouter.removeInterceptor(C1312080k8h.a);
            }
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ITeenCreationRecordService iTeenCreationRecordService = (ITeenCreationRecordService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ITeenCreationRecordService.class));
            if (iTeenCreationRecordService != null && (videoRecordInterceptor = iTeenCreationRecordService.getVideoRecordInterceptor()) != null) {
                SmartRouter.removeInterceptor(videoRecordInterceptor);
            }
            IPublishResult.LIZ.getClass();
            IPublishResult iPublishResultLIZ = C1305360jxr.LIZ();
            if (iPublishResultLIZ != null) {
                EventBusWrapper.unregister(iPublishResultLIZ);
            }
            Lazy<EyeProtectionManager> lazy = EyeProtectionManager.LIZLLL;
            C1495505mY.LIZ().LIZIZ();
        }
    }
}

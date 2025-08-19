package com.bytedance.ies.bullet.core;

import X.InterfaceC1529930po4;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.resourceloader.monitor.RLReportInfo;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.utils.Identifier;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RLReportController {
    public static final RLReportController INSTANCE = new RLReportController();
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();

    public final void initRLConfig(String str) {
        if (str == null) {
            str = "default_bid";
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZ;
        if (concurrentHashMap.get(str) == null || Intrinsics.areEqual(concurrentHashMap.get(str), Boolean.FALSE)) {
            RLLogger rLLogger = RLLogger.INSTANCE;
            rLLogger.getClass();
            RLLogger.LIZ("register rl report controller");
            final BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BulletCore init bid == ");
            sb.append(str);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
            ResourceLoader.INSTANCE.with(str, "default_bid").getResourceConfig().setCommonService(new InterfaceC1529930po4() { // from class: X.0pjj
                @Override // X.InterfaceC1529930po4
                public final void LIZ(TaskConfig config, RLReportInfo info) {
                    String string;
                    Identifier identifier;
                    Intrinsics.checkNotNullParameter(config, "config");
                    Intrinsics.checkNotNullParameter(info, "info");
                    IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(config.getMonitorBid(), IMonitorReportService.class);
                    if (iMonitorReportService != null) {
                        ReportInfo reportInfo = new ReportInfo(info.LIZ, null, null, null, null, Boolean.FALSE, null, null);
                        TaskContext taskContext = config.getTaskContext();
                        if (taskContext != null && (identifier = (Identifier) taskContext.LIZ(Identifier.class)) != null) {
                            reportInfo.setPageIdentifier(identifier);
                            reportInfo.setUrl(info.LIZIZ);
                        } else {
                            JSONObject jSONObject = info.LIZLLL;
                            if (jSONObject == null || (string = JSONObjectProtectorUtils.getString(jSONObject, "res_url")) == null) {
                                string = info.LIZIZ;
                            }
                            reportInfo.setUrl(string);
                        }
                        reportInfo.setPlatform(info.LIZJ);
                        reportInfo.setCategory(info.LIZLLL);
                        reportInfo.setMetrics(info.getMetrics());
                        reportInfo.setHighFrequency(info.LJ);
                        reportInfo.setCommon(info.LJFF);
                        reportInfo.setExtra(info.LJI);
                        reportInfo.setVirtualAID(null);
                        reportInfo.setBizTag(null);
                        iMonitorReportService.report(reportInfo);
                    }
                }
            });
            rLLogger.setLogger(new Logger() { // from class: X.0pk2
                @Override // com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger
                public final void d(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    bulletLogger.printLog(msg, LogLevel.D, "XResourceLoader");
                }

                @Override // com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger
                public final void e(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    bulletLogger.printLog(msg, LogLevel.E, "XResourceLoader");
                }

                @Override // com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger
                public final void w(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    bulletLogger.printLog(msg, LogLevel.W, "XResourceLoader");
                }

                @Override // com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger
                public final void e(String msg, Throwable tr) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(tr, "tr");
                    bulletLogger.printReject(tr, msg, "XResourceLoader");
                }
            });
            concurrentHashMap.put(str, Boolean.TRUE);
        }
    }
}

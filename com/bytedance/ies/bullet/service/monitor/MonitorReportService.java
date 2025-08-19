package com.bytedance.ies.bullet.service.monitor;

import X.C1526940pjF;
import X.C823300WBh;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.base.IReportInterceptor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.webview.IHybridMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletMonitorIntercept;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.IReporter;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.Identifier;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.monitor.intercept.BulletTeaReporter;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class MonitorReportService extends BaseBulletService implements IMonitorReportService {
    public static final C1526940pjF Companion = new C1526940pjF();
    public static final Lazy<MonitorReportService> FallbackDefault$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(165));
    public final MonitorConfig config;
    public final ExecutorService singleExecutorService;

    @Deprecated(message = "仅兼容 Lucky, 请勿使用")
    public void onBeforeRealReport(ReportInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.bytedance.ies.bullet.service.base.IMonitorReportService
    public MonitorConfig getMonitorConfig() {
        return this.config;
    }

    public MonitorReportService(MonitorConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        HybridMultiMonitor.getInstance().registerReportInterceptor(new IReportInterceptor() { // from class: X.0pjE
            @Override // com.bytedance.android.monitorV2.base.IReportInterceptor
            public final void onReport(String str, String str2, String str3, JSONObject jSONObject) {
                String strOptString;
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2;
                if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("client_category")) == null || (strOptString = jSONObjectOptJSONObject2.optString("_bid")) == null) {
                    strOptString = "default_bid";
                }
                IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) ServiceCenter.Companion.instance().get(strOptString, IMonitorReportService.class);
                if (iMonitorReportServiceLIZ == null) {
                    MonitorReportService.Companion.getClass();
                    iMonitorReportServiceLIZ = C1526940pjF.LIZ();
                }
                BulletMonitorIntercept intercept = iMonitorReportServiceLIZ.getMonitorConfig().getIntercept();
                if (intercept != null) {
                    intercept.onReport(str, str2, str3, jSONObject);
                }
            }
        });
        this.singleExecutorService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public final void checkFormat(ReportInfo reportInfo) {
        if (reportInfo.getCategory() == null) {
            reportInfo.setCategory(new JSONObject());
        }
        if (reportInfo.getMetrics() == null) {
            reportInfo.setMetrics(new JSONObject());
        }
        if (reportInfo.getCommon() == null) {
            reportInfo.setCommon(new JSONObject());
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IMonitorReportService
    public void report(final ReportInfo info) {
        MonitorSettingsConfig monitorSettingsConfig;
        Intrinsics.checkNotNullParameter(info, "info");
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        Boolean boolValueOf = null;
        if (iBulletSettingsService != null) {
            monitorSettingsConfig = (MonitorSettingsConfig) iBulletSettingsService.obtainSettings(MonitorSettingsConfig.class);
        } else {
            monitorSettingsConfig = null;
        }
        if (!this.config.getLogSwitch() || (monitorSettingsConfig != null && !monitorSettingsConfig.LJFF())) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report blocked: config ");
            sb.append(this.config.getLogSwitch());
            sb.append(", settings ");
            if (monitorSettingsConfig != null) {
                boolValueOf = Boolean.valueOf(monitorSettingsConfig.LJFF());
            }
            sb.append(boolValueOf);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "Monitor-Report");
            return;
        }
        this.singleExecutorService.submit(new Runnable() { // from class: X.0pjG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String url;
                String bizTag;
                KitType kitType;
                int i;
                String strLIZIZ;
                String strLIZ;
                try {
                    IHybridMonitor iHybridMonitor = null;
                    if (!IConditionCallKt.enableALogMemoryLeakFix()) {
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("report ");
                        sb2.append(info.getEventName());
                        sb2.append(", url ");
                        Identifier pageIdentifier = info.getPageIdentifier();
                        if (pageIdentifier != null) {
                            strLIZIZ = pageIdentifier.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        sb2.append(strLIZIZ);
                        sb2.append(", fullUrl ");
                        Identifier pageIdentifier2 = info.getPageIdentifier();
                        if (pageIdentifier2 != null) {
                            strLIZ = pageIdentifier2.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        sb2.append(strLIZ);
                        sb2.append(", category ");
                        sb2.append(info.getCategory());
                        sb2.append(" metrics  ");
                        sb2.append(info.getMetrics());
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "Monitor-Report");
                    }
                    this.checkFormat(info);
                    ReportInfo reportInfo = info;
                    Identifier pageIdentifier3 = reportInfo.getPageIdentifier();
                    if (pageIdentifier3 == null || (url = pageIdentifier3.LIZIZ()) == null) {
                        url = info.getUrl();
                    }
                    reportInfo.setUrl(url);
                    String platform = info.getPlatform();
                    int iIntValue = 2;
                    if (platform == null) {
                        Identifier pageIdentifier4 = info.getPageIdentifier();
                        if (pageIdentifier4 != null) {
                            int i2 = C1170190gRq.LIZ[pageIdentifier4.getKitType().ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    platform = "unknown";
                                } else {
                                    platform = "web";
                                }
                            } else {
                                platform = "lynx";
                            }
                        } else {
                            platform = null;
                        }
                    }
                    JSONObject category = info.getCategory();
                    if (category != null) {
                        MonitorReportService monitorReportService = this;
                        monitorReportService.mergeCategory(category, monitorReportService.config, platform, info.getUrl(), info.getPageIdentifier());
                    }
                    JSONObject common = info.getCommon();
                    if (common != null) {
                        C823300WBh.LIZIZ(common, this.config.getCommon());
                        Identifier pageIdentifier5 = info.getPageIdentifier();
                        if (pageIdentifier5 != null) {
                            kitType = pageIdentifier5.getKitType();
                        } else {
                            kitType = null;
                        }
                        if (kitType == KitType.LYNX) {
                            i = 3;
                        } else {
                            i = 0;
                        }
                        common.put("platform", i);
                    }
                    BulletMonitorIntercept intercept = this.config.getIntercept();
                    if (intercept != null) {
                        intercept.onReport(info);
                    }
                    this.onBeforeRealReport(info);
                    String bizTag2 = info.getBizTag();
                    if (bizTag2 != null && bizTag2.length() != 0) {
                        bizTag = info.getBizTag();
                    } else {
                        String bizTag3 = this.config.getBizTag();
                        if (bizTag3 != null && bizTag3.length() != 0) {
                            bizTag = this.config.getBizTag();
                        } else {
                            bizTag = "bullet_custom_bid";
                        }
                    }
                    String virtualAID = info.getVirtualAID();
                    if (virtualAID == null) {
                        virtualAID = this.config.getVirtualAID();
                    }
                    if (!Intrinsics.areEqual(info.getHighFrequency(), Boolean.TRUE)) {
                        iIntValue = 0;
                    }
                    if (Intrinsics.areEqual(this.getBid(), "BDUG_BID")) {
                        iIntValue = 6;
                    }
                    Integer sampleLevel = info.getSampleLevel();
                    if (sampleLevel != null) {
                        iIntValue = sampleLevel.intValue();
                    }
                    CustomInfo.Builder builder = new CustomInfo.Builder(info.getEventName());
                    builder.setUrl(info.getUrl());
                    builder.setCategory(info.getCategory());
                    builder.setMetric(info.getMetrics());
                    builder.setExtra(info.getExtra());
                    builder.setCommon(info.getCommon());
                    builder.setBid(bizTag);
                    builder.setVirtualAID(virtualAID);
                    builder.setSample(iIntValue);
                    builder.setMonitorId(info.getMonitorId());
                    if (this.config.getCustomReporter() != null) {
                        final Function4<String, Integer, JSONObject, JSONObject, Unit> customReporter = this.config.getCustomReporter();
                        if (customReporter != null) {
                            iHybridMonitor = new IHybridMonitor(customReporter) { // from class: X.0pjH
                                public final /* synthetic */ Function4 LIZ;

                                {
                                    Intrinsics.checkNotNullParameter(customReporter, "function");
                                    this.LIZ = customReporter;
                                }

                                @Override // com.bytedance.android.monitorV2.webview.IHybridMonitor
                                public final /* synthetic */ void monitorStatusAndDuration(String str, int i3, JSONObject jSONObject, JSONObject jSONObject2) {
                                    this.LIZ.invoke(str, Integer.valueOf(i3), jSONObject, jSONObject2);
                                }
                            };
                        }
                        builder.setMonitor(iHybridMonitor);
                    } else {
                        Lazy lazy = BulletTeaReporter.LIZ;
                        BulletTeaReporter.LIZ(this.config, info, bizTag, virtualAID);
                    }
                    HybridMultiMonitor.getInstance().customReport(builder.build());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.mon.MonitorReportService$report$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BulletLogger bulletLogger3 = BulletLogger.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("report failed, ");
                    sb3.append(e.getMessage());
                    bulletLogger3.printLog(StringBuilderCache.release(sb3), LogLevel.E, "Monitor-Report");
                }
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "不推荐使用 reporter/config.customReporter，推荐使用 config.intercept")
    public MonitorReportService(final IReporter reporter, MonitorConfig config) {
        this(config);
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        Intrinsics.checkNotNullParameter(config, "config");
        config.setCustomReporter(new Function4<String, Integer, JSONObject, JSONObject, Unit>() { // from class: com.bytedance.ies.bullet.service.monitor.MonitorReportService.1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num, JSONObject jSONObject, JSONObject jSONObject2) {
                reporter.report(str, num.intValue(), jSONObject, jSONObject2);
                return Unit.INSTANCE;
            }
        });
    }

    public final JSONObject mergeCategory(JSONObject jSONObject, MonitorConfig monitorConfig, String str, String str2, Identifier identifier) throws JSONException {
        String strLIZ;
        JSONObject jSONObject2;
        jSONObject.put("_bid", getBid());
        jSONObject.put("_container", monitorConfig.getContainerName());
        jSONObject.put("_bullet_sdk_version", "9.2.0");
        jSONObject.put("hybrid_platform", str);
        jSONObject.put("url", str2);
        String strDecode = null;
        if (identifier != null) {
            strLIZ = identifier.LIZ();
        } else {
            strLIZ = null;
        }
        jSONObject.put("_full_url", strLIZ);
        if (identifier != null) {
            try {
                if (!identifier.LIZLLL) {
                    Uri fullUrl = Uri.parse(identifier.LIZ());
                    Intrinsics.checkNotNullExpressionValue(fullUrl, "fullUrl");
                    String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(fullUrl, "bdx_monitor_append_params");
                    if (queryParameterSafely != null) {
                        strDecode = URLDecoder.decode(queryParameterSafely, "UTF-8");
                    }
                    identifier.LIZIZ = strDecode;
                    identifier.LIZJ = SchemaUtilsKt.getQueryParameterSafely(fullUrl, "enter_from");
                    identifier.LIZLLL = true;
                }
                String str3 = identifier.LIZIZ;
                if (str3 != null) {
                    jSONObject2 = new JSONObject(str3);
                    String str4 = identifier.LIZJ;
                    if (str4 != null) {
                        jSONObject2.put("enter_from", str4);
                    }
                } else {
                    String str5 = identifier.LIZJ;
                    if (str5 != null) {
                        jSONObject2 = new JSONObject();
                        jSONObject2.put("enter_from", str5);
                    } else {
                        jSONObject2 = new JSONObject();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.ut.Identifier", "getExtraMonitorParams", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                jSONObject2 = new JSONObject();
            }
            C823300WBh.LIZIZ(jSONObject, jSONObject2);
        }
        C823300WBh.LIZIZ(jSONObject, monitorConfig.getCategory());
        return jSONObject;
    }
}

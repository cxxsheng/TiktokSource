package com.ss.android.ugc.aweme.legoImp.task;

import X.C1245740iPh;
import X.C374101Qq;
import X.C386801Vn;
import X.C388301Wc;
import X.InterfaceC1237510iCQ;
import X.InterfaceC1246480iQt;
import X.InterfaceC1246620iR7;
import X.InterfaceC1247880iT9;
import X.InterfaceC1248080iTT;
import X.InterfaceC1248130iTY;
import X.InterfaceC1248140iTZ;
import X.InterfaceC1248590iUI;
import android.app.Application;
import android.content.Context;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.crash.Npth;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.helios.binder.impl.SharingProceedController;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.strategy.StrategyCenter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.SecurityTask;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class SkyEyeTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Context applicationContext;
        if (C374101Qq.LIZ()) {
            return;
        }
        if (C386801Vn.LIZ()) {
            if (C386801Vn.LIZJ()) {
                return;
            }
        } else if (C388301Wc.LIZ()) {
            return;
        }
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        final Application application = (Application) applicationContext;
        if (application != null) {
            C1245740iPh.LIZ().setRuleEngine(new InterfaceC1246620iR7() { // from class: X.0iMT
                @Override // X.InterfaceC1246620iR7
                public final String LJFF(boolean z) {
                    return z ? "guard_fuse" : "guard";
                }

                @Override // X.InterfaceC1246620iR7
                public final void LIZJ(Func func) {
                    Intrinsics.checkNotNullParameter(func, "func");
                    C721202kx.LIZ(func);
                }

                @Override // X.InterfaceC1246620iR7
                public final C722102l6 LIZLLL(Map<String, ?> params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return StrategyCenter.LJFF(params);
                }

                @Override // X.InterfaceC1246620iR7
                public final void LJ(C025X<?> paramGetter) {
                    Intrinsics.checkNotNullParameter(paramGetter, "paramGetter");
                    C721202kx.LJIIJ(paramGetter);
                }
            });
            C1245740iPh.LIZ().setLogger(new InterfaceC1237510iCQ() { // from class: X.0imQ
                @Override // X.InterfaceC1237510iCQ
                public final void LIZ() {
                    ALog.setDebug(true);
                }

                @Override // X.InterfaceC1237510iCQ
                public final boolean LIZIZ() {
                    if (ALog.isInitSuccess() && ALog.sConfig != null) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC1237510iCQ
                public final void d(String tag, String message, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(message, "message");
                    ALog.d(tag, message);
                }

                @Override // X.InterfaceC1237510iCQ
                public final void e(String tag, String message, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(message, "message");
                    ALog.e(tag, message, th);
                }

                @Override // X.InterfaceC1237510iCQ
                public final void i(String tag, String message, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(message, "message");
                    ALog.i(tag, message);
                }

                @Override // X.InterfaceC1237510iCQ
                public final void v(String tag, String message, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(message, "message");
                    ALog.v(tag, message);
                }

                @Override // X.InterfaceC1237510iCQ
                public final void w(String tag, String message, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(message, "message");
                    ALog.w(tag, message, th);
                }

                @Override // X.InterfaceC1237510iCQ
                public final void LIZJ(long j, long j2, final C1247760iSx callback) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    ALog.syncFlush();
                    long j3 = 1000;
                    ApmAgent.activeUploadAlog(ALog.sConfig.getLogDirPath(), j / j3, j2 / j3, "sky_eye_alog_scene", new IALogActiveUploadObserver() { // from class: X.0imS
                        @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
                        public final void flushAlogDataToFile() {
                            ALog.syncFlush();
                        }
                    }, new InterfaceC1286490jTQ() { // from class: X.0iTj
                        @Override // X.InterfaceC1286490jTQ
                        public final void LIZ(JSONObject jSONObject, boolean z) {
                            Object objOpt;
                            if (jSONObject != null) {
                                objOpt = jSONObject.opt("code");
                            } else {
                                objOpt = null;
                            }
                            callback.LIZ(String.valueOf(objOpt), String.valueOf(jSONObject), z);
                        }
                    });
                }
            });
            C1245740iPh.LIZ().setEventMonitor(new InterfaceC1248130iTY() { // from class: X.0iPc
                @Override // X.InterfaceC1248130iTY
                public final void LIZ(String serviceName, RenamedArrayMap renamedArrayMap, RenamedArrayMap renamedArrayMap2, RenamedArrayMap renamedArrayMap3) {
                    JSONObject jSONObject;
                    JSONObject jSONObject2;
                    Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                    JSONObject jSONObject3 = null;
                    if (renamedArrayMap == null) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(renamedArrayMap);
                    }
                    if (renamedArrayMap2 == null) {
                        jSONObject2 = null;
                    } else {
                        jSONObject2 = new JSONObject(renamedArrayMap2);
                    }
                    if (renamedArrayMap3 != null) {
                        jSONObject3 = new JSONObject(renamedArrayMap3);
                    }
                    ApmAgent.monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
                }
            });
            C1245740iPh.LIZ().setAppLog(new InterfaceC1248590iUI() { // from class: X.0iPe
                @Override // X.InterfaceC1248590iUI
                public final void LIZ(JSONObject jSONObject) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("binder_sharing_data", jSONObject, "com.ss.android.ugc.aweme.legoImp.task.SkyEyeTask", "com.ss.android.ugc.aweme.legoImp.task.SkyEyeTask$initSDK$4", "log", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                }
            });
            C1245740iPh.LIZ().setExceptionMonitor(new InterfaceC1248080iTT() { // from class: X.0iAV
                @Override // X.InterfaceC1248080iTT
                public final void LIZ() {
                    Npth.getConfigManager().setDebugMode(true);
                }

                @Override // X.InterfaceC1248080iTT
                public final void LIZIZ(String javaStack, String message, String threadName, Map customData, Map filterData) throws JSONException {
                    Intrinsics.checkNotNullParameter(javaStack, "javaStack");
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(threadName, "threadName");
                    Intrinsics.checkNotNullParameter(customData, "customData");
                    Intrinsics.checkNotNullParameter(filterData, "filterData");
                    EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(new StackTraceElement(C1236320iAV.class.getName(), "", "", 0), javaStack, message, threadName, true, "EnsureNotReachHere", "helios_log_type");
                    Intrinsics.checkNotNullExpressionValue(eventBodyWrapEnsure, "wrapEnsure(...)");
                    for (Map.Entry entry : customData.entrySet()) {
                        eventBodyWrapEnsure.addCustom((String) entry.getKey(), (String) entry.getValue());
                    }
                    for (Map.Entry entry2 : filterData.entrySet()) {
                        eventBodyWrapEnsure.addFilter((String) entry2.getKey(), (String) entry2.getValue());
                    }
                    EventUploadQueue.enqueue(eventBodyWrapEnsure);
                }
            });
            C1245740iPh.LIZ().setStore(new InterfaceC1248140iTZ() { // from class: X.0IVS
                public final Map<String, InterfaceC1247890iTA> LIZ = new LinkedHashMap();

                @Override // X.InterfaceC1248140iTZ
                public final InterfaceC1247890iTA LIZ(String repoName) {
                    Intrinsics.checkNotNullParameter(repoName, "repoName");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(repoName);
                    sb.append('_');
                    sb.append(1);
                    String strRelease = StringBuilderCache.release(sb);
                    InterfaceC1247890iTA interfaceC1247890iTA = (InterfaceC1247890iTA) ((LinkedHashMap) this.LIZ).get(strRelease);
                    if (interfaceC1247890iTA == null) {
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, 1);
                        Intrinsics.checkNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
                        InterfaceC1247890iTA interfaceC1247890iTA2 = new InterfaceC1247890iTA(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo) { // from class: X.0IVR
                            public final Keva LIZ;

                            @Override // X.InterfaceC1247890iTA
                            public final void clear() {
                                this.LIZ.clear();
                            }

                            @Override // X.InterfaceC1247890iTA
                            public final Map<String, ?> getAll() {
                                return this.LIZ.getAll();
                            }

                            @Override // X.InterfaceC1247890iTA
                            public final int LIZ() {
                                return this.LIZ.getInt("helios_pid", -1);
                            }

                            @Override // X.InterfaceC1247890iTA
                            public final void LIZIZ(int i) {
                                this.LIZ.storeInt("helios_pid", i);
                            }

                            {
                                Intrinsics.checkNotNullParameter(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "keva");
                                this.LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
                            }

                            @Override // X.InterfaceC1247890iTA
                            public final long getLong(String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                return this.LIZ.getLong(key, 0L);
                            }

                            @Override // X.InterfaceC1247890iTA
                            public final void remove(String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                this.LIZ.erase(key);
                            }

                            @Override // X.InterfaceC1247890iTA
                            public final String getString(String key, String str) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                String string = this.LIZ.getString(key, str);
                                if (string != null) {
                                    return string;
                                }
                                return str;
                            }

                            @Override // X.InterfaceC1247890iTA
                            public final void putLong(String key, long j) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                this.LIZ.storeLong(key, j);
                            }

                            @Override // X.InterfaceC1247890iTA
                            public final void putString(String key, String value) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                this.LIZ.storeString(key, value);
                            }
                        };
                        ((LinkedHashMap) this.LIZ).get(strRelease);
                        return interfaceC1247890iTA2;
                    }
                    return interfaceC1247890iTA;
                }
            });
            C1245740iPh.LIZ().LIZLLL(new InterfaceC1247880iT9() { // from class: X.0iPj
                @Override // X.InterfaceC1247880iT9
                public final /* synthetic */ void LIZIZ() {
                }

                @Override // X.InterfaceC1247880iT9
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1247880iT9
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1247880iT9
                public final Application getContext() {
                    return application;
                }

                @Override // X.InterfaceC1247880iT9
                public final int getAppId() {
                    return AppContextManager.INSTANCE.getAppId();
                }

                @Override // X.InterfaceC1247880iT9
                public final String getChannel() {
                    return AppContextManager.INSTANCE.getChannel();
                }

                @Override // X.InterfaceC1247880iT9
                public final AbstractC1247490iSW getSettings() {
                    return new AbstractC1247490iSW() { // from class: X.0iPl
                        @Override // X.AbstractC1247490iSW
                        public final C1248410iU0 LIZ() {
                            C1248420iU1 c1248420iU1 = C1248420iU1.LIZ;
                            SettingsManager settingsManager = SettingsManager.getInstance();
                            C1248410iU0 c1248410iU0 = C1248420iU1.LIZIZ;
                            C1248410iU0 c1248410iU02 = (C1248410iU0) settingsManager.getValueSafely("helios_settings", C1248410iU0.class, c1248410iU0);
                            if (c1248410iU02 != null) {
                                return c1248410iU02;
                            }
                            return c1248410iU0;
                        }
                    };
                }

                @Override // X.InterfaceC1247880iT9
                public final boolean LIZ() {
                    Boolean boolIsFirstInstallAndFirstLaunch = Feed0VVManagerUtils.isFirstInstallAndFirstLaunch();
                    Intrinsics.checkNotNullExpressionValue(boolIsFirstInstallAndFirstLaunch, "isFirstInstallAndFirstLaunch(...)");
                    return boolIsFirstInstallAndFirstLaunch.booleanValue();
                }

                @Override // X.InterfaceC1247880iT9
                public final String getDeviceId() {
                    String serverDeviceId = TeaAgent.getServerDeviceId();
                    if (serverDeviceId == null) {
                        return "";
                    }
                    return serverDeviceId;
                }
            }, new InterfaceC1246480iQt(application) { // from class: X.0iPY
                @Override // X.InterfaceC1246480iQt
                public final void LIZ() {
                    this.LIZ.getClass();
                    C1245740iPh.LIZ().LJIIJJI("app_agreement_scene", !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy());
                    C1245740iPh.LIZ().LJIIJJI("guest_mode_scene", ComplianceServiceProvider.businessService().isGuestMode());
                    C1245740iPh.LIZ().LJIIJJI("kids_mode_scene", ComplianceServiceProvider.teenModeService().isTeenModeON());
                    C1245740iPh.LIZ().LJIIL(new InterfaceC1245790iPm() { // from class: X.0309
                        @Override // X.InterfaceC1245790iPm
                        public final boolean LIZ(int i, Set set) {
                            return C814402zz.LIZ.contains(Integer.valueOf(i));
                        }
                    });
                    this.LIZ.getClass();
                    C1245740iPh.LIZ().LJIIIIZZ();
                    C1248420iU1.LIZ.getClass();
                    SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.0iPg
                        @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
                        public final void onChanged() {
                            C1245740iPh.LIZ().LJIILJJIL();
                        }
                    });
                    SharingProceedController.registerProceedControl(SecurityTask.g);
                }
            });
        }
    }
}

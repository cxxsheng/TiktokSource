package com.bytedance.android.service.manager;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.alive.monitor.AliveMonitorService;
import com.bytedance.android.service.manager.alliance.IAllianceService;
import com.bytedance.android.service.manager.client.ai.IClientAiExternalService;
import com.bytedance.android.service.manager.depths.i18n.IDepthsI18nExternalService;
import com.bytedance.android.service.manager.instr.IInstrKaExternalService;
import com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService;
import com.bytedance.android.service.manager.pull.PullExternalService;
import com.bytedance.android.service.manager.push.PushExternalService;
import com.bytedance.android.service.manager.push.notification.IPushNotificationService;
import com.bytedance.android.service.manager.push.trace.PushTraceExternalService;
import com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService;
import com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class PushServiceManager {
    public static volatile AliveMonitorService mAliveMonitorService;
    public static volatile IAllianceService mIAllianceService;
    public static volatile IClientAiExternalService mIClientAiExternalService;
    public static volatile IDepthsI18nExternalService mIDepthsI18nExternalService;
    public static volatile IInstrKaExternalService mIInstrKaExternalService;
    public static volatile IPermissionBootExternalService mIPermissionBootExternalService;
    public static volatile IPushNotificationService mIPushNotificationService;
    public static volatile IPushStatisticsExternalService mIPushStatisticsExternalService;
    public static volatile IRedBadgeExternalService mIRedBadgeExternalService;
    public static volatile PullExternalService mPullExternalService;
    public static volatile PushExternalService mPushExternalService;
    public static volatile PushTraceExternalService mPushTraceExternalService;
    public static volatile PushServiceManager mServiceManagerInstance;
    public Map<String, String> classNameMap;
    public Map<String, Object> instanceManager = new HashMap();

    public PushServiceManager() {
        HashMap map = new HashMap();
        this.classNameMap = map;
        map.put("com.bytedance.android.service.manager.alliance.IAllianceService", "com.bytedance.alliance.core.AllianceServiceImpl");
        this.classNameMap.put("com.bytedance.android.service.manager.push.notification.IPushNotificationService", "com.bytedance.notification.PushNotificationService");
        this.classNameMap.put("com.bytedance.android.service.manager.depths.i18n.IDepthsI18nExternalService", "com.bytedance.android.push.depths.i18n.DepthsI18nExternalServiceProvider");
        this.classNameMap.put("com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService", "com.bytedance.push.android.statistics.PushStatisticsServiceProvider");
        this.classNameMap.put("com.bytedance.android.service.manager.client.ai.IClientAiExternalService", "com.bytedance.push.android.PushClientAiServiceProvider");
        this.classNameMap.put("com.bytedance.android.service.manager.alive.monitor.AliveMonitorService", "com.ss.alive.monitor.AliveMonitorServiceProvider");
        this.classNameMap.put("com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService", "com.ss.android.newmedia.redbadge.RedBadgeServiceProvider");
        this.classNameMap.put("com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService", "com.bytedance.android.push.permission.boot.PermissionBootServiceProvider");
        this.classNameMap.put("com.bytedance.android.service.manager.push.trace.PushTraceExternalService", "com.bytedance.push.trace.PushTraceServiceImpl");
        this.classNameMap.put("com.bytedance.android.service.manager.pull.PullExternalService", "com.ss.android.pull.PullServiceProvider");
        this.classNameMap.put("com.bytedance.android.service.manager.instr.IInstrKaExternalService", "com.bytedance.push.instr.ka.InstrKaExternalServiceProvider");
        this.classNameMap.put("com.bytedance.android.service.manager.push.PushExternalService", "com.bytedance.push.PushServiceProvider");
    }

    public static PushServiceManager get() {
        if (mServiceManagerInstance == null) {
            synchronized (PushServiceManager.class) {
                if (mServiceManagerInstance == null) {
                    mServiceManagerInstance = new PushServiceManager();
                }
            }
        }
        return mServiceManagerInstance;
    }

    public AliveMonitorService getAliveMonitorService() {
        if (mAliveMonitorService == null) {
            synchronized (this) {
                if (mAliveMonitorService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.alive.monitor.AliveMonitorService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.alive.monitor.AliveMonitorService"), "com.bytedance.android.service.manager.alive.monitor.AliveMonitorServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.alive.monitor.AliveMonitorServiceImplOfMock")) != null)) {
                        mAliveMonitorService = (AliveMonitorService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.alive.monitor.AliveMonitorService");
                    }
                }
            }
        }
        return mAliveMonitorService;
    }

    public IAllianceService getIAllianceService() {
        if (mIAllianceService == null) {
            synchronized (this) {
                if (mIAllianceService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.alliance.IAllianceService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.alliance.IAllianceService"), "com.bytedance.android.service.manager.alliance.IAllianceServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.alliance.IAllianceServiceImplOfMock")) != null)) {
                        mIAllianceService = (IAllianceService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.alliance.IAllianceService");
                    }
                }
            }
        }
        return mIAllianceService;
    }

    public IClientAiExternalService getIClientAiExternalService() {
        if (mIClientAiExternalService == null) {
            synchronized (this) {
                if (mIClientAiExternalService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.client.ai.IClientAiExternalService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.client.ai.IClientAiExternalService"), "com.bytedance.android.service.manager.client.ai.IClientAiExternalServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.client.ai.IClientAiExternalServiceImplOfMock")) != null)) {
                        mIClientAiExternalService = (IClientAiExternalService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.client.ai.IClientAiExternalService");
                    }
                }
            }
        }
        return mIClientAiExternalService;
    }

    public IDepthsI18nExternalService getIDepthsI18nExternalService() {
        if (mIDepthsI18nExternalService == null) {
            synchronized (this) {
                if (mIDepthsI18nExternalService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.depths.i18n.IDepthsI18nExternalService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.depths.i18n.IDepthsI18nExternalService"), "com.bytedance.android.service.manager.depths.i18n.IDepthsI18nExternalServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.depths.i18n.IDepthsI18nExternalServiceImplOfMock")) != null)) {
                        mIDepthsI18nExternalService = (IDepthsI18nExternalService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.depths.i18n.IDepthsI18nExternalService");
                    }
                }
            }
        }
        return mIDepthsI18nExternalService;
    }

    public IInstrKaExternalService getIInstrKaExternalService() {
        if (mIInstrKaExternalService == null) {
            synchronized (this) {
                if (mIInstrKaExternalService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.instr.IInstrKaExternalService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.instr.IInstrKaExternalService"), "com.bytedance.android.service.manager.instr.IInstrKaExternalServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.instr.IInstrKaExternalServiceImplOfMock")) != null)) {
                        mIInstrKaExternalService = (IInstrKaExternalService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.instr.IInstrKaExternalService");
                    }
                }
            }
        }
        return mIInstrKaExternalService;
    }

    public IPermissionBootExternalService getIPermissionBootExternalService() {
        if (mIPermissionBootExternalService == null) {
            synchronized (this) {
                if (mIPermissionBootExternalService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService"), "com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalServiceImplOfMock")) != null)) {
                        mIPermissionBootExternalService = (IPermissionBootExternalService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService");
                    }
                }
            }
        }
        return mIPermissionBootExternalService;
    }

    public IPushNotificationService getIPushNotificationService() {
        if (mIPushNotificationService == null) {
            synchronized (this) {
                if (mIPushNotificationService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.push.notification.IPushNotificationService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.push.notification.IPushNotificationService"), "com.bytedance.android.service.manager.push.notification.IPushNotificationServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.push.notification.IPushNotificationServiceImplOfMock")) != null)) {
                        mIPushNotificationService = (IPushNotificationService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.push.notification.IPushNotificationService");
                    }
                }
            }
        }
        return mIPushNotificationService;
    }

    public IPushStatisticsExternalService getIPushStatisticsExternalService() {
        if (mIPushStatisticsExternalService == null) {
            synchronized (this) {
                if (mIPushStatisticsExternalService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService"), "com.bytedance.android.service.manager.statistics.IPushStatisticsExternalServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.statistics.IPushStatisticsExternalServiceImplOfMock")) != null)) {
                        mIPushStatisticsExternalService = (IPushStatisticsExternalService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.statistics.IPushStatisticsExternalService");
                    }
                }
            }
        }
        return mIPushStatisticsExternalService;
    }

    public IRedBadgeExternalService getIRedBadgeExternalService() {
        if (mIRedBadgeExternalService == null) {
            synchronized (this) {
                if (mIRedBadgeExternalService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService"), "com.bytedance.android.service.manager.redbadge.IRedBadgeExternalServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.redbadge.IRedBadgeExternalServiceImplOfMock")) != null)) {
                        mIRedBadgeExternalService = (IRedBadgeExternalService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.redbadge.IRedBadgeExternalService");
                    }
                }
            }
        }
        return mIRedBadgeExternalService;
    }

    public PullExternalService getPullExternalService() {
        if (mPullExternalService == null) {
            synchronized (this) {
                if (mPullExternalService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.pull.PullExternalService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.pull.PullExternalService"), "com.bytedance.android.service.manager.pull.PullExternalServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.pull.PullExternalServiceImplOfMock")) != null)) {
                        mPullExternalService = (PullExternalService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.pull.PullExternalService");
                    }
                }
            }
        }
        return mPullExternalService;
    }

    public PushExternalService getPushExternalService() {
        if (mPushExternalService == null) {
            synchronized (this) {
                if (mPushExternalService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.push.PushExternalService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.push.PushExternalService"), "com.bytedance.android.service.manager.push.PushExternalServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.push.PushExternalServiceImplOfMock")) != null)) {
                        mPushExternalService = (PushExternalService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.push.PushExternalService");
                    }
                }
            }
        }
        return mPushExternalService;
    }

    public PushTraceExternalService getPushTraceExternalService() {
        if (mPushTraceExternalService == null) {
            synchronized (this) {
                if (mPushTraceExternalService == null) {
                    Object objectInstance = getObjectInstance(this.classNameMap.get("com.bytedance.android.service.manager.push.trace.PushTraceExternalService"));
                    if (objectInstance != null || (!TextUtils.equals(this.classNameMap.get("com.bytedance.android.service.manager.push.trace.PushTraceExternalService"), "com.bytedance.android.service.manager.push.trace.PushTraceExternalServiceImplOfMock") && (objectInstance = getObjectInstance("com.bytedance.android.service.manager.push.trace.PushTraceExternalServiceImplOfMock")) != null)) {
                        mPushTraceExternalService = (PushTraceExternalService) objectInstance;
                    } else {
                        throw new RuntimeException("impl class not found for com.bytedance.android.service.manager.push.trace.PushTraceExternalService");
                    }
                }
            }
        }
        return mPushTraceExternalService;
    }

    private Object getObjectInstance(String str) {
        if (this.instanceManager.containsKey(str)) {
            return this.instanceManager.get(str);
        }
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
            this.instanceManager.put(str, objNewInstance);
            return objNewInstance;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.se.man.PushServiceManager", "getObjectInstance", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}

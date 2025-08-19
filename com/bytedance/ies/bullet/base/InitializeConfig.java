package com.bytedance.ies.bullet.base;

import android.app.Application;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.pool.PreRenderConfig;
import com.bytedance.ies.bullet.secure.HybridSecureConfig;
import com.bytedance.ies.bullet.service.base.IALog;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.IPageConfig;
import com.bytedance.ies.bullet.service.base.IPageService;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.IPopupConfig;
import com.bytedance.ies.bullet.service.base.IPreRenderConfig;
import com.bytedance.ies.bullet.service.base.IReporter;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceMap;
import com.bytedance.ies.bullet.service.base.impl.ServiceProvider;
import com.bytedance.ies.bullet.service.base.lynx.ILynxConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.settings.BulletSettingsConfig;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.page.PageService;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.ies.bullet.service.router.IRouterInterceptor;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class InitializeConfig {
    public final Application application;
    public final String bid;
    public DebugInfo debugInfo;
    public Boolean debuggable;
    public ILynxConfig lynxConfig;
    public IPreRenderConfig preRenderConfig;
    public ResourceLoaderConfig resourceLoaderConfig;
    public IRouterInterceptor routerInterceptor;
    public GlobalSchemaConfig schemaConfig;
    public HybridSecureConfig secureConfig;
    public final ServiceMap serviceMap;
    public BulletSettingsConfig settingsConfig;

    private Object[] getObjects() {
        return new Object[]{this.application, this.bid};
    }

    public final InitializeConfig copy(Application application, String bid) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(bid, "bid");
        return new InitializeConfig(application, bid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InitializeConfig) {
            return CheckNpe.checkEqual(((InitializeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public final void setALog(IALog log) {
        Intrinsics.checkNotNullParameter(log, "log");
    }

    public String toString() {
        return CheckNpe.toStringFormat("InitializeConfig:%s,%s", getObjects());
    }

    public final Application getApplication() {
        return this.application;
    }

    public final String getBid() {
        return this.bid;
    }

    public final DebugInfo getDebugInfo$anniex_release() {
        return this.debugInfo;
    }

    public final Boolean getDebuggable$anniex_release() {
        return this.debuggable;
    }

    public final ILynxConfig getLynxConfig() {
        return this.lynxConfig;
    }

    public final IPreRenderConfig getPreRenderConfig$anniex_release() {
        return this.preRenderConfig;
    }

    public final ResourceLoaderConfig getResourceLoaderConfig$anniex_release() {
        return this.resourceLoaderConfig;
    }

    public final IRouterInterceptor getRouterInterceptor$anniex_release() {
        return this.routerInterceptor;
    }

    public final GlobalSchemaConfig getSchemaConfig$anniex_release() {
        return this.schemaConfig;
    }

    public final HybridSecureConfig getSecureConfig$anniex_release() {
        return this.secureConfig;
    }

    public final ServiceMap getServiceMap$anniex_release() {
        return this.serviceMap;
    }

    public final BulletSettingsConfig getSettingsConfig$anniex_release() {
        return this.settingsConfig;
    }

    public final void setDebugInfo$anniex_release(DebugInfo debugInfo) {
        this.debugInfo = debugInfo;
    }

    public final void setDebuggable$anniex_release(Boolean bool) {
        this.debuggable = bool;
    }

    public final void setLynxConfig(ILynxConfig iLynxConfig) {
        this.lynxConfig = iLynxConfig;
    }

    public final void setPreRenderConfig$anniex_release(IPreRenderConfig iPreRenderConfig) {
        this.preRenderConfig = iPreRenderConfig;
    }

    public final void setResourceLoaderConfig$anniex_release(ResourceLoaderConfig resourceLoaderConfig) {
        this.resourceLoaderConfig = resourceLoaderConfig;
    }

    public final void setRouterInterceptor$anniex_release(IRouterInterceptor iRouterInterceptor) {
        this.routerInterceptor = iRouterInterceptor;
    }

    public final void setSchemaConfig$anniex_release(GlobalSchemaConfig globalSchemaConfig) {
        this.schemaConfig = globalSchemaConfig;
    }

    public final void setSecureConfig$anniex_release(HybridSecureConfig hybridSecureConfig) {
        this.secureConfig = hybridSecureConfig;
    }

    public final void setSettingsConfig$anniex_release(BulletSettingsConfig bulletSettingsConfig) {
        this.settingsConfig = bulletSettingsConfig;
    }

    public final void setDebugInfo(DebugInfo config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.debugInfo = config;
    }

    public final void setDebuggable(boolean z) {
        this.debuggable = Boolean.valueOf(z);
    }

    public final void setPreRenderConfig(PreRenderConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.preRenderConfig = config;
    }

    public final void setResourceLoaderConfig(ResourceLoaderConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.resourceLoaderConfig = config;
    }

    public final void setRouterInterceptor(IRouterInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.routerInterceptor = interceptor;
    }

    public final void setSchemaConfig(GlobalSchemaConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.schemaConfig = config;
    }

    public final void setSecureConfig(HybridSecureConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.secureConfig = config;
    }

    public final void setSettingsConfig(BulletSettingsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.settingsConfig = config;
    }

    public final void setPageConfig(IPageConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        addService(IPageService.class, new PageService(config));
    }

    public final void setPopupConfig(IPopupConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        addService(IPopUpService.class, new PopUpService(config));
    }

    public final void setMonitorReportConfig(MonitorConfig monitorConfig) {
        if (monitorConfig == null) {
            monitorConfig = new MonitorConfig("AnnieX");
        }
        addService(IMonitorReportService.class, new MonitorReportService(monitorConfig));
    }

    public InitializeConfig(Application application, String bid) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.application = application;
        this.bid = bid;
        ServiceMap.Builder builder = new ServiceMap.Builder();
        builder.bid(bid);
        this.serviceMap = builder.build();
    }

    public final <T extends IBulletService> void addService(Class<T> cls, T instance) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(instance, "instance");
        ServiceMap serviceMap = this.serviceMap;
        String name = cls.getName();
        Intrinsics.checkNotNullExpressionValue(name, "cls.name");
        serviceMap.put(name, instance);
    }

    public final <T extends IBulletService> void addServiceProvider(Class<T> cls, ServiceProvider<T> providerInstance) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(providerInstance, "providerInstance");
        ServiceMap serviceMap = this.serviceMap;
        String name = cls.getName();
        Intrinsics.checkNotNullExpressionValue(name, "cls.name");
        serviceMap.put(name, providerInstance);
    }

    @Deprecated(message = "不推荐使用 report", replaceWith = @ReplaceWith(expression = "setMonitorReportConfig", imports = {}))
    public final void setMonitorReportConfig(IReporter report, MonitorConfig monitorConfig) {
        Intrinsics.checkNotNullParameter(report, "report");
        if (monitorConfig == null) {
            monitorConfig = new MonitorConfig("AnnieX");
        }
        addService(IMonitorReportService.class, new MonitorReportService(report, monitorConfig));
    }
}

package com.bytedance.ott.sourceui.api.common;

import android.app.Application;
import com.bytedance.ott.cast.entity.api.IInitCallback;
import com.bytedance.ott.cast.entity.trace.ITraceNodeReporter;
import com.bytedance.ott.sourceui.api.bean.IUIConfigSettings;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIAppLogEvent;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIWebCastDepend;
import java.util.HashMap;

/* loaded from: classes44.dex */
public final class CastSourceUIConfig {
    public ICastSourceUIAppLogEvent appLogEvent;
    public Application application;
    public Long bdlinkDiskCacheConnectInterval;
    public boolean bdlinkMultipleIpCorrect;
    public boolean debugMode;
    public ICastSourceUIGlobalDepend depend;
    public boolean enableDLNACache;
    public boolean enableDLNACycleSearch;
    public Boolean enableJMDNS;
    public Boolean enableSSDP;
    public boolean enableSdkReInit;
    public boolean enableSourceIPV6;
    public IInitCallback initCallback;
    public String localProtocols;
    public ICastSourceUIPluginDepend pluginDepend;
    public int pluginLoadingTest;
    public ITraceNodeReporter traceNodeReporter;
    public ICastSourceUIWebCastDepend webCastDepend;
    public String leBoAppKey = "";
    public String leBoAppSecret = "";
    public int enableSSDPBroadcast = -1;
    public int enableSSDPCycleSearch = -1;
    public HashMap<String, Object> extras = new HashMap<>();
    public boolean cloudEnable = true;
    public HashMap<String, IUIConfigSettings> configSettings = new HashMap<>();
    public int notificationIconId = -1;

    public static final class Builder {
        public ICastSourceUIAppLogEvent appLogEvent;
        public final Application application;
        public Long bdlinkDiskCacheConnectInterval;
        public boolean bdlinkMultipleIpCorrect;
        public boolean debugMode;
        public final ICastSourceUIGlobalDepend depend;
        public boolean enableDLNACache;
        public boolean enableDLNACycleSearch;
        public Boolean enableJMDNS;
        public Boolean enableSSDP;
        public boolean enableSdkReInit;
        public boolean enableSourceIPV6;
        public IInitCallback initCallback;
        public String localProtocols;
        public ICastSourceUIPluginDepend pluginDepend;
        public int pluginLoadingTest;
        public ITraceNodeReporter traceReporter;
        public ICastSourceUIWebCastDepend webCastDepend;
        public String leBoAppKey = "";
        public String leBoAppSecret = "";
        public int enableSSDPBroadcast = -1;
        public int enableSSDPCycleSearch = -1;
        public final HashMap<String, Object> extras = new HashMap<>();
        public boolean cloudEnable = true;
        public HashMap<String, IUIConfigSettings> configSettings = new HashMap<>();
        public int notificationIconId = -1;

        public final HashMap<String, Object> getExtras() {
            return this.extras;
        }

        public final CastSourceUIConfig build() {
            boolean z;
            CastSourceUIConfig castSourceUIConfig = new CastSourceUIConfig(this.depend);
            castSourceUIConfig.application = this.application;
            castSourceUIConfig.leBoAppKey = this.leBoAppKey;
            castSourceUIConfig.leBoAppSecret = this.leBoAppSecret;
            castSourceUIConfig.initCallback = this.initCallback;
            if (!this.debugMode) {
                z = false;
            } else {
                z = true;
            }
            castSourceUIConfig.debugMode = z;
            castSourceUIConfig.pluginDepend = this.pluginDepend;
            castSourceUIConfig.appLogEvent = this.appLogEvent;
            castSourceUIConfig.setTraceNodeReporter(this.traceReporter);
            castSourceUIConfig.setLocalProtocols(this.localProtocols);
            castSourceUIConfig.setEnableJMDNS(this.enableJMDNS);
            castSourceUIConfig.setEnableSSDP(this.enableSSDP);
            castSourceUIConfig.setEnableSSDPBroadcast(this.enableSSDPBroadcast);
            castSourceUIConfig.setEnableSSDPCycleSearch(this.enableSSDPCycleSearch);
            castSourceUIConfig.setExtras(this.extras);
            castSourceUIConfig.cloudEnable = this.cloudEnable;
            castSourceUIConfig.webCastDepend = this.webCastDepend;
            castSourceUIConfig.configSettings = this.configSettings;
            castSourceUIConfig.enableDLNACache = this.enableDLNACache;
            castSourceUIConfig.enableDLNACycleSearch = this.enableDLNACycleSearch;
            castSourceUIConfig.enableSdkReInit = this.enableSdkReInit;
            castSourceUIConfig.bdlinkDiskCacheConnectInterval = this.bdlinkDiskCacheConnectInterval;
            castSourceUIConfig.pluginLoadingTest = this.pluginLoadingTest;
            castSourceUIConfig.setNotificationIconId(this.notificationIconId);
            castSourceUIConfig.setEnableSourceIPV6(this.enableSourceIPV6);
            castSourceUIConfig.setBdlinkMultipleIpCorrect(this.bdlinkMultipleIpCorrect);
            return castSourceUIConfig;
        }

        public final Builder withAppLogEvent(ICastSourceUIAppLogEvent iCastSourceUIAppLogEvent) {
            this.appLogEvent = iCastSourceUIAppLogEvent;
            return this;
        }

        public final Builder withCloudEnable(boolean z) {
            this.cloudEnable = z;
            return this;
        }

        public final Builder withConfigSettings(HashMap<String, IUIConfigSettings> map) {
            this.configSettings = map;
            return this;
        }

        public final Builder withDebugMode(boolean z) {
            this.debugMode = z;
            return this;
        }

        public final Builder withEnableDLNACache(boolean z) {
            this.enableDLNACache = z;
            return this;
        }

        public final Builder withEnableDLNACycleSearch(boolean z) {
            this.enableDLNACycleSearch = z;
            return this;
        }

        public final Builder withEnableNotification(int i) {
            this.notificationIconId = i;
            return this;
        }

        public final Builder withEnableSSDPBroadcast(int i) {
            this.enableSSDPBroadcast = i;
            return this;
        }

        public final Builder withEnableSSDPCycleSearch(int i) {
            this.enableSSDPCycleSearch = i;
            return this;
        }

        public final Builder withEnableSdkReInit(boolean z) {
            this.enableSdkReInit = z;
            return this;
        }

        public final Builder withEnableSourceIPV6(boolean z) {
            this.enableSourceIPV6 = z;
            return this;
        }

        public final Builder withInitCallback(IInitCallback iInitCallback) {
            this.initCallback = iInitCallback;
            return this;
        }

        public final Builder withLocalProtocols(String str) {
            this.localProtocols = str;
            return this;
        }

        public final Builder withPluginDepend(ICastSourceUIPluginDepend iCastSourceUIPluginDepend) {
            this.pluginDepend = iCastSourceUIPluginDepend;
            return this;
        }

        public final Builder withPluginLoadingTest(int i) {
            this.pluginLoadingTest = i;
            return this;
        }

        public final Builder withTraceReporter(ITraceNodeReporter iTraceNodeReporter) {
            this.traceReporter = iTraceNodeReporter;
            return this;
        }

        public final Builder withWebCastDepend(ICastSourceUIWebCastDepend iCastSourceUIWebCastDepend) {
            this.webCastDepend = iCastSourceUIWebCastDepend;
            return this;
        }

        public final Builder withbdlinkMultipleIpCorrect(boolean z) {
            this.bdlinkMultipleIpCorrect = z;
            return this;
        }

        public final Builder withBDLinkDiskCacheConnectInterval(long j) {
            this.bdlinkDiskCacheConnectInterval = Long.valueOf(j);
            return this;
        }

        public final Builder withEnableJMDNS(boolean z) {
            this.enableJMDNS = Boolean.valueOf(z);
            return this;
        }

        public final Builder withEnableSSDP(boolean z) {
            this.enableSSDP = Boolean.valueOf(z);
            return this;
        }

        public final Builder putExtra(String str, Object obj) {
            this.extras.put(str, obj);
            return this;
        }

        public final Builder withLeBoAppKeyAndSecret(String str, String str2) {
            this.leBoAppKey = str;
            this.leBoAppSecret = str2;
            return this;
        }

        public Builder(Application application, ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
            this.application = application;
            this.depend = iCastSourceUIGlobalDepend;
        }
    }

    public final ICastSourceUIAppLogEvent getAppLogEvent() {
        return this.appLogEvent;
    }

    public final Application getApplication() {
        return this.application;
    }

    public final Long getBdlinkDiskCacheConnectInterval() {
        return this.bdlinkDiskCacheConnectInterval;
    }

    public final boolean getBdlinkMultipleIpCorrect() {
        return this.bdlinkMultipleIpCorrect;
    }

    public final boolean getCloudEnable() {
        return this.cloudEnable;
    }

    public final HashMap<String, IUIConfigSettings> getConfigSettings() {
        return this.configSettings;
    }

    public final boolean getDebugMode() {
        return this.debugMode;
    }

    public final ICastSourceUIGlobalDepend getDepend() {
        return this.depend;
    }

    public final boolean getEnableDLNACache() {
        return this.enableDLNACache;
    }

    public final boolean getEnableDLNACycleSearch() {
        return this.enableDLNACycleSearch;
    }

    public final Boolean getEnableJMDNS() {
        return this.enableJMDNS;
    }

    public final Boolean getEnableSSDP() {
        return this.enableSSDP;
    }

    public final int getEnableSSDPBroadcast() {
        return this.enableSSDPBroadcast;
    }

    public final int getEnableSSDPCycleSearch() {
        return this.enableSSDPCycleSearch;
    }

    public final boolean getEnableSdkReInit() {
        return this.enableSdkReInit;
    }

    public final boolean getEnableSourceIPV6() {
        return this.enableSourceIPV6;
    }

    public final HashMap<String, Object> getExtras() {
        return this.extras;
    }

    public final IInitCallback getInitCallback() {
        return this.initCallback;
    }

    public final String getLeBoAppKey() {
        return this.leBoAppKey;
    }

    public final String getLeBoAppSecret() {
        return this.leBoAppSecret;
    }

    public final String getLocalProtocols() {
        return this.localProtocols;
    }

    public final int getNotificationIconId() {
        return this.notificationIconId;
    }

    public final ICastSourceUIPluginDepend getPluginDepend() {
        return this.pluginDepend;
    }

    public final int getPluginLoadingTest() {
        return this.pluginLoadingTest;
    }

    public final ITraceNodeReporter getTraceNodeReporter() {
        return this.traceNodeReporter;
    }

    public final ICastSourceUIWebCastDepend getWebCastDepend() {
        return this.webCastDepend;
    }

    public final void setBdlinkMultipleIpCorrect(boolean z) {
        this.bdlinkMultipleIpCorrect = z;
    }

    public final void setDepend(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
        this.depend = iCastSourceUIGlobalDepend;
    }

    public final void setEnableJMDNS(Boolean bool) {
        this.enableJMDNS = bool;
    }

    public final void setEnableSSDP(Boolean bool) {
        this.enableSSDP = bool;
    }

    public final void setEnableSSDPBroadcast(int i) {
        this.enableSSDPBroadcast = i;
    }

    public final void setEnableSSDPCycleSearch(int i) {
        this.enableSSDPCycleSearch = i;
    }

    public final void setEnableSourceIPV6(boolean z) {
        this.enableSourceIPV6 = z;
    }

    public final void setExtras(HashMap<String, Object> map) {
        this.extras = map;
    }

    public final void setLocalProtocols(String str) {
        this.localProtocols = str;
    }

    public final void setNotificationIconId(int i) {
        this.notificationIconId = i;
    }

    public final void setTraceNodeReporter(ITraceNodeReporter iTraceNodeReporter) {
        this.traceNodeReporter = iTraceNodeReporter;
    }

    public CastSourceUIConfig(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
        this.depend = iCastSourceUIGlobalDepend;
    }
}

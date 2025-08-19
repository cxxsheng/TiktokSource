package com.bytedance.ies.bullet.service.base.resourceloader.config;

import X.InterfaceC1529930po4;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.resourceloader.monitor.RLReportInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ResourceLoaderConfig {
    public String appId;
    public String appVersion;
    public int captureFrequency;
    public InterfaceC1529930po4 commonService;
    public Map<String, String> defaultPrefix2Ak;
    public GeckoConfig dftGeckoCfg;
    public String did;
    public ICdnDownloadDepender downloadDepender;
    public boolean enableMemCache;
    public boolean enableNegotiation;
    public boolean enableParseInSingleCycle;
    public boolean enableRemoteConfig;
    public Map<String, GeckoConfig> geckoConfigs;
    public Object geckoNetworkImpl;
    public Object geckoXNetworkImpl;
    public int highMaxMem;
    public String host;
    public boolean isDebug;
    public int maxMem;
    public List<String> prefix;
    public String region;
    public List<String> sampleWhiteList;

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final int getCaptureFrequency() {
        return this.captureFrequency;
    }

    public final InterfaceC1529930po4 getCommonService() {
        return this.commonService;
    }

    public final Map<String, String> getDefaultPrefix2Ak() {
        return this.defaultPrefix2Ak;
    }

    public final GeckoConfig getDftGeckoCfg() {
        return this.dftGeckoCfg;
    }

    public final String getDid() {
        return this.did;
    }

    public final ICdnDownloadDepender getDownloadDepender() {
        return this.downloadDepender;
    }

    public final boolean getEnableMemCache() {
        return this.enableMemCache;
    }

    public final boolean getEnableNegotiation() {
        return this.enableNegotiation;
    }

    public final boolean getEnableParseInSingleCycle() {
        return this.enableParseInSingleCycle;
    }

    public final boolean getEnableRemoteConfig() {
        return this.enableRemoteConfig;
    }

    public final Map<String, GeckoConfig> getGeckoConfigs() {
        return this.geckoConfigs;
    }

    public final Object getGeckoNetworkImpl() {
        return this.geckoNetworkImpl;
    }

    public final Object getGeckoXNetworkImpl() {
        return this.geckoXNetworkImpl;
    }

    public final int getHighMaxMem() {
        return this.highMaxMem;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getMaxMem() {
        return this.maxMem;
    }

    public final List<String> getPrefix() {
        return this.prefix;
    }

    public final String getRegion() {
        return this.region;
    }

    public final List<String> getSampleWhiteList() {
        return this.sampleWhiteList;
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{[host]=");
        sb.append(this.host);
        sb.append(",[region]=");
        sb.append(this.region);
        sb.append(",[prefix]=");
        String string = Arrays.toString(this.prefix.toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append(",[appId]=");
        sb.append(this.appId);
        sb.append(",[appVersion]=");
        sb.append(this.appVersion);
        sb.append(",[did]=");
        sb.append(this.did);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setCaptureFrequency(int i) {
        this.captureFrequency = i;
    }

    public final void setDebug(boolean z) {
        this.isDebug = z;
    }

    public final void setEnableMemCache(boolean z) {
        this.enableMemCache = z;
    }

    public final void setEnableNegotiation(boolean z) {
        this.enableNegotiation = z;
    }

    public final void setEnableParseInSingleCycle(boolean z) {
        this.enableParseInSingleCycle = z;
    }

    public final void setEnableRemoteConfig(boolean z) {
        this.enableRemoteConfig = z;
    }

    public final void setGeckoNetworkImpl(Object obj) {
        this.geckoNetworkImpl = obj;
    }

    public final void setGeckoXNetworkImpl(Object obj) {
        this.geckoXNetworkImpl = obj;
    }

    public final void setHighMaxMem(int i) {
        this.highMaxMem = i;
    }

    public final void setMaxMem(int i) {
        this.maxMem = i;
    }

    public final void setAppId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appId = str;
    }

    public final void setAppVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setCommonService(InterfaceC1529930po4 interfaceC1529930po4) {
        Intrinsics.checkNotNullParameter(interfaceC1529930po4, "<set-?>");
        this.commonService = interfaceC1529930po4;
    }

    public final void setDefaultPrefix2Ak(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.defaultPrefix2Ak = map;
    }

    public final void setDftGeckoCfg(GeckoConfig geckoConfig) {
        Intrinsics.checkNotNullParameter(geckoConfig, "<set-?>");
        this.dftGeckoCfg = geckoConfig;
    }

    public final void setDid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.did = str;
    }

    public final void setDownloadDepender(ICdnDownloadDepender iCdnDownloadDepender) {
        Intrinsics.checkNotNullParameter(iCdnDownloadDepender, "<set-?>");
        this.downloadDepender = iCdnDownloadDepender;
    }

    public final void setGeckoConfigs(Map<String, GeckoConfig> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.geckoConfigs = map;
    }

    public final void setHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.host = str;
    }

    public final void setPrefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.prefix = list;
    }

    public final void setRegion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.region = str;
    }

    public final void setSampleWhiteList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sampleWhiteList = list;
    }

    public final GeckoConfig getGeckoConfig(String ak) {
        Intrinsics.checkNotNullParameter(ak, "ak");
        GeckoConfig geckoConfig = this.geckoConfigs.get(ak);
        if (geckoConfig == null) {
            return this.dftGeckoCfg;
        }
        return geckoConfig;
    }

    public ResourceLoaderConfig(String host, String region, List<String> prefix, String appId, String appVersion, String did, GeckoConfig dftGeckoCfg, Map<String, GeckoConfig> geckoConfigs, ICdnDownloadDepender downloadDepender, Object obj, Object obj2, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(dftGeckoCfg, "dftGeckoCfg");
        Intrinsics.checkNotNullParameter(geckoConfigs, "geckoConfigs");
        Intrinsics.checkNotNullParameter(downloadDepender, "downloadDepender");
        this.host = host;
        this.region = region;
        this.prefix = prefix;
        this.appId = appId;
        this.appVersion = appVersion;
        this.did = did;
        this.dftGeckoCfg = dftGeckoCfg;
        this.geckoConfigs = geckoConfigs;
        this.downloadDepender = downloadDepender;
        this.geckoNetworkImpl = obj;
        this.geckoXNetworkImpl = obj2;
        this.isDebug = z;
        this.captureFrequency = 10;
        this.maxMem = 25165824;
        this.highMaxMem = 25165824;
        this.enableRemoteConfig = true;
        this.sampleWhiteList = new ArrayList();
        this.defaultPrefix2Ak = new LinkedHashMap();
        this.commonService = new InterfaceC1529930po4() { // from class: X.0pnu
            @Override // X.InterfaceC1529930po4
            public final void LIZ(TaskConfig config, RLReportInfo info) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(info, "info");
                RLLogger.INSTANCE.getClass();
                RLLogger.LIZLLL("empty report: RLReportController not register");
            }
        };
    }
}

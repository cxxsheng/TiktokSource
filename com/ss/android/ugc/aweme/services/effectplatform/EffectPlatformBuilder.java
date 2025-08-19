package com.ss.android.ugc.aweme.services.effectplatform;

import X.InterfaceC2314811FcS;
import android.content.Context;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import com.ss.android.ugc.effectmanager.common.listener.IJsonConverter;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes47.dex */
public class EffectPlatformBuilder {
    public String accessKey;
    public String appID;
    public String appLanguage;
    public String appVersion;
    public File cacheDir;
    public String channel;
    public Context context;
    public String cyCode;
    public InterfaceC2314811FcS effectFetcher;
    public long effectMaxCacheSize = -1;
    public IEffectNetWorker effectNetWorker;
    public ExecutorService executorService;
    public List<Host> hosts;
    public boolean insertHead;
    public String[] insertHeadPanels;
    public boolean isByteBenchExtraParams;
    public IJsonConverter jsonConverter;
    public String lx;
    public String ly;
    public String region;
    public Integer requestStrategy;
    public Integer retryCount;
    public String sdkVersion;
    public String systemLanguage;

    public String getAccessKey() {
        return this.accessKey;
    }

    public String getAppID() {
        return this.appID;
    }

    public String getAppLanguage() {
        return this.appLanguage;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public File getCacheDir() {
        return this.cacheDir;
    }

    public String getChannel() {
        return this.channel;
    }

    public Context getContext() {
        return this.context;
    }

    public String getCyCode() {
        return this.cyCode;
    }

    public InterfaceC2314811FcS getEffectFetcher() {
        return this.effectFetcher;
    }

    public IEffectNetWorker getEffectNetWorker() {
        return this.effectNetWorker;
    }

    public ExecutorService getExecutorService() {
        return this.executorService;
    }

    public List<Host> getHosts() {
        return this.hosts;
    }

    public String[] getInsertHeadPanels() {
        return this.insertHeadPanels;
    }

    public IJsonConverter getJsonConverter() {
        return this.jsonConverter;
    }

    public String getRegion() {
        return this.region;
    }

    public Integer getRequestStrategy() {
        return this.requestStrategy;
    }

    public Integer getRetryCount() {
        return this.retryCount;
    }

    public String getSdkVersion() {
        return this.sdkVersion;
    }

    public String getSystemLanguage() {
        return this.systemLanguage;
    }

    public boolean isByteBenchExtraParams() {
        return this.isByteBenchExtraParams;
    }

    public boolean isInsertHead() {
        return this.insertHead;
    }

    public Long getEffectMaxCacheSize() {
        return Long.valueOf(this.effectMaxCacheSize);
    }

    public EffectPlatformBuilder setAccessKey(String str) {
        this.accessKey = str;
        return this;
    }

    public EffectPlatformBuilder setAppID(String str) {
        this.appID = str;
        return this;
    }

    public EffectPlatformBuilder setAppLanguage(String str) {
        this.appLanguage = str;
        return this;
    }

    public EffectPlatformBuilder setAppVersion(String str) {
        this.appVersion = str;
        return this;
    }

    public void setByteBenchExtraParams(boolean z) {
        this.isByteBenchExtraParams = z;
    }

    public EffectPlatformBuilder setCacheDir(File file) {
        this.cacheDir = file;
        return this;
    }

    public EffectPlatformBuilder setChannel(String str) {
        this.channel = str;
        return this;
    }

    public EffectPlatformBuilder setContext(Context context) {
        this.context = context;
        return this;
    }

    public EffectPlatformBuilder setCyCode(String str) {
        this.cyCode = str;
        return this;
    }

    public EffectPlatformBuilder setEffectFetcher(InterfaceC2314811FcS interfaceC2314811FcS) {
        this.effectFetcher = interfaceC2314811FcS;
        return this;
    }

    public void setEffectMaxCacheSize(long j) {
        this.effectMaxCacheSize = j;
    }

    public EffectPlatformBuilder setEffectNetWorker(IEffectNetWorker iEffectNetWorker) {
        this.effectNetWorker = iEffectNetWorker;
        return this;
    }

    public EffectPlatformBuilder setExecutorService(ExecutorService executorService) {
        this.executorService = executorService;
        return this;
    }

    public EffectPlatformBuilder setHosts(List<Host> list) {
        this.hosts = list;
        return this;
    }

    public void setInsertHead(boolean z) {
        this.insertHead = z;
    }

    public void setInsertHeadPanels(String[] strArr) {
        this.insertHeadPanels = strArr;
    }

    public EffectPlatformBuilder setJsonConverter(IJsonConverter iJsonConverter) {
        this.jsonConverter = iJsonConverter;
        return this;
    }

    public EffectPlatformBuilder setRegion(String str) {
        this.region = str;
        return this;
    }

    public EffectPlatformBuilder setRequestStrategy(Integer num) {
        this.requestStrategy = num;
        return this;
    }

    public EffectPlatformBuilder setRetryCount(Integer num) {
        this.retryCount = num;
        return this;
    }

    public EffectPlatformBuilder setSdkVersion(String str) {
        this.sdkVersion = str;
        return this;
    }

    public EffectPlatformBuilder setSystemLanguage(String str) {
        this.systemLanguage = str;
        return this;
    }
}

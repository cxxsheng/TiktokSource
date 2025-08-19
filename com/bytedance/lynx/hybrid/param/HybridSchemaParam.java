package com.bytedance.lynx.hybrid.param;

import X.C1563490qgC;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import java.io.Serializable;

/* loaded from: classes26.dex */
public class HybridSchemaParam implements Serializable, Parcelable {
    public int _useTtnet;
    public String accessKey;
    public String accessKeyBp;
    public boolean appendCommonParams;
    public int autoPlayBgm;
    public String bid;
    public String bundle;
    public boolean cdnRegionRedirect;
    public String channel;
    public Boolean disableBuiltin;
    public Boolean disableCDN;
    public Boolean disableGecko;
    public Boolean disableGeckoUpdate;
    public Boolean disableOffline;
    public boolean disableSaveImage;
    public int dynamic;
    public boolean enableCanvas;
    public Boolean enableCanvasOptimization;
    public int enableCodeCache;
    public boolean enableDynamicV8;
    public boolean enableJSRuntime;
    public Boolean enableMemoryCache;
    public boolean enablePendingJsTask;
    public int enablePrefetch;
    public HybridKitType engineType;
    public String fallbackUrl;
    public boolean forceH5;
    public String group;
    public boolean hideSystemVideoPoster;
    public int ignoreCachePolicy;
    public String initialData;
    public boolean landscapeScreenSizeAsPortrait;
    public boolean lockResource;
    public Integer lynxviewHeight;
    public Integer lynxviewWidth;
    public boolean needSecLink;
    public Integer netWorker;
    public Boolean onlyLocal;
    public boolean parallelFetchResource;
    public String preloadFonts;
    public String preloadSettingsKeys;
    public int presetHeight;
    public boolean presetSafePoint;
    public int presetWidth;
    public String redirectRegions;
    public boolean reloadNewUrl;
    public Boolean resourceCtrlAll;
    public Boolean resourceDynamic;
    public String secLinkScene;
    public String sessionId;
    public boolean shareGroup;
    public String surl;
    public int threadStrategy;
    public boolean uiRunningMode;
    public String url;
    public boolean useForest;
    public boolean usePreloadResourceH5;
    public Boolean waitGeckoUpdate;
    public static final C1563490qgC Companion = new Object() { // from class: X.0qgC
    };
    public static final Parcelable.Creator<HybridSchemaParam> CREATOR = new Parcelable.Creator<HybridSchemaParam>() { // from class: X.0qfe
        @Override // android.os.Parcelable.Creator
        public final HybridSchemaParam[] newArray(int i) {
            return new HybridSchemaParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final HybridSchemaParam createFromParcel(Parcel parcel) {
            return new HybridSchemaParam(parcel);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final String getAccessKeyBp() {
        return this.accessKeyBp;
    }

    public final boolean getAppendCommonParams() {
        return this.appendCommonParams;
    }

    public final int getAutoPlayBgm() {
        return this.autoPlayBgm;
    }

    public final String getBid() {
        return this.bid;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final boolean getCdnRegionRedirect() {
        return this.cdnRegionRedirect;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final Boolean getDisableBuiltin() {
        return this.disableBuiltin;
    }

    public final Boolean getDisableCDN() {
        return this.disableCDN;
    }

    public final Boolean getDisableGecko() {
        return this.disableGecko;
    }

    public final Boolean getDisableGeckoUpdate() {
        return this.disableGeckoUpdate;
    }

    public final Boolean getDisableOffline() {
        return this.disableOffline;
    }

    public final boolean getDisableSaveImage() {
        return this.disableSaveImage;
    }

    public final int getDynamic() {
        return this.dynamic;
    }

    public final boolean getEnableCanvas() {
        return this.enableCanvas;
    }

    public final Boolean getEnableCanvasOptimization() {
        return this.enableCanvasOptimization;
    }

    public final int getEnableCodeCache() {
        return this.enableCodeCache;
    }

    public final boolean getEnableDynamicV8() {
        return this.enableDynamicV8;
    }

    public final boolean getEnableJSRuntime() {
        return this.enableJSRuntime;
    }

    public final Boolean getEnableMemoryCache() {
        return this.enableMemoryCache;
    }

    public final boolean getEnablePendingJsTask() {
        return this.enablePendingJsTask;
    }

    public final int getEnablePrefetch() {
        return this.enablePrefetch;
    }

    public final HybridKitType getEngineType() {
        return this.engineType;
    }

    public final String getFallbackUrl() {
        return this.fallbackUrl;
    }

    public final boolean getForceH5() {
        return this.forceH5;
    }

    public final String getGroup() {
        return this.group;
    }

    public final boolean getHideSystemVideoPoster() {
        return this.hideSystemVideoPoster;
    }

    public final int getIgnoreCachePolicy() {
        return this.ignoreCachePolicy;
    }

    public final String getInitialData() {
        return this.initialData;
    }

    public final boolean getLandscapeScreenSizeAsPortrait() {
        return this.landscapeScreenSizeAsPortrait;
    }

    public final boolean getLockResource() {
        return this.lockResource;
    }

    public final Integer getLynxviewHeight() {
        return this.lynxviewHeight;
    }

    public final Integer getLynxviewWidth() {
        return this.lynxviewWidth;
    }

    public final boolean getNeedSecLink() {
        return this.needSecLink;
    }

    public final Integer getNetWorker() {
        return this.netWorker;
    }

    public final Boolean getOnlyLocal() {
        return this.onlyLocal;
    }

    public final boolean getParallelFetchResource() {
        return this.parallelFetchResource;
    }

    public final String getPreloadFonts() {
        return this.preloadFonts;
    }

    public final String getPreloadSettingsKeys() {
        return this.preloadSettingsKeys;
    }

    public final int getPresetHeight() {
        return this.presetHeight;
    }

    public final boolean getPresetSafePoint() {
        return this.presetSafePoint;
    }

    public final int getPresetWidth() {
        return this.presetWidth;
    }

    public final String getRedirectRegions() {
        return this.redirectRegions;
    }

    public final boolean getReloadNewUrl() {
        return this.reloadNewUrl;
    }

    public final Boolean getResourceCtrlAll() {
        return this.resourceCtrlAll;
    }

    public final Boolean getResourceDynamic() {
        return this.resourceDynamic;
    }

    public final String getSecLinkScene() {
        return this.secLinkScene;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final boolean getShareGroup() {
        return this.shareGroup;
    }

    public final String getSurl() {
        return this.surl;
    }

    public final int getThreadStrategy() {
        return this.threadStrategy;
    }

    public final boolean getUiRunningMode() {
        return this.uiRunningMode;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getUseForest() {
        return this.useForest;
    }

    public final boolean getUsePreloadResourceH5() {
        return this.usePreloadResourceH5;
    }

    public final Boolean getWaitGeckoUpdate() {
        return this.waitGeckoUpdate;
    }

    public final int get_useTtnet() {
        return this._useTtnet;
    }

    public final void setAccessKey(String str) {
        this.accessKey = str;
    }

    public final void setAccessKeyBp(String str) {
        this.accessKeyBp = str;
    }

    public final void setAppendCommonParams(boolean z) {
        this.appendCommonParams = z;
    }

    public final void setAutoPlayBgm(int i) {
        this.autoPlayBgm = i;
    }

    public final void setBid(String str) {
        this.bid = str;
    }

    public final void setBundle(String str) {
        this.bundle = str;
    }

    public final void setCdnRegionRedirect(boolean z) {
        this.cdnRegionRedirect = z;
    }

    public final void setChannel(String str) {
        this.channel = str;
    }

    public final void setDisableBuiltin(Boolean bool) {
        this.disableBuiltin = bool;
    }

    public final void setDisableCDN(Boolean bool) {
        this.disableCDN = bool;
    }

    public final void setDisableGecko(Boolean bool) {
        this.disableGecko = bool;
    }

    public final void setDisableGeckoUpdate(Boolean bool) {
        this.disableGeckoUpdate = bool;
    }

    public final void setDisableOffline(Boolean bool) {
        this.disableOffline = bool;
    }

    public final void setDisableSaveImage(boolean z) {
        this.disableSaveImage = z;
    }

    public final void setDynamic(int i) {
        this.dynamic = i;
    }

    public final void setEnableCanvas(boolean z) {
        this.enableCanvas = z;
    }

    public final void setEnableCanvasOptimization(Boolean bool) {
        this.enableCanvasOptimization = bool;
    }

    public final void setEnableCodeCache(int i) {
        this.enableCodeCache = i;
    }

    public final void setEnableDynamicV8(boolean z) {
        this.enableDynamicV8 = z;
    }

    public final void setEnableJSRuntime(boolean z) {
        this.enableJSRuntime = z;
    }

    public final void setEnableMemoryCache(Boolean bool) {
        this.enableMemoryCache = bool;
    }

    public final void setEnablePendingJsTask(boolean z) {
        this.enablePendingJsTask = z;
    }

    public final void setEnablePrefetch(int i) {
        this.enablePrefetch = i;
    }

    public final void setEngineType(HybridKitType hybridKitType) {
        this.engineType = hybridKitType;
    }

    public final void setFallbackUrl(String str) {
        this.fallbackUrl = str;
    }

    public final void setForceH5(boolean z) {
        this.forceH5 = z;
    }

    public final void setGroup(String str) {
        this.group = str;
    }

    public final void setHideSystemVideoPoster(boolean z) {
        this.hideSystemVideoPoster = z;
    }

    public final void setIgnoreCachePolicy(int i) {
        this.ignoreCachePolicy = i;
    }

    public final void setInitialData(String str) {
        this.initialData = str;
    }

    public final void setLandscapeScreenSizeAsPortrait(boolean z) {
        this.landscapeScreenSizeAsPortrait = z;
    }

    public final void setLockResource(boolean z) {
        this.lockResource = z;
    }

    public final void setLynxviewHeight(Integer num) {
        this.lynxviewHeight = num;
    }

    public final void setLynxviewWidth(Integer num) {
        this.lynxviewWidth = num;
    }

    public final void setNeedSecLink(boolean z) {
        this.needSecLink = z;
    }

    public final void setNetWorker(Integer num) {
        this.netWorker = num;
    }

    public final void setOnlyLocal(Boolean bool) {
        this.onlyLocal = bool;
    }

    public final void setParallelFetchResource(boolean z) {
        this.parallelFetchResource = z;
    }

    public final void setPreloadFonts(String str) {
        this.preloadFonts = str;
    }

    public final void setPreloadSettingsKeys(String str) {
        this.preloadSettingsKeys = str;
    }

    public final void setPresetHeight(int i) {
        this.presetHeight = i;
    }

    public final void setPresetSafePoint(boolean z) {
        this.presetSafePoint = z;
    }

    public final void setPresetWidth(int i) {
        this.presetWidth = i;
    }

    public final void setRedirectRegions(String str) {
        this.redirectRegions = str;
    }

    public final void setReloadNewUrl(boolean z) {
        this.reloadNewUrl = z;
    }

    public final void setResourceCtrlAll(Boolean bool) {
        this.resourceCtrlAll = bool;
    }

    public final void setResourceDynamic(Boolean bool) {
        this.resourceDynamic = bool;
    }

    public final void setSecLinkScene(String str) {
        this.secLinkScene = str;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setShareGroup(boolean z) {
        this.shareGroup = z;
    }

    public final void setSurl(String str) {
        this.surl = str;
    }

    public final void setThreadStrategy(int i) {
        this.threadStrategy = i;
    }

    public final void setUiRunningMode(boolean z) {
        this.uiRunningMode = z;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUseForest(boolean z) {
        this.useForest = z;
    }

    public final void setUsePreloadResourceH5(boolean z) {
        this.usePreloadResourceH5 = z;
    }

    public final void setWaitGeckoUpdate(Boolean bool) {
        this.waitGeckoUpdate = bool;
    }

    public final void set_useTtnet(int i) {
        this._useTtnet = i;
    }

    public HybridSchemaParam(Parcel parcel) {
        this(HybridKitType.UNKNOWN);
        readFromParcel(parcel);
    }

    public HybridSchemaParam(HybridKitType hybridKitType) {
        this.engineType = hybridKitType;
        this.url = "";
        this.fallbackUrl = "";
        this.bid = "hybridkit_default_bid";
        this.dynamic = 1;
        this.bundle = "";
        this.channel = "";
        this.group = "default_lynx_group";
        this.initialData = "";
        this.preloadFonts = "";
        this.presetWidth = -1;
        this.presetHeight = -1;
        this.shareGroup = true;
        this.surl = "";
        this.uiRunningMode = true;
        this._useTtnet = -1;
        this.secLinkScene = "";
        this.preloadSettingsKeys = "";
        this.enableJSRuntime = true;
        this.redirectRegions = "";
    }

    public void readFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        this.engineType = HybridKitType.values()[parcel.readInt()];
        String string = parcel.readString();
        String str = "";
        if (string == null) {
            string = "";
        }
        this.url = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        this.fallbackUrl = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            string3 = "";
        }
        this.bid = string3;
        Class cls = Boolean.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        Object obj = null;
        if (!(value instanceof Boolean)) {
            value = null;
        }
        this.disableBuiltin = (Boolean) value;
        Object value2 = parcel.readValue(cls.getClassLoader());
        if (!(value2 instanceof Boolean)) {
            value2 = null;
        }
        this.disableOffline = (Boolean) value2;
        Object value3 = parcel.readValue(cls.getClassLoader());
        if (!(value3 instanceof Boolean)) {
            value3 = null;
        }
        this.disableGecko = (Boolean) value3;
        Object value4 = parcel.readValue(cls.getClassLoader());
        if (!(value4 instanceof Boolean)) {
            value4 = null;
        }
        this.disableGeckoUpdate = (Boolean) value4;
        Object value5 = parcel.readValue(cls.getClassLoader());
        if (!(value5 instanceof Boolean)) {
            value5 = null;
        }
        this.disableCDN = (Boolean) value5;
        Class cls2 = Integer.TYPE;
        Object value6 = parcel.readValue(cls2.getClassLoader());
        if (!(value6 instanceof Integer)) {
            value6 = null;
        }
        this.netWorker = (Integer) value6;
        Object value7 = parcel.readValue(cls.getClassLoader());
        if (!(value7 instanceof Boolean)) {
            value7 = null;
        }
        this.resourceDynamic = (Boolean) value7;
        Object value8 = parcel.readValue(cls.getClassLoader());
        if (!(value8 instanceof Boolean)) {
            value8 = null;
        }
        this.onlyLocal = (Boolean) value8;
        Object value9 = parcel.readValue(cls.getClassLoader());
        if (!(value9 instanceof Boolean)) {
            value9 = null;
        }
        this.enableMemoryCache = (Boolean) value9;
        Object value10 = parcel.readValue(cls.getClassLoader());
        if (!(value10 instanceof Boolean)) {
            value10 = null;
        }
        this.waitGeckoUpdate = (Boolean) value10;
        this.accessKey = parcel.readString();
        this.accessKeyBp = parcel.readString();
        boolean z18 = false;
        byte b = (byte) 0;
        if (parcel.readByte() != b) {
            z = true;
        } else {
            z = false;
        }
        this.useForest = z;
        this.dynamic = parcel.readInt();
        String string4 = parcel.readString();
        if (string4 == null) {
            string4 = "";
        }
        this.bundle = string4;
        String string5 = parcel.readString();
        if (string5 == null) {
            string5 = "";
        }
        this.channel = string5;
        if (parcel.readByte() != b) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.lockResource = z2;
        this.sessionId = parcel.readString();
        if (parcel.readByte() != b) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.enableCanvas = z3;
        if (parcel.readByte() != b) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.enableDynamicV8 = z4;
        Object value11 = parcel.readValue(cls.getClassLoader());
        if (!(value11 instanceof Boolean)) {
            value11 = null;
        }
        this.enableCanvasOptimization = (Boolean) value11;
        if (parcel.readByte() != b) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.forceH5 = z5;
        String string6 = parcel.readString();
        if (string6 == null) {
            string6 = "";
        }
        this.group = string6;
        String string7 = parcel.readString();
        if (string7 == null) {
            string7 = "";
        }
        this.initialData = string7;
        Object value12 = parcel.readValue(cls2.getClassLoader());
        if (!(value12 instanceof Integer)) {
            value12 = null;
        }
        this.lynxviewWidth = (Integer) value12;
        Object value13 = parcel.readValue(cls2.getClassLoader());
        if (value13 instanceof Integer) {
            obj = value13;
        }
        this.lynxviewHeight = (Integer) obj;
        String string8 = parcel.readString();
        if (string8 == null) {
            string8 = "";
        }
        this.preloadFonts = string8;
        this.presetWidth = parcel.readInt();
        this.presetHeight = parcel.readInt();
        if (parcel.readByte() != b) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.presetSafePoint = z6;
        if (parcel.readByte() != b) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.shareGroup = z7;
        String string9 = parcel.readString();
        if (string9 == null) {
            string9 = "";
        }
        this.surl = string9;
        this.threadStrategy = parcel.readInt();
        if (parcel.readByte() != b) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.uiRunningMode = z8;
        if (parcel.readByte() != b) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.disableSaveImage = z9;
        this.ignoreCachePolicy = parcel.readInt();
        this._useTtnet = parcel.readInt();
        String string10 = parcel.readString();
        if (string10 == null) {
            string10 = "";
        }
        this.secLinkScene = string10;
        if (parcel.readByte() != b) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.needSecLink = z10;
        if (parcel.readByte() != b) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.landscapeScreenSizeAsPortrait = z11;
        this.autoPlayBgm = parcel.readInt();
        if (parcel.readByte() != b) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.hideSystemVideoPoster = z12;
        String string11 = parcel.readString();
        if (string11 == null) {
            string11 = "";
        }
        this.preloadSettingsKeys = string11;
        if (parcel.readByte() != b) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.enablePendingJsTask = z13;
        this.enablePrefetch = parcel.readInt();
        if (parcel.readByte() != b) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.enableJSRuntime = z14;
        if (parcel.readByte() != b) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.appendCommonParams = z15;
        if (parcel.readByte() != b) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.parallelFetchResource = z16;
        this.enableCodeCache = parcel.readInt();
        if (parcel.readByte() != b) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.usePreloadResourceH5 = z17;
        if (parcel.readByte() != b) {
            z18 = true;
        }
        this.cdnRegionRedirect = z18;
        String string12 = parcel.readString();
        if (string12 != null) {
            str = string12;
        }
        this.redirectRegions = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.engineType.ordinal());
        parcel.writeString(this.url);
        parcel.writeString(this.fallbackUrl);
        parcel.writeString(this.bid);
        parcel.writeValue(this.disableBuiltin);
        parcel.writeValue(this.disableOffline);
        parcel.writeValue(this.disableGecko);
        parcel.writeValue(this.disableGeckoUpdate);
        parcel.writeValue(this.disableCDN);
        parcel.writeValue(this.netWorker);
        parcel.writeValue(this.resourceDynamic);
        parcel.writeValue(this.onlyLocal);
        parcel.writeValue(this.enableMemoryCache);
        parcel.writeValue(this.waitGeckoUpdate);
        parcel.writeString(this.accessKey);
        parcel.writeString(this.accessKeyBp);
        parcel.writeByte(this.useForest ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.dynamic);
        parcel.writeString(this.bundle);
        parcel.writeString(this.channel);
        parcel.writeByte(this.lockResource ? (byte) 1 : (byte) 0);
        parcel.writeString(this.sessionId);
        parcel.writeByte(this.enableCanvas ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableDynamicV8 ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.enableCanvasOptimization);
        parcel.writeByte(this.forceH5 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.group);
        parcel.writeString(this.initialData);
        parcel.writeValue(this.lynxviewWidth);
        parcel.writeValue(this.lynxviewHeight);
        parcel.writeString(this.preloadFonts);
        parcel.writeInt(this.presetWidth);
        parcel.writeInt(this.presetHeight);
        parcel.writeByte(this.presetSafePoint ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.shareGroup ? (byte) 1 : (byte) 0);
        parcel.writeString(this.surl);
        parcel.writeInt(this.threadStrategy);
        parcel.writeByte(this.uiRunningMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableSaveImage ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.ignoreCachePolicy);
        parcel.writeInt(this._useTtnet);
        parcel.writeString(this.secLinkScene);
        parcel.writeByte(this.needSecLink ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.landscapeScreenSizeAsPortrait ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.autoPlayBgm);
        parcel.writeByte(this.hideSystemVideoPoster ? (byte) 1 : (byte) 0);
        parcel.writeString(this.preloadSettingsKeys);
        parcel.writeByte(this.enablePendingJsTask ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.enablePrefetch);
        parcel.writeByte(this.enableJSRuntime ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.appendCommonParams ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.parallelFetchResource ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.enableCodeCache);
        parcel.writeByte(this.usePreloadResourceH5 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.cdnRegionRedirect ? (byte) 1 : (byte) 0);
        parcel.writeString(this.redirectRegions);
    }
}

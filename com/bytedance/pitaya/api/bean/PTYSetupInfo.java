package com.bytedance.pitaya.api.bean;

import com.bytedance.pitaya.api.PTYCustomURLHost;
import com.bytedance.pitaya.api.PTYDIDCallback;
import com.bytedance.pitaya.api.PTYPackageFilterCallback;
import com.bytedance.pitaya.api.PTYPyBinderCallback;
import com.bytedance.pitaya.api.PTYSettingsCallback;
import com.bytedance.pitaya.api.PTYUIDCallback;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PTYSetupInfo implements ReflectionCall {
    public String aid;
    public long appStartTime;
    public String appVersion;
    public boolean autoRequestUpdate;
    public PTYCepMode cepMode;
    public String channel;
    public PTYCleanStrategy cleanStrategy;
    public PTYCustomURLHost customURLHost;
    public PTYDIDCallback didCallback;
    public int downloadConcurrency;
    public boolean enableResourcePolicyCheck;
    public boolean flEnable;
    public boolean idleDownloadEnable;
    public boolean isDebugMode;
    public List<String> moduleList;
    public PTYPackageFilterCallback packageFilterCallback;
    public String pluginVersion;
    public PTYPyBinderCallback pyBinder;
    public int pyConcurrency;
    public PTYSettingsCallback settingsCallback;
    public PTYSetupMode setupMode;
    public PTYUIDCallback uidCallback;

    public static final class Builder {
        public PTYDIDCallback LIZLLL;
        public PTYUIDCallback LJ;
        public PTYPackageFilterCallback LJFF;
        public PTYSettingsCallback LJI;
        public String LJIIIZ;
        public PTYPyBinderCallback LJIIJJI;
        public boolean LJIIL;
        public boolean LJIILIIL;
        public PTYCustomURLHost LJIILJJIL;
        public List<String> LJIILL;
        public boolean idleDownloadEnable;
        public String LIZ = "";
        public String LIZIZ = "";
        public String LIZJ = "";
        public int LJII = 2;
        public boolean LJIIIIZZ = true;
        public int LJIIJ = 2;
        public PTYSetupMode LJIILLIIL = PTYSetupMode.Normal;
        public PTYCleanStrategy LJIIZILJ = PTYCleanStrategy.Normal;
        public final PTYCepMode LJIJ = PTYCepMode.Dependent;

        public final boolean LIZ() {
            return this.idleDownloadEnable;
        }

        public final PTYSetupInfo build() {
            return new PTYSetupInfo(this);
        }

        public final Builder didCallback(PTYDIDCallback pTYDIDCallback) {
            this.LIZLLL = pTYDIDCallback;
            return this;
        }

        public final Builder idleDownloadEnable(boolean z) {
            this.idleDownloadEnable = z;
            return this;
        }

        public final Builder isDebugMode(boolean z) {
            this.LJIILIIL = z;
            return this;
        }

        public final Builder moduleList(List<String> list) {
            this.LJIILL = list;
            return this;
        }

        public final Builder pluginVersion(String str) {
            this.LJIIIZ = str;
            return this;
        }

        public final Builder pyConcurrency(int i) {
            this.LJIIJ = i;
            return this;
        }

        public final Builder settingsCallback(PTYSettingsCallback pTYSettingsCallback) {
            this.LJI = pTYSettingsCallback;
            return this;
        }

        public final Builder uidCallback(PTYUIDCallback pTYUIDCallback) {
            this.LJ = pTYUIDCallback;
            return this;
        }

        public final Builder aid(String aid) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            this.LIZ = aid;
            return this;
        }

        public final Builder appVersion(String appVersion) {
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            this.LIZIZ = appVersion;
            return this;
        }

        public final Builder channel(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.LIZJ = channel;
            return this;
        }

        public final Builder cleanStrategy(PTYCleanStrategy strategy) {
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            this.LJIIZILJ = strategy;
            return this;
        }

        public final Builder setupMode(PTYSetupMode setupMode) {
            Intrinsics.checkNotNullParameter(setupMode, "setupMode");
            this.LJIILLIIL = setupMode;
            return this;
        }
    }

    public final String getAid() {
        return this.aid;
    }

    public final long getAppStartTime() {
        return this.appStartTime;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final boolean getAutoRequestUpdate() {
        return this.autoRequestUpdate;
    }

    public final PTYCepMode getCepMode() {
        return this.cepMode;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final PTYCleanStrategy getCleanStrategy() {
        return this.cleanStrategy;
    }

    public final PTYCustomURLHost getCustomURLHost() {
        return this.customURLHost;
    }

    public final PTYDIDCallback getDidCallback() {
        return this.didCallback;
    }

    public final int getDownloadConcurrency() {
        return this.downloadConcurrency;
    }

    public final boolean getEnableResourcePolicyCheck() {
        return this.enableResourcePolicyCheck;
    }

    public final boolean getFlEnable() {
        return this.flEnable;
    }

    public final boolean getIdleDownloadEnable() {
        return this.idleDownloadEnable;
    }

    public final List<String> getModuleList() {
        return this.moduleList;
    }

    public final PTYPackageFilterCallback getPackageFilterCallback() {
        return this.packageFilterCallback;
    }

    public final String getPluginVersion() {
        return this.pluginVersion;
    }

    public final PTYPyBinderCallback getPyBinder() {
        return this.pyBinder;
    }

    public final int getPyConcurrency() {
        return this.pyConcurrency;
    }

    public final PTYSettingsCallback getSettingsCallback() {
        return this.settingsCallback;
    }

    public final PTYSetupMode getSetupMode() {
        return this.setupMode;
    }

    public final PTYUIDCallback getUidCallback() {
        return this.uidCallback;
    }

    public final boolean isDebugMode() {
        return this.isDebugMode;
    }

    @Deprecated(message = "Use PTYSetupInfo.Builder instead")
    public PTYSetupInfo() {
        this(new Builder());
    }

    public final void setAppStartTime(long j) {
        this.appStartTime = j;
    }

    public final void setAutoRequestUpdate(boolean z) {
        this.autoRequestUpdate = z;
    }

    public final void setCustomURLHost(PTYCustomURLHost pTYCustomURLHost) {
        this.customURLHost = pTYCustomURLHost;
    }

    public final void setDebugMode(boolean z) {
        this.isDebugMode = z;
    }

    public final void setDidCallback(PTYDIDCallback pTYDIDCallback) {
        this.didCallback = pTYDIDCallback;
    }

    public final void setDownloadConcurrency(int i) {
        this.downloadConcurrency = i;
    }

    public final void setEnableResourcePolicyCheck(boolean z) {
        this.enableResourcePolicyCheck = z;
    }

    public final void setFlEnable(boolean z) {
        this.flEnable = z;
    }

    public final void setIdleDownloadEnable(boolean z) {
        this.idleDownloadEnable = z;
    }

    public final void setModuleList(List<String> list) {
        this.moduleList = list;
    }

    public final void setPackageFilterCallback(PTYPackageFilterCallback pTYPackageFilterCallback) {
        this.packageFilterCallback = pTYPackageFilterCallback;
    }

    public final void setPluginVersion(String str) {
        this.pluginVersion = str;
    }

    public final void setPyBinder(PTYPyBinderCallback pTYPyBinderCallback) {
        this.pyBinder = pTYPyBinderCallback;
    }

    public final void setPyConcurrency(int i) {
        this.pyConcurrency = i;
    }

    public final void setSettingsCallback(PTYSettingsCallback pTYSettingsCallback) {
        this.settingsCallback = pTYSettingsCallback;
    }

    public final void setUidCallback(PTYUIDCallback pTYUIDCallback) {
        this.uidCallback = pTYUIDCallback;
    }

    public final void setAid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aid = str;
    }

    public final void setAppVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setCepMode(PTYCepMode pTYCepMode) {
        Intrinsics.checkNotNullParameter(pTYCepMode, "<set-?>");
        this.cepMode = pTYCepMode;
    }

    public final void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channel = str;
    }

    public final void setCleanStrategy(PTYCleanStrategy pTYCleanStrategy) {
        Intrinsics.checkNotNullParameter(pTYCleanStrategy, "<set-?>");
        this.cleanStrategy = pTYCleanStrategy;
    }

    public final void setSetupMode(PTYSetupMode pTYSetupMode) {
        Intrinsics.checkNotNullParameter(pTYSetupMode, "<set-?>");
        this.setupMode = pTYSetupMode;
    }

    public PTYSetupInfo(Builder builder) {
        this.aid = "";
        this.appVersion = "";
        this.channel = "";
        this.downloadConcurrency = 2;
        this.autoRequestUpdate = true;
        this.pyConcurrency = 2;
        this.setupMode = PTYSetupMode.Normal;
        this.cleanStrategy = PTYCleanStrategy.Normal;
        this.cepMode = PTYCepMode.Dependent;
        this.aid = builder.LIZ;
        this.appVersion = builder.LIZIZ;
        this.channel = builder.LIZJ;
        this.didCallback = builder.LIZLLL;
        this.uidCallback = builder.LJ;
        this.packageFilterCallback = builder.LJFF;
        this.settingsCallback = builder.LJI;
        this.downloadConcurrency = builder.LJII;
        this.autoRequestUpdate = builder.LJIIIIZZ;
        this.idleDownloadEnable = builder.LIZ();
        this.pluginVersion = builder.LJIIIZ;
        this.pyConcurrency = builder.LJIIJ;
        this.pyBinder = builder.LJIIJJI;
        this.flEnable = builder.LJIIL;
        this.isDebugMode = builder.LJIILIIL;
        this.customURLHost = builder.LJIILJJIL;
        this.moduleList = builder.LJIILL;
        this.setupMode = builder.LJIILLIIL;
        this.cleanStrategy = builder.LJIIZILJ;
        this.cepMode = builder.LJIJ;
        this.appStartTime = 0L;
        this.enableResourcePolicyCheck = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use PTYSetupInfo.Builder instead")
    public PTYSetupInfo(String aid, String appVersion, String channel, PTYDIDCallback pTYDIDCallback, PTYUIDCallback pTYUIDCallback, PTYPackageFilterCallback pTYPackageFilterCallback, PTYSettingsCallback pTYSettingsCallback, int i, boolean z, String str, int i2, PTYPyBinderCallback pTYPyBinderCallback, boolean z2, boolean z3, PTYCustomURLHost pTYCustomURLHost) {
        this(new Builder());
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.aid = aid;
        this.appVersion = appVersion;
        this.channel = channel;
        this.didCallback = pTYDIDCallback;
        this.uidCallback = pTYUIDCallback;
        this.packageFilterCallback = pTYPackageFilterCallback;
        this.settingsCallback = pTYSettingsCallback;
        this.downloadConcurrency = i;
        this.autoRequestUpdate = z;
        this.pluginVersion = str;
        this.pyConcurrency = i2;
        this.pyBinder = pTYPyBinderCallback;
        this.flEnable = z2;
        this.isDebugMode = z3;
        this.customURLHost = pTYCustomURLHost;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use PTYSetupInfo.Builder instead")
    public PTYSetupInfo(String aid, String appVersion, String channel, PTYDIDCallback pTYDIDCallback, PTYUIDCallback pTYUIDCallback, PTYPackageFilterCallback pTYPackageFilterCallback, PTYSettingsCallback pTYSettingsCallback, int i, boolean z, boolean z2, String str, int i2, PTYPyBinderCallback pTYPyBinderCallback, boolean z3, boolean z4, PTYCustomURLHost pTYCustomURLHost) {
        this(new Builder());
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.aid = aid;
        this.appVersion = appVersion;
        this.channel = channel;
        this.didCallback = pTYDIDCallback;
        this.uidCallback = pTYUIDCallback;
        this.packageFilterCallback = pTYPackageFilterCallback;
        this.settingsCallback = pTYSettingsCallback;
        this.downloadConcurrency = i;
        this.autoRequestUpdate = z;
        this.idleDownloadEnable = z2;
        this.pluginVersion = str;
        this.pyConcurrency = i2;
        this.pyBinder = pTYPyBinderCallback;
        this.flEnable = z3;
        this.isDebugMode = z4;
        this.customURLHost = pTYCustomURLHost;
    }
}

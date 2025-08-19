package com.lynx.tasm;

import X.C1534300pv7;
import com.lynx.jsbridge.LynxModule;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher;
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes46.dex */
public class LynxBackgroundRuntimeOptions {
    public static int RUNTIME_FLAG_ENABLE_JS_GROUP_THREAD = 2;
    public static int RUNTIME_FLAG_ENABLE_USER_BYTECODE = 1;
    public static int RUNTIME_FLAG_FORCE_RELOAD_CORE_JS = 4;
    public static int RUNTIME_FLAG_FORCE_USE_LIGHT_WEIGHT_JS_ENGINE = 8;
    public static int RUNTIME_FLAG_INIT = 0;
    public static int RUNTIME_FLAG_PENDING_CORE_JS_LOAD = 16;
    public static int RUNTIME_FLAG_PENDING_JS_TASK = 32;
    public LynxGenericResourceFetcher genericResourceFetcher;
    public String mBytecodeSourceUrl;
    public boolean mEnableUserBytecode;
    public LynxGroup mLynxGroup;
    public boolean mPendingCoreJsLoad;
    public TemplateData mPresetData;
    public final Map<String, LynxResourceProvider> mResourceProviders = new HashMap();
    public final List<C1534300pv7> mWrappers = new ArrayList();
    public LynxMediaResourceFetcher mediaResourceFetcher;
    public LynxTemplateResourceFetcher templateResourceFetcher;

    public static int setRuntimeFlag(int i, boolean z, int i2) {
        return z ? i | i2 : i & (~i2);
    }

    public String getBytecodeSourceUrl() {
        return this.mBytecodeSourceUrl;
    }

    public LynxGroup getLynxGroup() {
        return this.mLynxGroup;
    }

    public TemplateData getPresetData() {
        return this.mPresetData;
    }

    public List<C1534300pv7> getWrappers() {
        return this.mWrappers;
    }

    public boolean isEnableUserBytecode() {
        return this.mEnableUserBytecode;
    }

    public boolean isPendingCoreJsLoad() {
        return this.mPendingCoreJsLoad;
    }

    public Set<Map.Entry<String, LynxResourceProvider>> getAllResourceProviders() {
        return this.mResourceProviders.entrySet();
    }

    public boolean useQuickJSEngine() {
        LynxGroup lynxGroup = this.mLynxGroup;
        if (lynxGroup == null || !lynxGroup.enableV8()) {
            return true;
        }
        return false;
    }

    public void genericResourceFetcher(LynxGenericResourceFetcher lynxGenericResourceFetcher) {
        this.genericResourceFetcher = lynxGenericResourceFetcher;
    }

    public void mediaResourceFetcher(LynxMediaResourceFetcher lynxMediaResourceFetcher) {
        this.mediaResourceFetcher = lynxMediaResourceFetcher;
    }

    public void setBytecodeSourceUrl(String str) {
        this.mBytecodeSourceUrl = str;
    }

    public void setEnableUserBytecode(boolean z) {
        this.mEnableUserBytecode = z;
    }

    public void setLynxGroup(LynxGroup lynxGroup) {
        this.mLynxGroup = lynxGroup;
    }

    public void setPendingCoreJsLoad(boolean z) {
        this.mPendingCoreJsLoad = z;
    }

    public void setPresetData(TemplateData templateData) {
        this.mPresetData = templateData;
    }

    public void templateResourceFetcher(LynxTemplateResourceFetcher lynxTemplateResourceFetcher) {
        this.templateResourceFetcher = lynxTemplateResourceFetcher;
    }

    public LynxResourceProvider getResourceProvidersByKey(String str) {
        return this.mResourceProviders.get(str);
    }

    public void merge(LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions) {
        this.mLynxGroup = lynxBackgroundRuntimeOptions.mLynxGroup;
        this.mEnableUserBytecode = lynxBackgroundRuntimeOptions.mEnableUserBytecode;
        this.mBytecodeSourceUrl = lynxBackgroundRuntimeOptions.mBytecodeSourceUrl;
        this.mPendingCoreJsLoad = false;
        LynxGenericResourceFetcher lynxGenericResourceFetcher = this.genericResourceFetcher;
        if (lynxGenericResourceFetcher == null) {
            lynxGenericResourceFetcher = lynxBackgroundRuntimeOptions.genericResourceFetcher;
        }
        this.genericResourceFetcher = lynxGenericResourceFetcher;
        LynxMediaResourceFetcher lynxMediaResourceFetcher = this.mediaResourceFetcher;
        if (lynxMediaResourceFetcher == null) {
            lynxMediaResourceFetcher = lynxBackgroundRuntimeOptions.mediaResourceFetcher;
        }
        this.mediaResourceFetcher = lynxMediaResourceFetcher;
        LynxTemplateResourceFetcher lynxTemplateResourceFetcher = this.templateResourceFetcher;
        if (lynxTemplateResourceFetcher == null) {
            lynxTemplateResourceFetcher = lynxBackgroundRuntimeOptions.templateResourceFetcher;
        }
        this.templateResourceFetcher = lynxTemplateResourceFetcher;
        for (Map.Entry<String, LynxResourceProvider> entry : lynxBackgroundRuntimeOptions.mResourceProviders.entrySet()) {
            if (!this.mResourceProviders.containsKey(entry.getKey())) {
                this.mResourceProviders.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public void setResourceProviders(String str, LynxResourceProvider lynxResourceProvider) {
        this.mResourceProviders.put(str, lynxResourceProvider);
    }

    public void registerModule(String str, Class<? extends LynxModule> cls, Object obj) {
        C1534300pv7 c1534300pv7 = new C1534300pv7();
        c1534300pv7.LIZIZ = cls;
        c1534300pv7.LIZJ = obj;
        c1534300pv7.LIZ = str;
        this.mWrappers.add(c1534300pv7);
    }

    public static int calcRuntimeFlags(boolean z, boolean z2, boolean z3, boolean z4, Boolean bool, Boolean bool2) {
        int runtimeFlag = setRuntimeFlag(setRuntimeFlag(setRuntimeFlag(setRuntimeFlag(RUNTIME_FLAG_INIT, z, RUNTIME_FLAG_FORCE_RELOAD_CORE_JS), z2, RUNTIME_FLAG_FORCE_USE_LIGHT_WEIGHT_JS_ENGINE), z3, RUNTIME_FLAG_PENDING_JS_TASK), z4, RUNTIME_FLAG_ENABLE_USER_BYTECODE);
        if (bool != null) {
            runtimeFlag = setRuntimeFlag(runtimeFlag, bool.booleanValue(), RUNTIME_FLAG_ENABLE_JS_GROUP_THREAD);
        }
        if (bool2 != null) {
            return setRuntimeFlag(runtimeFlag, bool2.booleanValue(), RUNTIME_FLAG_PENDING_CORE_JS_LOAD);
        }
        return runtimeFlag;
    }
}

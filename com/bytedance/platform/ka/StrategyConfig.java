package com.bytedance.platform.ka;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.KASoLoader;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class StrategyConfig {
    public final Application mApplication;
    public final HashMap<String, Object> mConfigMap;
    public Boolean mIsMainProcess;
    public String mProcName;

    public Application getApplication() {
        return this.mApplication;
    }

    public IKADepend getDepend() {
        Object obj = get("ka_depend");
        if (obj instanceof IKADepend) {
            return (IKADepend) obj;
        }
        return null;
    }

    public boolean getTimerEnable() {
        IKADepend depend = getDepend();
        if (depend != null) {
            return depend.enableStartTimer();
        }
        return false;
    }

    private String getWorkDir() {
        String str = (String) get("work_dir");
        if (str == null || str.isEmpty()) {
            return this.mApplication.getDir("sys-plat", 0).getAbsolutePath();
        }
        return str;
    }

    public String getAppTopFlag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getWorkDir());
        sb.append("/top.flag");
        return StringBuilderCache.release(sb);
    }

    public long getBackgroundProtectInterval() {
        IKADepend depend = getDepend();
        if (depend != null) {
            long backgroundProtectInterval = depend.getBackgroundProtectInterval();
            if (backgroundProtectInterval >= 0) {
                return backgroundProtectInterval;
            }
            return 1000L;
        }
        return 1000L;
    }

    public String getEnableFile() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getWorkDir());
        sb.append("/enable.flag");
        return StringBuilderCache.release(sb);
    }

    public String getMainProcessComm() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getWorkDir());
        sb.append("/mcomm");
        return StringBuilderCache.release(sb);
    }

    public String getProcName() {
        if (this.mProcName == null) {
            String curProcessName = (String) get("cur_process_name");
            if (curProcessName == null || curProcessName.isEmpty()) {
                curProcessName = ProcessUtils.getCurProcessName();
            }
            this.mProcName = curProcessName;
        }
        return this.mProcName;
    }

    public long getTimerTimeStamp() {
        IKADepend depend = getDepend();
        if (depend == null) {
            return ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        long timerTimeStamp = depend.getTimerTimeStamp();
        if (timerTimeStamp < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        return timerTimeStamp;
    }

    public boolean isMainProcess() {
        boolean z;
        if (this.mIsMainProcess == null) {
            String procName = getProcName();
            if (procName != null && !procName.contains(Constants.COLON_SEPARATOR)) {
                z = true;
            } else {
                z = false;
            }
            this.mIsMainProcess = Boolean.valueOf(z);
        }
        return this.mIsMainProcess.booleanValue();
    }

    public static class UndeadBuilder {
        public final HashMap<String, Object> mConfigMap = new HashMap<>();
        public boolean mReadOnly = false;

        public StrategyConfig build() {
            StrategyConfig strategyConfig = new StrategyConfig(this.mConfigMap);
            if (strategyConfig.get("so_loader") == null) {
                setSoLoader(new KASoLoader.DefaultSoLoader());
            }
            this.mReadOnly = true;
            List list = (List) strategyConfig.get("watching_process");
            if (list != null && list.size() >= 2) {
                if (strategyConfig.get("instr") != null) {
                    return strategyConfig;
                }
                throw new IllegalArgumentException("Wrong config: please call setInstrumentationName() to set instrumentation name.");
            }
            throw new IllegalArgumentException("Wrong config: please call addWatchingProcessName() to add at least 2 process.");
        }

        public UndeadBuilder setCurProcessName(String str) {
            setConfigItem("cur_process_name", str);
            return this;
        }

        public UndeadBuilder setInstrumentationName(String str) {
            setConfigItem("instr", str);
            return this;
        }

        public UndeadBuilder setKADepend(IKADepend iKADepend) {
            setConfigItem("ka_depend", iKADepend);
            return this;
        }

        public UndeadBuilder setLogger(IULog iULog) {
            setConfigItem("logger", iULog);
            return this;
        }

        public UndeadBuilder setName(String str) {
            setConfigItem("name", str);
            return this;
        }

        public UndeadBuilder setSoLoader(KASoLoader.SoLoader soLoader) {
            setConfigItem("so_loader", soLoader);
            return this;
        }

        public UndeadBuilder setWorkDir(String str) {
            setConfigItem("work_dir", str);
            return this;
        }

        public UndeadBuilder(Application application) {
            setConfigItem("application", application);
            setConfigItem("package", application.getPackageName());
        }

        private boolean setConfigItem(String str, Object obj) {
            boolean z = false;
            if (this.mReadOnly) {
                return false;
            }
            synchronized (this.mConfigMap) {
                if (this.mConfigMap.put(str, obj) != null) {
                    z = true;
                }
            }
            return z;
        }

        public UndeadBuilder setWatchingProcessName(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                setConfigItem("watching_process", Arrays.asList(str, str2));
                return this;
            }
            throw new IllegalArgumentException("process size mast >= 2");
        }
    }

    public StrategyConfig(HashMap<String, Object> map) {
        this.mConfigMap = map;
        this.mApplication = (Application) map.get("application");
    }

    public Object get(String str) {
        Object obj;
        synchronized (this) {
            obj = this.mConfigMap.get(str);
        }
        return obj;
    }
}

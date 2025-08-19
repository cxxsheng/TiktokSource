package com.tt.miniapp.process.manager;

import android.app.Activity;
import android.app.Service;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.ipc.extention.MainDefaultIpcService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.debug.MiniAppPushDebugService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.LaunchActivityInfo;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppHostLaunchInfo extends LaunchInfo {
    public long activeRt;
    public final Class<? extends Activity> activity;
    public final Class<? extends Activity> floatStackActivity;
    public final int indexId;
    public boolean isForeground;
    public Class<? extends Activity> mCurBindActivity;
    public LaunchStatus mStatus;
    public String mUniqueId;
    public long mVersionCode;
    public final Class<? extends Activity> stackActivity;

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public int getIndex() {
        return this.indexId;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public long getLastActiveTime() {
        return this.activeRt;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public ProcessType getProcessType() {
        return ProcessType.Host;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public Class<? extends Service> getServiceClass() {
        return MainDefaultIpcService.class;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public LaunchStatus curStatus() {
        LaunchStatus launchStatus;
        synchronized (this) {
            launchStatus = this.mStatus;
        }
        return launchStatus;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public ProcessMonitor getProcessMonitor() {
        return ProcessManager.getHostProcessMonitor();
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public String getBindAppId() {
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo != null) {
            return curBindInfo.appId;
        }
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void releaseContextAndRestStatus() {
        synchronized (this) {
            this.mStatus = LaunchStatus.Idle.INSTANCE;
            this.mUniqueId = null;
            this.isForeground = false;
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void forceRelease() {
        String bindAppId = getBindAppId();
        if (bindAppId == null) {
            return;
        }
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(bindAppId);
        if (appContextByAppId != null) {
            AppContextManager.finishAppContext(appContextByAppId, 1);
        }
        release();
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void release() {
        synchronized (this) {
            setMSchema(null);
            setMLaunchConfig(null);
            this.mStatus = LaunchStatus.Idle.INSTANCE;
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public LaunchBindInfo getCurBindInfo() {
        String appId;
        synchronized (this) {
            SchemaInfo mSchema = getMSchema();
            if (mSchema != null && (appId = mSchema.getAppId()) != null) {
                return new LaunchBindInfo(this, appId, this.mStatus, this.isForeground, this.mVersionCode, this.activeRt, Integer.valueOf(Process.myPid()), this.mCurBindActivity, this.mUniqueId);
            }
            return null;
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public LaunchActivityInfo getLaunchActivity() {
        MiniAppLaunchConfig mLaunchConfig = getMLaunchConfig();
        if (mLaunchConfig != null && mLaunchConfig.isLaunchWithFloatStyle()) {
            return new LaunchActivityInfo(true, this.floatStackActivity);
        }
        if (StartUpModeHelper.INSTANCE.getStartUpLaunchMode(getMSchema()) == SchemaInfo.LaunchMode.HOST_STACK) {
            return new LaunchActivityInfo(true, this.stackActivity);
        }
        return new LaunchActivityInfo(false, this.activity);
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean envReady(long j) {
        synchronized (this) {
            this.mStatus = LaunchStatus.Ready.INSTANCE;
            this.mVersionCode = j;
        }
        return true;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean bindActivity(Class<? extends Activity> cls) {
        synchronized (this) {
            this.mCurBindActivity = cls;
            LaunchStatus launchStatus = this.mStatus;
            LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
            if (launchStatus.compareTo(launchStatus2) >= 0) {
                launchStatus2 = this.mStatus;
            }
            this.mStatus = launchStatus2;
        }
        return true;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean bindContext(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        synchronized (this) {
            this.mUniqueId = uniqueId;
            LaunchStatus launchStatus = this.mStatus;
            LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
            if (launchStatus.compareTo(launchStatus2) >= 0) {
                launchStatus2 = this.mStatus;
            }
            this.mStatus = launchStatus2;
        }
        return true;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean setForeBackground(boolean z) {
        synchronized (this) {
            this.isForeground = z;
            if (z) {
                this.activeRt = SystemClock.elapsedRealtime();
            }
        }
        return true;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public boolean filesChanged(String[] paths) {
        BdpAppContext appContextByAppId;
        Intrinsics.checkNotNullParameter(paths, "paths");
        String bindAppId = getBindAppId();
        if (bindAppId == null || (appContextByAppId = AppContextManager.getAppContextByAppId(bindAppId)) == null) {
            return true;
        }
        return ((MiniAppPushDebugService) appContextByAppId.getService(MiniAppPushDebugService.class)).filesChanged(paths);
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void bindSchema(MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        synchronized (this) {
            String bindAppId = getBindAppId();
            if (bindAppId != null && !Intrinsics.areEqual(bindAppId, schema.getAppId())) {
                throw new Exception("can not reBind");
            }
            this.activeRt = SystemClock.elapsedRealtime();
            setMSchema(schema);
            setMLaunchConfig(launchConfig);
            if (Intrinsics.areEqual(this.mStatus, LaunchStatus.Idle.INSTANCE)) {
                this.mStatus = LaunchStatus.Bind.INSTANCE;
            }
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public void updateRestartLaunchConfig(String routeId, long j, long j2) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        synchronized (this) {
            SchemaInfo mSchema = getMSchema();
            if (mSchema == null) {
                return;
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(mSchema);
            builder.customField("bdp_launch_type", "restart");
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild == null) {
                return;
            }
            setMSchema(schemaInfoBuild);
            MiniAppLaunchConfig mLaunchConfig = getMLaunchConfig();
            if (mLaunchConfig != null) {
                mLaunchConfig.setSchemaInfo(schemaInfoBuild);
                BdpStartUpParam startUpParam = mLaunchConfig.getStartUpParam();
                if (startUpParam != null) {
                    startUpParam.setRouteId(routeId);
                    startUpParam.setStartTime(j, j2);
                    startUpParam.setStartActivityTime(j, j2);
                }
            }
        }
    }

    public MiniAppHostLaunchInfo(int i, Class<? extends Activity> activity, Class<? extends Activity> stackActivity, Class<? extends Activity> floatStackActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stackActivity, "stackActivity");
        Intrinsics.checkNotNullParameter(floatStackActivity, "floatStackActivity");
        this.indexId = i;
        this.activity = activity;
        this.stackActivity = stackActivity;
        this.floatStackActivity = floatStackActivity;
        this.mStatus = LaunchStatus.Idle.INSTANCE;
        this.activeRt = SystemClock.elapsedRealtime();
    }
}

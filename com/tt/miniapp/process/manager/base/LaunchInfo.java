package com.tt.miniapp.process.manager.base;

import android.app.Activity;
import android.app.Service;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class LaunchInfo {
    public MiniAppLaunchConfig mLaunchConfig;
    public SchemaInfo mSchema;

    public abstract boolean bindActivity(Class<? extends Activity> cls);

    public abstract boolean bindContext(String str);

    public abstract void bindSchema(MiniAppLaunchConfig miniAppLaunchConfig, SchemaInfo schemaInfo);

    public void checkAndReleaseCache() {
    }

    public abstract LaunchStatus curStatus();

    public abstract boolean envReady(long j);

    public boolean filesChanged(String[] paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        return true;
    }

    public abstract void forceRelease();

    public void forceReleaseAndKillBindProcess() {
    }

    public abstract String getBindAppId();

    public abstract LaunchBindInfo getCurBindInfo();

    public abstract int getIndex();

    public abstract long getLastActiveTime();

    public String getLastBindAppId() {
        return null;
    }

    public abstract LaunchActivityInfo getLaunchActivity();

    public abstract ProcessMonitor getProcessMonitor();

    public abstract ProcessType getProcessType();

    public abstract Class<? extends Service> getServiceClass();

    public abstract void release();

    public void releaseContextAndRestStatus() {
    }

    public abstract boolean setForeBackground(boolean z);

    public void updateRestartLaunchConfig(String routeId, long j, long j2) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
    }

    public final MiniAppLaunchConfig getBindLaunchConfig() {
        return this.mLaunchConfig;
    }

    public final SchemaInfo getBindSchema() {
        return this.mSchema;
    }

    public final MiniAppLaunchConfig getMLaunchConfig() {
        return this.mLaunchConfig;
    }

    public final SchemaInfo getMSchema() {
        return this.mSchema;
    }

    public final void setMLaunchConfig(MiniAppLaunchConfig miniAppLaunchConfig) {
        this.mLaunchConfig = miniAppLaunchConfig;
    }

    public final void setMSchema(SchemaInfo schemaInfo) {
        this.mSchema = schemaInfo;
    }
}

package com.ss.android.ugc.aweme.framework.services.dyext.config;

import X.C1281390jLC;
import android.content.Context;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use com.ss.android.ugc.aweme.framework.services.dyext.AsyncServiceCaller")
/* loaded from: classes47.dex */
public final class PluginLoadConfig {
    public Context context;
    public String loadingRoutePath;
    public Function2<? super Boolean, ? super Throwable, Unit> onLoadFinishCallback;
    public Function1<? super Integer, Unit> onLoadingCallback;
    public C1281390jLC snapshot;
    public boolean withDialog;
    public boolean silentInstall = true;
    public String scene = "";
    public long startTime = -1;

    public final Context getContext() {
        return this.context;
    }

    public final String getLoadingRoutePath() {
        return this.loadingRoutePath;
    }

    public final Function2<Boolean, Throwable, Unit> getOnLoadFinishCallback() {
        return this.onLoadFinishCallback;
    }

    public final Function1<Integer, Unit> getOnLoadingCallback() {
        return this.onLoadingCallback;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean getSilentInstall() {
        return this.silentInstall;
    }

    public final C1281390jLC getSnapshot() {
        return this.snapshot;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final boolean getWithDialog() {
        return this.withDialog;
    }

    public final boolean delayable() {
        if (!this.withDialog && this.silentInstall && this.loadingRoutePath == null) {
            return true;
        }
        return false;
    }

    public final boolean isCalledByUser() {
        if (!this.withDialog && this.silentInstall && this.loadingRoutePath == null) {
            return false;
        }
        return true;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setLoadingRoutePath(String str) {
        this.loadingRoutePath = str;
    }

    public final void setOnLoadFinishCallback(Function2<? super Boolean, ? super Throwable, Unit> function2) {
        this.onLoadFinishCallback = function2;
    }

    public final void setOnLoadingCallback(Function1<? super Integer, Unit> function1) {
        this.onLoadingCallback = function1;
    }

    public final void setSilentInstall(boolean z) {
        this.silentInstall = z;
    }

    public final void setSnapshot(C1281390jLC c1281390jLC) {
        this.snapshot = c1281390jLC;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setWithDialog(boolean z) {
        this.withDialog = z;
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }
}

package com.ss.android.ugc.aweme.plugin.config;

/* loaded from: classes21.dex */
public enum PluginDownloadStateExt {
    UNKNOWN(-1),
    PRE_DOWNLOAD_TASK_COMMIT_APP_LAUNCH(0),
    PRE_DOWNLOAD_TASK_COMMIT_BOOT_FINISH(1),
    PRE_DOWNLOAD_TASK_COMMIT_BOOT_FINISH_DELAY(2),
    PRE_DOWNLOAD_TRIGGER(4);

    public final int value;

    PluginDownloadStateExt(int i) {
        this.value = i;
    }
}

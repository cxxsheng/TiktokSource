package com.tt.miniapp.process.manager.base;

/* loaded from: classes4.dex */
public enum StartProcessKey {
    EntryType("_entryType_"),
    StartTime("_start_time_"),
    TriggerProcessId("_trigger_process_id_"),
    PreloadId("_preloadId_"),
    ExtraParams("_extra_params_");

    public final String key;

    StartProcessKey(String str) {
        this.key = str;
    }
}

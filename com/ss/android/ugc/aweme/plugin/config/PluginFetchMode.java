package com.ss.android.ugc.aweme.plugin.config;

/* loaded from: classes35.dex */
public enum PluginFetchMode {
    UNKNOWN("未知", 0),
    FROM_ONLINE("线上", 1),
    FROM_OFFLINE("线下", 2),
    FROM_INTERNAL("内置", 3);

    public final int code;
    public final String info;

    public int getCode() {
        return this.code;
    }

    public String getInfo() {
        return this.info;
    }

    public static PluginFetchMode fromCode(int i) {
        PluginFetchMode pluginFetchMode = FROM_ONLINE;
        if (i == pluginFetchMode.code) {
            return pluginFetchMode;
        }
        PluginFetchMode pluginFetchMode2 = FROM_OFFLINE;
        if (i == pluginFetchMode2.code) {
            return pluginFetchMode2;
        }
        PluginFetchMode pluginFetchMode3 = FROM_INTERNAL;
        if (i == pluginFetchMode3.code) {
            return pluginFetchMode3;
        }
        return UNKNOWN;
    }

    PluginFetchMode(String str, int i) {
        this.info = str;
        this.code = i;
    }
}

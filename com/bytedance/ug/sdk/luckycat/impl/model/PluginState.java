package com.bytedance.ug.sdk.luckycat.impl.model;

/* loaded from: classes35.dex */
public enum PluginState {
    UN_DOWNLOAD("un_download"),
    DOWNLOADING("downloading"),
    UN_INSTALLED("un_installed"),
    INSTALLING("installing"),
    INSTALLED("installed"),
    LOADING("loading"),
    LOADED("loaded"),
    RUNNING("running");

    public String status;

    PluginState(String str) {
        this.status = str;
    }
}

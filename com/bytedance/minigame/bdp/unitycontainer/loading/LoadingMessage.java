package com.bytedance.minigame.bdp.unitycontainer.loading;

/* loaded from: classes.dex */
public enum LoadingMessage {
    DEFAULT(0, "准备中"),
    FETCH_SETTINGS(1, "拉取配置信息"),
    UNZIPPING(2, "解压资源"),
    LINK_FILES(3, "准备资源中");

    public final String desc;
    public final int value;

    public final String getDesc() {
        return this.desc;
    }

    public final int getValue() {
        return this.value;
    }

    LoadingMessage(int i, String str) {
        this.value = i;
        this.desc = str;
    }
}

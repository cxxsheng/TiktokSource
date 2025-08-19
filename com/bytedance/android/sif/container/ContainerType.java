package com.bytedance.android.sif.container;

/* loaded from: classes26.dex */
public enum ContainerType {
    VIEW_BY_DYNAMIC_ADD("view"),
    VIEW_BY_STUB_INFLATE("view"),
    VIEW_BY_STUB_INFLATED_HASH_CODE("view"),
    FRAGMENT("page"),
    ACTIVITY("page"),
    XSCREEN_DIALOG("popup"),
    XSCREEN_VIDEO_ACTIVITY("video_embed");

    public final String type;

    public final String getType() {
        return this.type;
    }

    ContainerType(String str) {
        this.type = str;
    }
}

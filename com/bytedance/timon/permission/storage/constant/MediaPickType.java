package com.bytedance.timon.permission.storage.constant;

/* loaded from: classes5.dex */
public enum MediaPickType {
    TYPE_IMAGE("image/*"),
    TYPE_VIDEO("video/*"),
    TYPE_AUDIO("audio/*"),
    TYPE_IMAGE_AND_VIDEO("image/* video/*"),
    TYPE_ALL("*/*");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    MediaPickType(String str) {
        this.value = str;
    }
}

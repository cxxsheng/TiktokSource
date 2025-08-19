package com.ss.bytertc.engine.data;

/* loaded from: classes4.dex */
public enum RemoteMirrorType {
    NONE(0),
    RENDER(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == NONE) {
            return "NONE";
        }
        if (this == RENDER) {
            return "RENDER";
        }
        return "";
    }

    public static RemoteMirrorType fromId(int i) {
        for (RemoteMirrorType remoteMirrorType : values()) {
            if (remoteMirrorType.value() == i) {
                return remoteMirrorType;
            }
        }
        return null;
    }

    RemoteMirrorType(int i) {
        this.value = i;
    }
}

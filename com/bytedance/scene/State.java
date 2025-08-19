package com.bytedance.scene;

/* loaded from: classes46.dex */
public enum State {
    NONE(0, "NONE"),
    CREATED(1, "CREATED"),
    VIEW_CREATED(2, "VIEW_CREATED"),
    ACTIVITY_CREATED(3, "ACTIVITY_CREATED"),
    STARTED(4, "STARTED"),
    RESUMED(5, "RESUMED");

    public final String name;
    public final int value;

    public String getName() {
        return this.name;
    }

    State(int i, String str) {
        this.value = i;
        this.name = str;
    }
}

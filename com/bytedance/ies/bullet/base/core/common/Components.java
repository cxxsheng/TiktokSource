package com.bytedance.ies.bullet.base.core.common;

/* loaded from: classes26.dex */
public enum Components {
    Activity("activity"),
    Fragment("fragment"),
    DialogFragment("dialogFragment"),
    View("view");

    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    Components(String str) {
        this.tag = str;
    }
}

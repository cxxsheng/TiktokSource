package com.bytedance.oscar.common.breadcrumbs;

/* loaded from: classes14.dex */
public enum BreadcrumbType {
    ERROR("error"),
    LOG("log"),
    MANUAL("manual"),
    NAVIGATION("navigation"),
    PROCESS("process"),
    REQUEST("request"),
    STATE("state"),
    USER("user");

    public final String type;

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }

    BreadcrumbType(String str) {
        this.type = str;
    }
}

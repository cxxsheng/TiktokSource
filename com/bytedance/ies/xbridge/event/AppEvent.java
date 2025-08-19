package com.bytedance.ies.xbridge.event;

import X.C531470Km6;

/* loaded from: classes5.dex */
public enum AppEvent {
    KeyboardStatusChange("keyboardStatusChange"),
    SystemBack("systemBack"),
    LoginStatusChange("loginStatusChange"),
    AppStatusChange("appStatusChange"),
    GeckoResourceUpdated("geckoResourceUpdated"),
    OnHeadSetPlug("onHeadsetPlug"),
    MemoryWarning("memoryWarning");

    public static final C531470Km6 Companion = new Object() { // from class: X.0Km6
    };
    public final String eventName;
    public boolean isActive;

    public final void active() {
        this.isActive = true;
    }

    public final void unActive() {
        this.isActive = true;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    AppEvent(String str) {
        this.eventName = str;
    }
}

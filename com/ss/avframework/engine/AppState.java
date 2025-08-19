package com.ss.avframework.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public enum AppState {
    AppStateActive(0),
    AppStateInactive(1),
    AppStateBackground(2);

    public final int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append("(");
        sb.append(this.value);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static AppState fromId(int i) {
        for (AppState appState : values()) {
            if (appState.value() == i) {
                return appState;
            }
        }
        return AppStateActive;
    }

    AppState(int i) {
        this.value = i;
    }
}

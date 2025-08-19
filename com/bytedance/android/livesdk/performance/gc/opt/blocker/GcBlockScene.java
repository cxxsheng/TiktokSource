package com.bytedance.android.livesdk.performance.gc.opt.blocker;

import com.bytedance.memoryx.StringBuilderCache;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class GcBlockScene {
    public static final /* synthetic */ GcBlockScene[] $VALUES;
    public static final GcBlockScene SCROLL;

    static {
        GcBlockScene gcBlockScene = new GcBlockScene();
        SCROLL = gcBlockScene;
        $VALUES = new GcBlockScene[]{gcBlockScene};
    }

    public static GcBlockScene[] values() {
        return (GcBlockScene[]) $VALUES.clone();
    }

    public final String getSceneName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LIVE_");
        sb.append(name());
        return StringBuilderCache.release(sb);
    }

    public static GcBlockScene valueOf(String str) {
        return (GcBlockScene) Enum.valueOf(GcBlockScene.class, str);
    }
}

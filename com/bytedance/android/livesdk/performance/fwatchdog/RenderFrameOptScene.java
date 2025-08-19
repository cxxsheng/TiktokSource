package com.bytedance.android.livesdk.performance.fwatchdog;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RenderFrameOptScene {
    public static final /* synthetic */ RenderFrameOptScene[] $VALUES;
    public static final RenderFrameOptScene ENTER_ROOM;
    public final int bit = 1;

    public final int getBit() {
        return this.bit;
    }

    static {
        RenderFrameOptScene renderFrameOptScene = new RenderFrameOptScene();
        ENTER_ROOM = renderFrameOptScene;
        $VALUES = new RenderFrameOptScene[]{renderFrameOptScene};
    }

    public static RenderFrameOptScene[] values() {
        return (RenderFrameOptScene[]) $VALUES.clone();
    }

    public static RenderFrameOptScene valueOf(String str) {
        return (RenderFrameOptScene) Enum.valueOf(RenderFrameOptScene.class, str);
    }
}

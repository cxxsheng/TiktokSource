package com.bytedance.ies.android.rifle.loader.prerender;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PreRenderStatus {
    public static final /* synthetic */ PreRenderStatus[] $VALUES;
    public static final PreRenderStatus PRE_RENDER;

    static {
        PreRenderStatus preRenderStatus = new PreRenderStatus();
        PRE_RENDER = preRenderStatus;
        $VALUES = new PreRenderStatus[]{preRenderStatus};
    }

    public static PreRenderStatus valueOf(String str) {
        return (PreRenderStatus) Enum.valueOf(PreRenderStatus.class, str);
    }

    public static PreRenderStatus[] values() {
        return (PreRenderStatus[]) $VALUES.clone();
    }
}

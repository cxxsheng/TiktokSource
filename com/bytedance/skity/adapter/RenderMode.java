package com.bytedance.skity.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RenderMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderMode[] $VALUES;
    public static final RenderMode OpenGLES;
    public static final RenderMode Vulkan;

    public static EnumEntries<RenderMode> getEntries() {
        return $ENTRIES;
    }

    public static RenderMode[] values() {
        return (RenderMode[]) $VALUES.clone();
    }

    static {
        RenderMode renderMode = new RenderMode("OpenGLES", 0);
        OpenGLES = renderMode;
        RenderMode renderMode2 = new RenderMode("Vulkan", 1);
        Vulkan = renderMode2;
        RenderMode[] renderModeArr = {renderMode, renderMode2};
        $VALUES = renderModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderModeArr);
    }

    public static RenderMode valueOf(String str) {
        return (RenderMode) Enum.valueOf(RenderMode.class, str);
    }

    public RenderMode(String str, int i) {
    }
}

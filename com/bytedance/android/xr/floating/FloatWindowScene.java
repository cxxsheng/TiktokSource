package com.bytedance.android.xr.floating;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FloatWindowScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FloatWindowScene[] $VALUES;
    public static final FloatWindowScene XR_VOIP;
    public final String storeName = "xrtc_voip_float_window";

    public static EnumEntries<FloatWindowScene> getEntries() {
        return $ENTRIES;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public static FloatWindowScene[] values() {
        return (FloatWindowScene[]) $VALUES.clone();
    }

    static {
        FloatWindowScene floatWindowScene = new FloatWindowScene();
        XR_VOIP = floatWindowScene;
        FloatWindowScene[] floatWindowSceneArr = {floatWindowScene};
        $VALUES = floatWindowSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(floatWindowSceneArr);
    }

    public static FloatWindowScene valueOf(String str) {
        return (FloatWindowScene) Enum.valueOf(FloatWindowScene.class, str);
    }
}

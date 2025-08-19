package com.ss.android.ugc.aweme.specact.f2.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class NativeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativeState[] $VALUES;
    public static final NativeState CONTEXT_NULL;
    public static final NativeState GLOBAL_POPUP_IS_SHOWING;
    public static final NativeState NATIVE_POPUP_SHOW_SUCCESS;
    public static final NativeState NO_ACTIVITY_SETTINGS;
    public static final NativeState RESOURCE_ERROR;
    public String desc;
    public final int id;

    public static EnumEntries<NativeState> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getId() {
        return this.id;
    }

    public static NativeState[] values() {
        return (NativeState[]) $VALUES.clone();
    }

    static {
        NativeState nativeState = new NativeState("NO_ACTIVITY_SETTINGS", 0, 0, "本地弹窗失败 - 没有活动配置，请检查盖亚配置");
        NO_ACTIVITY_SETTINGS = nativeState;
        NativeState nativeState2 = new NativeState("RESOURCE_ERROR", 1, 1, "本地弹窗失败 -");
        RESOURCE_ERROR = nativeState2;
        NativeState nativeState3 = new NativeState("CONTEXT_NULL", 2, 2, "本地弹窗失败 - context为空");
        CONTEXT_NULL = nativeState3;
        NativeState nativeState4 = new NativeState("GLOBAL_POPUP_IS_SHOWING", 3, 3, "本地弹窗失败 - 全局弹窗正在展示");
        GLOBAL_POPUP_IS_SHOWING = nativeState4;
        NativeState nativeState5 = new NativeState("NATIVE_POPUP_SHOW_SUCCESS", 4, 4, "本地弹窗成功");
        NATIVE_POPUP_SHOW_SUCCESS = nativeState5;
        NativeState[] nativeStateArr = {nativeState, nativeState2, nativeState3, nativeState4, nativeState5};
        $VALUES = nativeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nativeStateArr);
    }

    public final void setDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.desc = str;
    }

    public static NativeState valueOf(String str) {
        return (NativeState) Enum.valueOf(NativeState.class, str);
    }

    public NativeState(String str, int i, int i2, String str2) {
        this.id = i2;
        this.desc = str2;
    }
}

package com.bytedance.gamecp.cloudgame_impl.hybrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CGLynxDismissReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGLynxDismissReason[] $VALUES;
    public static final CGLynxDismissReason DEFAULT;
    public static final CGLynxDismissReason ERROR_PAGE_CLOSE;
    public static final CGLynxDismissReason FALLBACK_CLOSE;
    public static final CGLynxDismissReason LYNX_CACHE_CLEAR;
    public final int value;

    public static EnumEntries<CGLynxDismissReason> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGLynxDismissReason[] values() {
        return (CGLynxDismissReason[]) $VALUES.clone();
    }

    static {
        CGLynxDismissReason cGLynxDismissReason = new CGLynxDismissReason("DEFAULT", 0, 0);
        DEFAULT = cGLynxDismissReason;
        CGLynxDismissReason cGLynxDismissReason2 = new CGLynxDismissReason("FALLBACK_CLOSE", 1, 1);
        FALLBACK_CLOSE = cGLynxDismissReason2;
        CGLynxDismissReason cGLynxDismissReason3 = new CGLynxDismissReason("ERROR_PAGE_CLOSE", 2, 2);
        ERROR_PAGE_CLOSE = cGLynxDismissReason3;
        CGLynxDismissReason cGLynxDismissReason4 = new CGLynxDismissReason("LYNX_CACHE_CLEAR", 3, 3);
        LYNX_CACHE_CLEAR = cGLynxDismissReason4;
        CGLynxDismissReason[] cGLynxDismissReasonArr = {cGLynxDismissReason, cGLynxDismissReason2, cGLynxDismissReason3, cGLynxDismissReason4};
        $VALUES = cGLynxDismissReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGLynxDismissReasonArr);
    }

    public static CGLynxDismissReason valueOf(String str) {
        return (CGLynxDismissReason) Enum.valueOf(CGLynxDismissReason.class, str);
    }

    public CGLynxDismissReason(String str, int i, int i2) {
        this.value = i2;
    }
}

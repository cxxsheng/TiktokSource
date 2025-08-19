package com.ss.android.ugc.aweme.openplatform.openentity.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ToastTypeAfterPublish {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToastTypeAfterPublish[] $VALUES;
    public static final ToastTypeAfterPublish Default;
    public static final ToastTypeAfterPublish DisableSnackbar;
    public final int value;

    public static EnumEntries<ToastTypeAfterPublish> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ToastTypeAfterPublish[] values() {
        return (ToastTypeAfterPublish[]) $VALUES.clone();
    }

    static {
        ToastTypeAfterPublish toastTypeAfterPublish = new ToastTypeAfterPublish("Default", 0, 0);
        Default = toastTypeAfterPublish;
        ToastTypeAfterPublish toastTypeAfterPublish2 = new ToastTypeAfterPublish("DisableSnackbar", 1, 1);
        DisableSnackbar = toastTypeAfterPublish2;
        ToastTypeAfterPublish[] toastTypeAfterPublishArr = {toastTypeAfterPublish, toastTypeAfterPublish2};
        $VALUES = toastTypeAfterPublishArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toastTypeAfterPublishArr);
    }

    public static ToastTypeAfterPublish valueOf(String str) {
        return (ToastTypeAfterPublish) Enum.valueOf(ToastTypeAfterPublish.class, str);
    }

    public ToastTypeAfterPublish(String str, int i, int i2) {
        this.value = i2;
    }
}

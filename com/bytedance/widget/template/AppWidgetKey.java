package com.bytedance.widget.template;

import X.C0I3C;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class AppWidgetKey {
    public static final /* synthetic */ AppWidgetKey[] $VALUES;
    public static final C0I3C Companion;
    public static final AppWidgetKey DESKTOP_ICON_SHOPPING;
    public final String value = "ecom_shopping_icon";

    public static AppWidgetKey valueOf(String str) {
        return (AppWidgetKey) Enum.valueOf(AppWidgetKey.class, str);
    }

    public static AppWidgetKey[] values() {
        return (AppWidgetKey[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0I3C] */
    static {
        AppWidgetKey appWidgetKey = new AppWidgetKey();
        DESKTOP_ICON_SHOPPING = appWidgetKey;
        $VALUES = new AppWidgetKey[]{appWidgetKey};
        Companion = new Object() { // from class: X.0I3C
        };
    }

    @JvmStatic
    public static final AppWidgetKey getEnumByName(String str) {
        Companion.getClass();
        AppWidgetKey appWidgetKey = DESKTOP_ICON_SHOPPING;
        if (!Intrinsics.areEqual(str, appWidgetKey.name())) {
            return null;
        }
        return appWidgetKey;
    }
}

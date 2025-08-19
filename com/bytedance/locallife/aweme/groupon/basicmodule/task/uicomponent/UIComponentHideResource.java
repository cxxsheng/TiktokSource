package com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class UIComponentHideResource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UIComponentHideResource[] $VALUES;
    public static final UIComponentHideResource FROM_COMPONENT_FAILED;
    public static final UIComponentHideResource FROM_OVERTIME;
    public static final UIComponentHideResource NORMAL;
    public final int code;

    public static EnumEntries<UIComponentHideResource> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static UIComponentHideResource[] values() {
        return (UIComponentHideResource[]) $VALUES.clone();
    }

    static {
        UIComponentHideResource uIComponentHideResource = new UIComponentHideResource("NORMAL", 0, 1);
        NORMAL = uIComponentHideResource;
        UIComponentHideResource uIComponentHideResource2 = new UIComponentHideResource("FROM_COMPONENT_FAILED", 1, 2);
        FROM_COMPONENT_FAILED = uIComponentHideResource2;
        UIComponentHideResource uIComponentHideResource3 = new UIComponentHideResource("FROM_OVERTIME", 2, 3);
        FROM_OVERTIME = uIComponentHideResource3;
        UIComponentHideResource[] uIComponentHideResourceArr = {uIComponentHideResource, uIComponentHideResource2, uIComponentHideResource3};
        $VALUES = uIComponentHideResourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uIComponentHideResourceArr);
    }

    public static UIComponentHideResource valueOf(String str) {
        return (UIComponentHideResource) Enum.valueOf(UIComponentHideResource.class, str);
    }

    public UIComponentHideResource(String str, int i, int i2) {
        this.code = i2;
    }
}

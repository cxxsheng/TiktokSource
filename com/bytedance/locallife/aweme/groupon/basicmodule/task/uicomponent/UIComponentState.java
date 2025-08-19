package com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UIComponentState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UIComponentState[] $VALUES;
    public static final UIComponentState HIDE;
    public static final UIComponentState REQUEST_SHOW;
    public static final UIComponentState SHOW;
    public final int value;

    public static EnumEntries<UIComponentState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UIComponentState[] values() {
        return (UIComponentState[]) $VALUES.clone();
    }

    static {
        UIComponentState uIComponentState = new UIComponentState("HIDE", 0, 0);
        HIDE = uIComponentState;
        UIComponentState uIComponentState2 = new UIComponentState("SHOW", 1, 1);
        SHOW = uIComponentState2;
        UIComponentState uIComponentState3 = new UIComponentState("REQUEST_SHOW", 2, 2);
        REQUEST_SHOW = uIComponentState3;
        UIComponentState[] uIComponentStateArr = {uIComponentState, uIComponentState2, uIComponentState3};
        $VALUES = uIComponentStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uIComponentStateArr);
    }

    public static UIComponentState valueOf(String str) {
        return (UIComponentState) Enum.valueOf(UIComponentState.class, str);
    }

    public UIComponentState(String str, int i, int i2) {
        this.value = i2;
    }
}

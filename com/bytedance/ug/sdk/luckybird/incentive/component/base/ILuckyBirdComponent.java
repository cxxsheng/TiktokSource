package com.bytedance.ug.sdk.luckybird.incentive.component.base;

import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes19.dex */
public interface ILuckyBirdComponent {
    ComponentState getState();

    void onReceiveComponentEvent(ComponentName componentName, boolean z, Map<String, ? extends Object> map);

    void release();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ComponentName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ComponentName[] $VALUES;
        public static final ComponentName PENDANT;
        public static final ComponentName RED_PACKET;
        public static final ComponentName WIDGET_TASK;

        public static EnumEntries<ComponentName> getEntries() {
            return $ENTRIES;
        }

        public static ComponentName[] values() {
            return (ComponentName[]) $VALUES.clone();
        }

        static {
            ComponentName componentName = new ComponentName("PENDANT", 0);
            PENDANT = componentName;
            ComponentName componentName2 = new ComponentName("RED_PACKET", 1);
            RED_PACKET = componentName2;
            ComponentName componentName3 = new ComponentName("WIDGET_TASK", 2);
            WIDGET_TASK = componentName3;
            ComponentName[] componentNameArr = {componentName, componentName2, componentName3};
            $VALUES = componentNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(componentNameArr);
        }

        public static ComponentName valueOf(String str) {
            return (ComponentName) Enum.valueOf(ComponentName.class, str);
        }

        public ComponentName(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ComponentState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ComponentState[] $VALUES;
        public static final ComponentState ACTIVE;
        public static final ComponentState DIED;
        public static final ComponentState IDLE;

        public static EnumEntries<ComponentState> getEntries() {
            return $ENTRIES;
        }

        public static ComponentState[] values() {
            return (ComponentState[]) $VALUES.clone();
        }

        static {
            ComponentState componentState = new ComponentState("IDLE", 0);
            IDLE = componentState;
            ComponentState componentState2 = new ComponentState("ACTIVE", 1);
            ACTIVE = componentState2;
            ComponentState componentState3 = new ComponentState("DIED", 2);
            DIED = componentState3;
            ComponentState[] componentStateArr = {componentState, componentState2, componentState3};
            $VALUES = componentStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(componentStateArr);
        }

        public static ComponentState valueOf(String str) {
            return (ComponentState) Enum.valueOf(ComponentState.class, str);
        }

        public ComponentState(String str, int i) {
        }
    }
}

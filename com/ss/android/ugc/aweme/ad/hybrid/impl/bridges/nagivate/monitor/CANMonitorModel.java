package com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate.monitor;

import X.AbstractC1516890pT2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public final class CANMonitorModel extends AbstractC1516890pT2 {
    @Override // X.AbstractC1516890pT2
    public final String LIZ() {
        return "commercial_ad_navigate_method";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NavigateState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NavigateState[] $VALUES;
        public static final NavigateState CAN_FAILED;
        public static final NavigateState CAN_SUCCESS;
        public static final NavigateState DOWNGRADE_FAIL;
        public static final NavigateState DOWNGRADE_SUCCESS;
        public static final NavigateState START;
        public final int code;

        public static EnumEntries<NavigateState> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public static NavigateState[] values() {
            return (NavigateState[]) $VALUES.clone();
        }

        static {
            NavigateState navigateState = new NavigateState("START", 0, 100);
            START = navigateState;
            NavigateState navigateState2 = new NavigateState("CAN_SUCCESS", 1, 111);
            CAN_SUCCESS = navigateState2;
            NavigateState navigateState3 = new NavigateState("CAN_FAILED", 2, -111);
            CAN_FAILED = navigateState3;
            NavigateState navigateState4 = new NavigateState("DOWNGRADE_SUCCESS", 3, 222);
            DOWNGRADE_SUCCESS = navigateState4;
            NavigateState navigateState5 = new NavigateState("DOWNGRADE_FAIL", 4, -222);
            DOWNGRADE_FAIL = navigateState5;
            NavigateState[] navigateStateArr = {navigateState, navigateState2, navigateState3, navigateState4, navigateState5};
            $VALUES = navigateStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(navigateStateArr);
        }

        public static NavigateState valueOf(String str) {
            return (NavigateState) Enum.valueOf(NavigateState.class, str);
        }

        public NavigateState(String str, int i, int i2) {
            this.code = i2;
        }
    }
}

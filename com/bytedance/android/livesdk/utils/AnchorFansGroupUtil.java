package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorFansGroupUtil {
    public static IMManagePageState LIZ = IMManagePageState.STATE_UNKNOWN;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class IMManagePageState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IMManagePageState[] $VALUES;
        public static final IMManagePageState STATE_CLOSE;
        public static final IMManagePageState STATE_OPEN;
        public static final IMManagePageState STATE_UNKNOWN;

        public static EnumEntries<IMManagePageState> getEntries() {
            return $ENTRIES;
        }

        public static IMManagePageState[] values() {
            return (IMManagePageState[]) $VALUES.clone();
        }

        static {
            IMManagePageState iMManagePageState = new IMManagePageState("STATE_UNKNOWN", 0);
            STATE_UNKNOWN = iMManagePageState;
            IMManagePageState iMManagePageState2 = new IMManagePageState("STATE_OPEN", 1);
            STATE_OPEN = iMManagePageState2;
            IMManagePageState iMManagePageState3 = new IMManagePageState("STATE_CLOSE", 2);
            STATE_CLOSE = iMManagePageState3;
            IMManagePageState[] iMManagePageStateArr = {iMManagePageState, iMManagePageState2, iMManagePageState3};
            $VALUES = iMManagePageStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iMManagePageStateArr);
        }

        public static IMManagePageState valueOf(String str) {
            return (IMManagePageState) Enum.valueOf(IMManagePageState.class, str);
        }

        public IMManagePageState(String str, int i) {
        }
    }

    @JvmStatic
    public static final boolean LIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.078u
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}

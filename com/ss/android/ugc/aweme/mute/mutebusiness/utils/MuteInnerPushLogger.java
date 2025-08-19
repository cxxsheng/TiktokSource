package com.ss.android.ugc.aweme.mute.mutebusiness.utils;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MuteInnerPushLogger {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UnsatisfiedReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UnsatisfiedReason[] $VALUES;
        public static final UnsatisfiedReason FREQUENCY_REASON;
        public static final UnsatisfiedReason MUTE_EXP_OFF;
        public static final UnsatisfiedReason MUTE_SET_REASON;
        public static final UnsatisfiedReason NEW_USER_REASON;
        public static final UnsatisfiedReason VOLUME_CHANGE_REASON;
        public final int index;

        public static EnumEntries<UnsatisfiedReason> getEntries() {
            return $ENTRIES;
        }

        public final int getIndex() {
            return this.index;
        }

        public static UnsatisfiedReason[] values() {
            return (UnsatisfiedReason[]) $VALUES.clone();
        }

        static {
            UnsatisfiedReason unsatisfiedReason = new UnsatisfiedReason("FREQUENCY_REASON", 0, 0);
            FREQUENCY_REASON = unsatisfiedReason;
            UnsatisfiedReason unsatisfiedReason2 = new UnsatisfiedReason("NEW_USER_REASON", 1, 1);
            NEW_USER_REASON = unsatisfiedReason2;
            UnsatisfiedReason unsatisfiedReason3 = new UnsatisfiedReason("VOLUME_CHANGE_REASON", 2, 2);
            VOLUME_CHANGE_REASON = unsatisfiedReason3;
            UnsatisfiedReason unsatisfiedReason4 = new UnsatisfiedReason("MUTE_SET_REASON", 3, 3);
            MUTE_SET_REASON = unsatisfiedReason4;
            UnsatisfiedReason unsatisfiedReason5 = new UnsatisfiedReason("MUTE_EXP_OFF", 4, 4);
            MUTE_EXP_OFF = unsatisfiedReason5;
            UnsatisfiedReason[] unsatisfiedReasonArr = {unsatisfiedReason, unsatisfiedReason2, unsatisfiedReason3, unsatisfiedReason4, unsatisfiedReason5};
            $VALUES = unsatisfiedReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(unsatisfiedReasonArr);
        }

        public static UnsatisfiedReason valueOf(String str) {
            return (UnsatisfiedReason) Enum.valueOf(UnsatisfiedReason.class, str);
        }

        public UnsatisfiedReason(String str, int i, int i2) {
            this.index = i2;
        }
    }

    public static void LIZ(UnsatisfiedReason reasonCode) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("event_unsatisfied_mute_inner_push_tech", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("reason_code", reasonCode.toString())), "com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteInnerPushLogger", "com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteInnerPushLogger", "logUnsatisfiedEvent", "(Lcom/ss/android/ugc/aweme/mute/mutebusiness/utils/MuteInnerPushLogger$UnsatisfiedReason;)V", "0");
        ALog.i("MuteInnerPushLogger", "user unsatisfied mute inner push");
    }
}

package com.bytedance.locallife.aweme.groupon.guesslike.contain.play;

import X.InterfaceC991150bn4;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public interface IGuessLikePlayStateListener {
    void LIZJ(InterfaceC991150bn4 interfaceC991150bn4);

    void LJ(InterfaceC991150bn4 interfaceC991150bn4, FailedReason failedReason);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FailedReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FailedReason[] $VALUES;
        public static final FailedReason PLAYER_ERROR;
        public static final FailedReason UNINITIALIZED;

        public static EnumEntries<FailedReason> getEntries() {
            return $ENTRIES;
        }

        public static FailedReason[] values() {
            return (FailedReason[]) $VALUES.clone();
        }

        static {
            FailedReason failedReason = new FailedReason("UNINITIALIZED", 0);
            UNINITIALIZED = failedReason;
            FailedReason failedReason2 = new FailedReason("PLAYER_ERROR", 1);
            PLAYER_ERROR = failedReason2;
            FailedReason[] failedReasonArr = {failedReason, failedReason2};
            $VALUES = failedReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(failedReasonArr);
        }

        public static FailedReason valueOf(String str) {
            return (FailedReason) Enum.valueOf(FailedReason.class, str);
        }

        public FailedReason(String str, int i) {
        }
    }
}

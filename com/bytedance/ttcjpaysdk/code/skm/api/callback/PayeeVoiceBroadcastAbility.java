package com.bytedance.ttcjpaysdk.code.skm.api.callback;

import android.app.Activity;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public interface PayeeVoiceBroadcastAbility {
    void getSwitch(Activity activity, Callback callback);

    void playVoice(String str, String str2, Callback callback);

    void setSwitch(Activity activity, boolean z, Callback callback);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SwitchResultState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwitchResultState[] $VALUES;
        public static final SwitchResultState CANCEL;
        public static final Companion Companion;
        public static final SwitchResultState FAIL;
        public static final SwitchResultState SUCCESS;
        public final int code;

        public static EnumEntries<SwitchResultState> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public static final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            public Companion() {
            }

            public final SwitchResultState from(boolean z) {
                if (z) {
                    return SwitchResultState.SUCCESS;
                }
                return SwitchResultState.FAIL;
            }
        }

        public final boolean isSuccess() {
            if (this.code == 1) {
                return true;
            }
            return false;
        }

        public static SwitchResultState[] values() {
            return (SwitchResultState[]) $VALUES.clone();
        }

        static {
            SwitchResultState switchResultState = new SwitchResultState("SUCCESS", 0, 1);
            SUCCESS = switchResultState;
            SwitchResultState switchResultState2 = new SwitchResultState("FAIL", 1, 0);
            FAIL = switchResultState2;
            SwitchResultState switchResultState3 = new SwitchResultState("CANCEL", 2, 2);
            CANCEL = switchResultState3;
            SwitchResultState[] switchResultStateArr = {switchResultState, switchResultState2, switchResultState3};
            $VALUES = switchResultStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(switchResultStateArr);
            Companion = new Companion(0);
        }

        public static SwitchResultState valueOf(String str) {
            return (SwitchResultState) Enum.valueOf(SwitchResultState.class, str);
        }

        public SwitchResultState(String str, int i, int i2) {
            this.code = i2;
        }
    }

    public interface Callback {
        void onGetSwitchResult(boolean z);

        void onPlayResult(boolean z, String str, String str2);

        void onSetSwitchResult(SwitchResultState switchResultState, String str);

        public static final class DefaultImpls {
            public static void onGetSwitchResult(Callback callback, boolean z) {
            }

            public static void onPlayResult(Callback callback, boolean z, String amount, String msg) {
                Intrinsics.checkNotNullParameter(amount, "amount");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            public static void onSetSwitchResult(Callback callback, SwitchResultState retState, String msg) {
                Intrinsics.checkNotNullParameter(retState, "retState");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            public static /* synthetic */ void onSetSwitchResult$default(Callback callback, SwitchResultState switchResultState, String str, int i, Object obj) {
                if (obj == null) {
                    if ((i & 2) != 0) {
                        str = "";
                    }
                    callback.onSetSwitchResult(switchResultState, str);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSetSwitchResult");
            }

            public static /* synthetic */ void onPlayResult$default(Callback callback, boolean z, String str, String str2, int i, Object obj) {
                if (obj == null) {
                    if ((i & 2) != 0) {
                        str = "";
                    }
                    if ((i & 4) != 0) {
                        str2 = "";
                    }
                    callback.onPlayResult(z, str, str2);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPlayResult");
            }
        }
    }
}

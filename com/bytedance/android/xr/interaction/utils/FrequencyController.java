package com.bytedance.android.xr.interaction.utils;

import X.InterfaceC1823350xRK;
import X.RunnableC1822850xQW;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FrequencyController {
    public final long LIZ;
    public final Function2<InterfaceC1823350xRK, Function2<? super SendState, Object, Unit>, Unit> LIZIZ;
    public final BlockingDeque<InterfaceC1823350xRK> LIZJ;
    public volatile RunnableC1822850xQW LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SendState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SendState[] $VALUES;
        public static final SendState STATE_CANCEL;
        public static final SendState STATE_FAIL;
        public static final SendState STATE_PREPARE;
        public static final SendState STATE_SEND;
        public static final SendState STATE_SUCCESS;
        public final int VALUE;

        public static EnumEntries<SendState> getEntries() {
            return $ENTRIES;
        }

        public final int getVALUE() {
            return this.VALUE;
        }

        public static SendState[] values() {
            return (SendState[]) $VALUES.clone();
        }

        static {
            SendState sendState = new SendState("STATE_PREPARE", 0, 1);
            STATE_PREPARE = sendState;
            SendState sendState2 = new SendState("STATE_SEND", 1, 2);
            STATE_SEND = sendState2;
            SendState sendState3 = new SendState("STATE_CANCEL", 2, 3);
            STATE_CANCEL = sendState3;
            SendState sendState4 = new SendState("STATE_SUCCESS", 3, 4);
            STATE_SUCCESS = sendState4;
            SendState sendState5 = new SendState("STATE_FAIL", 4, 5);
            STATE_FAIL = sendState5;
            SendState[] sendStateArr = {sendState, sendState2, sendState3, sendState4, sendState5};
            $VALUES = sendStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sendStateArr);
        }

        public static SendState valueOf(String str) {
            return (SendState) Enum.valueOf(SendState.class, str);
        }

        public SendState(String str, int i, int i2) {
            this.VALUE = i2;
        }
    }

    public FrequencyController(Function2 requestFunction) {
        Intrinsics.checkNotNullParameter(requestFunction, "requestFunction");
        this.LIZ = 1000L;
        this.LIZIZ = requestFunction;
        this.LIZJ = new LinkedBlockingDeque();
    }
}

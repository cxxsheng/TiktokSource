package com.ss.android.ugc.aweme.search.ai.commonbiz.tts;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PlayingStatusStopEvent {
    public final Status LIZ;
    public final Code LIZIZ;
    public final Map<String, String> LIZJ;

    public PlayingStatusStopEvent() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayingStatusStopEvent) {
            return CheckNpe.checkEqual(((PlayingStatusStopEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayingStatusStopEvent:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes20.dex */
    public static final class Code {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Code[] $VALUES;
        public static final Code STOP_INTERRUPT;
        public static final Code STOP_INTERRUPT_BY_ACTIVITY_STOP;
        public static final Code STOP_INTERRUPT_BY_ALBUM_BTN;
        public static final Code STOP_INTERRUPT_BY_CONVERSATION_CHANGE;
        public static final Code STOP_INTERRUPT_BY_DELETE;
        public static final Code STOP_INTERRUPT_BY_GLOBAL_PLAY_STOP;
        public static final Code STOP_INTERRUPT_BY_HEADPHONE_UNPLUGIN;
        public static final Code STOP_INTERRUPT_BY_LONG_PRESS_OPERATION;
        public static final Code STOP_INTERRUPT_BY_MEDIA_CONTEXT;
        public static final Code STOP_INTERRUPT_BY_NETWORK_ERROR;
        public static final Code STOP_INTERRUPT_BY_NEXT_QUERY;
        public static final Code STOP_INTERRUPT_BY_RE_ANSWER;
        public static final Code STOP_INTERRUPT_BY_RUYI_VIDEO_PLAY;
        public static final Code STOP_INTERRUPT_BY_SDK_CHANGE_STATUS_KEY;
        public static final Code STOP_INTERRUPT_BY_SDK_CHANGE_STATUS_KEY_NETWORK_ERROR;
        public static final Code STOP_INTERRUPT_BY_SERVER_VERIFY;
        public static final Code STOP_INTERRUPT_BY_SHARE_SELECTED;
        public static final Code STOP_INTERRUPT_BY_VIDEO_PLAY;
        public static final Code STOP_INTERRUPT_BY_VOICE_INPUT;
        public static final Code STOP_NORMAL;
        public final int value;

        public static EnumEntries<Code> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Code[] values() {
            return (Code[]) $VALUES.clone();
        }

        static {
            Code code = new Code("STOP_NORMAL", 0, 0);
            STOP_NORMAL = code;
            Code code2 = new Code("STOP_INTERRUPT", 1, 100);
            STOP_INTERRUPT = code2;
            Code code3 = new Code("STOP_INTERRUPT_BY_GLOBAL_PLAY_STOP", 2, 101);
            STOP_INTERRUPT_BY_GLOBAL_PLAY_STOP = code3;
            Code code4 = new Code("STOP_INTERRUPT_BY_ACTIVITY_STOP", 3, 102);
            STOP_INTERRUPT_BY_ACTIVITY_STOP = code4;
            Code code5 = new Code("STOP_INTERRUPT_BY_VOICE_INPUT", 4, 103);
            STOP_INTERRUPT_BY_VOICE_INPUT = code5;
            Code code6 = new Code("STOP_INTERRUPT_BY_SDK_CHANGE_STATUS_KEY", 5, 104);
            STOP_INTERRUPT_BY_SDK_CHANGE_STATUS_KEY = code6;
            Code code7 = new Code("STOP_INTERRUPT_BY_SERVER_VERIFY", 6, 105);
            STOP_INTERRUPT_BY_SERVER_VERIFY = code7;
            Code code8 = new Code("STOP_INTERRUPT_BY_NEXT_QUERY", 7, 106);
            STOP_INTERRUPT_BY_NEXT_QUERY = code8;
            Code code9 = new Code("STOP_INTERRUPT_BY_ALBUM_BTN", 8, 107);
            STOP_INTERRUPT_BY_ALBUM_BTN = code9;
            Code code10 = new Code("STOP_INTERRUPT_BY_HEADPHONE_UNPLUGIN", 9, 108);
            STOP_INTERRUPT_BY_HEADPHONE_UNPLUGIN = code10;
            Code code11 = new Code("STOP_INTERRUPT_BY_VIDEO_PLAY", 10, 109);
            STOP_INTERRUPT_BY_VIDEO_PLAY = code11;
            Code code12 = new Code("STOP_INTERRUPT_BY_SHARE_SELECTED", 11, 110);
            STOP_INTERRUPT_BY_SHARE_SELECTED = code12;
            Code code13 = new Code("STOP_INTERRUPT_BY_RUYI_VIDEO_PLAY", 12, 111);
            STOP_INTERRUPT_BY_RUYI_VIDEO_PLAY = code13;
            Code code14 = new Code("STOP_INTERRUPT_BY_RE_ANSWER", 13, 112);
            STOP_INTERRUPT_BY_RE_ANSWER = code14;
            Code code15 = new Code("STOP_INTERRUPT_BY_MEDIA_CONTEXT", 14, 113);
            STOP_INTERRUPT_BY_MEDIA_CONTEXT = code15;
            Code code16 = new Code("STOP_INTERRUPT_BY_DELETE", 15, 114);
            STOP_INTERRUPT_BY_DELETE = code16;
            Code code17 = new Code("STOP_INTERRUPT_BY_CONVERSATION_CHANGE", 16, 115);
            STOP_INTERRUPT_BY_CONVERSATION_CHANGE = code17;
            Code code18 = new Code("STOP_INTERRUPT_BY_NETWORK_ERROR", 17, 400);
            STOP_INTERRUPT_BY_NETWORK_ERROR = code18;
            Code code19 = new Code("STOP_INTERRUPT_BY_SDK_CHANGE_STATUS_KEY_NETWORK_ERROR", 18, 401);
            STOP_INTERRUPT_BY_SDK_CHANGE_STATUS_KEY_NETWORK_ERROR = code19;
            Code code20 = new Code("STOP_INTERRUPT_BY_LONG_PRESS_OPERATION", 19, 402);
            STOP_INTERRUPT_BY_LONG_PRESS_OPERATION = code20;
            Code[] codeArr = {code, code2, code3, code4, code5, code6, code7, code8, code9, code10, code11, code12, code13, code14, code15, code16, code17, code18, code19, code20};
            $VALUES = codeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(codeArr);
        }

        public static Code valueOf(String str) {
            return (Code) Enum.valueOf(Code.class, str);
        }

        public Code(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status PLAYING;
        public static final Status STOP;
        public final int value;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("STOP", 0, 0);
            STOP = status;
            Status status2 = new Status("PLAYING", 1, 1);
            PLAYING = status2;
            Status[] statusArr = {status, status2};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public PlayingStatusStopEvent(Code code, Map other) {
        Status status = Status.STOP;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(other, "other");
        this.LIZ = status;
        this.LIZIZ = code;
        this.LIZJ = other;
    }
}

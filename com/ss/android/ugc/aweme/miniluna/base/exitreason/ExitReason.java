package com.ss.android.ugc.aweme.miniluna.base.exitreason;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class ExitReason {
    public final long LIZ = System.currentTimeMillis();

    public abstract Reason LIZIZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Reason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Reason[] $VALUES;
        public static final Reason AUDIO_PLAY;
        public static final Reason PLAYLIST_SHOW;
        public static final Reason POP_SHOW;
        public final String value;

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        static {
            Reason reason = new Reason("AUDIO_PLAY", 0, "audio_play");
            AUDIO_PLAY = reason;
            Reason reason2 = new Reason("PLAYLIST_SHOW", 1, "playlist_show");
            PLAYLIST_SHOW = reason2;
            Reason reason3 = new Reason("POP_SHOW", 2, "pop_show");
            POP_SHOW = reason3;
            Reason[] reasonArr = {reason, reason2, reason3};
            $VALUES = reasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reasonArr);
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public Reason(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final boolean LIZJ() {
        if (System.currentTimeMillis() - this.LIZ > 30000) {
            return true;
        }
        return false;
    }

    public void LIZ(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        eventMapBuilder.appendParam("exit_from_action", LIZIZ().getValue());
    }
}

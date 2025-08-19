package com.bytedance.ies.ugc.aweme.hangout.feed.api;

import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes36.dex */
public final class CardRequestParam {
    public final HashMap<String, Object> LIZ = new HashMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PullTrigger {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PullTrigger[] $VALUES;
        public static final PullTrigger INIT;
        public static final PullTrigger LOAD_MORE;
        public static final PullTrigger REFRESH;
        public final String from;
        public final int type;

        public static EnumEntries<PullTrigger> getEntries() {
            return $ENTRIES;
        }

        public final String getFrom() {
            return this.from;
        }

        public final int getType() {
            return this.type;
        }

        public static PullTrigger[] values() {
            return (PullTrigger[]) $VALUES.clone();
        }

        static {
            PullTrigger pullTrigger = new PullTrigger("INIT", 0, 0, "init");
            INIT = pullTrigger;
            PullTrigger pullTrigger2 = new PullTrigger("REFRESH", 1, 0, "refresh");
            REFRESH = pullTrigger2;
            PullTrigger pullTrigger3 = new PullTrigger("LOAD_MORE", 2, 1, "load_more");
            LOAD_MORE = pullTrigger3;
            PullTrigger[] pullTriggerArr = {pullTrigger, pullTrigger2, pullTrigger3};
            $VALUES = pullTriggerArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pullTriggerArr);
        }

        public static PullTrigger valueOf(String str) {
            return (PullTrigger) Enum.valueOf(PullTrigger.class, str);
        }

        public PullTrigger(String str, int i, int i2, String str2) {
            this.type = i2;
            this.from = str2;
        }
    }
}

package com.bytedance.android.livesdkapi.player;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes23.dex */
public interface ISetSurfaceInterceptor {
    MODE LIZ(ILivePlayerClient iLivePlayerClient);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MODE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MODE[] $VALUES;
        public static final MODE ADD;
        public static final MODE DEFAULT;

        public static EnumEntries<MODE> getEntries() {
            return $ENTRIES;
        }

        public static MODE[] values() {
            return (MODE[]) $VALUES.clone();
        }

        static {
            MODE mode = new MODE("ADD", 0);
            ADD = mode;
            MODE mode2 = new MODE("DEFAULT", 1);
            DEFAULT = mode2;
            MODE[] modeArr = {mode, mode2};
            $VALUES = modeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
        }

        public static MODE valueOf(String str) {
            return (MODE) Enum.valueOf(MODE.class, str);
        }

        public MODE(String str, int i) {
        }
    }
}

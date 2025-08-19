package com.bytedance.dux.panel.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes24.dex */
public final class AnimController {
    public AnimProcessType LIZ;
    public AnimProcessType LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimProcessType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimProcessType[] $VALUES;
        public static final AnimProcessType DOING;
        public static final AnimProcessType DONE;
        public static final AnimProcessType NONE;

        public static EnumEntries<AnimProcessType> getEntries() {
            return $ENTRIES;
        }

        public static AnimProcessType[] values() {
            return (AnimProcessType[]) $VALUES.clone();
        }

        static {
            AnimProcessType animProcessType = new AnimProcessType("NONE", 0);
            NONE = animProcessType;
            AnimProcessType animProcessType2 = new AnimProcessType("DOING", 1);
            DOING = animProcessType2;
            AnimProcessType animProcessType3 = new AnimProcessType("DONE", 2);
            DONE = animProcessType3;
            AnimProcessType[] animProcessTypeArr = {animProcessType, animProcessType2, animProcessType3};
            $VALUES = animProcessTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animProcessTypeArr);
        }

        public static AnimProcessType valueOf(String str) {
            return (AnimProcessType) Enum.valueOf(AnimProcessType.class, str);
        }

        public AnimProcessType(String str, int i) {
        }
    }

    public AnimController() {
        AnimProcessType animProcessType = AnimProcessType.NONE;
        this.LIZ = animProcessType;
        this.LIZIZ = animProcessType;
    }
}

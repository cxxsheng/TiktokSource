package com.bytedance.ies.ugc.aweme.commercialize.splash.log.point;

import X.C21288218Cn;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MobTracePoint extends C21288218Cn {
    public final Mob LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Mob {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mob[] $VALUES;
        public static final Mob PICK_ENTRY;
        public static final Mob PICK_START;
        public static final Mob PICK_SUCCESS;
        public static final Mob SHOW_SUCCESS;

        public static EnumEntries<Mob> getEntries() {
            return $ENTRIES;
        }

        public static Mob[] values() {
            return (Mob[]) $VALUES.clone();
        }

        static {
            Mob mob = new Mob("PICK_ENTRY", 0);
            PICK_ENTRY = mob;
            Mob mob2 = new Mob("PICK_SUCCESS", 1);
            PICK_SUCCESS = mob2;
            Mob mob3 = new Mob("SHOW_SUCCESS", 2);
            SHOW_SUCCESS = mob3;
            Mob mob4 = new Mob("PICK_START", 3);
            PICK_START = mob4;
            Mob[] mobArr = {mob, mob2, mob3, mob4};
            $VALUES = mobArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mobArr);
        }

        public static Mob valueOf(String str) {
            return (Mob) Enum.valueOf(Mob.class, str);
        }

        public Mob(String str, int i) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MobTracePoint(Mob mob) {
        Intrinsics.checkNotNullParameter(mob, "mob");
        String lowerCase = mob.name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        super(lowerCase, Boolean.TRUE);
        this.LIZLLL = mob;
    }
}

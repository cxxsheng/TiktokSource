package com.ss.android.ugc.aweme.ad.feed.detailfeed.ui;

import X.C21573719Oi;
import X.InterfaceC21574519Oq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TimerController {
    public InterfaceC21574519Oq LIZ;
    public final List<Pair<Boolean, STRATEGY>> LIZIZ;
    public volatile STRATEGY LIZJ;
    public STAGE LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LEVEL {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LEVEL[] $VALUES;
        public static final LEVEL LEVEL_0;
        public static final LEVEL LEVEL_1;

        public static EnumEntries<LEVEL> getEntries() {
            return $ENTRIES;
        }

        public static LEVEL[] values() {
            return (LEVEL[]) $VALUES.clone();
        }

        static {
            LEVEL level = new LEVEL("LEVEL_0", 0);
            LEVEL_0 = level;
            LEVEL level2 = new LEVEL("LEVEL_1", 1);
            LEVEL_1 = level2;
            LEVEL[] levelArr = {level, level2};
            $VALUES = levelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(levelArr);
        }

        public static LEVEL valueOf(String str) {
            return (LEVEL) Enum.valueOf(LEVEL.class, str);
        }

        public LEVEL(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class STAGE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ STAGE[] $VALUES;
        public static final STAGE PAUSE;
        public static final STAGE PROGRESS;

        public static EnumEntries<STAGE> getEntries() {
            return $ENTRIES;
        }

        public static STAGE[] values() {
            return (STAGE[]) $VALUES.clone();
        }

        static {
            STAGE stage = new STAGE("PROGRESS", 0);
            PROGRESS = stage;
            STAGE stage2 = new STAGE("PAUSE", 1);
            PAUSE = stage2;
            STAGE[] stageArr = {stage, stage2};
            $VALUES = stageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stageArr);
        }

        public static STAGE valueOf(String str) {
            return (STAGE) Enum.valueOf(STAGE.class, str);
        }

        public STAGE(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class STRATEGY {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ STRATEGY[] $VALUES;
        public static final STRATEGY DEFAULT;
        public static final STRATEGY FORCE_PAUSE;
        public static final STRATEGY FORCE_PROGRESS;

        public static EnumEntries<STRATEGY> getEntries() {
            return $ENTRIES;
        }

        public static STRATEGY[] values() {
            return (STRATEGY[]) $VALUES.clone();
        }

        static {
            STRATEGY strategy = new STRATEGY("FORCE_PAUSE", 0);
            FORCE_PAUSE = strategy;
            STRATEGY strategy2 = new STRATEGY("FORCE_PROGRESS", 1);
            FORCE_PROGRESS = strategy2;
            STRATEGY strategy3 = new STRATEGY("DEFAULT", 2);
            DEFAULT = strategy3;
            STRATEGY[] strategyArr = {strategy, strategy2, strategy3};
            $VALUES = strategyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(strategyArr);
        }

        public static STRATEGY valueOf(String str) {
            return (STRATEGY) Enum.valueOf(STRATEGY.class, str);
        }

        public STRATEGY(String str, int i) {
        }
    }

    public TimerController(C21573719Oi c21573719Oi) {
        this.LIZ = c21573719Oi;
        int length = LEVEL.values().length;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(new Pair(Boolean.FALSE, STRATEGY.DEFAULT));
        }
        this.LIZIZ = Collections.synchronizedList(arrayList);
        this.LIZJ = STRATEGY.DEFAULT;
        this.LIZLLL = STAGE.PROGRESS;
    }

    public final void LIZ(LEVEL level, STRATEGY strategy, boolean z) {
        STRATEGY strategy2;
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Pair<Boolean, STRATEGY> pair = new Pair<>(Boolean.valueOf(z), strategy);
        if (!Intrinsics.areEqual(this.LIZIZ.get(level.ordinal()), pair)) {
            this.LIZIZ.set(level.ordinal(), pair);
            STRATEGY strategy3 = this.LIZJ;
            List<Pair<Boolean, STRATEGY>> priorityList = this.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(priorityList, "priorityList");
            Iterator<T> it = priorityList.iterator();
            while (true) {
                if (it.hasNext()) {
                    Pair pair2 = (Pair) it.next();
                    if (((Boolean) pair2.getFirst()).booleanValue()) {
                        strategy2 = (STRATEGY) pair2.getSecond();
                        break;
                    }
                } else {
                    strategy2 = STRATEGY.DEFAULT;
                    break;
                }
            }
            if (strategy2 != strategy3) {
                this.LIZJ = strategy2;
                InterfaceC21574519Oq interfaceC21574519Oq = this.LIZ;
                if (interfaceC21574519Oq != null) {
                    interfaceC21574519Oq.LIZ(strategy3, strategy2);
                }
            }
        }
    }
}

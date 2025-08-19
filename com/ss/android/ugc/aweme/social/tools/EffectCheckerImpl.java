package com.ss.android.ugc.aweme.social.tools;

import X.C0G4C;
import X.C0G4E;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectCheckerImpl {
    public final Lazy LIZ;
    public final List<Pair<CheckItem, C0G4E>> LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CheckItem {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CheckItem[] $VALUES;
        public static final CheckItem FACE_DETECT;

        public static EnumEntries<CheckItem> getEntries() {
            return $ENTRIES;
        }

        public static CheckItem[] values() {
            return (CheckItem[]) $VALUES.clone();
        }

        static {
            CheckItem checkItem = new CheckItem();
            FACE_DETECT = checkItem;
            CheckItem[] checkItemArr = {checkItem};
            $VALUES = checkItemArr;
            $ENTRIES = EnumEntriesKt.enumEntries(checkItemArr);
        }

        public static CheckItem valueOf(String str) {
            return (CheckItem) Enum.valueOf(CheckItem.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Step {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Step[] $VALUES;
        public static final Step DETEACT;
        public static final Step EFFECT;

        public static EnumEntries<Step> getEntries() {
            return $ENTRIES;
        }

        public static Step[] values() {
            return (Step[]) $VALUES.clone();
        }

        static {
            Step step = new Step("EFFECT", 0);
            EFFECT = step;
            Step step2 = new Step("DETEACT", 1);
            DETEACT = step2;
            Step[] stepArr = {step, step2};
            $VALUES = stepArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stepArr);
        }

        public static Step valueOf(String str) {
            return (Step) Enum.valueOf(Step.class, str);
        }

        public Step(String str, int i) {
        }
    }

    public EffectCheckerImpl() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(597));
        this.LIZ = lazy;
        this.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new Pair(CheckItem.FACE_DETECT, new C0G4C((ComposerEffectChecker) lazy.getValue())));
    }

    public static void LIZ(final int i, final String str, final Integer num, final int i2, final String str2, final long j) {
        CreativeMonitorExperiment.LJII("studio_image_detect_finish_event", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.social.tools.EffectCheckerImpl$mobChecker$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("success", i);
                creativeMobEvent.appendParam("business", str);
                creativeMobEvent.appendParam("error_code", num);
                creativeMobEvent.appendParam("step", i2);
                String str3 = str2;
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("error_domain", str3);
                creativeMobEvent.appendParam("cost", j);
                return Unit.INSTANCE;
            }
        });
    }
}

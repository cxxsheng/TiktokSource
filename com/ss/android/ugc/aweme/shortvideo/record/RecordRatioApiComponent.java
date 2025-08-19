package com.ss.android.ugc.aweme.shortvideo.record;

import X.C0R8I;
import X.C694510R5y;
import X.C695360R9f;
import X.InterfaceC383470Ety;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function6;

/* loaded from: classes9.dex */
public interface RecordRatioApiComponent extends InterfaceC383470Ety {
    float Au();

    void Bn();

    C694510R5y GA();

    Pair<Float, Float> H20();

    String Kc1();

    Ratio M40();

    int MR();

    boolean Ni0(float f);

    C695360R9f RK0();

    void SL0(C0R8I c0r8i);

    C694510R5y Vc1();

    C694510R5y Yz();

    int Zw0();

    void bb0(boolean z);

    void cQ(Ratio ratio, Function0<Unit> function0, Function0<Unit> function02);

    void ia0();

    boolean mg0();

    void nD(Function6<? super C695360R9f, ? super C695360R9f, ? super Float, ? super Integer, ? super Integer, ? super Float, Unit> function6);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StrategyTag {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StrategyTag[] $VALUES;
        public static final StrategyTag ONE_TO_ONE;
        public static final StrategyTag OTHER;
        public static final StrategyTag PHOTO;

        public static EnumEntries<StrategyTag> getEntries() {
            return $ENTRIES;
        }

        public static StrategyTag[] values() {
            return (StrategyTag[]) $VALUES.clone();
        }

        static {
            StrategyTag strategyTag = new StrategyTag("PHOTO", 0);
            PHOTO = strategyTag;
            StrategyTag strategyTag2 = new StrategyTag("OTHER", 1);
            OTHER = strategyTag2;
            StrategyTag strategyTag3 = new StrategyTag("ONE_TO_ONE", 2);
            ONE_TO_ONE = strategyTag3;
            StrategyTag[] strategyTagArr = {strategyTag, strategyTag2, strategyTag3};
            $VALUES = strategyTagArr;
            $ENTRIES = EnumEntriesKt.enumEntries(strategyTagArr);
        }

        public static StrategyTag valueOf(String str) {
            return (StrategyTag) Enum.valueOf(StrategyTag.class, str);
        }

        public StrategyTag(String str, int i) {
        }
    }
}

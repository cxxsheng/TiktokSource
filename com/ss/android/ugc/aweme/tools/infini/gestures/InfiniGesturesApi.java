package com.ss.android.ugc.aweme.tools.infini.gestures;

import X.C0GLS;
import X.C732420ShR;
import X.C736160SnT;
import X.C741260Svh;
import X.C762940TpZ;
import X.InterfaceC383470Ety;
import X.InterfaceC732640Shn;
import X.InterfaceC741230Sve;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface InfiniGesturesApi extends InterfaceC383470Ety {
    void Bn0(InterfaceC741230Sve interfaceC741230Sve);

    void Kv(GesturesMode gesturesMode);

    void NG(C741260Svh c741260Svh);

    void QE0(InterfaceC741230Sve interfaceC741230Sve);

    void Z30(C762940TpZ c762940TpZ);

    void hK(InterfaceC732640Shn interfaceC732640Shn);

    void ht0(C732420ShR c732420ShR);

    void mk0(C736160SnT c736160SnT);

    void pK(C0GLS c0gls);

    void wd1(C741260Svh c741260Svh);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GesturesMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GesturesMode[] $VALUES;
        public static final GesturesMode DEALER_VIEW_ONLY;
        public static final GesturesMode DISABLE;
        public static final GesturesMode NORMAL;
        public static final GesturesMode STICKER_ONLY;

        public static EnumEntries<GesturesMode> getEntries() {
            return $ENTRIES;
        }

        public static GesturesMode[] values() {
            return (GesturesMode[]) $VALUES.clone();
        }

        static {
            GesturesMode gesturesMode = new GesturesMode("NORMAL", 0);
            NORMAL = gesturesMode;
            GesturesMode gesturesMode2 = new GesturesMode("STICKER_ONLY", 1);
            STICKER_ONLY = gesturesMode2;
            GesturesMode gesturesMode3 = new GesturesMode("DEALER_VIEW_ONLY", 2);
            DEALER_VIEW_ONLY = gesturesMode3;
            GesturesMode gesturesMode4 = new GesturesMode("DISABLE", 3);
            DISABLE = gesturesMode4;
            GesturesMode[] gesturesModeArr = {gesturesMode, gesturesMode2, gesturesMode3, gesturesMode4};
            $VALUES = gesturesModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gesturesModeArr);
        }

        public static GesturesMode valueOf(String str) {
            return (GesturesMode) Enum.valueOf(GesturesMode.class, str);
        }

        public GesturesMode(String str, int i) {
        }
    }
}

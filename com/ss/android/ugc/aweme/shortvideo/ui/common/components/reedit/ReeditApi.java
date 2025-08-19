package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit;

import X.InterfaceC383470Ety;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes11.dex */
public interface ReeditApi extends InterfaceC383470Ety {
    void Tb0(ReeditFrom reeditFrom);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ReeditFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReeditFrom[] $VALUES;
        public static final ReeditFrom ACTION_BAR;
        public static final ReeditFrom BOTTOM_BAR;
        public static final ReeditFrom PREVIEW;

        public static EnumEntries<ReeditFrom> getEntries() {
            return $ENTRIES;
        }

        public static ReeditFrom[] values() {
            return (ReeditFrom[]) $VALUES.clone();
        }

        static {
            ReeditFrom reeditFrom = new ReeditFrom("BOTTOM_BAR", 0);
            BOTTOM_BAR = reeditFrom;
            ReeditFrom reeditFrom2 = new ReeditFrom("ACTION_BAR", 1);
            ACTION_BAR = reeditFrom2;
            ReeditFrom reeditFrom3 = new ReeditFrom("PREVIEW", 2);
            PREVIEW = reeditFrom3;
            ReeditFrom[] reeditFromArr = {reeditFrom, reeditFrom2, reeditFrom3};
            $VALUES = reeditFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reeditFromArr);
        }

        public static ReeditFrom valueOf(String str) {
            return (ReeditFrom) Enum.valueOf(ReeditFrom.class, str);
        }

        public ReeditFrom(String str, int i) {
        }
    }
}

package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel;

import X.C694510R5y;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes9.dex */
public interface GenericTemplateCutApi extends InterfaceC383470Ety {
    C694510R5y LIZLLL();

    void TR0(MediaItem mediaItem, String str, CutFrom cutFrom);

    MutableLiveData eP();

    void tq0(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CutFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CutFrom[] $VALUES;
        public static final CutFrom GenericTemplate;
        public static final CutFrom SlotEdit;

        public static EnumEntries<CutFrom> getEntries() {
            return $ENTRIES;
        }

        public static CutFrom[] values() {
            return (CutFrom[]) $VALUES.clone();
        }

        static {
            CutFrom cutFrom = new CutFrom("GenericTemplate", 0);
            GenericTemplate = cutFrom;
            CutFrom cutFrom2 = new CutFrom("SlotEdit", 1);
            SlotEdit = cutFrom2;
            CutFrom[] cutFromArr = {cutFrom, cutFrom2};
            $VALUES = cutFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cutFromArr);
        }

        public static CutFrom valueOf(String str) {
            return (CutFrom) Enum.valueOf(CutFrom.class, str);
        }

        public CutFrom(String str, int i) {
        }
    }
}

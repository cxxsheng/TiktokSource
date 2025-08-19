package com.ss.android.ugc.aweme.sticker;

import X.C733600SjL;
import X.C734670Sl4;
import X.C734680Sl5;
import X.C737200Sp9;
import X.C740220Su1;
import X.InterfaceC383470Ety;
import X.InterfaceC738050SqW;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public interface ADVEditorTextStickerAbilityApi extends InterfaceC383470Ety {
    void AV0(C733600SjL c733600SjL, int i, int i2, String str);

    void Fb1(TextStickerV2 textStickerV2, int i, int i2, String str);

    boolean He0(boolean z);

    TextStickerModel Hs(String str);

    C734670Sl4 Li1(C733600SjL c733600SjL);

    void OE0(InterfaceC738050SqW interfaceC738050SqW);

    Pair<Integer, Integer> PN();

    void Qp(TextStickerV2 textStickerV2, C737200Sp9 c737200Sp9);

    C733600SjL Sj(CopyStickerFrom copyStickerFrom, C733600SjL c733600SjL);

    TextStickerV2 Y71(CopyStickerFrom copyStickerFrom, TextStickerV2 textStickerV2);

    TextStickerV2 ap0(TextStickerV2 textStickerV2, C734680Sl5 c734680Sl5);

    void aq(RemoveStickerFrom removeStickerFrom, TextStickerV2 textStickerV2, boolean z);

    void fD0(TextStickerModel textStickerModel);

    C733600SjL fh1(CopyStickerFrom copyStickerFrom, C733600SjL c733600SjL);

    TextStickerV2 gd1(TextStickerV2 textStickerV2, Function1 function1);

    C734680Sl5 ha0(TextStickerV2 textStickerV2);

    void pj(RemoveStickerFrom removeStickerFrom, C733600SjL c733600SjL);

    TextStickerV2 qQ0(TextStickerModel textStickerModel);

    TextStickerV2 yV0(C734680Sl5 c734680Sl5, C740220Su1 c740220Su1);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RemoveStickerFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RemoveStickerFrom[] $VALUES;
        public static final RemoveStickerFrom BOTTOM_BTN;
        public static final RemoveStickerFrom CLEAN_INPUT;
        public static final RemoveStickerFrom STICKER_BOX;
        public static final RemoveStickerFrom TRACK_LINKAGE;
        public static final RemoveStickerFrom UNDO_REDO;
        public final int fromCode;

        public static EnumEntries<RemoveStickerFrom> getEntries() {
            return $ENTRIES;
        }

        public final int getFromCode() {
            return this.fromCode;
        }

        public static RemoveStickerFrom[] values() {
            return (RemoveStickerFrom[]) $VALUES.clone();
        }

        static {
            RemoveStickerFrom removeStickerFrom = new RemoveStickerFrom("CLEAN_INPUT", 0, 1000);
            CLEAN_INPUT = removeStickerFrom;
            RemoveStickerFrom removeStickerFrom2 = new RemoveStickerFrom("STICKER_BOX", 1, 1001);
            STICKER_BOX = removeStickerFrom2;
            RemoveStickerFrom removeStickerFrom3 = new RemoveStickerFrom("BOTTOM_BTN", 2, 1002);
            BOTTOM_BTN = removeStickerFrom3;
            RemoveStickerFrom removeStickerFrom4 = new RemoveStickerFrom("UNDO_REDO", 3, 1003);
            UNDO_REDO = removeStickerFrom4;
            RemoveStickerFrom removeStickerFrom5 = new RemoveStickerFrom("TRACK_LINKAGE", 4, 1004);
            TRACK_LINKAGE = removeStickerFrom5;
            RemoveStickerFrom[] removeStickerFromArr = {removeStickerFrom, removeStickerFrom2, removeStickerFrom3, removeStickerFrom4, removeStickerFrom5};
            $VALUES = removeStickerFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(removeStickerFromArr);
        }

        public static RemoveStickerFrom valueOf(String str) {
            return (RemoveStickerFrom) Enum.valueOf(RemoveStickerFrom.class, str);
        }

        public RemoveStickerFrom(String str, int i, int i2) {
            this.fromCode = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CopyStickerFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CopyStickerFrom[] $VALUES;
        public static final CopyStickerFrom BOTTOM_BTN;
        public static final CopyStickerFrom STICKER_BOX;

        public static EnumEntries<CopyStickerFrom> getEntries() {
            return $ENTRIES;
        }

        public static CopyStickerFrom[] values() {
            return (CopyStickerFrom[]) $VALUES.clone();
        }

        static {
            CopyStickerFrom copyStickerFrom = new CopyStickerFrom("STICKER_BOX", 0);
            STICKER_BOX = copyStickerFrom;
            CopyStickerFrom copyStickerFrom2 = new CopyStickerFrom("BOTTOM_BTN", 1);
            BOTTOM_BTN = copyStickerFrom2;
            CopyStickerFrom[] copyStickerFromArr = {copyStickerFrom, copyStickerFrom2};
            $VALUES = copyStickerFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(copyStickerFromArr);
        }

        public static CopyStickerFrom valueOf(String str) {
            return (CopyStickerFrom) Enum.valueOf(CopyStickerFrom.class, str);
        }

        public CopyStickerFrom(String str, int i) {
        }
    }
}

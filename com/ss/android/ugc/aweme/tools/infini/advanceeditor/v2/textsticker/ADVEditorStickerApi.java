package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker;

import X.C692300Qyv;
import X.C737260SpF;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface ADVEditorStickerApi extends InterfaceC383470Ety {
    boolean H9();

    void It(CopyStickerFrom copyStickerFrom);

    void LLLFZ();

    void MT0();

    void O41();

    void UP(BaseSticker baseSticker, boolean z);

    void Wp0();

    void ek1();

    C692300Qyv getHasReadTextAudio();

    void h2(BaseSticker baseSticker);

    void lN(boolean z, boolean z2, boolean z3);

    MutableLiveData pU0();

    void rs0();

    void wb0(RemoveStickerFrom removeStickerFrom);

    void wp(boolean z);

    void zz0(C737260SpF c737260SpF);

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
            CopyStickerFrom copyStickerFrom = new CopyStickerFrom("BOTTOM_BTN", 0);
            BOTTOM_BTN = copyStickerFrom;
            CopyStickerFrom copyStickerFrom2 = new CopyStickerFrom("STICKER_BOX", 1);
            STICKER_BOX = copyStickerFrom2;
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RemoveStickerFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RemoveStickerFrom[] $VALUES;
        public static final RemoveStickerFrom BOTTOM_BTN;
        public static final RemoveStickerFrom STICKER_BOX;

        public static EnumEntries<RemoveStickerFrom> getEntries() {
            return $ENTRIES;
        }

        public static RemoveStickerFrom[] values() {
            return (RemoveStickerFrom[]) $VALUES.clone();
        }

        static {
            RemoveStickerFrom removeStickerFrom = new RemoveStickerFrom("BOTTOM_BTN", 0);
            BOTTOM_BTN = removeStickerFrom;
            RemoveStickerFrom removeStickerFrom2 = new RemoveStickerFrom("STICKER_BOX", 1);
            STICKER_BOX = removeStickerFrom2;
            RemoveStickerFrom[] removeStickerFromArr = {removeStickerFrom, removeStickerFrom2};
            $VALUES = removeStickerFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(removeStickerFromArr);
        }

        public static RemoveStickerFrom valueOf(String str) {
            return (RemoveStickerFrom) Enum.valueOf(RemoveStickerFrom.class, str);
        }

        public RemoveStickerFrom(String str, int i) {
        }
    }
}

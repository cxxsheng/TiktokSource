package com.ss.android.ugc.gamora.editor.effectsticker;

import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC700130RRo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes11.dex */
public interface EditSlideSlipBottomStickerApi extends InterfaceC383470Ety {
    void C0();

    void ED0();

    void J2(boolean z);

    InterfaceC700130RRo K0();

    C694510R5y LJIIJ();

    boolean LJIILJJIL();

    void LJJJJL(float f, boolean z);

    List<InteractStickerStruct> LLD();

    void LLJJ(boolean z);

    void LLJLILLLLZIIL();

    void LLLLII(HidePointEntranceReason hidePointEntranceReason);

    C694510R5y LLLLLLJ();

    void LLLLLLLZIL(String str, boolean z, boolean z2, boolean z3, int i);

    void Qk();

    void R2();

    void W();

    C694510R5y e0();

    boolean e2();

    Effect getCurrentEffect();

    MutableLiveData getPanelStatus();

    LiveData<Boolean> getShowStatus();

    C694510R5y o();

    void pf0();

    void v2(HidePointEntranceReason hidePointEntranceReason);

    boolean w4();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HidePointEntranceReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HidePointEntranceReason[] $VALUES;
        public static final HidePointEntranceReason AIGC_GENERATING;
        public static final HidePointEntranceReason BOTTOM_BOTTON_BUBBLE;
        public static final HidePointEntranceReason DATA_EMPTY;
        public static final HidePointEntranceReason FLASH_MOB_BOTTOM_LIST;
        public static final HidePointEntranceReason GENERIC_EFFECT_PANEL;
        public static final HidePointEntranceReason GENERIC_TEMPLATE_FOR_MULTI_IMAGE;
        public static final HidePointEntranceReason SWITCH_TO_MULTI;
        public static final HidePointEntranceReason THUMBNAIL_PANEL_SHOW;

        public static EnumEntries<HidePointEntranceReason> getEntries() {
            return $ENTRIES;
        }

        public static HidePointEntranceReason[] values() {
            return (HidePointEntranceReason[]) $VALUES.clone();
        }

        static {
            HidePointEntranceReason hidePointEntranceReason = new HidePointEntranceReason("FLASH_MOB_BOTTOM_LIST", 0);
            FLASH_MOB_BOTTOM_LIST = hidePointEntranceReason;
            HidePointEntranceReason hidePointEntranceReason2 = new HidePointEntranceReason("THUMBNAIL_PANEL_SHOW", 1);
            THUMBNAIL_PANEL_SHOW = hidePointEntranceReason2;
            HidePointEntranceReason hidePointEntranceReason3 = new HidePointEntranceReason("SWITCH_TO_MULTI", 2);
            SWITCH_TO_MULTI = hidePointEntranceReason3;
            HidePointEntranceReason hidePointEntranceReason4 = new HidePointEntranceReason("GENERIC_TEMPLATE_FOR_MULTI_IMAGE", 3);
            GENERIC_TEMPLATE_FOR_MULTI_IMAGE = hidePointEntranceReason4;
            HidePointEntranceReason hidePointEntranceReason5 = new HidePointEntranceReason("GENERIC_EFFECT_PANEL", 4);
            GENERIC_EFFECT_PANEL = hidePointEntranceReason5;
            HidePointEntranceReason hidePointEntranceReason6 = new HidePointEntranceReason("DATA_EMPTY", 5);
            DATA_EMPTY = hidePointEntranceReason6;
            HidePointEntranceReason hidePointEntranceReason7 = new HidePointEntranceReason("BOTTOM_BOTTON_BUBBLE", 6);
            BOTTOM_BOTTON_BUBBLE = hidePointEntranceReason7;
            HidePointEntranceReason hidePointEntranceReason8 = new HidePointEntranceReason("AIGC_GENERATING", 7);
            AIGC_GENERATING = hidePointEntranceReason8;
            HidePointEntranceReason[] hidePointEntranceReasonArr = {hidePointEntranceReason, hidePointEntranceReason2, hidePointEntranceReason3, hidePointEntranceReason4, hidePointEntranceReason5, hidePointEntranceReason6, hidePointEntranceReason7, hidePointEntranceReason8};
            $VALUES = hidePointEntranceReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hidePointEntranceReasonArr);
        }

        public static HidePointEntranceReason valueOf(String str) {
            return (HidePointEntranceReason) Enum.valueOf(HidePointEntranceReason.class, str);
        }

        public HidePointEntranceReason(String str, int i) {
        }
    }
}

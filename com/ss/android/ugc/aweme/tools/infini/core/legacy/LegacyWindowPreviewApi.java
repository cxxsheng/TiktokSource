package com.ss.android.ugc.aweme.tools.infini.core.legacy;

import X.AbstractC2401751ItO;
import X.C0SOG;
import X.C705340Rer;
import X.C725660SRt;
import X.InterfaceC383470Ety;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public interface LegacyWindowPreviewApi extends InterfaceC383470Ety {
    InterfaceC756950Tfu Ae();

    LiveData<C725660SRt> Ec();

    void Me0();

    void My0(InterfaceC741680SwN interfaceC741680SwN, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, PackFrom packFrom);

    C705340Rer<PackFrom> Ph();

    LiveData<Pair<AbstractC2401751ItO, Boolean>> R9();

    void Sg(Function0<Unit> function0);

    void X4(InterfaceC741680SwN interfaceC741680SwN, INLEPurePlayer.INLEPurePlayerInfoListener iNLEPurePlayerInfoListener);

    C705340Rer<Pair<InterfaceC741680SwN, C0SOG>> Y2();

    LiveData<Long> Yh();

    InterfaceC741680SwN r5();

    void s7();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes50.dex */
    public static final class PackFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PackFrom[] $VALUES;
        public static final PackFrom ADVANCE_EDITOR;
        public static final PackFrom AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP;
        public static final PackFrom AIGC_SYNC_UPDATE;
        public static final PackFrom AIGC_TEMPLATE_UPDATE_CLIP;
        public static final PackFrom AIGC_UNIFY_ASYNC_UPDATE;
        public static final PackFrom AI_ENHANCE;
        public static final PackFrom AI_ERASE;
        public static final PackFrom AI_IMAGE_EXPAND;
        public static final PackFrom BACK_FROM_PUBLISH;
        public static final PackFrom CLIP_REPLACE;
        public static final PackFrom COVER_CHANGE;
        public static final PackFrom DEBUG;
        public static final PackFrom DEBUG_TEXT_COMPILE;
        public static final PackFrom EFFECT_SLIDES_AUTO;
        public static final PackFrom GENERIC_TEMPLATE_CLIP_BACK_PACK;
        public static final PackFrom GENERIC_TEMPLATE_MATERIAL_REPLACE;
        public static final PackFrom GENERIC_TEMPLATE_MATERIAL_SWAP;
        public static final PackFrom GENERIC_TEMPLATE_PACK_ADD;
        public static final PackFrom INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK;
        public static final PackFrom INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE;
        public static final PackFrom INFINI_TEMPLATE_CHANGE_PACK;
        public static final PackFrom INIT;
        public static final PackFrom MEMORIES_PLAYER;
        public static final PackFrom MUSIC_BEATS_AUTO;
        public static final PackFrom MUSIC_BEATS_SWITCH;
        public static final PackFrom NATIVE_TEXT_TEMPLATE_CHANGE;
        public static final PackFrom PAGE_SELECTED;
        public static final PackFrom PAGE_SELECTED_MANUAL;
        public static final PackFrom PIXEL_MULTI_TEMPLATE_PACK_ADD;
        public static final PackFrom PLAYER_END;
        public static final PackFrom PLAYER_START;
        public static final PackFrom PLAY_MUSIC;
        public static final PackFrom PROGRESS_BAR_CLICK;
        public static final PackFrom SAVE_LOCAL;
        public static final PackFrom TAKE_PHOTO_HD;
        public static final PackFrom TEXT_TO_IMAGE;
        public static final PackFrom THUMB_ALBUM_START;
        public static final PackFrom THUMB_CLICK;
        public static final PackFrom THUMB_SWAP_DELETE;
        public static final PackFrom THUMB_SWAP_END;
        public static final PackFrom THUMB_SWAP_START;
        public static final PackFrom TRIM_CLICK;
        public static final PackFrom UNIFY_EDITOR_ADD;
        public static final PackFrom UNIFY_EDITOR_CANCEL;
        public static final PackFrom UNIFY_EDITOR_DELETE;
        public static final PackFrom UNIFY_EDITOR_MODIFY_CLIP;
        public static final PackFrom UNIFY_EDITOR_MODIFY_CLIP_MOVE;
        public static final PackFrom UNIFY_EDITOR_SWAP;
        public static final PackFrom UNIFY_EDITOR_SWITCH;
        public static final PackFrom UPDATE_MUSIC;
        public static final PackFrom UPDATE_PACKS;
        public static final PackFrom WINDOW_SETTLE;
        public final boolean isManual;

        public static EnumEntries<PackFrom> getEntries() {
            return $ENTRIES;
        }

        public final boolean isManual() {
            return this.isManual;
        }

        public static PackFrom[] values() {
            return (PackFrom[]) $VALUES.clone();
        }

        static {
            PackFrom packFrom = new PackFrom("DEBUG", 0, true);
            DEBUG = packFrom;
            PackFrom packFrom2 = new PackFrom("DEBUG_TEXT_COMPILE", 1, false);
            DEBUG_TEXT_COMPILE = packFrom2;
            PackFrom packFrom3 = new PackFrom("INIT", 2, false);
            INIT = packFrom3;
            PackFrom packFrom4 = new PackFrom("WINDOW_SETTLE", 3, false);
            WINDOW_SETTLE = packFrom4;
            PackFrom packFrom5 = new PackFrom("PAGE_SELECTED", 4, false);
            PAGE_SELECTED = packFrom5;
            PackFrom packFrom6 = new PackFrom("PAGE_SELECTED_MANUAL", 5, true);
            PAGE_SELECTED_MANUAL = packFrom6;
            PackFrom packFrom7 = new PackFrom("PLAYER_START", 6, false);
            PLAYER_START = packFrom7;
            PackFrom packFrom8 = new PackFrom("PLAYER_END", 7, false);
            PLAYER_END = packFrom8;
            PackFrom packFrom9 = new PackFrom("PLAY_MUSIC", 8, true);
            PLAY_MUSIC = packFrom9;
            PackFrom packFrom10 = new PackFrom("UPDATE_MUSIC", 9, true);
            UPDATE_MUSIC = packFrom10;
            PackFrom packFrom11 = new PackFrom("MUSIC_BEATS_AUTO", 10, false);
            MUSIC_BEATS_AUTO = packFrom11;
            PackFrom packFrom12 = new PackFrom("MUSIC_BEATS_SWITCH", 11, true);
            MUSIC_BEATS_SWITCH = packFrom12;
            PackFrom packFrom13 = new PackFrom("THUMB_CLICK", 12, true);
            THUMB_CLICK = packFrom13;
            PackFrom packFrom14 = new PackFrom("THUMB_SWAP_START", 13, true);
            THUMB_SWAP_START = packFrom14;
            PackFrom packFrom15 = new PackFrom("THUMB_SWAP_END", 14, true);
            THUMB_SWAP_END = packFrom15;
            PackFrom packFrom16 = new PackFrom("THUMB_SWAP_DELETE", 15, true);
            THUMB_SWAP_DELETE = packFrom16;
            PackFrom packFrom17 = new PackFrom("THUMB_ALBUM_START", 16, true);
            THUMB_ALBUM_START = packFrom17;
            PackFrom packFrom18 = new PackFrom("PROGRESS_BAR_CLICK", 17, true);
            PROGRESS_BAR_CLICK = packFrom18;
            PackFrom packFrom19 = new PackFrom("SAVE_LOCAL", 18, true);
            SAVE_LOCAL = packFrom19;
            PackFrom packFrom20 = new PackFrom("BACK_FROM_PUBLISH", 19, true);
            BACK_FROM_PUBLISH = packFrom20;
            PackFrom packFrom21 = new PackFrom("UPDATE_PACKS", 20, true);
            UPDATE_PACKS = packFrom21;
            PackFrom packFrom22 = new PackFrom("TRIM_CLICK", 21, true);
            TRIM_CLICK = packFrom22;
            PackFrom packFrom23 = new PackFrom("UNIFY_EDITOR_ADD", 22, true);
            UNIFY_EDITOR_ADD = packFrom23;
            PackFrom packFrom24 = new PackFrom("UNIFY_EDITOR_SWAP", 23, true);
            UNIFY_EDITOR_SWAP = packFrom24;
            PackFrom packFrom25 = new PackFrom("UNIFY_EDITOR_DELETE", 24, true);
            UNIFY_EDITOR_DELETE = packFrom25;
            PackFrom packFrom26 = new PackFrom("UNIFY_EDITOR_SWITCH", 25, true);
            UNIFY_EDITOR_SWITCH = packFrom26;
            PackFrom packFrom27 = new PackFrom("UNIFY_EDITOR_CANCEL", 26, true);
            UNIFY_EDITOR_CANCEL = packFrom27;
            PackFrom packFrom28 = new PackFrom("CLIP_REPLACE", 27, true);
            CLIP_REPLACE = packFrom28;
            PackFrom packFrom29 = new PackFrom("UNIFY_EDITOR_MODIFY_CLIP", 28, true);
            UNIFY_EDITOR_MODIFY_CLIP = packFrom29;
            PackFrom packFrom30 = new PackFrom("GENERIC_TEMPLATE_PACK_ADD", 29, true);
            GENERIC_TEMPLATE_PACK_ADD = packFrom30;
            PackFrom packFrom31 = new PackFrom("GENERIC_TEMPLATE_CLIP_BACK_PACK", 30, true);
            GENERIC_TEMPLATE_CLIP_BACK_PACK = packFrom31;
            PackFrom packFrom32 = new PackFrom("GENERIC_TEMPLATE_MATERIAL_REPLACE", 31, true);
            GENERIC_TEMPLATE_MATERIAL_REPLACE = packFrom32;
            PackFrom packFrom33 = new PackFrom("GENERIC_TEMPLATE_MATERIAL_SWAP", 32, true);
            GENERIC_TEMPLATE_MATERIAL_SWAP = packFrom33;
            PackFrom packFrom34 = new PackFrom("UNIFY_EDITOR_MODIFY_CLIP_MOVE", 33, true);
            UNIFY_EDITOR_MODIFY_CLIP_MOVE = packFrom34;
            PackFrom packFrom35 = new PackFrom("ADVANCE_EDITOR", 34, true);
            ADVANCE_EDITOR = packFrom35;
            PackFrom packFrom36 = new PackFrom("INFINI_TEMPLATE_CHANGE_PACK", 35, true);
            INFINI_TEMPLATE_CHANGE_PACK = packFrom36;
            PackFrom packFrom37 = new PackFrom("AI_IMAGE_EXPAND", 36, true);
            AI_IMAGE_EXPAND = packFrom37;
            PackFrom packFrom38 = new PackFrom("COVER_CHANGE", 37, true);
            COVER_CHANGE = packFrom38;
            PackFrom packFrom39 = new PackFrom("PIXEL_MULTI_TEMPLATE_PACK_ADD", 38, true);
            PIXEL_MULTI_TEMPLATE_PACK_ADD = packFrom39;
            PackFrom packFrom40 = new PackFrom("INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK", 39, true);
            INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK = packFrom40;
            PackFrom packFrom41 = new PackFrom("INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE", 40, true);
            INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE = packFrom41;
            PackFrom packFrom42 = new PackFrom("TEXT_TO_IMAGE", 41, true);
            TEXT_TO_IMAGE = packFrom42;
            PackFrom packFrom43 = new PackFrom("AIGC_SYNC_UPDATE", 42, true);
            AIGC_SYNC_UPDATE = packFrom43;
            PackFrom packFrom44 = new PackFrom("AI_ERASE", 43, true);
            AI_ERASE = packFrom44;
            PackFrom packFrom45 = new PackFrom("AI_ENHANCE", 44, true);
            AI_ENHANCE = packFrom45;
            PackFrom packFrom46 = new PackFrom("AIGC_UNIFY_ASYNC_UPDATE", 45, true);
            AIGC_UNIFY_ASYNC_UPDATE = packFrom46;
            PackFrom packFrom47 = new PackFrom("EFFECT_SLIDES_AUTO", 46, false);
            EFFECT_SLIDES_AUTO = packFrom47;
            PackFrom packFrom48 = new PackFrom("TAKE_PHOTO_HD", 47, true);
            TAKE_PHOTO_HD = packFrom48;
            PackFrom packFrom49 = new PackFrom("MEMORIES_PLAYER", 48, true);
            MEMORIES_PLAYER = packFrom49;
            PackFrom packFrom50 = new PackFrom("NATIVE_TEXT_TEMPLATE_CHANGE", 49, true);
            NATIVE_TEXT_TEMPLATE_CHANGE = packFrom50;
            PackFrom packFrom51 = new PackFrom("AIGC_TEMPLATE_UPDATE_CLIP", 50, true);
            AIGC_TEMPLATE_UPDATE_CLIP = packFrom51;
            PackFrom packFrom52 = new PackFrom("AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP", 51, true);
            AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP = packFrom52;
            PackFrom[] packFromArr = {packFrom, packFrom2, packFrom3, packFrom4, packFrom5, packFrom6, packFrom7, packFrom8, packFrom9, packFrom10, packFrom11, packFrom12, packFrom13, packFrom14, packFrom15, packFrom16, packFrom17, packFrom18, packFrom19, packFrom20, packFrom21, packFrom22, packFrom23, packFrom24, packFrom25, packFrom26, packFrom27, packFrom28, packFrom29, packFrom30, packFrom31, packFrom32, packFrom33, packFrom34, packFrom35, packFrom36, packFrom37, packFrom38, packFrom39, packFrom40, packFrom41, packFrom42, packFrom43, packFrom44, packFrom45, packFrom46, packFrom47, packFrom48, packFrom49, packFrom50, packFrom51, packFrom52};
            $VALUES = packFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(packFromArr);
        }

        public static PackFrom valueOf(String str) {
            return (PackFrom) Enum.valueOf(PackFrom.class, str);
        }

        public PackFrom(String str, int i, boolean z) {
            this.isManual = z;
        }
    }
}

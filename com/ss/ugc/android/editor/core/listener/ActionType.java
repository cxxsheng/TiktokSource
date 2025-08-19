package com.ss.ugc.android.editor.core.listener;

import X.InterfaceC724230SMg;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class ActionType implements InterfaceC724230SMg {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType ADD_ADV_EFFECT;
    public static final ActionType ADD_AUDIO;
    public static final ActionType ADD_INFO_STICKER;
    public static final ActionType ADD_SOUND_EFFECT;
    public static final ActionType ADD_SUB_TILE_STICKER;
    public static final ActionType ADD_TEXT_STICKER;
    public static final ActionType ADD_VIDEO;
    public static final ActionType ADJUST_INTERVAL;
    public static final ActionType AUDIO_ORDER;
    public static final ActionType CANCEL_REVERSE;
    public static final ActionType CHANGE_MUSIC_VOLUME;
    public static final ActionType CHANGE_ORIGIN_VOLUME;
    public static final ActionType CHANGE_SOUND_EFFECT_VOLUME;
    public static final ActionType CHANGE_SPEED;
    public static final ActionType CHANGE_VOLUME;
    public static final ActionType CLIP;
    public static final ActionType CLOSE_MUSIC_SYNC;
    public static final ActionType CLOSE_VOLUME;
    public static final ActionType COPY_ADV_EFFECT;
    public static final ActionType COPY_INFO_STICKER;
    public static final ActionType COPY_SOUND_EFFECT;
    public static final ActionType COPY_TEXT_STICKER;
    public static final ActionType DELETE;
    public static final ActionType DELETE_ADV_EFFECT;
    public static final ActionType DELETE_AUDIO;
    public static final ActionType DELETE_INFO_STICKER;
    public static final ActionType DELETE_MUSIC;
    public static final ActionType DELETE_SOUND_EFFECT;
    public static final ActionType DELETE_SUB_TILE_STICKER;
    public static final ActionType DELETE_TEXT_STICKER;
    public static final ActionType EDIT_ADV_EFFECT;
    public static final ActionType EDIT_COVER_ADJUSTMENT;
    public static final ActionType EDIT_COVER_UPDATE;
    public static final ActionType EDIT_INFO_STICKER;
    public static final ActionType EDIT_OR_PROCESS_COVER_TEMPLATE;
    public static final ActionType EDIT_OR_PROCESS_TEXT_TEMPLATE;
    public static final ActionType EDIT_SOUND_EFFECT;
    public static final ActionType EDIT_TEXT_STICKER;
    public static final ActionType FADE;
    public static final ActionType FADE_IN;
    public static final ActionType FADE_OUT;
    public static final ActionType INIT_COVER_EDIT_DONE;
    public static final ActionType MIRROR_INFO_STICKER;
    public static final ActionType MOVE_CANVAS;
    public static final ActionType MOVE_INFO_STICKER;
    public static final ActionType MOVE_SUB_TILE_STICKER;
    public static final ActionType OPEN_MUSIC_SYNC;
    public static final ActionType OPEN_VOLUME;
    public static final ActionType PINCH_INFO_STICKER;
    public static final ActionType PINCH_SUB_TILE_STICKER;
    public static final ActionType READ_TEXT_STICKER;
    public static final ActionType READ_TEXT_STICKER_CHANGE_VOICE;
    public static final ActionType REMOVE_TEXT_TEMPLATE;
    public static final ActionType REPLACE_ADV_EFFECT;
    public static final ActionType REPLACE_AUDIO;
    public static final ActionType REPLACE_INFO_STICKER;
    public static final ActionType REPLACE_SOUND_EFFECT;
    public static final ActionType REVERSE_VIDEO;
    public static final ActionType ROTATE_CANVAS;
    public static final ActionType ROTATE_FUNCTION;
    public static final ActionType SAVE_ADJUSTMENT;
    public static final ActionType SAVE_FILTER;
    public static final ActionType SAVE_FILTER_ADJUSTMENT;
    public static final ActionType SPLIT;
    public static final ActionType TRANSITION;
    public static final ActionType UPDATE_SUB_TILE_STICKER;
    public static final ActionType VIDEO_ORDER;
    public static final ActionType ZOOM_CANVAS;
    public final String nameId;
    public final int resId;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final int getResId() {
        return this.resId;
    }

    @Override // X.InterfaceC724230SMg
    public String nameId() {
        return this.nameId;
    }

    public int resId() {
        return this.resId;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("SPLIT", 0, R.string.__res_0x7f11022b, "split");
        SPLIT = actionType;
        ActionType actionType2 = new ActionType("EDIT_SOUND_EFFECT", 1, R.string.__res_0x7f11020a, "edit_sound_effect");
        EDIT_SOUND_EFFECT = actionType2;
        ActionType actionType3 = new ActionType("CHANGE_SPEED", 2, R.string.__res_0x7f1101f3, "speed");
        CHANGE_SPEED = actionType3;
        ActionType actionType4 = new ActionType("CHANGE_VOLUME", 3, R.string.__res_0x7f1101f4, "volume");
        CHANGE_VOLUME = actionType4;
        ActionType actionType5 = new ActionType("CHANGE_ORIGIN_VOLUME", 4, R.string.__res_0x7f1101f1, "origin_volume");
        CHANGE_ORIGIN_VOLUME = actionType5;
        ActionType actionType6 = new ActionType("CHANGE_MUSIC_VOLUME", 5, R.string.__res_0x7f1101f0, "music_volume");
        CHANGE_MUSIC_VOLUME = actionType6;
        ActionType actionType7 = new ActionType("CHANGE_SOUND_EFFECT_VOLUME", 6, R.string.__res_0x7f1101f2, "sound_effect_volume");
        CHANGE_SOUND_EFFECT_VOLUME = actionType7;
        ActionType actionType8 = new ActionType("CLOSE_VOLUME", 7, R.string.__res_0x7f1101f7, "original_sound_off");
        CLOSE_VOLUME = actionType8;
        ActionType actionType9 = new ActionType("OPEN_VOLUME", 8, R.string.__res_0x7f110218, "original_sound_on");
        OPEN_VOLUME = actionType9;
        ActionType actionType10 = new ActionType("ROTATE_CANVAS", 9, R.string.__res_0x7f110224, "rotate");
        ROTATE_CANVAS = actionType10;
        ActionType actionType11 = new ActionType("MOVE_CANVAS", 10, R.string.__res_0x7f110213, "translation");
        MOVE_CANVAS = actionType11;
        ActionType actionType12 = new ActionType("ZOOM_CANVAS", 11, R.string.__res_0x7f110233, "scale");
        ZOOM_CANVAS = actionType12;
        ActionType actionType13 = new ActionType("ROTATE_FUNCTION", 12, R.string.__res_0x7f110225, "rotate");
        ROTATE_FUNCTION = actionType13;
        ActionType actionType14 = new ActionType("REVERSE_VIDEO", 13, R.string.__res_0x7f110223, "reverse_on");
        REVERSE_VIDEO = actionType14;
        ActionType actionType15 = new ActionType("CANCEL_REVERSE", 14, R.string.__res_0x7f1101ef, "reverse_off");
        CANCEL_REVERSE = actionType15;
        ActionType actionType16 = new ActionType("DELETE", 15, R.string.__res_0x7f1101fc, "delete");
        DELETE = actionType16;
        ActionType actionType17 = new ActionType("TRANSITION", 16, R.string.__res_0x7f11022e, "transition");
        TRANSITION = actionType17;
        ActionType actionType18 = new ActionType("FADE_IN", 17, R.string.__res_0x7f11020d, "fade_in");
        FADE_IN = actionType18;
        ActionType actionType19 = new ActionType("FADE_OUT", 18, R.string.__res_0x7f11020e, "fade_out");
        FADE_OUT = actionType19;
        ActionType actionType20 = new ActionType("FADE", 19, R.string.__res_0x7f11020c, "fade");
        FADE = actionType20;
        ActionType actionType21 = new ActionType("ADJUST_INTERVAL", 20, R.string.__res_0x7f1101ed, "clip_slot");
        ADJUST_INTERVAL = actionType21;
        ActionType actionType22 = new ActionType("VIDEO_ORDER", 21, R.string.__res_0x7f110232, "sort_main_track");
        VIDEO_ORDER = actionType22;
        ActionType actionType23 = new ActionType("AUDIO_ORDER", 22, R.string.__res_0x7f1101ee, "move_audio");
        AUDIO_ORDER = actionType23;
        ActionType actionType24 = new ActionType("CLIP", 23, R.string.__res_0x7f1101f5, "trim_slot");
        CLIP = actionType24;
        ActionType actionType25 = new ActionType("ADD_VIDEO", 24, R.string.__res_0x7f1101ec, "add_video");
        ADD_VIDEO = actionType25;
        ActionType actionType26 = new ActionType("ADD_AUDIO", 25, R.string.__res_0x7f1101e7, "add_audio");
        ADD_AUDIO = actionType26;
        ActionType actionType27 = new ActionType("REPLACE_AUDIO", 26, R.string.__res_0x7f110220, "music_replace");
        REPLACE_AUDIO = actionType27;
        ActionType actionType28 = new ActionType("DELETE_AUDIO", 27, R.string.__res_0x7f1101fe, "delete_audio");
        DELETE_AUDIO = actionType28;
        ActionType actionType29 = new ActionType("DELETE_MUSIC", 28, R.string.__res_0x7f110200, "delete_music");
        DELETE_MUSIC = actionType29;
        ActionType actionType30 = new ActionType("ADD_SOUND_EFFECT", 29, R.string.__res_0x7f1101e9, "add_sound_effect");
        ADD_SOUND_EFFECT = actionType30;
        ActionType actionType31 = new ActionType("DELETE_SOUND_EFFECT", 30, R.string.__res_0x7f110201, "delete_sound_effect");
        DELETE_SOUND_EFFECT = actionType31;
        ActionType actionType32 = new ActionType("COPY_SOUND_EFFECT", 31, R.string.__res_0x7f1101fa, "copy_sound_effect");
        COPY_SOUND_EFFECT = actionType32;
        ActionType actionType33 = new ActionType("REPLACE_SOUND_EFFECT", 32, R.string.__res_0x7f110222, "replace_sound_effect");
        REPLACE_SOUND_EFFECT = actionType33;
        ActionType actionType34 = new ActionType("OPEN_MUSIC_SYNC", 33, R.string.__res_0x7f110217, "enable_ai_beat_new");
        OPEN_MUSIC_SYNC = actionType34;
        ActionType actionType35 = new ActionType("CLOSE_MUSIC_SYNC", 34, R.string.__res_0x7f1101f6, "disable_ai_beat_new");
        CLOSE_MUSIC_SYNC = actionType35;
        ActionType actionType36 = new ActionType("ADD_INFO_STICKER", 35, R.string.__res_0x7f1101e8, "add_info_sticker");
        ADD_INFO_STICKER = actionType36;
        ActionType actionType37 = new ActionType("MOVE_INFO_STICKER", 36, R.string.__res_0x7f110214, "move_info_sticker");
        MOVE_INFO_STICKER = actionType37;
        ActionType actionType38 = new ActionType("PINCH_INFO_STICKER", 37, R.string.__res_0x7f110219, "pinch_info_sticker");
        PINCH_INFO_STICKER = actionType38;
        ActionType actionType39 = new ActionType("DELETE_INFO_STICKER", 38, R.string.__res_0x7f1101ff, "delete_info_sticker");
        DELETE_INFO_STICKER = actionType39;
        ActionType actionType40 = new ActionType("REPLACE_INFO_STICKER", 39, R.string.__res_0x7f110221, "replace_info_sticker");
        REPLACE_INFO_STICKER = actionType40;
        ActionType actionType41 = new ActionType("COPY_INFO_STICKER", 40, R.string.__res_0x7f1101f9, "copy_sticker");
        COPY_INFO_STICKER = actionType41;
        ActionType actionType42 = new ActionType("MIRROR_INFO_STICKER", 41, R.string.__res_0x7f110212, "mirror_info_sticker");
        MIRROR_INFO_STICKER = actionType42;
        ActionType actionType43 = new ActionType("EDIT_INFO_STICKER", 42, R.string.__res_0x7f110207, "edit_info_sticker");
        EDIT_INFO_STICKER = actionType43;
        ActionType actionType44 = new ActionType("ADD_SUB_TILE_STICKER", 43, R.string.__res_0x7f1101ea, "add_auto_sub_title");
        ADD_SUB_TILE_STICKER = actionType44;
        ActionType actionType45 = new ActionType("MOVE_SUB_TILE_STICKER", 44, R.string.__res_0x7f110215, "move_sub_title_sticker");
        MOVE_SUB_TILE_STICKER = actionType45;
        ActionType actionType46 = new ActionType("DELETE_SUB_TILE_STICKER", 45, R.string.__res_0x7f110202, "delete_auto_sub_title");
        DELETE_SUB_TILE_STICKER = actionType46;
        ActionType actionType47 = new ActionType("PINCH_SUB_TILE_STICKER", 46, R.string.__res_0x7f11021a, "pinch_sub_title_sticker");
        PINCH_SUB_TILE_STICKER = actionType47;
        ActionType actionType48 = new ActionType("ADD_TEXT_STICKER", 47, R.string.__res_0x7f1101eb, "add_text");
        ADD_TEXT_STICKER = actionType48;
        ActionType actionType49 = new ActionType("EDIT_TEXT_STICKER", 48, R.string.__res_0x7f11020b, "edit_text");
        EDIT_TEXT_STICKER = actionType49;
        ActionType actionType50 = new ActionType("DELETE_TEXT_STICKER", 49, R.string.__res_0x7f110203, "delete_text");
        DELETE_TEXT_STICKER = actionType50;
        ActionType actionType51 = new ActionType("COPY_TEXT_STICKER", 50, R.string.__res_0x7f1101fb, "copy_text");
        COPY_TEXT_STICKER = actionType51;
        ActionType actionType52 = new ActionType("READ_TEXT_STICKER", 51, R.string.__res_0x7f11021b, "read_text");
        READ_TEXT_STICKER = actionType52;
        ActionType actionType53 = new ActionType("READ_TEXT_STICKER_CHANGE_VOICE", 52, R.string.__res_0x7f11021c, "replace_timbre");
        READ_TEXT_STICKER_CHANGE_VOICE = actionType53;
        ActionType actionType54 = new ActionType("UPDATE_SUB_TILE_STICKER", 53, R.string.__res_0x7f110231, "update_sub_title_sticker");
        UPDATE_SUB_TILE_STICKER = actionType54;
        ActionType actionType55 = new ActionType("INIT_COVER_EDIT_DONE", 54, R.string.__res_0x7f110210, "init_cover_edit_done");
        INIT_COVER_EDIT_DONE = actionType55;
        ActionType actionType56 = new ActionType("EDIT_OR_PROCESS_TEXT_TEMPLATE", 55, R.string.__res_0x7f110209, "edit_or_process_text_template");
        EDIT_OR_PROCESS_TEXT_TEMPLATE = actionType56;
        ActionType actionType57 = new ActionType("REMOVE_TEXT_TEMPLATE", 56, R.string.__res_0x7f11021e, "remove_text_template");
        REMOVE_TEXT_TEMPLATE = actionType57;
        ActionType actionType58 = new ActionType("EDIT_OR_PROCESS_COVER_TEMPLATE", 57, R.string.__res_0x7f110208, "edit_or_process_cover_template");
        EDIT_OR_PROCESS_COVER_TEMPLATE = actionType58;
        ActionType actionType59 = new ActionType("EDIT_COVER_UPDATE", 58, R.string.__res_0x7f110206, "edit_cover_update");
        EDIT_COVER_UPDATE = actionType59;
        ActionType actionType60 = new ActionType("EDIT_COVER_ADJUSTMENT", 59, R.string.__res_0x7f110205, "action_edit_cover_adjustment");
        EDIT_COVER_ADJUSTMENT = actionType60;
        ActionType actionType61 = new ActionType("SAVE_FILTER", 60, R.string.__res_0x7f110228, "edit_filter");
        SAVE_FILTER = actionType61;
        ActionType actionType62 = new ActionType("ADD_ADV_EFFECT", 61, R.string.__res_0x7f1101e6, "add_effect");
        ADD_ADV_EFFECT = actionType62;
        ActionType actionType63 = new ActionType("REPLACE_ADV_EFFECT", 62, R.string.__res_0x7f11021f, "replace_effect");
        REPLACE_ADV_EFFECT = actionType63;
        ActionType actionType64 = new ActionType("COPY_ADV_EFFECT", 63, R.string.__res_0x7f1101f8, "copy_effect");
        COPY_ADV_EFFECT = actionType64;
        ActionType actionType65 = new ActionType("DELETE_ADV_EFFECT", 64, R.string.__res_0x7f1101fd, "delete_effect");
        DELETE_ADV_EFFECT = actionType65;
        ActionType actionType66 = new ActionType("EDIT_ADV_EFFECT", 65, R.string.__res_0x7f110204, "edit_effect");
        EDIT_ADV_EFFECT = actionType66;
        ActionType actionType67 = new ActionType("SAVE_ADJUSTMENT", 66, R.string.__res_0x7f110226, "edit_adjustment");
        SAVE_ADJUSTMENT = actionType67;
        ActionType actionType68 = new ActionType("SAVE_FILTER_ADJUSTMENT", 67, R.string.__res_0x7f110229, "edit_filter_adjustment");
        SAVE_FILTER_ADJUSTMENT = actionType68;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6, actionType7, actionType8, actionType9, actionType10, actionType11, actionType12, actionType13, actionType14, actionType15, actionType16, actionType17, actionType18, actionType19, actionType20, actionType21, actionType22, actionType23, actionType24, actionType25, actionType26, actionType27, actionType28, actionType29, actionType30, actionType31, actionType32, actionType33, actionType34, actionType35, actionType36, actionType37, actionType38, actionType39, actionType40, actionType41, actionType42, actionType43, actionType44, actionType45, actionType46, actionType47, actionType48, actionType49, actionType50, actionType51, actionType52, actionType53, actionType54, actionType55, actionType56, actionType57, actionType58, actionType59, actionType60, actionType61, actionType62, actionType63, actionType64, actionType65, actionType66, actionType67, actionType68};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, int i2, String str2) {
        this.resId = i2;
        this.nameId = str2;
    }
}

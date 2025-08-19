package com.ss.android.ugc.aweme.draft.repository;

import X.C0TWW;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DraftResourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftResourceType[] $VALUES;
    public static final DraftResourceType ADVANCED_EDIT;
    public static final DraftResourceType AI_ENHANCE;
    public static final DraftResourceType ATTACHMENTS;
    public static final DraftResourceType AUDIO_RECORD;
    public static final DraftResourceType AUTO_ENHANCE;
    public static final DraftResourceType BACKGROUND_VIDEO;
    public static final DraftResourceType BRUSH_CONTEXT;
    public static final DraftResourceType CANVAS;
    public static final DraftResourceType CANVAS_NEW_STYLE;
    public static final DraftResourceType CORE_DATA;
    public static final DraftResourceType COVER;
    public static final DraftResourceType CUSTOM_LAYOUT;
    public static final DraftResourceType CUT_SAME;
    public static final C0TWW Companion;
    public static final DraftResourceType DIRECT_BITMAP;
    public static final DraftResourceType DUET;
    public static final DraftResourceType DYNAMIC_RECORD;
    public static final DraftResourceType EFFECT_CACHE;
    public static final DraftResourceType EFFECT_CAPTURED_PHOTO;
    public static final DraftResourceType EXTRACT_BGV;
    public static final DraftResourceType EXTRACT_CUSTOM_STICKER;
    public static final DraftResourceType EXTRACT_MOVIE;
    public static final DraftResourceType EXTRACT_SHOT;
    public static final DraftResourceType EXTRACT_UPLOAD;
    public static final DraftResourceType FIELDS_CHECKER;
    public static final DraftResourceType GAN_MV;
    public static final DraftResourceType GREEN_SCREEN;
    public static final DraftResourceType IMAGE_TEMPLATE;
    public static final DraftResourceType IMPORT;
    public static final DraftResourceType INFINI_CONCURRENT_UPLOAD;
    public static final DraftResourceType INFINI_CORE;
    public static final DraftResourceType INFINI_NATIVE_TEXT;
    public static final DraftResourceType INFINI_PREVIEW;
    public static final DraftResourceType INFINI_PUBLISH;
    public static final DraftResourceType INFINI_RECORD;
    public static final DraftResourceType INFINI_SAVE_LOCAL;
    public static final DraftResourceType INFINI_SAVE_LOCAL_BACH_FRAMES;
    public static final DraftResourceType INFINI_TRANSCODING;
    public static final DraftResourceType LIVE;
    public static final DraftResourceType LOCAL_MUSIC;
    public static final DraftResourceType MID_VIDEO_COVER;
    public static final DraftResourceType MULTI_EDIT;
    public static final DraftResourceType MULTI_IMAGE;
    public static final DraftResourceType MV_THEME;
    public static final DraftResourceType NATIVE_TEXT;
    public static final DraftResourceType NLE;
    public static final DraftResourceType PHOTO;
    public static final DraftResourceType PROP;
    public static final DraftResourceType PROP_AIGC_LORA;
    public static final DraftResourceType READ_TEXT_AUDIO;
    public static final DraftResourceType RECORD_DEMONSTRATION;
    public static final DraftResourceType REVERSE;
    public static final DraftResourceType RGBA;
    public static final DraftResourceType ROOT;
    public static final DraftResourceType SHOOT;
    public static final DraftResourceType SMART_MOVIE;
    public static final DraftResourceType STICKER;
    public static final DraftResourceType SYNTHETIC_DATA;
    public static final DraftResourceType TAROT_DISK_CACHE;
    public static final DraftResourceType TEMPLATE_AIGC;
    public static final DraftResourceType TEMP_CUT;
    public static final DraftResourceType TEXT_MODE;
    public static final DraftResourceType VOICE_CONVERSION;
    public static final DraftResourceType VOICE_RECORD;
    public static final DraftResourceType WATER_MARK;
    public final String nameSpace;

    public static EnumEntries<DraftResourceType> getEntries() {
        return $ENTRIES;
    }

    public final String getNameSpace() {
        return this.nameSpace;
    }

    public static DraftResourceType[] values() {
        return (DraftResourceType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v132, types: [X.0TWW] */
    static {
        DraftResourceType draftResourceType = new DraftResourceType("ROOT", 0, "");
        ROOT = draftResourceType;
        DraftResourceType draftResourceType2 = new DraftResourceType("MULTI_EDIT", 1, "multi_edit");
        MULTI_EDIT = draftResourceType2;
        DraftResourceType draftResourceType3 = new DraftResourceType("DUET", 2, "duet");
        DUET = draftResourceType3;
        DraftResourceType draftResourceType4 = new DraftResourceType("IMPORT", 3, "import");
        IMPORT = draftResourceType4;
        DraftResourceType draftResourceType5 = new DraftResourceType("MV_THEME", 4, "mv_theme");
        MV_THEME = draftResourceType5;
        DraftResourceType draftResourceType6 = new DraftResourceType("AUDIO_RECORD", 5, "audio_record");
        AUDIO_RECORD = draftResourceType6;
        DraftResourceType draftResourceType7 = new DraftResourceType("BACKGROUND_VIDEO", 6, "background_video");
        BACKGROUND_VIDEO = draftResourceType7;
        DraftResourceType draftResourceType8 = new DraftResourceType("GREEN_SCREEN", 7, "green_screen");
        GREEN_SCREEN = draftResourceType8;
        DraftResourceType draftResourceType9 = new DraftResourceType("STICKER", 8, "sticker");
        STICKER = draftResourceType9;
        DraftResourceType draftResourceType10 = new DraftResourceType("REVERSE", 9, "reverse");
        REVERSE = draftResourceType10;
        DraftResourceType draftResourceType11 = new DraftResourceType("EFFECT_CAPTURED_PHOTO", 10, "effect_capture_photo");
        EFFECT_CAPTURED_PHOTO = draftResourceType11;
        DraftResourceType draftResourceType12 = new DraftResourceType("LIVE", 11, "live");
        LIVE = draftResourceType12;
        DraftResourceType draftResourceType13 = new DraftResourceType("CUT_SAME", 12, "cut_same");
        CUT_SAME = draftResourceType13;
        DraftResourceType draftResourceType14 = new DraftResourceType("SHOOT", 13, "shoot");
        SHOOT = draftResourceType14;
        DraftResourceType draftResourceType15 = new DraftResourceType("COVER", 14, "cover");
        COVER = draftResourceType15;
        DraftResourceType draftResourceType16 = new DraftResourceType("MULTI_IMAGE", 15, "multi_image");
        MULTI_IMAGE = draftResourceType16;
        DraftResourceType draftResourceType17 = new DraftResourceType("TEMP_CUT", 16, "temp_cut");
        TEMP_CUT = draftResourceType17;
        DraftResourceType draftResourceType18 = new DraftResourceType("WATER_MARK", 17, "water_mark");
        WATER_MARK = draftResourceType18;
        DraftResourceType draftResourceType19 = new DraftResourceType("PHOTO", 18, UGCMonitor.TYPE_PHOTO);
        PHOTO = draftResourceType19;
        DraftResourceType draftResourceType20 = new DraftResourceType("RGBA", 19, "rgba_file");
        RGBA = draftResourceType20;
        DraftResourceType draftResourceType21 = new DraftResourceType("TEXT_MODE", 20, "text_mode");
        TEXT_MODE = draftResourceType21;
        DraftResourceType draftResourceType22 = new DraftResourceType("CANVAS", 21, "canvas");
        CANVAS = draftResourceType22;
        DraftResourceType draftResourceType23 = new DraftResourceType("AUTO_ENHANCE", 22, "auto_enhance");
        AUTO_ENHANCE = draftResourceType23;
        DraftResourceType draftResourceType24 = new DraftResourceType("READ_TEXT_AUDIO", 23, "read_text_audio");
        READ_TEXT_AUDIO = draftResourceType24;
        DraftResourceType draftResourceType25 = new DraftResourceType("GAN_MV", 24, "gan_mv");
        GAN_MV = draftResourceType25;
        DraftResourceType draftResourceType26 = new DraftResourceType("LOCAL_MUSIC", 25, "local_music");
        LOCAL_MUSIC = draftResourceType26;
        DraftResourceType draftResourceType27 = new DraftResourceType("SMART_MOVIE", 26, "smart_movie");
        SMART_MOVIE = draftResourceType27;
        DraftResourceType draftResourceType28 = new DraftResourceType("VOICE_RECORD", 27, "voice_record");
        VOICE_RECORD = draftResourceType28;
        DraftResourceType draftResourceType29 = new DraftResourceType("CANVAS_NEW_STYLE", 28, "canvas_new_style");
        CANVAS_NEW_STYLE = draftResourceType29;
        DraftResourceType draftResourceType30 = new DraftResourceType("IMAGE_TEMPLATE", 29, "image_template");
        IMAGE_TEMPLATE = draftResourceType30;
        DraftResourceType draftResourceType31 = new DraftResourceType("CORE_DATA", 30, "core_data");
        CORE_DATA = draftResourceType31;
        DraftResourceType draftResourceType32 = new DraftResourceType("NLE", 31, "nle");
        NLE = draftResourceType32;
        DraftResourceType draftResourceType33 = new DraftResourceType("ADVANCED_EDIT", 32, "advanced_edit");
        ADVANCED_EDIT = draftResourceType33;
        DraftResourceType draftResourceType34 = new DraftResourceType("PROP", 33, "prop");
        PROP = draftResourceType34;
        DraftResourceType draftResourceType35 = new DraftResourceType("DYNAMIC_RECORD", 34, "dynamic_record");
        DYNAMIC_RECORD = draftResourceType35;
        DraftResourceType draftResourceType36 = new DraftResourceType("BRUSH_CONTEXT", 35, "brush");
        BRUSH_CONTEXT = draftResourceType36;
        DraftResourceType draftResourceType37 = new DraftResourceType("VOICE_CONVERSION", 36, "voice_conversion");
        VOICE_CONVERSION = draftResourceType37;
        DraftResourceType draftResourceType38 = new DraftResourceType("SYNTHETIC_DATA", 37, "synthetic_data");
        SYNTHETIC_DATA = draftResourceType38;
        DraftResourceType draftResourceType39 = new DraftResourceType("CUSTOM_LAYOUT", 38, "custom_layout");
        CUSTOM_LAYOUT = draftResourceType39;
        DraftResourceType draftResourceType40 = new DraftResourceType("DIRECT_BITMAP", 39, "direct_bitmap");
        DIRECT_BITMAP = draftResourceType40;
        DraftResourceType draftResourceType41 = new DraftResourceType("EFFECT_CACHE", 40, "effect_cache");
        EFFECT_CACHE = draftResourceType41;
        DraftResourceType draftResourceType42 = new DraftResourceType("TEMPLATE_AIGC", 41, "template_aigc");
        TEMPLATE_AIGC = draftResourceType42;
        DraftResourceType draftResourceType43 = new DraftResourceType("RECORD_DEMONSTRATION", 42, "record_demonstration");
        RECORD_DEMONSTRATION = draftResourceType43;
        DraftResourceType draftResourceType44 = new DraftResourceType("PROP_AIGC_LORA", 43, "prop_aigc_lora");
        PROP_AIGC_LORA = draftResourceType44;
        DraftResourceType draftResourceType45 = new DraftResourceType("MID_VIDEO_COVER", 44, "mid_video_cover");
        MID_VIDEO_COVER = draftResourceType45;
        DraftResourceType draftResourceType46 = new DraftResourceType("NATIVE_TEXT", 45, "native_text");
        NATIVE_TEXT = draftResourceType46;
        DraftResourceType draftResourceType47 = new DraftResourceType("INFINI_PREVIEW", 46, "infini_preview");
        INFINI_PREVIEW = draftResourceType47;
        DraftResourceType draftResourceType48 = new DraftResourceType("INFINI_NATIVE_TEXT", 47, "native_text");
        INFINI_NATIVE_TEXT = draftResourceType48;
        DraftResourceType draftResourceType49 = new DraftResourceType("INFINI_RECORD", 48, "infini_record");
        INFINI_RECORD = draftResourceType49;
        DraftResourceType draftResourceType50 = new DraftResourceType("INFINI_PUBLISH", 49, "infini_publish");
        INFINI_PUBLISH = draftResourceType50;
        DraftResourceType draftResourceType51 = new DraftResourceType("INFINI_CONCURRENT_UPLOAD", 50, "infini_concurrent_upload");
        INFINI_CONCURRENT_UPLOAD = draftResourceType51;
        DraftResourceType draftResourceType52 = new DraftResourceType("INFINI_TRANSCODING", 51, "infini_transcoding");
        INFINI_TRANSCODING = draftResourceType52;
        DraftResourceType draftResourceType53 = new DraftResourceType("INFINI_SAVE_LOCAL", 52, "infini_savelocal");
        INFINI_SAVE_LOCAL = draftResourceType53;
        DraftResourceType draftResourceType54 = new DraftResourceType("INFINI_SAVE_LOCAL_BACH_FRAMES", 53, "save_local_bach");
        INFINI_SAVE_LOCAL_BACH_FRAMES = draftResourceType54;
        DraftResourceType draftResourceType55 = new DraftResourceType("INFINI_CORE", 54, "infini_core");
        INFINI_CORE = draftResourceType55;
        DraftResourceType draftResourceType56 = new DraftResourceType("EXTRACT_SHOT", 55, "extract_shot");
        EXTRACT_SHOT = draftResourceType56;
        DraftResourceType draftResourceType57 = new DraftResourceType("EXTRACT_UPLOAD", 56, "extract_upload");
        EXTRACT_UPLOAD = draftResourceType57;
        DraftResourceType draftResourceType58 = new DraftResourceType("EXTRACT_MOVIE", 57, "extract_movie");
        EXTRACT_MOVIE = draftResourceType58;
        DraftResourceType draftResourceType59 = new DraftResourceType("EXTRACT_BGV", 58, "extract_bgv");
        EXTRACT_BGV = draftResourceType59;
        DraftResourceType draftResourceType60 = new DraftResourceType("EXTRACT_CUSTOM_STICKER", 59, "extract_custom_sticker");
        EXTRACT_CUSTOM_STICKER = draftResourceType60;
        DraftResourceType draftResourceType61 = new DraftResourceType("TAROT_DISK_CACHE", 60, "tarot");
        TAROT_DISK_CACHE = draftResourceType61;
        DraftResourceType draftResourceType62 = new DraftResourceType("FIELDS_CHECKER", 61, "fields_check");
        FIELDS_CHECKER = draftResourceType62;
        DraftResourceType draftResourceType63 = new DraftResourceType("ATTACHMENTS", 62, "attachments");
        ATTACHMENTS = draftResourceType63;
        DraftResourceType draftResourceType64 = new DraftResourceType("AI_ENHANCE", 63, "ai_enhance");
        AI_ENHANCE = draftResourceType64;
        DraftResourceType[] draftResourceTypeArr = {draftResourceType, draftResourceType2, draftResourceType3, draftResourceType4, draftResourceType5, draftResourceType6, draftResourceType7, draftResourceType8, draftResourceType9, draftResourceType10, draftResourceType11, draftResourceType12, draftResourceType13, draftResourceType14, draftResourceType15, draftResourceType16, draftResourceType17, draftResourceType18, draftResourceType19, draftResourceType20, draftResourceType21, draftResourceType22, draftResourceType23, draftResourceType24, draftResourceType25, draftResourceType26, draftResourceType27, draftResourceType28, draftResourceType29, draftResourceType30, draftResourceType31, draftResourceType32, draftResourceType33, draftResourceType34, draftResourceType35, draftResourceType36, draftResourceType37, draftResourceType38, draftResourceType39, draftResourceType40, draftResourceType41, draftResourceType42, draftResourceType43, draftResourceType44, draftResourceType45, draftResourceType46, draftResourceType47, draftResourceType48, draftResourceType49, draftResourceType50, draftResourceType51, draftResourceType52, draftResourceType53, draftResourceType54, draftResourceType55, draftResourceType56, draftResourceType57, draftResourceType58, draftResourceType59, draftResourceType60, draftResourceType61, draftResourceType62, draftResourceType63, draftResourceType64};
        $VALUES = draftResourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftResourceTypeArr);
        Companion = new Object() { // from class: X.0TWW
        };
    }

    public static DraftResourceType valueOf(String str) {
        return (DraftResourceType) Enum.valueOf(DraftResourceType.class, str);
    }

    public DraftResourceType(String str, int i, String str2) {
        this.nameSpace = str2;
    }
}

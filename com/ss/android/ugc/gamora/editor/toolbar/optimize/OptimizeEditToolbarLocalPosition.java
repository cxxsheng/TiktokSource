package com.ss.android.ugc.gamora.editor.toolbar.optimize;

import X.C0RDW;
import X.C764680TsN;
import X.C764690TsO;
import X.C764700TsP;
import X.C764710TsQ;
import X.C764720TsR;
import X.C764730TsS;
import X.C764740TsT;
import X.C764750TsU;
import X.C764760TsV;
import X.C764770TsW;
import X.C764780TsX;
import X.C764790TsY;
import X.C764800TsZ;
import X.C764810Tsa;
import X.C764820Tsb;
import X.C764830Tsc;
import X.C764840Tsd;
import X.C764850Tse;
import X.C768530Tya;
import X.InterfaceC696350RDa;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class OptimizeEditToolbarLocalPosition implements C0RDW {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OptimizeEditToolbarLocalPosition[] $VALUES;
    public static final OptimizeEditToolbarLocalPosition AI_ENHANCE;
    public static final OptimizeEditToolbarLocalPosition AI_IMAGE_EXPAND;
    public static final OptimizeEditToolbarLocalPosition AI_LIVE_PHOTO;
    public static final OptimizeEditToolbarLocalPosition AI_TEXT;
    public static final OptimizeEditToolbarLocalPosition AUTO_ENHANCE;
    public static final OptimizeEditToolbarLocalPosition BEAUTY;
    public static final OptimizeEditToolbarLocalPosition BEAUTY_EFFECT;
    public static final OptimizeEditToolbarLocalPosition BRUSH;
    public static final OptimizeEditToolbarLocalPosition CANVAS_SUPPORT_CUT;
    public static final OptimizeEditToolbarLocalPosition CHANGE_BASE_COLOR;
    public static final OptimizeEditToolbarLocalPosition CHANGE_CANVAS_BG;
    public static final OptimizeEditToolbarLocalPosition CHANGE_MATERIALS;
    public static final OptimizeEditToolbarLocalPosition CHANGE_TEMPLATES;
    public static final OptimizeEditToolbarLocalPosition CHAPTER;
    public static final OptimizeEditToolbarLocalPosition CROP;
    public static final OptimizeEditToolbarLocalPosition CUSTOM_STICKER;
    public static final OptimizeEditToolbarLocalPosition CUT_MUSIC;
    public static final OptimizeEditToolbarLocalPosition CUT_OPTIMIZED;
    public static final OptimizeEditToolbarLocalPosition EFFECT;
    public static final OptimizeEditToolbarLocalPosition ERASE;
    public static final OptimizeEditToolbarLocalPosition FILTER;
    public static final OptimizeEditToolbarLocalPosition FLASH_MOB;
    public static final OptimizeEditToolbarLocalPosition FansInteraction;
    public static final OptimizeEditToolbarLocalPosition GENERIC_TEMPLATE;
    public static final OptimizeEditToolbarLocalPosition HASH_TAG;
    public static final OptimizeEditToolbarLocalPosition IMAGE_ADJUST;
    public static final OptimizeEditToolbarLocalPosition IMAGE_BEAT;
    public static final OptimizeEditToolbarLocalPosition IMAGE_LOOP;
    public static final OptimizeEditToolbarLocalPosition IMAGE_TEMPLATE;
    public static final OptimizeEditToolbarLocalPosition KTV_TUNING;
    public static final OptimizeEditToolbarLocalPosition LIVE_PHOTO;
    public static final OptimizeEditToolbarLocalPosition MORE_SETTING;
    public static final OptimizeEditToolbarLocalPosition MULTI_EDIT;
    public static final OptimizeEditToolbarLocalPosition MUSIC;
    public static final OptimizeEditToolbarLocalPosition NOTE_IMAGE_TEMPLATE;
    public static final OptimizeEditToolbarLocalPosition PRIVACY;
    public static final OptimizeEditToolbarLocalPosition PUBLISH_PRIVATE;
    public static final OptimizeEditToolbarLocalPosition RED_PACKET;
    public static final OptimizeEditToolbarLocalPosition SAVE_DRAFT;
    public static final OptimizeEditToolbarLocalPosition SAVE_LOCAL;
    public static final OptimizeEditToolbarLocalPosition SETTING;
    public static final OptimizeEditToolbarLocalPosition SHARE_MSG;
    public static final OptimizeEditToolbarLocalPosition SMART_BEAUTY;
    public static final OptimizeEditToolbarLocalPosition SMART_MOVIE;
    public static final OptimizeEditToolbarLocalPosition STICKER;
    public static final OptimizeEditToolbarLocalPosition SUBTITLE;
    public static final OptimizeEditToolbarLocalPosition TAG_STICKER;
    public static final OptimizeEditToolbarLocalPosition TEXT;
    public static final OptimizeEditToolbarLocalPosition TRIM;
    public static final OptimizeEditToolbarLocalPosition UNIFY_EDITOR;
    public static final OptimizeEditToolbarLocalPosition UploadImage;
    public static final OptimizeEditToolbarLocalPosition VOICE;
    public static final OptimizeEditToolbarLocalPosition VOLUME;
    public final String confName;
    public final InterfaceC696350RDa experiment;
    public final ToolbarSection section;

    public static EnumEntries<OptimizeEditToolbarLocalPosition> getEntries() {
        return $ENTRIES;
    }

    @Override // X.C0RDW
    public String getConfName() {
        return this.confName;
    }

    @Override // X.C0RDW
    public InterfaceC696350RDa getExperiment() {
        return this.experiment;
    }

    @Override // X.C0RDW
    public ToolbarSection getSection() {
        return this.section;
    }

    @Override // X.C0RDW
    public /* bridge */ /* synthetic */ int getOrdinal() {
        return ordinal();
    }

    public static OptimizeEditToolbarLocalPosition[] values() {
        return (OptimizeEditToolbarLocalPosition[]) $VALUES.clone();
    }

    static {
        ToolbarSection toolbarSection = ToolbarSection.SECTION_PERMANENT;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = new OptimizeEditToolbarLocalPosition("RED_PACKET", 0, "red_packet", toolbarSection, new InterfaceC696350RDa() { // from class: X.0TyX
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "red_packet_edit_toolbar_experiment", 31744, true);
            }
        });
        RED_PACKET = optimizeEditToolbarLocalPosition;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition2 = new OptimizeEditToolbarLocalPosition("CANVAS_SUPPORT_CUT", 1, "canvas_support_cut", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyV
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "canvas_support_cut_edit_toolbar_experiment", 31744, true);
            }
        });
        CANVAS_SUPPORT_CUT = optimizeEditToolbarLocalPosition2;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition3 = new OptimizeEditToolbarLocalPosition("KTV_TUNING", 2, "ktv_tuning", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyI
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "ktv_tuning_edit_toolbar_experiment", 31744, true);
            }
        });
        KTV_TUNING = optimizeEditToolbarLocalPosition3;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition4 = new OptimizeEditToolbarLocalPosition("SETTING", 3, "publish_settings", toolbarSection, C764810Tsa.LIZ);
        SETTING = optimizeEditToolbarLocalPosition4;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition5 = new OptimizeEditToolbarLocalPosition("IMAGE_BEAT", 4, "image_beat", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0Tyh
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "image_beat_edit_toolbar_experiment", 31744, true);
            }
        });
        IMAGE_BEAT = optimizeEditToolbarLocalPosition5;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition6 = new OptimizeEditToolbarLocalPosition("IMAGE_LOOP", 5, "image_loop", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyF
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "image_loop_edit_toolbar_experiment", 31744, true);
            }
        });
        IMAGE_LOOP = optimizeEditToolbarLocalPosition6;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition7 = new OptimizeEditToolbarLocalPosition("SAVE_DRAFT", 6, "quick_save_draft", toolbarSection, new InterfaceC696350RDa() { // from class: X.0Tyb
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "quick_save_draft_edit_toolbar_experiment", 31744, true);
            }
        });
        SAVE_DRAFT = optimizeEditToolbarLocalPosition7;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition8 = new OptimizeEditToolbarLocalPosition("SAVE_LOCAL", 7, "quick_save_album", toolbarSection, new InterfaceC696350RDa() { // from class: X.0Tyd
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "quick_save_album_edit_toolbar_experiment", 31744, true);
            }
        });
        SAVE_LOCAL = optimizeEditToolbarLocalPosition8;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition9 = new OptimizeEditToolbarLocalPosition("PUBLISH_PRIVATE", 8, "quick_publish_private", toolbarSection, new InterfaceC696350RDa() { // from class: X.0TyU
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "quick_publish_private_edit_toolbar_experiment", 31744, true);
            }
        });
        PUBLISH_PRIVATE = optimizeEditToolbarLocalPosition9;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition10 = new OptimizeEditToolbarLocalPosition("CHANGE_BASE_COLOR", 9, "change_back_ground", toolbarSection, new InterfaceC696350RDa() { // from class: X.0TyY
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "change_back_ground_edit_toolbar_experiment", 31744, true);
            }
        });
        CHANGE_BASE_COLOR = optimizeEditToolbarLocalPosition10;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition11 = new OptimizeEditToolbarLocalPosition("IMAGE_TEMPLATE", 10, "image_template", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyG
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "image_template_edit_toolbar_experiment", 31744, true);
            }
        });
        IMAGE_TEMPLATE = optimizeEditToolbarLocalPosition11;
        C768530Tya c768530Tya = new InterfaceC696350RDa() { // from class: X.0Tya
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "select_template_edit_toolbar_experiment", 31744, true);
            }
        };
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition12 = new OptimizeEditToolbarLocalPosition("CHANGE_MATERIALS", 11, "select_template", ToolbarSection.SECTION_NORMAL, c768530Tya);
        CHANGE_MATERIALS = optimizeEditToolbarLocalPosition12;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition13 = new OptimizeEditToolbarLocalPosition("CHANGE_TEMPLATES", 12, "select_template", ToolbarSection.SECTION_NORMAL, c768530Tya);
        CHANGE_TEMPLATES = optimizeEditToolbarLocalPosition13;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition14 = new OptimizeEditToolbarLocalPosition("CUT_MUSIC", 13, "cut_music", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0Tyf
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "cut_music_edit_toolbar_experiment", 31744, true);
            }
        });
        CUT_MUSIC = optimizeEditToolbarLocalPosition14;
        C764850Tse c764850Tse = C764850Tse.LIZ;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition15 = new OptimizeEditToolbarLocalPosition("CUT_OPTIMIZED", 14, "clip", ToolbarSection.SECTION_NORMAL, c764850Tse);
        CUT_OPTIMIZED = optimizeEditToolbarLocalPosition15;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition16 = new OptimizeEditToolbarLocalPosition("TAG_STICKER", 15, "tag_sticker", ToolbarSection.SECTION_NORMAL, C764730TsS.LIZ);
        TAG_STICKER = optimizeEditToolbarLocalPosition16;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition17 = new OptimizeEditToolbarLocalPosition("MUSIC", 16, "music", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyS
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "music_edit_toolbar_experiment", 31744, true);
            }
        });
        MUSIC = optimizeEditToolbarLocalPosition17;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition18 = new OptimizeEditToolbarLocalPosition("IMAGE_ADJUST", 17, "image_adjust", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0Tyg
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "image_adjust_edit_toolbar_experiment", 31744, true);
            }
        });
        IMAGE_ADJUST = optimizeEditToolbarLocalPosition18;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition19 = new OptimizeEditToolbarLocalPosition("SMART_MOVIE", 18, "smart_movie", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0Tyi
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "smart_movie_edit_toolbar_experiment", 31744, true);
            }
        });
        SMART_MOVIE = optimizeEditToolbarLocalPosition19;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition20 = new OptimizeEditToolbarLocalPosition("TEXT", 19, "text", ToolbarSection.SECTION_NORMAL, C764740TsT.LIZ);
        TEXT = optimizeEditToolbarLocalPosition20;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition21 = new OptimizeEditToolbarLocalPosition("AI_TEXT", 20, "ai_text", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyK
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "ai_text_edit_toolbar_experiment", 31744, true);
            }
        });
        AI_TEXT = optimizeEditToolbarLocalPosition21;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition22 = new OptimizeEditToolbarLocalPosition("AI_IMAGE_EXPAND", 21, "ai_image_expand", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyH
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "ai_image_expand_edit_toolbar_experiment", 31744, true);
            }
        });
        AI_IMAGE_EXPAND = optimizeEditToolbarLocalPosition22;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition23 = new OptimizeEditToolbarLocalPosition("BRUSH", 22, "brush", ToolbarSection.SECTION_NORMAL, C764790TsY.LIZ);
        BRUSH = optimizeEditToolbarLocalPosition23;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition24 = new OptimizeEditToolbarLocalPosition("FansInteraction", 23, "fans_interaction", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyQ
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "fans_interaction_edit_toolbar_experiment", 31744, true);
            }
        });
        FansInteraction = optimizeEditToolbarLocalPosition24;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition25 = new OptimizeEditToolbarLocalPosition("STICKER", 24, "sticker", ToolbarSection.SECTION_NORMAL, C764700TsP.LIZ);
        STICKER = optimizeEditToolbarLocalPosition25;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition26 = new OptimizeEditToolbarLocalPosition("CUSTOM_STICKER", 25, "custom_sticker", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0Tye
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "custom_sticker_edit_toolbar_experiment", 31744, true);
            }
        });
        CUSTOM_STICKER = optimizeEditToolbarLocalPosition26;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition27 = new OptimizeEditToolbarLocalPosition("HASH_TAG", 26, "new_hash_tag", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyW
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "new_hash_tag_edit_toolbar_experiment", 31744, false);
            }
        });
        HASH_TAG = optimizeEditToolbarLocalPosition27;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition28 = new OptimizeEditToolbarLocalPosition("FLASH_MOB", 27, "flash_mob", ToolbarSection.SECTION_NORMAL, C764780TsX.LIZ);
        FLASH_MOB = optimizeEditToolbarLocalPosition28;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition29 = new OptimizeEditToolbarLocalPosition("EFFECT", 28, "effect", ToolbarSection.SECTION_NORMAL, C764720TsR.LIZ);
        EFFECT = optimizeEditToolbarLocalPosition29;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition30 = new OptimizeEditToolbarLocalPosition("FILTER", 29, "filter", ToolbarSection.SECTION_NORMAL, C764770TsW.LIZ);
        FILTER = optimizeEditToolbarLocalPosition30;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition31 = new OptimizeEditToolbarLocalPosition("BEAUTY", 30, "beauty", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyT
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "beauty_edit_toolbar_experiment", 31744, true);
            }
        });
        BEAUTY = optimizeEditToolbarLocalPosition31;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition32 = new OptimizeEditToolbarLocalPosition("BEAUTY_EFFECT", 31, "beauty_effect", ToolbarSection.SECTION_NORMAL, C764690TsO.LIZ);
        BEAUTY_EFFECT = optimizeEditToolbarLocalPosition32;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition33 = new OptimizeEditToolbarLocalPosition("VOLUME", 32, "volume", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyP
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "volume_edit_toolbar_experiment", 31744, true);
            }
        });
        VOLUME = optimizeEditToolbarLocalPosition33;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition34 = new OptimizeEditToolbarLocalPosition("SUBTITLE", 33, "auto_caption", ToolbarSection.SECTION_NORMAL, C764710TsQ.LIZ);
        SUBTITLE = optimizeEditToolbarLocalPosition34;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition35 = new OptimizeEditToolbarLocalPosition("AUTO_ENHANCE", 34, "video_enhance", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyO
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "video_enhance_edit_toolbar_experiment", 31744, true);
            }
        });
        AUTO_ENHANCE = optimizeEditToolbarLocalPosition35;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition36 = new OptimizeEditToolbarLocalPosition("MULTI_EDIT", 35, "clip", ToolbarSection.SECTION_NORMAL, c764850Tse);
        MULTI_EDIT = optimizeEditToolbarLocalPosition36;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition37 = new OptimizeEditToolbarLocalPosition("VOICE", 36, "voice_change", ToolbarSection.SECTION_NORMAL, C764760TsV.LIZ);
        VOICE = optimizeEditToolbarLocalPosition37;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition38 = new OptimizeEditToolbarLocalPosition("CHAPTER", 37, "chapter", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0Tyc
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "chapter_edit_toolbar_experiment", 31744, true);
            }
        });
        CHAPTER = optimizeEditToolbarLocalPosition38;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition39 = new OptimizeEditToolbarLocalPosition("SHARE_MSG", 38, "share", toolbarSection, C764830Tsc.LIZ);
        SHARE_MSG = optimizeEditToolbarLocalPosition39;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition40 = new OptimizeEditToolbarLocalPosition("UNIFY_EDITOR", 39, "unify_editor", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyM
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "unify_editor_edit_toolbar_experiment", 31744, true);
            }
        });
        UNIFY_EDITOR = optimizeEditToolbarLocalPosition40;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition41 = new OptimizeEditToolbarLocalPosition("TRIM", 40, "trim", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyJ
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "trim_toolbar_experiment", 31744, true);
            }
        });
        TRIM = optimizeEditToolbarLocalPosition41;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition42 = new OptimizeEditToolbarLocalPosition("CROP", 41, "crop", ToolbarSection.SECTION_NORMAL, C764820Tsb.LIZ);
        CROP = optimizeEditToolbarLocalPosition42;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition43 = new OptimizeEditToolbarLocalPosition("LIVE_PHOTO", 42, "live_photo", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyL
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "live_photo_edit_toolbar_experiment", 31744, true);
            }
        });
        LIVE_PHOTO = optimizeEditToolbarLocalPosition43;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition44 = new OptimizeEditToolbarLocalPosition("PRIVACY", 43, "privacy", toolbarSection, new InterfaceC696350RDa() { // from class: X.0Tyk
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return false;
            }
        });
        PRIVACY = optimizeEditToolbarLocalPosition44;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition45 = new OptimizeEditToolbarLocalPosition("GENERIC_TEMPLATE", 44, "generic_template", ToolbarSection.SECTION_NORMAL, C764800TsZ.LIZ);
        GENERIC_TEMPLATE = optimizeEditToolbarLocalPosition45;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition46 = new OptimizeEditToolbarLocalPosition("NOTE_IMAGE_TEMPLATE", 45, "note_image_template", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0Tyj
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return true;
            }
        });
        NOTE_IMAGE_TEMPLATE = optimizeEditToolbarLocalPosition46;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition47 = new OptimizeEditToolbarLocalPosition("SMART_BEAUTY", 46, "smart_beauty", ToolbarSection.SECTION_NORMAL, C764840Tsd.LIZ);
        SMART_BEAUTY = optimizeEditToolbarLocalPosition47;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition48 = new OptimizeEditToolbarLocalPosition("MORE_SETTING", 47, "more_setting", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyR
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "more_setting_edit_toolbar_experiment", 31744, true);
            }
        });
        MORE_SETTING = optimizeEditToolbarLocalPosition48;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition49 = new OptimizeEditToolbarLocalPosition("ERASE", 48, "erase", ToolbarSection.SECTION_NORMAL, C764750TsU.LIZ);
        ERASE = optimizeEditToolbarLocalPosition49;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition50 = new OptimizeEditToolbarLocalPosition("CHANGE_CANVAS_BG", 49, "change_canvas_bg", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyZ
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "change_canvas_background_toolbar_experiment", 31744, true);
            }
        });
        CHANGE_CANVAS_BG = optimizeEditToolbarLocalPosition50;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition51 = new OptimizeEditToolbarLocalPosition("UploadImage", 50, "upload_image", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0TyN
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "upload_image_toolbar_experiment", 31744, true);
            }
        });
        UploadImage = optimizeEditToolbarLocalPosition51;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition52 = new OptimizeEditToolbarLocalPosition("AI_ENHANCE", 51, "ai_enhance", ToolbarSection.SECTION_NORMAL, C764680TsN.LIZ);
        AI_ENHANCE = optimizeEditToolbarLocalPosition52;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition53 = new OptimizeEditToolbarLocalPosition("AI_LIVE_PHOTO", 52, "ai_live_photo", ToolbarSection.SECTION_NORMAL, AILivePhotoEditToolbarExperiment.LIZ);
        AI_LIVE_PHOTO = optimizeEditToolbarLocalPosition53;
        OptimizeEditToolbarLocalPosition[] optimizeEditToolbarLocalPositionArr = {optimizeEditToolbarLocalPosition, optimizeEditToolbarLocalPosition2, optimizeEditToolbarLocalPosition3, optimizeEditToolbarLocalPosition4, optimizeEditToolbarLocalPosition5, optimizeEditToolbarLocalPosition6, optimizeEditToolbarLocalPosition7, optimizeEditToolbarLocalPosition8, optimizeEditToolbarLocalPosition9, optimizeEditToolbarLocalPosition10, optimizeEditToolbarLocalPosition11, optimizeEditToolbarLocalPosition12, optimizeEditToolbarLocalPosition13, optimizeEditToolbarLocalPosition14, optimizeEditToolbarLocalPosition15, optimizeEditToolbarLocalPosition16, optimizeEditToolbarLocalPosition17, optimizeEditToolbarLocalPosition18, optimizeEditToolbarLocalPosition19, optimizeEditToolbarLocalPosition20, optimizeEditToolbarLocalPosition21, optimizeEditToolbarLocalPosition22, optimizeEditToolbarLocalPosition23, optimizeEditToolbarLocalPosition24, optimizeEditToolbarLocalPosition25, optimizeEditToolbarLocalPosition26, optimizeEditToolbarLocalPosition27, optimizeEditToolbarLocalPosition28, optimizeEditToolbarLocalPosition29, optimizeEditToolbarLocalPosition30, optimizeEditToolbarLocalPosition31, optimizeEditToolbarLocalPosition32, optimizeEditToolbarLocalPosition33, optimizeEditToolbarLocalPosition34, optimizeEditToolbarLocalPosition35, optimizeEditToolbarLocalPosition36, optimizeEditToolbarLocalPosition37, optimizeEditToolbarLocalPosition38, optimizeEditToolbarLocalPosition39, optimizeEditToolbarLocalPosition40, optimizeEditToolbarLocalPosition41, optimizeEditToolbarLocalPosition42, optimizeEditToolbarLocalPosition43, optimizeEditToolbarLocalPosition44, optimizeEditToolbarLocalPosition45, optimizeEditToolbarLocalPosition46, optimizeEditToolbarLocalPosition47, optimizeEditToolbarLocalPosition48, optimizeEditToolbarLocalPosition49, optimizeEditToolbarLocalPosition50, optimizeEditToolbarLocalPosition51, optimizeEditToolbarLocalPosition52, optimizeEditToolbarLocalPosition53};
        $VALUES = optimizeEditToolbarLocalPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(optimizeEditToolbarLocalPositionArr);
    }

    public static OptimizeEditToolbarLocalPosition valueOf(String str) {
        return (OptimizeEditToolbarLocalPosition) Enum.valueOf(OptimizeEditToolbarLocalPosition.class, str);
    }

    public OptimizeEditToolbarLocalPosition(String str, int i, String str2, ToolbarSection toolbarSection, InterfaceC696350RDa interfaceC696350RDa) {
        this.confName = str2;
        this.section = toolbarSection;
        this.experiment = interfaceC696350RDa;
    }
}

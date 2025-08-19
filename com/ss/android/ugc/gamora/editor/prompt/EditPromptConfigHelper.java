package com.ss.android.ugc.gamora.editor.prompt;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditPromptConfigHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EditPromptConfig {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EditPromptConfig[] $VALUES;
        public static final EditPromptConfig ADV_NEW;
        public static final EditPromptConfig AI_ERASE;
        public static final EditPromptConfig AI_IMAGE_EXPAND;
        public static final EditPromptConfig AI_LIVE;
        public static final EditPromptConfig CANVAS_VIDEO_SUPPORT_CUT;
        public static final EditPromptConfig CUSTOM_STICKER;
        public static final EditPromptConfig DELEGATE;
        public static final EditPromptConfig EFFECT;
        public static final EditPromptConfig FansInteraction;
        public static final EditPromptConfig GROOT_STICKER;
        public static final EditPromptConfig HASH_TAG;
        public static final EditPromptConfig IMAGE_ADJUST;
        public static final EditPromptConfig IMAGE_TEMPLATE;
        public static final EditPromptConfig KTV_TUNING;
        public static final EditPromptConfig LIVE_NOTICE_STICKER;
        public static final EditPromptConfig MUSIC;
        public static final EditPromptConfig PHOTO_CANVAS;
        public static final EditPromptConfig QUICK_PUBLISH;
        public static final EditPromptConfig RED_PACKET;
        public static final EditPromptConfig SAVE_LOCAL;
        public static final EditPromptConfig SHARE_MSG;
        public static final EditPromptConfig SMART_BEAUTY;
        public static final EditPromptConfig SMART_VIDEO_V1;
        public static final EditPromptConfig SMART_VIDEO_V3;
        public static final EditPromptConfig SMART_VIDEO_V4;
        public static final EditPromptConfig STICKER;
        public static final EditPromptConfig STICKER_DONATION;
        public static final EditPromptConfig STICKER_LYRIC_MUSIC;
        public static final EditPromptConfig STICKER_LYRIC_NO_MUSIC;
        public static final EditPromptConfig SUBTITLE;
        public static final EditPromptConfig TAG;
        public static final EditPromptConfig TEXT;
        public static final EditPromptConfig VOICE;
        public final int anchor;
        public final int maxCount;
        public final String tag;

        public static EnumEntries<EditPromptConfig> getEntries() {
            return $ENTRIES;
        }

        public final int getAnchor() {
            return this.anchor;
        }

        public final int getMaxCount() {
            return this.maxCount;
        }

        public final String getTag() {
            return this.tag;
        }

        public static EditPromptConfig[] values() {
            return (EditPromptConfig[]) $VALUES.clone();
        }

        static {
            EditPromptConfig editPromptConfig = new EditPromptConfig("ADV_NEW", 0, 55, "new_adv", UserPublishActiveness.INVALID_VALUE);
            ADV_NEW = editPromptConfig;
            EditPromptConfig editPromptConfig2 = new EditPromptConfig("HASH_TAG", 1, 57, "new_hash_tag", UserPublishActiveness.INVALID_VALUE);
            HASH_TAG = editPromptConfig2;
            EditPromptConfig editPromptConfig3 = new EditPromptConfig("SUBTITLE", 2, 11, "subtitle", UserPublishActiveness.INVALID_VALUE);
            SUBTITLE = editPromptConfig3;
            EditPromptConfig editPromptConfig4 = new EditPromptConfig("AI_ERASE", 3, 54, "ai_erase", UserPublishActiveness.INVALID_VALUE);
            AI_ERASE = editPromptConfig4;
            EditPromptConfig editPromptConfig5 = new EditPromptConfig("AI_IMAGE_EXPAND", 4, 53, "ai_image_expand", UserPublishActiveness.INVALID_VALUE);
            AI_IMAGE_EXPAND = editPromptConfig5;
            EditPromptConfig editPromptConfig6 = new EditPromptConfig("RED_PACKET", 5, 42, "red_packet", 1);
            RED_PACKET = editPromptConfig6;
            EditPromptConfig editPromptConfig7 = new EditPromptConfig("SMART_VIDEO_V4", 6, 24, "smart_video_v4", 1);
            SMART_VIDEO_V4 = editPromptConfig7;
            EditPromptConfig editPromptConfig8 = new EditPromptConfig("IMAGE_TEMPLATE", 7, 46, "image_template", 1);
            IMAGE_TEMPLATE = editPromptConfig8;
            EditPromptConfig editPromptConfig9 = new EditPromptConfig("KTV_TUNING", 8, 33, "ktv_tuning", 1);
            KTV_TUNING = editPromptConfig9;
            EditPromptConfig editPromptConfig10 = new EditPromptConfig("TAG", 9, 41, "tag", 1);
            TAG = editPromptConfig10;
            EditPromptConfig editPromptConfig11 = new EditPromptConfig("IMAGE_ADJUST", 10, 45, "image_adjust", 1);
            IMAGE_ADJUST = editPromptConfig11;
            EditPromptConfig editPromptConfig12 = new EditPromptConfig("SMART_VIDEO_V1", 11, 24, "smart_video_v1", 1);
            SMART_VIDEO_V1 = editPromptConfig12;
            EditPromptConfig editPromptConfig13 = new EditPromptConfig("SMART_VIDEO_V3", 12, 24, "smart_video_v3", 1);
            SMART_VIDEO_V3 = editPromptConfig13;
            EditPromptConfig editPromptConfig14 = new EditPromptConfig("LIVE_NOTICE_STICKER", 13, 4, "sticker_live_notice", 1);
            LIVE_NOTICE_STICKER = editPromptConfig14;
            EditPromptConfig editPromptConfig15 = new EditPromptConfig("PHOTO_CANVAS", 14, 22, "photo_canvas", 1);
            PHOTO_CANVAS = editPromptConfig15;
            EditPromptConfig editPromptConfig16 = new EditPromptConfig("QUICK_PUBLISH", 15, 19, "quick_publish", 1);
            QUICK_PUBLISH = editPromptConfig16;
            EditPromptConfig editPromptConfig17 = new EditPromptConfig("CUSTOM_STICKER", 16, 4, "custom_sticker", 1);
            CUSTOM_STICKER = editPromptConfig17;
            EditPromptConfig editPromptConfig18 = new EditPromptConfig("STICKER_DONATION", 17, 4, "sticker_donation", 1);
            STICKER_DONATION = editPromptConfig18;
            EditPromptConfig editPromptConfig19 = new EditPromptConfig("STICKER_LYRIC_MUSIC", 18, 4, "sticker_lyric_music", 1);
            STICKER_LYRIC_MUSIC = editPromptConfig19;
            EditPromptConfig editPromptConfig20 = new EditPromptConfig("STICKER_LYRIC_NO_MUSIC", 19, 4, "sticker_lyric_no_music", 1);
            STICKER_LYRIC_NO_MUSIC = editPromptConfig20;
            EditPromptConfig editPromptConfig21 = new EditPromptConfig("MUSIC", 20, 1, "music", 1);
            MUSIC = editPromptConfig21;
            EditPromptConfig editPromptConfig22 = new EditPromptConfig("TEXT", 21, 3, "text", 1);
            TEXT = editPromptConfig22;
            EditPromptConfig editPromptConfig23 = new EditPromptConfig("FansInteraction", 22, 44, "fans_interaction", UserPublishActiveness.INVALID_VALUE);
            FansInteraction = editPromptConfig23;
            EditPromptConfig editPromptConfig24 = new EditPromptConfig("STICKER", 23, 4, "sticker", 1);
            STICKER = editPromptConfig24;
            EditPromptConfig editPromptConfig25 = new EditPromptConfig("EFFECT", 24, 2, "effect", 1);
            EFFECT = editPromptConfig25;
            EditPromptConfig editPromptConfig26 = new EditPromptConfig("VOICE", 25, 6, "voice", 1);
            VOICE = editPromptConfig26;
            EditPromptConfig editPromptConfig27 = new EditPromptConfig("GROOT_STICKER", 26, 4, "sticker_groot", 1);
            GROOT_STICKER = editPromptConfig27;
            EditPromptConfig editPromptConfig28 = new EditPromptConfig("DELEGATE", 27, 8888, "delegate", 1);
            DELEGATE = editPromptConfig28;
            EditPromptConfig editPromptConfig29 = new EditPromptConfig("CANVAS_VIDEO_SUPPORT_CUT", 28, 20, "canvas_support_cut", 1);
            CANVAS_VIDEO_SUPPORT_CUT = editPromptConfig29;
            EditPromptConfig editPromptConfig30 = new EditPromptConfig("SAVE_LOCAL", 29, 29, "save_local", UserPublishActiveness.INVALID_VALUE);
            SAVE_LOCAL = editPromptConfig30;
            EditPromptConfig editPromptConfig31 = new EditPromptConfig("SMART_BEAUTY", 30, 52, "smart_beauty", UserPublishActiveness.INVALID_VALUE);
            SMART_BEAUTY = editPromptConfig31;
            EditPromptConfig editPromptConfig32 = new EditPromptConfig("SHARE_MSG", 31, 50, "share_msg", UserPublishActiveness.INVALID_VALUE);
            SHARE_MSG = editPromptConfig32;
            EditPromptConfig editPromptConfig33 = new EditPromptConfig("AI_LIVE", 32, 56, "ai_live_photo", UserPublishActiveness.INVALID_VALUE);
            AI_LIVE = editPromptConfig33;
            EditPromptConfig[] editPromptConfigArr = {editPromptConfig, editPromptConfig2, editPromptConfig3, editPromptConfig4, editPromptConfig5, editPromptConfig6, editPromptConfig7, editPromptConfig8, editPromptConfig9, editPromptConfig10, editPromptConfig11, editPromptConfig12, editPromptConfig13, editPromptConfig14, editPromptConfig15, editPromptConfig16, editPromptConfig17, editPromptConfig18, editPromptConfig19, editPromptConfig20, editPromptConfig21, editPromptConfig22, editPromptConfig23, editPromptConfig24, editPromptConfig25, editPromptConfig26, editPromptConfig27, editPromptConfig28, editPromptConfig29, editPromptConfig30, editPromptConfig31, editPromptConfig32, editPromptConfig33};
            $VALUES = editPromptConfigArr;
            $ENTRIES = EnumEntriesKt.enumEntries(editPromptConfigArr);
        }

        public static EditPromptConfig valueOf(String str) {
            return (EditPromptConfig) Enum.valueOf(EditPromptConfig.class, str);
        }

        public EditPromptConfig(String str, int i, int i2, String str2, int i3) {
            this.anchor = i2;
            this.tag = str2;
            this.maxCount = i3;
        }
    }

    public static int LIZIZ(EditPromptConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.ordinal();
    }

    public static String LIZ(int i) {
        if (i == 4) {
            return EditPromptConfig.STICKER.getTag();
        }
        for (EditPromptConfig editPromptConfig : EditPromptConfig.values()) {
            if (i == editPromptConfig.getAnchor()) {
                return editPromptConfig.getTag();
            }
        }
        return null;
    }
}

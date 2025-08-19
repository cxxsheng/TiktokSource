package com.ss.android.ugc.aweme.services.social.composer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ComposerFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComposerFrom[] $VALUES;
    public final String uniqueName;
    public static final ComposerFrom SHARE_IMAGE_HANDLER = new ComposerFrom("SHARE_IMAGE_HANDLER", 0, "share_image_handler");
    public static final ComposerFrom COMMODITY_SHARE = new ComposerFrom("COMMODITY_SHARE", 1, "commodity_share");
    public static final ComposerFrom SCHEMA_TRANSFORM = new ComposerFrom("SCHEMA_TRANSFORM", 2, "schema_transform");
    public static final ComposerFrom PHOTO_STAGE = new ComposerFrom("PHOTO_STAGE", 3, "photo_stage");
    public static final ComposerFrom PHOTO_STAGE_NEW = new ComposerFrom("PHOTO_STAGE_NEW", 4, "photo_stage_new");
    public static final ComposerFrom ORDER_SHOW = new ComposerFrom("ORDER_SHOW", 5, "order_show");
    public static final ComposerFrom MEMORIES = new ComposerFrom("MEMORIES", 6, "memories");
    public static final ComposerFrom IMAGE_JUMP_HELPER = new ComposerFrom("IMAGE_JUMP_HELPER", 7, "image_jump_helper");
    public static final ComposerFrom BASE_LIB_DEPEND = new ComposerFrom("BASE_LIB_DEPEND", 8, "base_lib_depend");
    public static final ComposerFrom MINI_GALE_BASE_LIB_DEPEND_1 = new ComposerFrom("MINI_GALE_BASE_LIB_DEPEND_1", 9, "mini_game_base_lib_depend_1");
    public static final ComposerFrom MINI_GALE_BASE_LIB_DEPEND_2 = new ComposerFrom("MINI_GALE_BASE_LIB_DEPEND_2", 10, "mini_game_base_lib_depend_2");
    public static final ComposerFrom COMPOSER_SCHEMA = new ComposerFrom("COMPOSER_SCHEMA", 11, "composer_scheme_service");
    public static final ComposerFrom STORY_SERVICE = new ComposerFrom("STORY_SERVICE", 12, "story_service");
    public static final ComposerFrom COMMENT_PUBLISH_COMPOSER_HELPER = new ComposerFrom("COMMENT_PUBLISH_COMPOSER_HELPER", 13, "COMMENT_PUBLISH_COMPOSER_HELPER");

    public static final /* synthetic */ ComposerFrom[] $values() {
        return new ComposerFrom[]{SHARE_IMAGE_HANDLER, COMMODITY_SHARE, SCHEMA_TRANSFORM, PHOTO_STAGE, PHOTO_STAGE_NEW, ORDER_SHOW, MEMORIES, IMAGE_JUMP_HELPER, BASE_LIB_DEPEND, MINI_GALE_BASE_LIB_DEPEND_1, MINI_GALE_BASE_LIB_DEPEND_2, COMPOSER_SCHEMA, STORY_SERVICE, COMMENT_PUBLISH_COMPOSER_HELPER};
    }

    public static EnumEntries<ComposerFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueName() {
        return this.uniqueName;
    }

    public static ComposerFrom[] values() {
        return (ComposerFrom[]) $VALUES.clone();
    }

    static {
        ComposerFrom[] composerFromArr$values = $values();
        $VALUES = composerFromArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(composerFromArr$values);
    }

    public static ComposerFrom valueOf(String str) {
        return (ComposerFrom) Enum.valueOf(ComposerFrom.class, str);
    }

    public ComposerFrom(String str, int i, String str2) {
        this.uniqueName = str2;
    }
}

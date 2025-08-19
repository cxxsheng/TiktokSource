package com.ss.android.ugc.aweme.social.log;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes2.dex */
public final class ComposerLogUtils {

    public static final class LogText {

        @SerializedName("error_msg")
        public final String errorMsg;

        @SerializedName("raw_schema")
        public final String rawSchema;

        @SerializedName("success")
        public final boolean success;

        public final String getErrorMsg() {
            return this.errorMsg;
        }

        public final String getRawSchema() {
            return this.rawSchema;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public LogText(boolean z, String str, String str2) {
            this.success = z;
            this.errorMsg = str;
            this.rawSchema = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ComposerStage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ComposerStage[] $VALUES;
        public static final ComposerStage AIGC;
        public static final ComposerStage AIGC_EFFECT;
        public static final ComposerStage ALBUM;
        public static final ComposerStage CAMERA;
        public static final ComposerStage CAMERA_MAIN;
        public static final ComposerStage EDITOR;
        public static final ComposerStage EDITOR_BIND_RESOURCE;
        public static final ComposerStage EDITOR_RESOURCE;
        public static final ComposerStage EDITOR_RESOURCE_FILE;
        public static final ComposerStage EDITOR_RESOURCE_MUSIC;
        public static final ComposerStage EDITOR_RESOURCE_NOTE;
        public static final ComposerStage EDITOR_RESOURCE_TAROT;
        public static final ComposerStage EDITOR_RESOURCE_THEME_TEMPLATE;
        public static final ComposerStage PUBLISH;
        public static final ComposerStage SCHEMA_PARSER;

        public static EnumEntries<ComposerStage> getEntries() {
            return $ENTRIES;
        }

        public static ComposerStage[] values() {
            return (ComposerStage[]) $VALUES.clone();
        }

        static {
            ComposerStage composerStage = new ComposerStage("SCHEMA_PARSER", 0);
            SCHEMA_PARSER = composerStage;
            ComposerStage composerStage2 = new ComposerStage("CAMERA_MAIN", 1);
            CAMERA_MAIN = composerStage2;
            ComposerStage composerStage3 = new ComposerStage("CAMERA", 2);
            CAMERA = composerStage3;
            ComposerStage composerStage4 = new ComposerStage("EDITOR", 3);
            EDITOR = composerStage4;
            ComposerStage composerStage5 = new ComposerStage("EDITOR_BIND_RESOURCE", 4);
            EDITOR_BIND_RESOURCE = composerStage5;
            ComposerStage composerStage6 = new ComposerStage("EDITOR_RESOURCE", 5);
            EDITOR_RESOURCE = composerStage6;
            ComposerStage composerStage7 = new ComposerStage("EDITOR_RESOURCE_MUSIC", 6);
            EDITOR_RESOURCE_MUSIC = composerStage7;
            ComposerStage composerStage8 = new ComposerStage("EDITOR_RESOURCE_NOTE", 7);
            EDITOR_RESOURCE_NOTE = composerStage8;
            ComposerStage composerStage9 = new ComposerStage("EDITOR_RESOURCE_THEME_TEMPLATE", 8);
            EDITOR_RESOURCE_THEME_TEMPLATE = composerStage9;
            ComposerStage composerStage10 = new ComposerStage("EDITOR_RESOURCE_FILE", 9);
            EDITOR_RESOURCE_FILE = composerStage10;
            ComposerStage composerStage11 = new ComposerStage("EDITOR_RESOURCE_TAROT", 10);
            EDITOR_RESOURCE_TAROT = composerStage11;
            ComposerStage composerStage12 = new ComposerStage("ALBUM", 11);
            ALBUM = composerStage12;
            ComposerStage composerStage13 = new ComposerStage("AIGC", 12);
            AIGC = composerStage13;
            ComposerStage composerStage14 = new ComposerStage("AIGC_EFFECT", 13);
            AIGC_EFFECT = composerStage14;
            ComposerStage composerStage15 = new ComposerStage("PUBLISH", 14);
            PUBLISH = composerStage15;
            ComposerStage[] composerStageArr = {composerStage, composerStage2, composerStage3, composerStage4, composerStage5, composerStage6, composerStage7, composerStage8, composerStage9, composerStage10, composerStage11, composerStage12, composerStage13, composerStage14, composerStage15};
            $VALUES = composerStageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(composerStageArr);
        }

        public static ComposerStage valueOf(String str) {
            return (ComposerStage) Enum.valueOf(ComposerStage.class, str);
        }

        public ComposerStage(String str, int i) {
        }
    }

    public static LogText LIZ(ComposerLogUtils composerLogUtils, boolean z, String str, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        return new LogText(z, str, null);
    }
}

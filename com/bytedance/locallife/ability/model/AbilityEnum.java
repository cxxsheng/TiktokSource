package com.bytedance.locallife.ability.model;

/* loaded from: classes38.dex */
public enum AbilityEnum {
    COLLECT_SERVICE("life_collect"),
    SHARE_SERVICE("life_share"),
    SEARCH_SERVICE("life_search"),
    TEMPO_SERVICE("life_tempo"),
    UPLOAD_SERVICE("life_upload"),
    MAP_SERVICE("life_map"),
    NEARBY_SERVICE("life_nearby"),
    COMMENT_SERVICE("life_comment"),
    PREVIEW_FEED_SERVICE("life_preview_feed"),
    ALBUM_SERVICE("life_album"),
    VIDEO_PLAY_SERVICE("life_video_play"),
    OCR_SERVICE("life_ocr");

    public final String values;

    public final String getValues() {
        return this.values;
    }

    AbilityEnum(String str) {
        this.values = str;
    }
}

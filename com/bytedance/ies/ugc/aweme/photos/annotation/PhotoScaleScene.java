package com.bytedance.ies.ugc.aweme.photos.annotation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class PhotoScaleScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PhotoScaleScene[] $VALUES;
    public static final PhotoScaleScene AD_LANDING_PAGE;
    public static final PhotoScaleScene COMMENT;
    public static final PhotoScaleScene FOLLOW_SHOOT_ANCHOR;
    public static final PhotoScaleScene GAMECP_GAME_DETAIL;
    public static final PhotoScaleScene HAMLET_ANCHOR;
    public static final PhotoScaleScene IM_HALF_CHAT;
    public static final PhotoScaleScene MARK_ANCHOR;
    public static final PhotoScaleScene MUSIC_DIALOG;
    public static final PhotoScaleScene POI;
    public static final PhotoScaleScene PRODUCT_ANCHOR;
    public static final PhotoScaleScene UNKNOWN;
    public static final PhotoScaleScene VIDEO_ANAL;

    public static EnumEntries<PhotoScaleScene> getEntries() {
        return $ENTRIES;
    }

    public static PhotoScaleScene[] values() {
        return (PhotoScaleScene[]) $VALUES.clone();
    }

    static {
        PhotoScaleScene photoScaleScene = new PhotoScaleScene("UNKNOWN", 0);
        UNKNOWN = photoScaleScene;
        PhotoScaleScene photoScaleScene2 = new PhotoScaleScene("POI", 1);
        POI = photoScaleScene2;
        PhotoScaleScene photoScaleScene3 = new PhotoScaleScene("COMMENT", 2);
        COMMENT = photoScaleScene3;
        PhotoScaleScene photoScaleScene4 = new PhotoScaleScene("VIDEO_ANAL", 3);
        VIDEO_ANAL = photoScaleScene4;
        PhotoScaleScene photoScaleScene5 = new PhotoScaleScene("IM_HALF_CHAT", 4);
        IM_HALF_CHAT = photoScaleScene5;
        PhotoScaleScene photoScaleScene6 = new PhotoScaleScene("FOLLOW_SHOOT_ANCHOR", 5);
        FOLLOW_SHOOT_ANCHOR = photoScaleScene6;
        PhotoScaleScene photoScaleScene7 = new PhotoScaleScene("GAMECP_GAME_DETAIL", 6);
        GAMECP_GAME_DETAIL = photoScaleScene7;
        PhotoScaleScene photoScaleScene8 = new PhotoScaleScene("AD_LANDING_PAGE", 7);
        AD_LANDING_PAGE = photoScaleScene8;
        PhotoScaleScene photoScaleScene9 = new PhotoScaleScene("MUSIC_DIALOG", 8);
        MUSIC_DIALOG = photoScaleScene9;
        PhotoScaleScene photoScaleScene10 = new PhotoScaleScene("PRODUCT_ANCHOR", 9);
        PRODUCT_ANCHOR = photoScaleScene10;
        PhotoScaleScene photoScaleScene11 = new PhotoScaleScene("HAMLET_ANCHOR", 10);
        HAMLET_ANCHOR = photoScaleScene11;
        PhotoScaleScene photoScaleScene12 = new PhotoScaleScene("MARK_ANCHOR", 11);
        MARK_ANCHOR = photoScaleScene12;
        PhotoScaleScene[] photoScaleSceneArr = {photoScaleScene, photoScaleScene2, photoScaleScene3, photoScaleScene4, photoScaleScene5, photoScaleScene6, photoScaleScene7, photoScaleScene8, photoScaleScene9, photoScaleScene10, photoScaleScene11, photoScaleScene12};
        $VALUES = photoScaleSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(photoScaleSceneArr);
    }

    public static PhotoScaleScene valueOf(String str) {
        return (PhotoScaleScene) Enum.valueOf(PhotoScaleScene.class, str);
    }

    public PhotoScaleScene(String str, int i) {
    }
}

package com.ss.android.ugc.aweme.familiar.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class FTFeedCRUDScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FTFeedCRUDScene[] $VALUES;
    public static final FTFeedCRUDScene FAMILIAR_COMP_OP_MATE_USER;
    public static final FTFeedCRUDScene FAMILIAR_COMP_OP_PUBLISH;
    public static final FTFeedCRUDScene FAMILIAR_COMP_OP_PUBLISH_PREVIEW;
    public static final FTFeedCRUDScene FAMILIAR_COMP_OP_PUSH;
    public static final FTFeedCRUDScene FAMILIAR_COMP_OP_RECOMMEND;
    public static final FTFeedCRUDScene FAMILIAR_COMP_OP_RECOMMEND_USER;
    public static final FTFeedCRUDScene FAMILIAR_COMP_OP_RELATION;
    public static final FTFeedCRUDScene FAMILIAR_COMP_UI_LAST_READ;
    public static final FTFeedCRUDScene FAMILIAR_COMP_UI_PULL_EXTEND;
    public static final FTFeedCRUDScene FAMILIAR_PORTRAIT_DATA_RECORD;
    public static final FTFeedCRUDScene FEED_FAMILIAR_FRAGMENT;
    public static final FTFeedCRUDScene FT_FEED_MODEL;
    public static final FTFeedCRUDScene MATE_OBD_CARD_INSERTER;
    public static final FTFeedCRUDScene STORY_FLOW;
    public final String business;

    public static EnumEntries<FTFeedCRUDScene> getEntries() {
        return $ENTRIES;
    }

    public final String getBusiness() {
        return this.business;
    }

    public static FTFeedCRUDScene[] values() {
        return (FTFeedCRUDScene[]) $VALUES.clone();
    }

    static {
        FTFeedCRUDScene fTFeedCRUDScene = new FTFeedCRUDScene("FT_FEED_MODEL", 0, "ft_feed_model");
        FT_FEED_MODEL = fTFeedCRUDScene;
        FTFeedCRUDScene fTFeedCRUDScene2 = new FTFeedCRUDScene("FEED_FAMILIAR_FRAGMENT", 1, "feed_familiar_fragment");
        FEED_FAMILIAR_FRAGMENT = fTFeedCRUDScene2;
        FTFeedCRUDScene fTFeedCRUDScene3 = new FTFeedCRUDScene("FAMILIAR_COMP_OP_RECOMMEND", 2, "familiar_comp_op_recommend");
        FAMILIAR_COMP_OP_RECOMMEND = fTFeedCRUDScene3;
        FTFeedCRUDScene fTFeedCRUDScene4 = new FTFeedCRUDScene("FAMILIAR_COMP_OP_MATE_USER", 3, "familiar_comp_op_mate_user");
        FAMILIAR_COMP_OP_MATE_USER = fTFeedCRUDScene4;
        FTFeedCRUDScene fTFeedCRUDScene5 = new FTFeedCRUDScene("FAMILIAR_COMP_OP_RECOMMEND_USER", 4, "familiar_comp_op_recommend_user");
        FAMILIAR_COMP_OP_RECOMMEND_USER = fTFeedCRUDScene5;
        FTFeedCRUDScene fTFeedCRUDScene6 = new FTFeedCRUDScene("FAMILIAR_COMP_UI_LAST_READ", 5, "familiar_comp_ui_last_read");
        FAMILIAR_COMP_UI_LAST_READ = fTFeedCRUDScene6;
        FTFeedCRUDScene fTFeedCRUDScene7 = new FTFeedCRUDScene("FAMILIAR_PORTRAIT_DATA_RECORD", 6, "familiar_portrait_data_record");
        FAMILIAR_PORTRAIT_DATA_RECORD = fTFeedCRUDScene7;
        FTFeedCRUDScene fTFeedCRUDScene8 = new FTFeedCRUDScene("FAMILIAR_COMP_OP_PUBLISH", 7, "familiar_comp_op_publish");
        FAMILIAR_COMP_OP_PUBLISH = fTFeedCRUDScene8;
        FTFeedCRUDScene fTFeedCRUDScene9 = new FTFeedCRUDScene("FAMILIAR_COMP_OP_PUBLISH_PREVIEW", 8, "familiar_comp_op_publish_preview");
        FAMILIAR_COMP_OP_PUBLISH_PREVIEW = fTFeedCRUDScene9;
        FTFeedCRUDScene fTFeedCRUDScene10 = new FTFeedCRUDScene("FAMILIAR_COMP_OP_PUSH", 9, "familiar_comp_op_push");
        FAMILIAR_COMP_OP_PUSH = fTFeedCRUDScene10;
        FTFeedCRUDScene fTFeedCRUDScene11 = new FTFeedCRUDScene("FAMILIAR_COMP_OP_RELATION", 10, "familiar_comp_op_relation");
        FAMILIAR_COMP_OP_RELATION = fTFeedCRUDScene11;
        FTFeedCRUDScene fTFeedCRUDScene12 = new FTFeedCRUDScene("FAMILIAR_COMP_UI_PULL_EXTEND", 11, "familiar_comp_ui_pull_extend");
        FAMILIAR_COMP_UI_PULL_EXTEND = fTFeedCRUDScene12;
        FTFeedCRUDScene fTFeedCRUDScene13 = new FTFeedCRUDScene("MATE_OBD_CARD_INSERTER", 12, "mate_obd_card_inserter");
        MATE_OBD_CARD_INSERTER = fTFeedCRUDScene13;
        FTFeedCRUDScene fTFeedCRUDScene14 = new FTFeedCRUDScene("STORY_FLOW", 13, "story_flow");
        STORY_FLOW = fTFeedCRUDScene14;
        FTFeedCRUDScene[] fTFeedCRUDSceneArr = {fTFeedCRUDScene, fTFeedCRUDScene2, fTFeedCRUDScene3, fTFeedCRUDScene4, fTFeedCRUDScene5, fTFeedCRUDScene6, fTFeedCRUDScene7, fTFeedCRUDScene8, fTFeedCRUDScene9, fTFeedCRUDScene10, fTFeedCRUDScene11, fTFeedCRUDScene12, fTFeedCRUDScene13, fTFeedCRUDScene14};
        $VALUES = fTFeedCRUDSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fTFeedCRUDSceneArr);
    }

    public static FTFeedCRUDScene valueOf(String str) {
        return (FTFeedCRUDScene) Enum.valueOf(FTFeedCRUDScene.class, str);
    }

    public FTFeedCRUDScene(String str, int i, String str2) {
        this.business = str2;
    }
}

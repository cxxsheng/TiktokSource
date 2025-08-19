package com.ss.android.ugc.aweme.draft.model;

import X.C0GYL;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DraftSaveFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftSaveFrom[] $VALUES;
    public static final DraftSaveFrom ADAPT_OLD_DRAFT;
    public static final DraftSaveFrom AIGC;
    public static final DraftSaveFrom AI_CREATION;
    public static final DraftSaveFrom AI_CREATION_QUEUE;
    public static final DraftSaveFrom AI_SEARCH_PUBLISH_FAILED;
    public static final DraftSaveFrom AI_TEMPLATE_QUEUE;
    public static final DraftSaveFrom BACH_SAVE_LOCAL;
    public static final List<DraftSaveFrom> BIZ_BLACKLIST;
    public static final DraftSaveFrom CHECKPOINT_TO_DRAFT_AUTO;
    public static final DraftSaveFrom CHECK_POINT_TO_DRAFT;
    public static final DraftSaveFrom CLICK_SAVE;
    public static final DraftSaveFrom CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT;
    public static final DraftSaveFrom CLICK_SAVE_IN_BEGGING_FOR_STAY_PUBLISH;
    public static final DraftSaveFrom CLICK_SAVE_IN_BEGGING_FOR_STAY_RECORD;
    public static final DraftSaveFrom CLICK_SAVE_IN_INFINI_PUBLISH;
    public static final DraftSaveFrom COMPOSER_SAVE_LOCAL;
    public static final DraftSaveFrom COPY;
    public static final DraftSaveFrom CREATION_TO_CHECKPOINT;
    public static final C0GYL Companion;
    public static final DraftSaveFrom DELETE_IMAGE;
    public static final DraftSaveFrom EC;
    public static final DraftSaveFrom EC_PUBLISH_FAIL;
    public static final DraftSaveFrom EDIT_CLICK_SAVE;
    public static final DraftSaveFrom EDIT_DRAFT;
    public static final DraftSaveFrom EDIT_ROOT_SCENE;
    public static final DraftSaveFrom FEEDBACK_UPLOAD;
    public static final DraftSaveFrom IMAGE_CLICK_SAVE;
    public static final DraftSaveFrom IMAGE_EDIT_CLICK_SAVE;
    public static final DraftSaveFrom IMAGE_PUBLISH;
    public static final DraftSaveFrom IMAGE_TEMPLATE_RESTORE;
    public static final DraftSaveFrom INFINI_CLICK_SAVE;
    public static final DraftSaveFrom INFINI_CLICK_SAVE_IN_SHARE_PANEL;
    public static final DraftSaveFrom LIVE;
    public static final DraftSaveFrom LOCAL_LIFE;
    public static final DraftSaveFrom MOMENT;
    public static final DraftSaveFrom MUSIC;
    public static final DraftSaveFrom POI_COMMENT;
    public static final DraftSaveFrom PRE_PUBLISH;
    public static final DraftSaveFrom PUBLISH;
    public static final DraftSaveFrom PUBLISH_CANCEL;
    public static final DraftSaveFrom PUBLISH_EC;
    public static final DraftSaveFrom PUBLISH_ELIGIBLE_CHECK;
    public static final DraftSaveFrom PUBLISH_ERROR;
    public static final DraftSaveFrom QUIT_TASK;
    public static final DraftSaveFrom REDPACKAGE_RESTORE;
    public static final DraftSaveFrom REDPACKET_DELETE_REEDIT;
    public static final DraftSaveFrom REDPAKAGE;
    public static final DraftSaveFrom SAVE_DRAFT_WHILE_SAVE_LOCAL;
    public static final DraftSaveFrom SAVE_LOCAL;
    public static final DraftSaveFrom SOCIAL_TEXT;
    public static final DraftSaveFrom TEXT_CLICK_SAVE;
    public static final DraftSaveFrom UNKNOWN;
    public static final DraftSaveFrom UPDATE_IMAGE;
    public static final DraftSaveFrom UPDATE_SYS;
    public static final DraftSaveFrom UPLOAD_IMAGE;
    public static final DraftSaveFrom XIGUA_CLICK_SAVE;
    public final boolean isManual;
    public final int uniqueCode;

    public static EnumEntries<DraftSaveFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getUniqueCode() {
        return this.uniqueCode;
    }

    public final boolean isManual() {
        return this.isManual;
    }

    public static DraftSaveFrom[] values() {
        return (DraftSaveFrom[]) $VALUES.clone();
    }

    static {
        DraftSaveFrom draftSaveFrom = new DraftSaveFrom("UNKNOWN", 0, -1, false);
        UNKNOWN = draftSaveFrom;
        DraftSaveFrom draftSaveFrom2 = new DraftSaveFrom("CLICK_SAVE", 1, 0, true);
        CLICK_SAVE = draftSaveFrom2;
        DraftSaveFrom draftSaveFrom3 = new DraftSaveFrom("PUBLISH", 2, 1, false);
        PUBLISH = draftSaveFrom3;
        DraftSaveFrom draftSaveFrom4 = new DraftSaveFrom("LIVE", 3, 2, true);
        LIVE = draftSaveFrom4;
        DraftSaveFrom draftSaveFrom5 = new DraftSaveFrom("IMAGE_CLICK_SAVE", 4, 3, true);
        IMAGE_CLICK_SAVE = draftSaveFrom5;
        DraftSaveFrom draftSaveFrom6 = new DraftSaveFrom("REDPAKAGE", 5, 4, false);
        REDPAKAGE = draftSaveFrom6;
        DraftSaveFrom draftSaveFrom7 = new DraftSaveFrom("QUIT_TASK", 6, 5, true);
        QUIT_TASK = draftSaveFrom7;
        DraftSaveFrom draftSaveFrom8 = new DraftSaveFrom("PRE_PUBLISH", 7, 6, false);
        PRE_PUBLISH = draftSaveFrom8;
        DraftSaveFrom draftSaveFrom9 = new DraftSaveFrom("CHECK_POINT_TO_DRAFT", 8, 7, true);
        CHECK_POINT_TO_DRAFT = draftSaveFrom9;
        DraftSaveFrom draftSaveFrom10 = new DraftSaveFrom("CLICK_SAVE_IN_BEGGING_FOR_STAY_RECORD", 9, 8, true);
        CLICK_SAVE_IN_BEGGING_FOR_STAY_RECORD = draftSaveFrom10;
        DraftSaveFrom draftSaveFrom11 = new DraftSaveFrom("CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT", 10, 9, true);
        CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT = draftSaveFrom11;
        DraftSaveFrom draftSaveFrom12 = new DraftSaveFrom("POI_COMMENT", 11, 10, false);
        POI_COMMENT = draftSaveFrom12;
        DraftSaveFrom draftSaveFrom13 = new DraftSaveFrom("CLICK_SAVE_IN_INFINI_PUBLISH", 12, 11, true);
        CLICK_SAVE_IN_INFINI_PUBLISH = draftSaveFrom13;
        DraftSaveFrom draftSaveFrom14 = new DraftSaveFrom("EDIT_CLICK_SAVE", 13, 12, true);
        EDIT_CLICK_SAVE = draftSaveFrom14;
        DraftSaveFrom draftSaveFrom15 = new DraftSaveFrom("IMAGE_EDIT_CLICK_SAVE", 14, 13, true);
        IMAGE_EDIT_CLICK_SAVE = draftSaveFrom15;
        DraftSaveFrom draftSaveFrom16 = new DraftSaveFrom("FEEDBACK_UPLOAD", 15, 14, false);
        FEEDBACK_UPLOAD = draftSaveFrom16;
        DraftSaveFrom draftSaveFrom17 = new DraftSaveFrom("INFINI_CLICK_SAVE", 16, 15, true);
        INFINI_CLICK_SAVE = draftSaveFrom17;
        DraftSaveFrom draftSaveFrom18 = new DraftSaveFrom("PUBLISH_ELIGIBLE_CHECK", 17, 16, false);
        PUBLISH_ELIGIBLE_CHECK = draftSaveFrom18;
        DraftSaveFrom draftSaveFrom19 = new DraftSaveFrom("XIGUA_CLICK_SAVE", 18, 17, true);
        XIGUA_CLICK_SAVE = draftSaveFrom19;
        DraftSaveFrom draftSaveFrom20 = new DraftSaveFrom("CLICK_SAVE_IN_BEGGING_FOR_STAY_PUBLISH", 19, 18, true);
        CLICK_SAVE_IN_BEGGING_FOR_STAY_PUBLISH = draftSaveFrom20;
        DraftSaveFrom draftSaveFrom21 = new DraftSaveFrom("PUBLISH_CANCEL", 20, 20, true);
        PUBLISH_CANCEL = draftSaveFrom21;
        DraftSaveFrom draftSaveFrom22 = new DraftSaveFrom("PUBLISH_ERROR", 21, 21, false);
        PUBLISH_ERROR = draftSaveFrom22;
        DraftSaveFrom draftSaveFrom23 = new DraftSaveFrom("TEXT_CLICK_SAVE", 22, 22, true);
        TEXT_CLICK_SAVE = draftSaveFrom23;
        DraftSaveFrom draftSaveFrom24 = new DraftSaveFrom("REDPACKAGE_RESTORE", 23, 23, false);
        REDPACKAGE_RESTORE = draftSaveFrom24;
        DraftSaveFrom draftSaveFrom25 = new DraftSaveFrom("UPDATE_SYS", 24, 24, false);
        UPDATE_SYS = draftSaveFrom25;
        DraftSaveFrom draftSaveFrom26 = new DraftSaveFrom("IMAGE_PUBLISH", 25, 25, false);
        IMAGE_PUBLISH = draftSaveFrom26;
        DraftSaveFrom draftSaveFrom27 = new DraftSaveFrom("UPLOAD_IMAGE", 26, 26, false);
        UPLOAD_IMAGE = draftSaveFrom27;
        DraftSaveFrom draftSaveFrom28 = new DraftSaveFrom("IMAGE_TEMPLATE_RESTORE", 27, 27, false);
        IMAGE_TEMPLATE_RESTORE = draftSaveFrom28;
        DraftSaveFrom draftSaveFrom29 = new DraftSaveFrom("EDIT_ROOT_SCENE", 28, 28, true);
        EDIT_ROOT_SCENE = draftSaveFrom29;
        DraftSaveFrom draftSaveFrom30 = new DraftSaveFrom("ADAPT_OLD_DRAFT", 29, 29, false);
        ADAPT_OLD_DRAFT = draftSaveFrom30;
        DraftSaveFrom draftSaveFrom31 = new DraftSaveFrom("COPY", 30, 30, false);
        COPY = draftSaveFrom31;
        DraftSaveFrom draftSaveFrom32 = new DraftSaveFrom("SAVE_LOCAL", 31, 31, false);
        SAVE_LOCAL = draftSaveFrom32;
        DraftSaveFrom draftSaveFrom33 = new DraftSaveFrom("LOCAL_LIFE", 32, 32, false);
        LOCAL_LIFE = draftSaveFrom33;
        DraftSaveFrom draftSaveFrom34 = new DraftSaveFrom("DELETE_IMAGE", 33, 33, false);
        DELETE_IMAGE = draftSaveFrom34;
        DraftSaveFrom draftSaveFrom35 = new DraftSaveFrom("UPDATE_IMAGE", 34, 34, false);
        UPDATE_IMAGE = draftSaveFrom35;
        DraftSaveFrom draftSaveFrom36 = new DraftSaveFrom("PUBLISH_EC", 35, 35, false);
        PUBLISH_EC = draftSaveFrom36;
        DraftSaveFrom draftSaveFrom37 = new DraftSaveFrom("REDPACKET_DELETE_REEDIT", 36, 36, false);
        REDPACKET_DELETE_REEDIT = draftSaveFrom37;
        DraftSaveFrom draftSaveFrom38 = new DraftSaveFrom("EDIT_DRAFT", 37, 37, false);
        EDIT_DRAFT = draftSaveFrom38;
        DraftSaveFrom draftSaveFrom39 = new DraftSaveFrom("INFINI_CLICK_SAVE_IN_SHARE_PANEL", 38, 38, true);
        INFINI_CLICK_SAVE_IN_SHARE_PANEL = draftSaveFrom39;
        DraftSaveFrom draftSaveFrom40 = new DraftSaveFrom("SAVE_DRAFT_WHILE_SAVE_LOCAL", 39, 39, true);
        SAVE_DRAFT_WHILE_SAVE_LOCAL = draftSaveFrom40;
        DraftSaveFrom draftSaveFrom41 = new DraftSaveFrom("CREATION_TO_CHECKPOINT", 40, 41, false);
        CREATION_TO_CHECKPOINT = draftSaveFrom41;
        DraftSaveFrom draftSaveFrom42 = new DraftSaveFrom("CHECKPOINT_TO_DRAFT_AUTO", 41, 42, false);
        CHECKPOINT_TO_DRAFT_AUTO = draftSaveFrom42;
        DraftSaveFrom draftSaveFrom43 = new DraftSaveFrom("AIGC", 42, 43, false);
        AIGC = draftSaveFrom43;
        DraftSaveFrom draftSaveFrom44 = new DraftSaveFrom("EC", 43, 44, false);
        EC = draftSaveFrom44;
        DraftSaveFrom draftSaveFrom45 = new DraftSaveFrom("AI_CREATION", 44, 45, false);
        AI_CREATION = draftSaveFrom45;
        DraftSaveFrom draftSaveFrom46 = new DraftSaveFrom("MUSIC", 45, 46, false);
        MUSIC = draftSaveFrom46;
        DraftSaveFrom draftSaveFrom47 = new DraftSaveFrom("EC_PUBLISH_FAIL", 46, 47, false);
        EC_PUBLISH_FAIL = draftSaveFrom47;
        DraftSaveFrom draftSaveFrom48 = new DraftSaveFrom("MOMENT", 47, 48, false);
        MOMENT = draftSaveFrom48;
        DraftSaveFrom draftSaveFrom49 = new DraftSaveFrom("AI_CREATION_QUEUE", 48, 49, false);
        AI_CREATION_QUEUE = draftSaveFrom49;
        DraftSaveFrom draftSaveFrom50 = new DraftSaveFrom("COMPOSER_SAVE_LOCAL", 49, 50, false);
        COMPOSER_SAVE_LOCAL = draftSaveFrom50;
        DraftSaveFrom draftSaveFrom51 = new DraftSaveFrom("BACH_SAVE_LOCAL", 50, 51, false);
        BACH_SAVE_LOCAL = draftSaveFrom51;
        DraftSaveFrom draftSaveFrom52 = new DraftSaveFrom("SOCIAL_TEXT", 51, 52, false);
        SOCIAL_TEXT = draftSaveFrom52;
        DraftSaveFrom draftSaveFrom53 = new DraftSaveFrom("AI_TEMPLATE_QUEUE", 52, 53, false);
        AI_TEMPLATE_QUEUE = draftSaveFrom53;
        DraftSaveFrom draftSaveFrom54 = new DraftSaveFrom("AI_SEARCH_PUBLISH_FAILED", 53, 54, false);
        AI_SEARCH_PUBLISH_FAILED = draftSaveFrom54;
        DraftSaveFrom[] draftSaveFromArr = {draftSaveFrom, draftSaveFrom2, draftSaveFrom3, draftSaveFrom4, draftSaveFrom5, draftSaveFrom6, draftSaveFrom7, draftSaveFrom8, draftSaveFrom9, draftSaveFrom10, draftSaveFrom11, draftSaveFrom12, draftSaveFrom13, draftSaveFrom14, draftSaveFrom15, draftSaveFrom16, draftSaveFrom17, draftSaveFrom18, draftSaveFrom19, draftSaveFrom20, draftSaveFrom21, draftSaveFrom22, draftSaveFrom23, draftSaveFrom24, draftSaveFrom25, draftSaveFrom26, draftSaveFrom27, draftSaveFrom28, draftSaveFrom29, draftSaveFrom30, draftSaveFrom31, draftSaveFrom32, draftSaveFrom33, draftSaveFrom34, draftSaveFrom35, draftSaveFrom36, draftSaveFrom37, draftSaveFrom38, draftSaveFrom39, draftSaveFrom40, draftSaveFrom41, draftSaveFrom42, draftSaveFrom43, draftSaveFrom44, draftSaveFrom45, draftSaveFrom46, draftSaveFrom47, draftSaveFrom48, draftSaveFrom49, draftSaveFrom50, draftSaveFrom51, draftSaveFrom52, draftSaveFrom53, draftSaveFrom54};
        $VALUES = draftSaveFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftSaveFromArr);
        Companion = new C0GYL();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new DraftSaveFrom[]{draftSaveFrom, draftSaveFrom2, draftSaveFrom3, draftSaveFrom4, draftSaveFrom5, draftSaveFrom6, draftSaveFrom7, draftSaveFrom8, draftSaveFrom9, draftSaveFrom10, draftSaveFrom11, draftSaveFrom12, draftSaveFrom13, draftSaveFrom14, draftSaveFrom15, draftSaveFrom16, draftSaveFrom17, draftSaveFrom18, draftSaveFrom19, draftSaveFrom20, draftSaveFrom21, draftSaveFrom22, draftSaveFrom23, draftSaveFrom24, draftSaveFrom25, draftSaveFrom26, draftSaveFrom27, draftSaveFrom28, draftSaveFrom29, draftSaveFrom30, draftSaveFrom31, draftSaveFrom32, draftSaveFrom51, draftSaveFrom33, draftSaveFrom34, draftSaveFrom35, draftSaveFrom36, draftSaveFrom37, draftSaveFrom38, draftSaveFrom39, draftSaveFrom40, draftSaveFrom41, draftSaveFrom42, draftSaveFrom45, draftSaveFrom48, draftSaveFrom49});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!((DraftSaveFrom) obj).isManual) {
                arrayList.add(obj);
            }
        }
        BIZ_BLACKLIST = arrayList;
    }

    public static DraftSaveFrom valueOf(String str) {
        return (DraftSaveFrom) Enum.valueOf(DraftSaveFrom.class, str);
    }

    public DraftSaveFrom(String str, int i, int i2, boolean z) {
        this.uniqueCode = i2;
        this.isManual = z;
    }
}

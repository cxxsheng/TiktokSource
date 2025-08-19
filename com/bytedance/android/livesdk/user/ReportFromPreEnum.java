package com.bytedance.android.livesdk.user;

import X.C1485570oeW;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public class ReportFromPreEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReportFromPreEnum[] $VALUES;
    public static final ReportFromPreEnum AD;
    public static final ReportFromPreEnum CHAT_FANSGROUP;
    public static final C1485570oeW Companion;
    public static final ReportFromPreEnum ECOMMERCE;
    public static final ReportFromPreEnum GROUPCHAT;
    public static final ReportFromPreEnum HOLLOWFINGHOMEPAGE;
    public static final ReportFromPreEnum HOMEPAGEFAMILIAR;
    public static final ReportFromPreEnum HOMEPAGEFOLLOW_LIVECELL;
    public static final ReportFromPreEnum HOMEPAGEFOLLOW_LIVECOVER;
    public static final ReportFromPreEnum HOMEPAGEFOLLOW_VIDEOHEAD;
    public static final ReportFromPreEnum HOMEPAGEFRESH;
    public static final ReportFromPreEnum HOMEPAGEHOT_APPOINT;
    public static final ReportFromPreEnum HOMEPAGEHOT_LEAVEWINDOW;
    public static final ReportFromPreEnum HOMEPAGEHOT_LIVECELL_CLICK;
    public static final ReportFromPreEnum HOMEPAGEHOT_LIVECELL_DRAW;
    public static final ReportFromPreEnum HOMEPAGEHOT_PERSONALCARD;
    public static final ReportFromPreEnum HOMEPAGEHOT_VIDEOHEAD_CLICK;
    public static final ReportFromPreEnum HOMEPAGEHOT_VIDEOHEAD_DRAW;
    public static final ReportFromPreEnum HOMEPAGEHOT_VIDEOPOINT;
    public static final ReportFromPreEnum HOMEPAGEHOT_VIDEOSTICKER;
    public static final ReportFromPreEnum HOMEPAGELIFE;
    public static final ReportFromPreEnum HOMEPAGESQUARE_APPOINT;
    public static final ReportFromPreEnum HOMEPAGETABLIVE;
    public static final ReportFromPreEnum HOMEPAGEXLIVE;
    public static final ReportFromPreEnum INNERPUSH;
    public static final ReportFromPreEnum LIVEEND;
    public static final ReportFromPreEnum LIVE_HISTORY;
    public static final ReportFromPreEnum LIVE_HOURLYRANK;
    public static final ReportFromPreEnum LIVE_MORELIVE;
    public static final ReportFromPreEnum LIVE_PERSONALCARD;
    public static final ReportFromPreEnum LIVE_POPRANK;
    public static final ReportFromPreEnum LIVE_REGIONRANK;
    public static final ReportFromPreEnum LIVE_SALERANK;
    public static final ReportFromPreEnum LIVE_TOPMESSAGE;
    public static final ReportFromPreEnum MESSAGE_IM;
    public static final ReportFromPreEnum MESSAGE_LIVECOVER;
    public static final ReportFromPreEnum OTHER;
    public static final ReportFromPreEnum OTHERSHOMEPAGE_OTHERSPHOTO;
    public static final ReportFromPreEnum OTHERSHOMEPAGE_VIDEOHEAD;
    public static final ReportFromPreEnum PERSONALHOMEPAGE;
    public static final ReportFromPreEnum PRIVATECHAT;
    public static final ReportFromPreEnum PUSH;
    public static final ReportFromPreEnum SEARCHRESULTLIVE;
    public static final ReportFromPreEnum SEARCH_LIVECELL;
    public static final ReportFromPreEnum SEARCH_LIVECOVER;
    public static final ReportFromPreEnum SEARCH_OTHERS;
    public static final ReportFromPreEnum SEARCH_VIDEOHEAD;
    public static final ReportFromPreEnum SHAREALERT;
    public final String actionType;
    public final String enterFromMerge;
    public final String enterMethod;
    public final String reportFromPre;

    public static EnumEntries<ReportFromPreEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getReportFromPre() {
        return this.reportFromPre;
    }

    public static ReportFromPreEnum[] values() {
        return (ReportFromPreEnum[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0oeW] */
    static {
        ReportFromPreEnum reportFromPreEnum = new ReportFromPreEnum("HOMEPAGEHOT_LIVECELL_CLICK", 0, "13", "homepage_hot", "live_cell", "click");
        HOMEPAGEHOT_LIVECELL_CLICK = reportFromPreEnum;
        ReportFromPreEnum reportFromPreEnum2 = new ReportFromPreEnum("HOMEPAGEHOT_LIVECELL_DRAW", 1, "13", "homepage_hot", "live_cell", "draw");
        HOMEPAGEHOT_LIVECELL_DRAW = reportFromPreEnum2;
        ReportFromPreEnum reportFromPreEnum3 = new ReportFromPreEnum("HOMEPAGEHOT_VIDEOHEAD_CLICK", 2, "13", "homepage_hot", "video_head", "click");
        HOMEPAGEHOT_VIDEOHEAD_CLICK = reportFromPreEnum3;
        ReportFromPreEnum reportFromPreEnum4 = new ReportFromPreEnum("HOMEPAGEHOT_VIDEOHEAD_DRAW", 3, "13", "homepage_hot", "video_head", "draw");
        HOMEPAGEHOT_VIDEOHEAD_DRAW = reportFromPreEnum4;
        ReportFromPreEnum reportFromPreEnum5 = new ReportFromPreEnum("HOMEPAGEHOT_VIDEOSTICKER", 4, "13", "homepage_hot", "video_sticker", null);
        HOMEPAGEHOT_VIDEOSTICKER = reportFromPreEnum5;
        ReportFromPreEnum reportFromPreEnum6 = new ReportFromPreEnum("HOMEPAGEHOT_LEAVEWINDOW", 5, "13", "homepage_hot", "leave_window", null);
        HOMEPAGEHOT_LEAVEWINDOW = reportFromPreEnum6;
        ReportFromPreEnum reportFromPreEnum7 = new ReportFromPreEnum("HOMEPAGEHOT_PERSONALCARD", 6, "13", "homepage_hot", "personal_card", null);
        HOMEPAGEHOT_PERSONALCARD = reportFromPreEnum7;
        ReportFromPreEnum reportFromPreEnum8 = new ReportFromPreEnum("HOMEPAGEHOT_VIDEOPOINT", 7, "13", "homepage_hot", "video_point", null);
        HOMEPAGEHOT_VIDEOPOINT = reportFromPreEnum8;
        ReportFromPreEnum reportFromPreEnum9 = new ReportFromPreEnum("HOMEPAGEHOT_APPOINT", 8, "13", "homepage_hot", "appoint_anchor_point", null);
        HOMEPAGEHOT_APPOINT = reportFromPreEnum9;
        ReportFromPreEnum reportFromPreEnum10 = new ReportFromPreEnum("HOMEPAGESQUARE_APPOINT", 9, "195", "homepage_square", "double_cover", null);
        HOMEPAGESQUARE_APPOINT = reportFromPreEnum10;
        ReportFromPreEnum reportFromPreEnum11 = new ReportFromPreEnum("HOMEPAGEFOLLOW_LIVECOVER", 10, "25", "homepage_follow", "live_cover", null);
        HOMEPAGEFOLLOW_LIVECOVER = reportFromPreEnum11;
        ReportFromPreEnum reportFromPreEnum12 = new ReportFromPreEnum("HOMEPAGEFOLLOW_LIVECELL", 11, "25", "homepage_follow", "live_cell", null);
        HOMEPAGEFOLLOW_LIVECELL = reportFromPreEnum12;
        ReportFromPreEnum reportFromPreEnum13 = new ReportFromPreEnum("HOMEPAGEFOLLOW_VIDEOHEAD", 12, "25", "homepage_follow", "video_head", null);
        HOMEPAGEFOLLOW_VIDEOHEAD = reportFromPreEnum13;
        ReportFromPreEnum reportFromPreEnum14 = new ReportFromPreEnum("SEARCH_LIVECELL", 13, "14", "general_search", "live_cell", null);
        SEARCH_LIVECELL = reportFromPreEnum14;
        ReportFromPreEnum reportFromPreEnum15 = new ReportFromPreEnum("SEARCH_LIVECOVER", 14, "14", "general_search", "live_cover", null);
        SEARCH_LIVECOVER = reportFromPreEnum15;
        ReportFromPreEnum reportFromPreEnum16 = new ReportFromPreEnum("SEARCH_VIDEOHEAD", 15, "14", "general_search", "video_head", null);
        SEARCH_VIDEOHEAD = reportFromPreEnum16;
        ReportFromPreEnum reportFromPreEnum17 = new ReportFromPreEnum("SEARCH_OTHERS", 16, "1401", "general_search", "others_photo", null);
        SEARCH_OTHERS = reportFromPreEnum17;
        ReportFromPreEnum reportFromPreEnum18 = new ReportFromPreEnum("SEARCHRESULTLIVE", 17, "14", "search_result_live", null, null);
        SEARCHRESULTLIVE = reportFromPreEnum18;
        ReportFromPreEnum reportFromPreEnum19 = new ReportFromPreEnum("OTHERSHOMEPAGE_VIDEOHEAD", 18, "19", "others_homepage", "video_head", null);
        OTHERSHOMEPAGE_VIDEOHEAD = reportFromPreEnum19;
        ReportFromPreEnum reportFromPreEnum20 = new ReportFromPreEnum("OTHERSHOMEPAGE_OTHERSPHOTO", 19, "19", "others_homepage", "others_photo", null);
        OTHERSHOMEPAGE_OTHERSPHOTO = reportFromPreEnum20;
        ReportFromPreEnum reportFromPreEnum21 = new ReportFromPreEnum("PERSONALHOMEPAGE", 20, "34", "personal_homepage", null, null);
        PERSONALHOMEPAGE = reportFromPreEnum21;
        ReportFromPreEnum reportFromPreEnum22 = new ReportFromPreEnum("HOLLOWFINGHOMEPAGE", 21, "34", "following_liveplay", null, null);
        HOLLOWFINGHOMEPAGE = reportFromPreEnum22;
        ReportFromPreEnum reportFromPreEnum23 = new ReportFromPreEnum("CHAT_FANSGROUP", 22, "2704", "chat", "fansgroup_live_cover", null);
        CHAT_FANSGROUP = reportFromPreEnum23;
        ReportFromPreEnum reportFromPreEnum24 = new ReportFromPreEnum("GROUPCHAT", 23, "27", "group_chat", null, null);
        GROUPCHAT = reportFromPreEnum24;
        ReportFromPreEnum reportFromPreEnum25 = new ReportFromPreEnum("SHAREALERT", 24, "6", "share_alert", null, null);
        SHAREALERT = reportFromPreEnum25;
        ReportFromPreEnum reportFromPreEnum26 = new ReportFromPreEnum("MESSAGE_IM", 25, "8", "message", "im_list", null);
        MESSAGE_IM = reportFromPreEnum26;
        ReportFromPreEnum reportFromPreEnum27 = new ReportFromPreEnum("MESSAGE_LIVECOVER", 26, "8", "message", "live_cover", null);
        MESSAGE_LIVECOVER = reportFromPreEnum27;
        ReportFromPreEnum reportFromPreEnum28 = new ReportFromPreEnum("PRIVATECHAT", 27, "8", "private_chat", null, null);
        PRIVATECHAT = reportFromPreEnum28;
        ReportFromPreEnum reportFromPreEnum29 = new ReportFromPreEnum("INNERPUSH", 28, "35", "inner_push", null, null);
        INNERPUSH = reportFromPreEnum29;
        ReportFromPreEnum reportFromPreEnum30 = new ReportFromPreEnum("PUSH", 29, "38", "push", null, null);
        PUSH = reportFromPreEnum30;
        ReportFromPreEnum reportFromPreEnum31 = new ReportFromPreEnum("HOMEPAGETABLIVE", 30, "16", "homepage_tablive", null, null);
        HOMEPAGETABLIVE = reportFromPreEnum31;
        ReportFromPreEnum reportFromPreEnum32 = new ReportFromPreEnum("HOMEPAGEXLIVE", 31, "16", "homepage_xlive", null, null);
        HOMEPAGEXLIVE = reportFromPreEnum32;
        ReportFromPreEnum reportFromPreEnum33 = new ReportFromPreEnum("HOMEPAGEFAMILIAR", 32, "24", "homepage_familiar", null, null);
        HOMEPAGEFAMILIAR = reportFromPreEnum33;
        ReportFromPreEnum reportFromPreEnum34 = new ReportFromPreEnum("HOMEPAGEFRESH", 33, "15", "homepage_fresh", null, null);
        HOMEPAGEFRESH = reportFromPreEnum34;
        ReportFromPreEnum reportFromPreEnum35 = new ReportFromPreEnum("LIVE_POPRANK", 34, "131", "live_detail", "pop_rank", null);
        LIVE_POPRANK = reportFromPreEnum35;
        ReportFromPreEnum reportFromPreEnum36 = new ReportFromPreEnum("LIVE_HOURLYRANK", 35, "131", "live_detail", "hourly_rank", null);
        LIVE_HOURLYRANK = reportFromPreEnum36;
        ReportFromPreEnum reportFromPreEnum37 = new ReportFromPreEnum("LIVE_REGIONRANK", 36, "131", "live_detail", "region_rank", null);
        LIVE_REGIONRANK = reportFromPreEnum37;
        ReportFromPreEnum reportFromPreEnum38 = new ReportFromPreEnum("LIVE_SALERANK", 37, "131", "live_detail", "sale_rank", null);
        LIVE_SALERANK = reportFromPreEnum38;
        ReportFromPreEnum reportFromPreEnum39 = new ReportFromPreEnum("LIVE_TOPMESSAGE", 38, "131", "live_detail", "top_message", null);
        LIVE_TOPMESSAGE = reportFromPreEnum39;
        ReportFromPreEnum reportFromPreEnum40 = new ReportFromPreEnum("LIVE_PERSONALCARD", 39, "131", "live_detail", "personal_card", null);
        LIVE_PERSONALCARD = reportFromPreEnum40;
        ReportFromPreEnum reportFromPreEnum41 = new ReportFromPreEnum("ECOMMERCE", 40) { // from class: com.bytedance.android.livesdk.user.ReportFromPreEnum.ECOMMERCE
            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public boolean match(LiveFollowScene followScene, String enterFromMerge, String enterMethod, String actionType) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                return StringsKt__StringsKt.contains$default((CharSequence) enterFromMerge, (CharSequence) getEnterFromMerge(), false, 2, (Object) null);
            }
        };
        ECOMMERCE = reportFromPreEnum41;
        ReportFromPreEnum reportFromPreEnum42 = new ReportFromPreEnum("LIVEEND", 41) { // from class: com.bytedance.android.livesdk.user.ReportFromPreEnum.LIVEEND
            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public String getReportFromPre(LiveFollowScene followScene) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                return followScene.getReportFromPre();
            }

            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public boolean match(LiveFollowScene followScene, String enterFromMerge, String enterMethod, String actionType) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                return Intrinsics.areEqual(enterFromMerge, getEnterFromMerge());
            }
        };
        LIVEEND = reportFromPreEnum42;
        ReportFromPreEnum reportFromPreEnum43 = new ReportFromPreEnum("LIVE_MORELIVE", 42) { // from class: com.bytedance.android.livesdk.user.ReportFromPreEnum.LIVE_MORELIVE
            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public boolean match(LiveFollowScene followScene, String enterFromMerge, String enterMethod, String actionType) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                return StringsKt__StringsJVMKt.startsWith$default(enterFromMerge, getEnterFromMerge(), false, 2, null);
            }
        };
        LIVE_MORELIVE = reportFromPreEnum43;
        ReportFromPreEnum reportFromPreEnum44 = new ReportFromPreEnum("LIVE_HISTORY", 43) { // from class: com.bytedance.android.livesdk.user.ReportFromPreEnum.LIVE_HISTORY
            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public boolean match(LiveFollowScene followScene, String enterFromMerge, String enterMethod, String actionType) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                return StringsKt__StringsKt.contains$default((CharSequence) enterFromMerge, (CharSequence) getEnterFromMerge(), false, 2, (Object) null);
            }
        };
        LIVE_HISTORY = reportFromPreEnum44;
        ReportFromPreEnum reportFromPreEnum45 = new ReportFromPreEnum("AD", 44) { // from class: com.bytedance.android.livesdk.user.ReportFromPreEnum.AD
            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public String getReportFromPre(LiveFollowScene followScene) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                return followScene.getReportFromPre();
            }

            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public boolean match(LiveFollowScene followScene, String enterFromMerge, String enterMethod, String actionType) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                return StringsKt__StringsJVMKt.startsWith$default(enterFromMerge, getEnterFromMerge(), false, 2, null);
            }
        };
        AD = reportFromPreEnum45;
        ReportFromPreEnum reportFromPreEnum46 = new ReportFromPreEnum("HOMEPAGELIFE", 45) { // from class: com.bytedance.android.livesdk.user.ReportFromPreEnum.HOMEPAGELIFE
            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public String getReportFromPre(LiveFollowScene followScene) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                return followScene.getReportFromPre();
            }

            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public boolean match(LiveFollowScene followScene, String enterFromMerge, String enterMethod, String actionType) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                return Intrinsics.areEqual(enterFromMerge, getEnterFromMerge());
            }
        };
        HOMEPAGELIFE = reportFromPreEnum46;
        ReportFromPreEnum reportFromPreEnum47 = new ReportFromPreEnum("OTHER", 46) { // from class: com.bytedance.android.livesdk.user.ReportFromPreEnum.OTHER
            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public boolean match(LiveFollowScene followScene, String enterFromMerge, String enterMethod, String actionType) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                return true;
            }

            @Override // com.bytedance.android.livesdk.user.ReportFromPreEnum
            public String getReportFromPre(LiveFollowScene followScene) {
                Intrinsics.checkNotNullParameter(followScene, "followScene");
                return followScene.getReportFromPre();
            }
        };
        OTHER = reportFromPreEnum47;
        ReportFromPreEnum[] reportFromPreEnumArr = {reportFromPreEnum, reportFromPreEnum2, reportFromPreEnum3, reportFromPreEnum4, reportFromPreEnum5, reportFromPreEnum6, reportFromPreEnum7, reportFromPreEnum8, reportFromPreEnum9, reportFromPreEnum10, reportFromPreEnum11, reportFromPreEnum12, reportFromPreEnum13, reportFromPreEnum14, reportFromPreEnum15, reportFromPreEnum16, reportFromPreEnum17, reportFromPreEnum18, reportFromPreEnum19, reportFromPreEnum20, reportFromPreEnum21, reportFromPreEnum22, reportFromPreEnum23, reportFromPreEnum24, reportFromPreEnum25, reportFromPreEnum26, reportFromPreEnum27, reportFromPreEnum28, reportFromPreEnum29, reportFromPreEnum30, reportFromPreEnum31, reportFromPreEnum32, reportFromPreEnum33, reportFromPreEnum34, reportFromPreEnum35, reportFromPreEnum36, reportFromPreEnum37, reportFromPreEnum38, reportFromPreEnum39, reportFromPreEnum40, reportFromPreEnum41, reportFromPreEnum42, reportFromPreEnum43, reportFromPreEnum44, reportFromPreEnum45, reportFromPreEnum46, reportFromPreEnum47};
        $VALUES = reportFromPreEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reportFromPreEnumArr);
        Companion = new Object() { // from class: X.0oeW
        };
    }

    public String getReportFromPre(LiveFollowScene followScene) {
        Intrinsics.checkNotNullParameter(followScene, "followScene");
        return this.reportFromPre;
    }

    public static ReportFromPreEnum valueOf(String str) {
        return (ReportFromPreEnum) Enum.valueOf(ReportFromPreEnum.class, str);
    }

    public boolean match(LiveFollowScene followScene, String enterFromMerge, String enterMethod, String actionType) {
        Intrinsics.checkNotNullParameter(followScene, "followScene");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (!Intrinsics.areEqual(this.enterFromMerge, enterFromMerge)) {
            return false;
        }
        String str = this.enterMethod;
        if (str != null && !Intrinsics.areEqual(str, enterMethod)) {
            return false;
        }
        String str2 = this.actionType;
        if (str2 != null && !Intrinsics.areEqual(str2, actionType)) {
            return false;
        }
        return true;
    }

    public ReportFromPreEnum(String str, int i, String str2, String str3, String str4, String str5) {
        this.reportFromPre = str2;
        this.enterFromMerge = str3;
        this.enterMethod = str4;
        this.actionType = str5;
    }
}

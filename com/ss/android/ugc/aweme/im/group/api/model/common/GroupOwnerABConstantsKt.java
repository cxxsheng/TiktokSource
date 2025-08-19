package com.ss.android.ugc.aweme.im.group.api.model.common;

import X.C1838840xqJ;
import X.C531960Kmt;
import X.C531980Kmv;
import X.C562930Lvk;
import X.C562940Lvl;
import X.C562950Lvm;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupMemberTagExpDefaultSetting;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupOwnerABConstantsKt {
    public static final Function1<String, Boolean> LIZ = AFLambdaS367S0000000_13.get$arr$(143);
    public static final Function1<String, Integer> LIZIZ = AFLambdaS367S0000000_13.get$arr$(144);
    public static final Function1<String, String> LIZJ = AFLambdaS367S0000000_13.get$arr$(145);
    public static final C562940Lvl LIZLLL;
    public static final C562940Lvl LJ;
    public static final C562940Lvl LJFF;
    public static final C562940Lvl LJI;
    public static final C562940Lvl LJII;
    public static final C562940Lvl LJIIIIZZ;
    public static final C562940Lvl LJIIIZ;
    public static final C562940Lvl LJIIJ;
    public static final C562940Lvl LJIIJJI;
    public static final C562940Lvl LJIIL;
    public static final C562930Lvk LJIILIIL;
    public static final C562930Lvk LJIILJJIL;
    public static final C562930Lvk LJIILL;
    public static final C562930Lvk LJIILLIIL;
    public static final C562930Lvk LJIIZILJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Lvl] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Lvl] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0Lvl] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0Lvk] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0Lvk] */
    /* JADX WARN: Type inference failed for: r1v14, types: [X.0Lvk] */
    /* JADX WARN: Type inference failed for: r1v15, types: [X.0Lvk] */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.0Lvk] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0Lvl] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0Lvl] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0Lvl] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0Lvl] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0Lvl] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0Lvl] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Lvl] */
    static {
        final String str = "support_shared_album";
        final boolean z = false;
        LIZLLL = new C531980Kmv<Boolean>(str, z, z) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str, z, Boolean.valueOf(z), convertRules);
            }
        };
        final String str2 = "support_thread";
        LJ = new C531980Kmv<Boolean>(str2, z, z) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str2, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str2, z, Boolean.valueOf(z), convertRules);
            }
        };
        new C562950Lvm("kickoff_history_invisible", false);
        final String str3 = "enable_batch_clear_group_member";
        new C531980Kmv<Boolean>(str3, z, z) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str3, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str3, z, Boolean.valueOf(z), convertRules);
            }
        };
        final String str4 = "distinguish_inactive_status";
        LJFF = new C531980Kmv<Boolean>(str4, z, z) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str4, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str4, z, Boolean.valueOf(z), convertRules);
            }
        };
        final String str5 = "mute_fast_emoji_abtest";
        LJI = new C531980Kmv<Boolean>(str5, z, z) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str5, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str5, z, Boolean.valueOf(z), convertRules);
            }
        };
        final String str6 = "group_question_basic_enable";
        LJII = new C531980Kmv<Boolean>(str6, z, z) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str6, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str6, z, Boolean.valueOf(z), convertRules);
            }
        };
        final String str7 = "support_group_question";
        LJIIIIZZ = new C531980Kmv<Boolean>(str7, z, z) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str7, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str7, z, Boolean.valueOf(z), convertRules);
            }
        };
        final String str8 = "group_review_only_multiple_select";
        LJIIIZ = new C531980Kmv<Boolean>(str8, z, z) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str8, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str8, z, Boolean.valueOf(z), convertRules);
            }
        };
        final String str9 = "enable_group_qrcode_custom_expire_hours";
        LJIIJ = new C531980Kmv<Boolean>(str9, z, z) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str9, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str9, z, Boolean.valueOf(z), convertRules);
            }
        };
        final String str10 = "enable_group_social_qr_show";
        final boolean z2 = true;
        LJIIJJI = new C531980Kmv<Boolean>(str10, z2, z2) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str10, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str10, z2, Boolean.valueOf(z2), convertRules);
            }
        };
        final boolean zBooleanValue = ((Boolean) ImGroupMemberTagExpDefaultSetting.LIZ.getValue()).booleanValue();
        final String str11 = "group_member_tag";
        LJIIL = new C531980Kmv<Boolean>(str11, z2, zBooleanValue) { // from class: X.0Lvl
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Boolean> convertRules = GroupOwnerABConstantsKt.LIZ;
                Intrinsics.checkNotNullParameter(str11, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str11, z2, Boolean.valueOf(zBooleanValue), convertRules);
            }
        };
        final String str12 = "group_link_type";
        LJIILIIL = new C531980Kmv<Integer>(str12) { // from class: X.0Lvk
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Integer> convertRules = GroupOwnerABConstantsKt.LIZIZ;
                Intrinsics.checkNotNullParameter(str12, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str12, false, 0, convertRules);
            }
        };
        final String str13 = "show_member_visit_number";
        LJIILJJIL = new C531980Kmv<Integer>(str13) { // from class: X.0Lvk
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Integer> convertRules = GroupOwnerABConstantsKt.LIZIZ;
                Intrinsics.checkNotNullParameter(str13, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str13, false, 0, convertRules);
            }
        };
        final String str14 = "im_group_assistant_ai";
        LJIILL = new C531980Kmv<Integer>(str14) { // from class: X.0Lvk
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Integer> convertRules = GroupOwnerABConstantsKt.LIZIZ;
                Intrinsics.checkNotNullParameter(str14, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str14, false, 0, convertRules);
            }
        };
        final String str15 = "group_collect_basic_open";
        LJIILLIIL = new C531980Kmv<Integer>(str15) { // from class: X.0Lvk
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Integer> convertRules = GroupOwnerABConstantsKt.LIZIZ;
                Intrinsics.checkNotNullParameter(str15, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str15, false, 0, convertRules);
            }
        };
        final String str16 = "group_upload_file_enable";
        new C531980Kmv<Integer>(str16) { // from class: X.0Lvk
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Integer> convertRules = GroupOwnerABConstantsKt.LIZIZ;
                Intrinsics.checkNotNullParameter(str16, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str16, false, 0, convertRules);
            }
        };
        final String str17 = "group_preview_media_style";
        LJIIZILJ = new C531980Kmv<Integer>(str17) { // from class: X.0Lvk
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Function1<String, Integer> convertRules = GroupOwnerABConstantsKt.LIZIZ;
                Intrinsics.checkNotNullParameter(str17, "key");
                Intrinsics.checkNotNullParameter(convertRules, "convertRules");
                super(str17, false, 0, convertRules);
            }
        };
    }

    public static final boolean LIZ(Conversation conversation) {
        C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
        if (((Number) C531960Kmt.LIZ.LIZIZ(conversation.getConversationId(), LJIILLIIL)).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Conversation conversation) {
        String conversationId;
        C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
        C531960Kmt c531960Kmt = C531960Kmt.LIZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        return ((Boolean) c531960Kmt.LIZIZ(conversationId, LJII)).booleanValue();
    }

    public static final <T> T LIZJ(Conversation conversation, C531980Kmv<T> config) {
        String conversationId;
        Intrinsics.checkNotNullParameter(config, "config");
        C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
        C531960Kmt c531960Kmt = C531960Kmt.LIZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        return (T) c531960Kmt.LIZIZ(conversationId, config);
    }
}

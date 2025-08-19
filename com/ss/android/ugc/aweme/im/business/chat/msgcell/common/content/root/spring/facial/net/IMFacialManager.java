package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net;

import X.C0LKL;
import X.C20437514rK;
import X.C533330Kp6;
import X.C533340Kp7;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMMangoFacialGuessBlockExp;
import com.ss.android.ugc.aweme.im.abtest.IMMangoFacialGuessExp;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerGetResponse;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseExerciseGetResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.service.model.ExerciseActivityStatusEnum;
import com.ss.android.ugc.aweme.im.service.model.ExerciseStatusEnum;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class IMFacialManager {
    public static String LIZ;

    public static boolean LIZJ() {
        List<Long> roleIds;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAccount().LJIIL() || !SpringFacialSettings.LIZ().getActive_enable() || (((roleIds = IMUser.Companion.fromUser(platformAbility.getAccount().getCurUser()).getRoleIds()) != null && roleIds.contains(42L)) || ((Boolean) IMMangoFacialGuessBlockExp.LIZ.getValue()).booleanValue())) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Integer num) {
        int value = ExerciseStatusEnum.ExerciseStatusDefault.getValue();
        if (num == null || num.intValue() != value) {
            int value2 = ExerciseStatusEnum.ExerciseStatusDone.getValue();
            if (num != null && num.intValue() == value2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Integer num) {
        int value = ExerciseActivityStatusEnum.ExerciseActivityStatusActive.getValue();
        if (num == null || num.intValue() != value) {
            int value2 = ExerciseActivityStatusEnum.ExerciseActivityStatusActiveDown.getValue();
            if (num == null || num.intValue() != value2) {
                int value3 = ExerciseActivityStatusEnum.ExerciseActivityStatusNotHit.getValue();
                if (num != null && num.intValue() == value3) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LJI(Integer num) {
        if (!LIZJ()) {
            return false;
        }
        int value = ExerciseActivityStatusEnum.ExerciseActivityStatusActive.getValue();
        if (num == null || num.intValue() != value || !((Boolean) IMMangoFacialGuessExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Integer num, Integer num2) {
        if (!LIZJ() || !LIZIZ(num) || !LIZLLL(num2)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(Integer num, Integer num2) {
        if (!LIZJ() || !LIZIZ(num) || !LIZLLL(num2)) {
            return false;
        }
        return true;
    }

    public static String LIZ(String str, Map map) {
        String strSubstring;
        String strSubstring2;
        boolean z;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            strSubstring = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str;
        }
        if (iIndexOf$default != -1) {
            strSubstring2 = str.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        } else {
            strSubstring2 = "";
        }
        StringBuilder sb = new StringBuilder();
        if (strSubstring2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sb.append(strSubstring2);
            sb.append("&");
        }
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            sb.append(URLEncoder.encode(str2, StandardCharsets.UTF_8.toString()));
            sb.append("=");
            sb.append(URLEncoder.encode(str3, StandardCharsets.UTF_8.toString()));
            sb.append("&");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        if (sb.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strSubstring);
            sb2.append('?');
            sb2.append((Object) sb);
            return StringBuilderCache.release(sb2);
        }
        return strSubstring;
    }

    public static void LJIIIZ(SessionInfo sessionInfo, Message currentMessage, Conversation conversation, FacialGuessContent facialGuessContent) {
        String secExerciseUid;
        FacialGuessCardData share;
        FacialGuessCardData share2;
        String cardSchema;
        String secExerciseUid2;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if (conversation == null) {
            return;
        }
        String str = "group_chat";
        if (SpringFacialSettings.LIZ().getSchemaFixEnable()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (facialGuessContent != null && (secExerciseUid2 = facialGuessContent.getSecExerciseUid()) != null) {
                linkedHashMap.put("sec_exercise_user_id", secExerciseUid2);
            }
            if (!sessionInfo.isGroupChat()) {
                str = "private_chat";
            }
            linkedHashMap.put("activity_enter_from", str);
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData != null && (share2 = facialGuessCardData.getShare()) != null && (cardSchema = share2.getCardSchema()) != null) {
                PlatformAbility.LIZIZ.getHunter().LJFF(LIZ(cardSchema, linkedHashMap), conversation, sessionInfo.getConversationId(), currentMessage, "", null, null);
                return;
            }
            return;
        }
        Intent intent = new Intent();
        String cardSchema2 = null;
        if (facialGuessContent != null) {
            secExerciseUid = facialGuessContent.getSecExerciseUid();
        } else {
            secExerciseUid = null;
        }
        intent.putExtra("sec_exercise_user_id", secExerciseUid);
        if (!sessionInfo.isGroupChat()) {
            str = "private_chat";
        }
        intent.putExtra("activity_enter_from", str);
        C0LKL c0lkl = C0LKL.LIZ;
        FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData2 != null && (share = facialGuessCardData2.getShare()) != null) {
            cardSchema2 = share.getCardSchema();
        }
        c0lkl.getClass();
        String strLIZLLL = C0LKL.LIZLLL(intent, cardSchema2);
        if (strLIZLLL == null) {
            return;
        }
        PlatformAbility.LIZIZ.getHunter().LJFF(strLIZLLL, conversation, sessionInfo.getConversationId(), currentMessage, "", null, null);
    }

    public static void LJIIIIZZ(RecognizeSenseAnswerGetResponse recognizeSenseAnswerGetResponse, FacialGuessContent facialGuessContent, SessionInfo sessionInfo, Message currentMessage, Conversation conversation) {
        String secExerciseId;
        String secExerciseUid;
        String secAnswerUid;
        String secExerciseAnswerId;
        String string;
        FacialGuessCardData result;
        Long exerciseConversationShortId;
        FacialGuessCardData result2;
        String cardSchema;
        Long exerciseConversationShortId2;
        String string2;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if (conversation == null) {
            return;
        }
        String str = "group_chat";
        if (SpringFacialSettings.LIZ().getSchemaFixEnable()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (facialGuessContent != null) {
                String secExerciseId2 = facialGuessContent.getSecExerciseId();
                if (secExerciseId2 != null) {
                    linkedHashMap.put("sec_exercise_id", secExerciseId2);
                }
                String secExerciseUid2 = facialGuessContent.getSecExerciseUid();
                if (secExerciseUid2 != null) {
                    linkedHashMap.put("sec_exercise_user_id", secExerciseUid2);
                }
                String secAnswerUid2 = facialGuessContent.getSecAnswerUid();
                if (secAnswerUid2 != null) {
                    linkedHashMap.put("sec_answer_user_id", secAnswerUid2);
                }
                String secExerciseAnswerId2 = facialGuessContent.getSecExerciseAnswerId();
                if (secExerciseAnswerId2 != null) {
                    linkedHashMap.put("sec_exercise_answer_id", secExerciseAnswerId2);
                }
            }
            if (!sessionInfo.isGroupChat()) {
                str = "private_chat";
            }
            linkedHashMap.put("activity_enter_from", str);
            if (facialGuessContent != null && (exerciseConversationShortId2 = facialGuessContent.getExerciseConversationShortId()) != null && (string2 = exerciseConversationShortId2.toString()) != null) {
                linkedHashMap.put("exercise_conversation_short_id", string2);
            }
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData != null && (result2 = facialGuessCardData.getResult()) != null && (cardSchema = result2.getCardSchema()) != null) {
                PlatformAbility.LIZIZ.getHunter().LJFF(LIZ(cardSchema, linkedHashMap), conversation, sessionInfo.getConversationId(), currentMessage, C20437514rK.LIZIZ(recognizeSenseAnswerGetResponse), null, null);
                return;
            }
            return;
        }
        Intent intent = new Intent();
        String cardSchema2 = null;
        if (facialGuessContent != null) {
            secExerciseId = facialGuessContent.getSecExerciseId();
        } else {
            secExerciseId = null;
        }
        intent.putExtra("sec_exercise_id", secExerciseId);
        if (facialGuessContent != null) {
            secExerciseUid = facialGuessContent.getSecExerciseUid();
        } else {
            secExerciseUid = null;
        }
        intent.putExtra("sec_exercise_user_id", secExerciseUid);
        if (facialGuessContent != null) {
            secAnswerUid = facialGuessContent.getSecAnswerUid();
        } else {
            secAnswerUid = null;
        }
        intent.putExtra("sec_answer_user_id", secAnswerUid);
        if (facialGuessContent != null) {
            secExerciseAnswerId = facialGuessContent.getSecExerciseAnswerId();
        } else {
            secExerciseAnswerId = null;
        }
        intent.putExtra("sec_exercise_answer_id", secExerciseAnswerId);
        if (!sessionInfo.isGroupChat()) {
            str = "private_chat";
        }
        intent.putExtra("activity_enter_from", str);
        if (facialGuessContent != null && (exerciseConversationShortId = facialGuessContent.getExerciseConversationShortId()) != null) {
            string = exerciseConversationShortId.toString();
        } else {
            string = null;
        }
        intent.putExtra("exercise_conversation_short_id", string);
        C0LKL c0lkl = C0LKL.LIZ;
        FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData2 != null && (result = facialGuessCardData2.getResult()) != null) {
            cardSchema2 = result.getCardSchema();
        }
        c0lkl.getClass();
        String strLIZLLL = C0LKL.LIZLLL(intent, cardSchema2);
        if (strLIZLLL == null) {
            return;
        }
        PlatformAbility.LIZIZ.getHunter().LJFF(strLIZLLL, conversation, sessionInfo.getConversationId(), currentMessage, C20437514rK.LIZIZ(recognizeSenseAnswerGetResponse), null, null);
    }

    public static void LJII(Context context, FragmentActivity activity, boolean z, RecognizeSenseExerciseGetResponse recognizeSenseExerciseGetResponse, FacialGuessContent facialGuessContent, SessionInfo sessionInfo, Message currentMessage, Conversation conversation) {
        String secExerciseUid;
        String secExerciseId;
        String secExerciseUid2;
        FacialGuessCardData game;
        FacialGuessCardData game2;
        String cardSchema;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if (conversation == null) {
            return;
        }
        String str = "group_chat";
        String secExerciseId2 = null;
        if (z) {
            if (SpringFacialSettings.LIZ().getSchemaFixEnable()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (facialGuessContent != null) {
                    String secExerciseId3 = facialGuessContent.getSecExerciseId();
                    if (secExerciseId3 != null) {
                        linkedHashMap.put("sec_exercise_id", secExerciseId3);
                    }
                    String secExerciseUid3 = facialGuessContent.getSecExerciseUid();
                    if (secExerciseUid3 != null) {
                        linkedHashMap.put("sec_exercise_user_id", secExerciseUid3);
                    }
                }
                if (!sessionInfo.isGroupChat()) {
                    str = "private_chat";
                }
                linkedHashMap.put("activity_enter_from", str);
                FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData != null && (game2 = facialGuessCardData.getGame()) != null && (cardSchema = game2.getCardSchema()) != null) {
                    PlatformAbility.LIZIZ.getHunter().LJFF(LIZ(cardSchema, linkedHashMap), conversation, sessionInfo.getConversationId(), currentMessage, C20437514rK.LIZIZ(recognizeSenseExerciseGetResponse), null, null);
                    return;
                }
                return;
            }
            Intent intent = new Intent();
            if (facialGuessContent != null) {
                secExerciseId = facialGuessContent.getSecExerciseId();
            } else {
                secExerciseId = null;
            }
            intent.putExtra("sec_exercise_id", secExerciseId);
            if (facialGuessContent != null) {
                secExerciseUid2 = facialGuessContent.getSecExerciseUid();
            } else {
                secExerciseUid2 = null;
            }
            intent.putExtra("sec_exercise_user_id", secExerciseUid2);
            if (!sessionInfo.isGroupChat()) {
                str = "private_chat";
            }
            intent.putExtra("activity_enter_from", str);
            C0LKL c0lkl = C0LKL.LIZ;
            FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData2 != null && (game = facialGuessCardData2.getGame()) != null) {
                secExerciseId2 = game.getCardSchema();
            }
            c0lkl.getClass();
            String strLIZLLL = C0LKL.LIZLLL(intent, secExerciseId2);
            if (strLIZLLL == null) {
                return;
            }
            PlatformAbility.LIZIZ.getHunter().LJFF(strLIZLLL, conversation, sessionInfo.getConversationId(), currentMessage, C20437514rK.LIZIZ(recognizeSenseExerciseGetResponse), null, null);
            return;
        }
        NoticeSessionUtilsKt.LIZJ("game_card_preload_effect", new ALambdaS843S0100000_12(context, 106), true);
        if (facialGuessContent != null) {
            secExerciseUid = facialGuessContent.getSecExerciseUid();
            secExerciseId2 = facialGuessContent.getSecExerciseId();
        } else {
            secExerciseUid = null;
        }
        String conversationId = sessionInfo.getConversationId();
        Long lValueOf = Long.valueOf(conversation.getConversationShortId());
        Integer numValueOf = Integer.valueOf(conversation.getConversationType());
        Long lValueOf2 = Long.valueOf(currentMessage.getMsgId());
        if (!sessionInfo.isGroupChat()) {
            str = "private_chat";
        }
        String str2 = "";
        if (secExerciseUid == null) {
            secExerciseUid = "";
        }
        if (secExerciseId2 != null) {
            str2 = secExerciseId2;
        }
        C533340Kp7.LIZ(activity, new C533330Kp6(secExerciseUid, str2, conversationId, lValueOf, lValueOf, numValueOf, lValueOf2, str, 3456));
    }
}

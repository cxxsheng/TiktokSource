package com.ss.android.ugc.aweme.im.sdk.aidouble;

import X.C0FF8;
import X.C0FQE;
import X.C1709040uSx;
import X.C1711450uWq;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1854550yFe;
import X.C568800MCl;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMAIChatSwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSingleAIDoubleSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class SingleAIDoubleHelper {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJII(IMUser iMUser) {
        if (iMUser == null || iMUser.getAiSingleChat() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIJ(Conversation conversation) {
        String str;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
            str = ext.get("a:private_chat_ai_switch");
        } else {
            str = null;
        }
        return !Intrinsics.areEqual(str, "0");
    }

    @JvmStatic
    public static final boolean LJFF(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        Integer intOrNull;
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:aidouble_status")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJI(Conversation conversation) {
        if ((((Number) IMSingleAIDoubleSetting.LIZ.getValue()).intValue() & 1) == 1 && conversation != null && conversation.isSingleChat() && LJFF(conversation) && LJIIIIZZ(conversation)) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:aidouble_uid")) != null) {
            return Intrinsics.areEqual(str, String.valueOf(C568800MCl.LIZLLL()));
        }
        return false;
    }

    public static String LIZLLL(TextContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (content.getType() != 715) {
            return "";
        }
        String aiExt = content.getAiExt();
        if (aiExt == null) {
            aiExt = "";
        }
        try {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114ae2) + JSONObjectProtectorUtils.getString(new JSONObject(JSONObjectProtectorUtils.getString(new JSONObject(aiExt), "ai_creator_uid_info")), "bot_nickname") + ':';
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.aid.sin31", "gforcarmspre12", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    @JvmStatic
    public static final boolean LJIIIZ(IMUser iMUser) {
        if (!ABIMAIChatSwitchSetting.LIZ() || iMUser == null || iMUser.getAiSingleChat() != 1 || C0FQE.LIZIZ().getAiSingleChat() == 1 || IMUser.Companion.fromUser(C0FQE.LIZIZ()).isEnterprise() || iMUser.getFollowStatus() == 2) {
            return false;
        }
        int newFriendType = iMUser.getNewFriendType();
        PlatformAbility.LIZIZ.getProfile().LJJJJ();
        if (newFriendType == 1) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0FF8 c0ff8 = new C0FF8();
        String simpleName = Reflection.getOrCreateKotlinClass(SingleAIDoubleHelper.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = simpleName;
        userRequestParam.LIZ = str;
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(callback, (Function1<? super List<? extends Emoji>, Unit>) 769));
    }

    public static void LIZJ(String uid, Function1 callback) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = uid;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "SingleAIDoubleHelper-getCreatorUserFromBotUid";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS888S0100000_4(callback, 286));
    }

    public static String LIZ(String str, String str2) {
        IMUser iMUserLJIJJ;
        Intrinsics.checkNotNullParameter(str2, "default");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        boolean zLJIIJ = false;
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            boolean zLJFF = LJFF(conversationLJII);
            if (ABIMAIChatSwitchSetting.LIZ()) {
                if (conversationLJII != null) {
                    iMUserLJIJJ = ConversationExtKt.LJIJJ(conversationLJII, "fillAIChatMobParams");
                } else {
                    iMUserLJIJJ = null;
                }
                if (LJIIIZ(iMUserLJIJJ)) {
                    zLJIIJ = LJIIJ(conversationLJII);
                }
                zLJFF = LJII(iMUserLJIJJ);
            }
            if (zLJFF && zLJIIJ) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strLJJIIZ = C1854550yFe.LJJIIZ(str);
                if (strLJJIIZ != null) {
                    linkedHashMap.put("session_id", strLJJIIZ);
                }
                String serverDeviceId = TeaAgent.getServerDeviceId();
                if (serverDeviceId != null) {
                    linkedHashMap.put("did", serverDeviceId);
                }
                return FormatExtensionKtKt.toJSONString(linkedHashMap);
            }
            return str2;
        }
        return str2;
    }

    public static boolean LJ(Context context, SessionInfo sessionInfo, Message msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (sessionInfo == null) {
            return false;
        }
        String strValueOf = String.valueOf(msg.getSender());
        if (strValueOf.length() <= 0 || !C1709040uSx.LJIIJJI(msg)) {
            return false;
        }
        C1711450uWq c1711450uWq = new C1711450uWq(strValueOf);
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = c1711450uWq.LIZ;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "SingleAIDetailDialog-getUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(c1711450uWq, 770));
        return true;
    }
}

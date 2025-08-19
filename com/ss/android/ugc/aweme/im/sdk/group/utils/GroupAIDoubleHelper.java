package com.ss.android.ugc.aweme.im.sdk.group.utils;

import X.AbstractC1834280xix;
import X.C0FF8;
import X.C1723450uqC;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C399500Fej;
import X.C399510Fek;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupAIDoubleHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(IMUser iMUser, Context context, Conversation conversation) {
        String aiDoubleAscriptionSecUid;
        Intrinsics.checkNotNullParameter(context, "context");
        ALambdaS507S0200000_34 aLambdaS507S0200000_34 = new ALambdaS507S0200000_34(context, conversation, 111);
        C0FF8 c0ff8 = new C0FF8();
        if (iMUser == null || (aiDoubleAscriptionSecUid = iMUser.getAiDoubleAscriptionSecUid()) == null) {
            aiDoubleAscriptionSecUid = "";
        }
        c0ff8.LIZ.LIZIZ = aiDoubleAscriptionSecUid;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "UserUtil-getInjectIMUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS477S0200000_4((Function1) aLambdaS507S0200000_34, (Function1<? super IMUser, Unit>) iMUser, (IMUser) 43));
    }

    public static void LIZ(final Context context, String conversationId, final boolean z, String mobEnterFrom, final String functionInfoFrom, final Function1 callback) {
        final String str;
        String str2;
        long conversationShortId;
        final String conversationId2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(mobEnterFrom, "mobEnterFrom");
        Intrinsics.checkNotNullParameter(functionInfoFrom, "functionInfoFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        String str3 = C1848800y6N.LIZ;
        if (!ConversationExtKt.LJIILL(conversationLJII)) {
            str2 = "open";
        } else {
            str2 = "close";
        }
        HashMap map = new HashMap();
        map.put("conversation_id", conversationId);
        map.put("chat_type", "group");
        map.put("enter_from", mobEnterFrom);
        map.put("to_status", str2);
        C1866710yZG.LJFF("switch_group_ai_status", map);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C399500Fej c399500FejLIZ = C399510Fek.LIZ();
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        if (conversationLJII != null) {
            conversationId2 = conversationLJII.getConversationId();
        } else {
            conversationId2 = null;
        }
        final boolean z2 = true;
        c399500FejLIZ.LIZ(conversationShortId, 13, str, new AbstractC1834280xix<Object>(conversationId2) { // from class: X.0xj0
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                String str4;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("user_role", "owner");
                if (TextUtils.equals(str, ProfileManager.VERSION)) {
                    str4 = "on";
                } else {
                    str4 = "off";
                }
                pairArr[1] = TuplesKt.to("to_status", str4);
                return new C1834290xiy("v3/conversation/update_group", jCurrentTimeMillis, "s_ai_double_switch", functionInfoFrom, MapsKt__MapsKt.mapOf(pairArr));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                super.onSuccess(obj);
                if (z2 && !z) {
                    DuxToast.showText(context, "AI分身功能已关闭");
                }
                callback.invoke(Boolean.TRUE);
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String statusMsg;
                String checkMsg;
                super.onFailure(iMError);
                if (iMError == null || (statusMsg = iMError.getStatusMsg()) == null) {
                    statusMsg = null;
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    } else {
                        checkMsg = null;
                    }
                    CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJII(CheckMsgInfo.class, checkMsg);
                    if (checkMsgInfo != null) {
                        statusMsg = checkMsgInfo.getStatusMsg();
                    }
                }
                if (iMError != null && iMError.getStatus() == 7864) {
                    DuxToast.showText(context, "请前往平台开通功能");
                } else {
                    Context context2 = context;
                    if (statusMsg == null || statusMsg.length() <= 0) {
                        statusMsg = "操作失败";
                    }
                    DuxToast.showText(context2, statusMsg);
                }
                callback.invoke(Boolean.FALSE);
            }
        });
    }
}

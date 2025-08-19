package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C0FXS;
import X.C0FXT;
import X.C1723450uqC;
import X.C20433414qf;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.api.ability.ActionType;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public final class IMAIDoubleDetailRouteAction extends BaseActionbarRoute {
    public static final C0FXS Companion = new Object() { // from class: X.0FXS
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        String conversationId;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (Intrinsics.areEqual(getParam("type"), "2")) {
            String param = getParam("bot_uid");
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            if (conversationLJII == null || ConversationExtKt.LJIIJ(conversationLJII, param) || !AIDoubleManageUtils.LIZLLL(conversationLJII)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Boolean doAction(Context context, String url, Bundle extra) {
        long jLongValue;
        int iIntValue;
        ActionType actionType;
        String conversationId;
        Integer intOrNull;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(extra, "extra");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open IMAIDoubleRoutAction, url=");
        sb.append(url);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (context == null) {
            IMLog2.LIZJ(iMModuleTag, "IMAIDoubleRoutAction context is null");
            return Boolean.FALSE;
        }
        String param = getParam("bot_uid");
        if (param != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(param)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = extra.getLong("bot_uid");
        }
        String param2 = getParam("creator_sec_uid");
        if (param2 == null) {
            param2 = "";
        }
        String param3 = getParam("type");
        if (param3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(param3)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = extra.getInt("type");
        }
        String param4 = getParam("conversation_id");
        if (param4 != null && param4.length() != 0 && jLongValue != 0) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(param4);
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            actionType = ActionType.DEFAULT;
                        } else {
                            actionType = ActionType.INCENTIVE_INVITE;
                        }
                    } else {
                        actionType = ActionType.CHAT_INVITE;
                    }
                } else {
                    actionType = ActionType.BOOK;
                }
            } else {
                actionType = ActionType.CHAT_INVITE;
            }
            String param5 = getParam("source");
            if (param5 == null) {
                param5 = "";
            }
            String param6 = getParam("enter_from");
            if (param6 == null) {
                param6 = "";
            }
            String param7 = getParam("enter_method");
            if (param7 == null) {
                param7 = "";
            }
            String param8 = getParam("task_token");
            if (param8 == null) {
                param8 = "";
            }
            String param9 = getParam("task_id");
            if (param9 == null) {
                param9 = "";
            }
            String param10 = getParam("task_group");
            if (param10 == null) {
                param10 = "";
            }
            String param11 = getParam(MiPushMessage.KEY_CONTENT);
            if (param11 == null) {
                param11 = "";
            }
            if (conversationLJII == null || (conversationId = conversationLJII.getConversationId()) == null) {
                conversationId = "";
            }
            AIDoubleShowModel aIDoubleShowModel = new AIDoubleShowModel(jLongValue, param2, "", "", true, null);
            HashMap map = new HashMap();
            map.put("source", param5);
            map.put("enter_from", param6);
            map.put("enter_method", param7);
            if (StringExtKt.isNotNullOrEmpty(param8)) {
                map.put("task_token", param8);
            }
            if (StringExtKt.isNotNullOrEmpty(param9)) {
                map.put("task_id", param9);
            }
            if (StringExtKt.isNotNullOrEmpty(param10)) {
                map.put("task_group", param10);
            }
            if (StringExtKt.isNotNullOrEmpty(param11)) {
                map.put(MiPushMessage.KEY_CONTENT, param11);
            }
            AIDoubleManageUtils.LJI(context, new C0FXT(aIDoubleShowModel, conversationId, actionType, null, null, map));
            return Boolean.TRUE;
        }
        IMLog2.LIZJ(iMModuleTag, "IMAIDoubleRoutAction conversationId is null or botId is null");
        return Boolean.FALSE;
    }
}

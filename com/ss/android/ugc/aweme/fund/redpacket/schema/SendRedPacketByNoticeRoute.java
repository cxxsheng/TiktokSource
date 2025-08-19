package com.ss.android.ugc.aweme.fund.redpacket.schema;

import X.C0MRZ;
import X.C1723450uqC;
import X.C1AYJ;
import X.C1AYN;
import X.C2185521AYp;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class SendRedPacketByNoticeRoute extends BaseActionbarRoute {
    public static final C2185521AYp Companion = new Object() { // from class: X.1AYp
    };

    private final void uploadMangoInvokeEvent(String str, String str2, RedPacketSendParams redPacketSendParams) throws JSONException {
        String str3;
        String teaSource = redPacketSendParams.getTeaSource();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("params_for_activity", "2025mango");
        linkedHashMap.put("enter_from", str);
        linkedHashMap.put("enter_method", str2);
        if (redPacketSendParams.isGroupConversation()) {
            str3 = "group";
        } else {
            str3 = "private";
        }
        linkedHashMap.put("chat_type", str3);
        linkedHashMap.put("conversation_id", redPacketSendParams.getConversationId());
        C1AYN.LJIJJLI("enter_im_redpacket", teaSource, linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        String defaultNormalCoverId;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zs.august: doAction ：");
        sb.append(url);
        sb.append(", ");
        sb.append(System.currentTimeMillis());
        C0MRZ.LIZJ("SendRedPacketByNoticeRoute", StringBuilderCache.release(sb));
        String param = getParam("conversation_id");
        String str = "";
        if (param == null) {
            param = "";
        }
        String param2 = getParam("config_id");
        if (param2 == null) {
            param2 = "";
        }
        String param3 = getParam("tea_source");
        if (param3 == null) {
            param3 = "";
        }
        String param4 = getParam("enter_from");
        if (param4 == null) {
            param4 = "";
        }
        String param5 = getParam("enter_method");
        if (param5 == null) {
            param5 = "";
        }
        String param6 = getParam("redpacket_type");
        if (param6 == null) {
            param6 = "";
        }
        String param7 = getParam("open_mode");
        if (param7 == null) {
            param7 = "";
        }
        String param8 = getParam("payload_str");
        if (param8 == null) {
            param8 = "";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
        if ((context instanceof FragmentActivity) && !StringsKt__StringsKt.isBlank(param)) {
            Triple<Boolean, RedPacketSendParams, String> tripleLIZIZ = RedPacketUtils.LIZIZ(context, param, param5, param3, null);
            if (tripleLIZIZ.getFirst().booleanValue() && tripleLIZIZ.getSecond() != null) {
                RedPacketSendParams second = tripleLIZIZ.getSecond();
                Intrinsics.checkNotNull(second);
                RedPacketSendParams redPacketSendParams = second;
                redPacketSendParams.setEnterMethod(param5);
                redPacketSendParams.setEnterFrom(param4);
                redPacketSendParams.setTeaSource(param3);
                redPacketSendParams.setRedPacketType(param6);
                redPacketSendParams.setOpenMode(param7);
                redPacketSendParams.setConfigId(param2);
                redPacketSendParams.setPayloadStr(param8);
                String param9 = getParam("task_info");
                if (param9 == null) {
                    param9 = "";
                }
                redPacketSendParams.setMangoTaskInfo(param9);
                RedPacketCoverConfig redPacketCoverConfigLIZIZ = IMRedPacketCoverConfig.LIZIZ(param2);
                if (redPacketCoverConfigLIZIZ != null && (defaultNormalCoverId = redPacketCoverConfigLIZIZ.getDefaultNormalCoverId()) != null) {
                    str = defaultNormalCoverId;
                }
                C1AYJ c1ayj = C1AYJ.LIZ;
                Activity ctx = (Activity) context;
                c1ayj.getClass();
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                c1ayj.LJIIIIZZ(ctx, false, redPacketSendParams);
                logRedPacketClick(true, param5, conversationLJII, redPacketSendParams.getFansCreatorRedPacketInfo(), param3, str);
                logSendSchemaCall(param3, conversationLJII, 1, "");
                return Unit.INSTANCE;
            }
            String third = tripleLIZIZ.getThird();
            if (third.length() == 0) {
                third = "checkSendPacket inValid";
            }
            logSendSchemaCall(param3, conversationLJII, 0, third);
            return Boolean.FALSE;
        }
        logSendSchemaCall(param3, conversationLJII, 0, "context !is FragmentActivity or conversationId.isBlank()");
        return Boolean.FALSE;
    }

    private final void logSendSchemaCall(String teaSource, Conversation conversation, int i, String str) {
        String str2;
        String conversationId = null;
        String str3 = "";
        if (!RedPacketUtils.LJIIJJI(RedPacketUtils.LIZ, getParam("is_mango"), null, 2)) {
            str2 = "";
        } else {
            str2 = "2025mango";
        }
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("params_for_activity", str2), TuplesKt.to("schema", "aweme://pay/send_red_packet"), TuplesKt.to("result", Integer.valueOf(i)), TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, str));
        Intrinsics.checkNotNullParameter(teaSource, "teaSource");
        EventMapBuilder eventMapBuilderLIZJ = C1AYN.LIZJ(teaSource);
        if (conversationId != null) {
            str3 = conversationId;
        }
        C1AYN.LIZ(str3, eventMapBuilderLIZJ);
        if (mapMapOf != null) {
            for (Map.Entry entry : mapMapOf.entrySet()) {
                eventMapBuilderLIZJ.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_send_by_schema", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logSendSchema", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a A[PHI: r1
      0x001a: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:6:0x000a, B:4:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logRedPacketClick(boolean r9, java.lang.String r10, com.bytedance.im.core.model.Conversation r11, com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams.FansCreatorRedPacketInfo r12, java.lang.String r13, java.lang.String r14) {
        /*
            r8 = this;
            if (r11 == 0) goto L8
            java.lang.String r1 = r11.getConversationId()
            if (r1 != 0) goto L1a
        L8:
            java.lang.String r1 = ""
            if (r11 != 0) goto L1a
            r0 = 0
        Ld:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            r6 = r13
            r5 = r12
            r4 = r10
            r7 = r14
            r3 = r9
            X.C1AYN.LJIILLIIL(r1, r2, r3, r4, r5, r6, r7)
            return
        L1a:
            boolean r0 = r11.isGroupChat()
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.schema.SendRedPacketByNoticeRoute.logRedPacketClick(boolean, java.lang.String, com.bytedance.im.core.model.Conversation, com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams$FansCreatorRedPacketInfo, java.lang.String, java.lang.String):void");
    }
}

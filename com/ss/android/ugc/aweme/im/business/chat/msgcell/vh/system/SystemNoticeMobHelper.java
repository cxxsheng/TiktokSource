package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SystemNoticeMobHelper {
    public static final Map<String, Set<Object>> LIZ = new LinkedHashMap();

    public static Set LIZ(String str) {
        Map<String, Set<Object>> map = LIZ;
        Set set = (Set) ((LinkedHashMap) map).get(str);
        if (set == null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            map.put(str, linkedHashSet);
            return linkedHashSet;
        }
        return set;
    }

    public static boolean LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (TextUtils.isEmpty(message.getConversationId())) {
            return false;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (LIZ(conversationId).contains(Long.valueOf(message.getMsgId()))) {
            return true;
        }
        String conversationId2 = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        LIZ(conversationId2).add(Long.valueOf(message.getMsgId()));
        return false;
    }

    public static void LIZLLL(Message message, SystemContent systemContent, Function1 function1) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (TextUtils.isEmpty(message.getConversationId())) {
            return;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (LIZ(conversationId).contains(message.getUuid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zyh ttt ");
            sb.append(message.getUuid());
            sb.append(" is Mobed");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        String conversationId2 = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        Set setLIZ = LIZ(conversationId2);
        String uuid = message.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        setLIZ.add(uuid);
        function1.invoke(systemContent);
    }

    public static void LJ(Message message, GroupNoticeContent groupNoticeContent, Function1 function1) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (TextUtils.isEmpty(message.getConversationId())) {
            return;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (LIZ(conversationId).contains(Long.valueOf(message.getMsgId()))) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(message.getMsgId());
            sb.append(" is mobbed");
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        String conversationId2 = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        LIZ(conversationId2).add(Long.valueOf(message.getMsgId()));
        function1.invoke(groupNoticeContent);
    }

    public static void LJFF(Message message, SystemContent systemContent, Function1 function1) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (TextUtils.isEmpty(message.getConversationId())) {
            return;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (LIZ(conversationId).contains(Long.valueOf(message.getMsgId()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zyh ttt ");
            sb.append(message.getMsgId());
            sb.append(" is Mobed");
            IMLog.LIZ(StringBuilderCache.release(sb));
            return;
        }
        String conversationId2 = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        LIZ(conversationId2).add(Long.valueOf(message.getMsgId()));
        if (function1 != null) {
            function1.invoke(systemContent);
        }
    }

    public static void LIZJ(String continuedType, Message msg, SystemContent systemContent, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(continuedType, "continuedType");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJFF(msg, systemContent, new ALambdaS138S1100000_13(continuedType, sessionInfo, 20));
    }
}

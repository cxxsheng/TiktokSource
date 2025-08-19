package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer;

import X.C0FQE;
import X.C1711230uWU;
import X.C1854550yFe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupInputLogic extends InputLogic {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupInputLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryInsertGroupChatParam(java.util.Map<java.lang.String, java.lang.String> r25) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.GroupInputLogic.tryInsertGroupChatParam(java.util.Map):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic
    public void onSendMsgResponse(Conversation conversation, Message msg) {
        String str;
        String strRelease;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getMSessionInfo().isGroupChat() && msg.isAMentioningMsgForSending()) {
            Member member = conversation.getMember();
            if (C1711230uWU.LIZJ(member)) {
                str = ProfileManager.VERSION;
            } else if (C1711230uWU.LIZIZ(member)) {
                str = "0";
            } else {
                str = "2";
            }
            String str2 = "";
            if (member == null) {
                strRelease = C0FQE.LIZ();
                strRelease.toString();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(member.getUid());
                strRelease = StringBuilderCache.release(sb);
            }
            List<Long> singleMentionIdsForSending = msg.getSingleMentionIdsForSending();
            if (singleMentionIdsForSending != null) {
                HashMap map = new HashMap();
                String enterFromForMob = getMSessionInfo().getEnterFromForMob();
                if (enterFromForMob != null) {
                    str2 = enterFromForMob;
                }
                map.put("enter_from", str2);
                Iterator<Long> it = singleMentionIdsForSending.iterator();
                while (it.hasNext()) {
                    C1854550yFe.LJZL(0, "send_at_message_response", conversation.getConversationId(), strRelease, str, it.next().toString(), map);
                }
            }
            List<Integer> batchMentionIdsForSending = msg.getBatchMentionIdsForSending();
            if (batchMentionIdsForSending != null) {
                for (Integer num : batchMentionIdsForSending) {
                    String conversationId = conversation.getConversationId();
                    Intrinsics.checkNotNull(num);
                    C1854550yFe.LJZL(num.intValue(), "send_at_message_response", conversationId, strRelease, str, "", null);
                }
            }
        }
    }
}

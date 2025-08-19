package com.bytedance.im.core.client;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;

/* loaded from: classes31.dex */
public final class SortOrderCalDefaultImpl implements SortOrderCalculator {
    @Override // com.bytedance.im.core.client.SortOrderCalculator
    public boolean needCalculate(Message message) {
        return message != null;
    }

    @Override // com.bytedance.im.core.client.SortOrderCalculator
    public long calculate(Conversation conversation) {
        if (conversation != null) {
            if (needCalculate(conversation.getLastMessage())) {
                conversation.setUnreadDemoteTime(conversation.getLastMessageCreateTime());
            }
            long jPow = 0;
            long jMax = Math.max(conversation.getUpdatedTime(), Math.max(conversation.getDraftTime(), 0L));
            if (conversation.isStickTop()) {
                jPow = (long) Math.pow(10.0d, 13.0d);
            }
            return jMax + jPow;
        }
        return -1L;
    }
}
